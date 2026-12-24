// assignment1.cpp
// CS2B - Programming Assignment #1
// Purpose: Movie Ticket Master system demonstrating pointers to arrays of objects.
// Version: 1.0    Author: Zachary Po   Date: 10/5/25

#include <iostream>
#include <string>
#include <iomanip>

using namespace std;

// -----------------------------
// Class declarations (headers)
// -----------------------------

class Movie {
public:
    // Public static defaults — declare here, define outside class
    static const string kDefaultName;
    static const int kDefaultSeats;
    static const double kDefaultPrice;

private:
    string movie_name_;
    int seats_available_;
    double ticket_price_;

public:
    // Constructors & destructor
    Movie();                                        // default constructor (member init)
    Movie(const string& movie_name, int seats, double price); // non-default -- uses this->
    ~Movie();

    // Accessors (const)
    string get_movie_name() const;
    int get_seats_available() const;
    double get_ticket_price() const;

    // Mutators
    void set_movie_name(const string& name);
    void set_seats_available(int seats);
    void set_ticket_price(double price);

    // Purchase tickets: returns total cost, or -1 on insufficient seats
    double PurchaseTicket(int number_of_tickets);

    // Display details
    void Display() const;
};

class MovieTicketMaster {
public:
    // Static public data (array size MUST be known at compile time)
    static const int kArraySize = 32;     // initialize inside class declaration per spec
    static const int kDefaultMovieCount;  // define outside
    static const string kDefaultTheaterName;
    static const string kDefaultTheaterLocation;

private:
    string theater_name_;
    string theater_location_;
    int movie_count_;
    Movie movie_list[kArraySize];  // static array member as required

    // Private helper functions
    void Menu() const;
    void ViewShowingMovies() const;
    void SearchMovie() const;
    void PurchaseTicketByName();
    Movie* FindMovie(const string& movie_name); // returns pointer or nullptr

public:
    // Constructors & destructor
    MovieTicketMaster(); // default (member init)
    MovieTicketMaster(const string& theater_name, const string& theater_location, int movie_count);
    ~MovieTicketMaster();

    // Accessors / Mutators
    string get_theater_name() const;
    string get_theater_location() const;
    int get_movie_count() const;

    void set_theater_name(const string& name);
    void set_theater_location(const string& location);
    void set_movie_count(int count);

    // Init the movie list (populate first 8 movies via pointers)
    void Init();

    // Run the interactive menu
    void Run();
};

// -----------------------------
// Static member definitions
// -----------------------------
const string Movie::kDefaultName = "Mystery Movie";
const int Movie::kDefaultSeats = 100;
const double Movie::kDefaultPrice = 14.99;

const int MovieTicketMaster::kDefaultMovieCount = 0;
const string MovieTicketMaster::kDefaultTheaterName = "AMC";
const string MovieTicketMaster::kDefaultTheaterLocation = "My City";

// -----------------------------
// Class definitions (implementations)
// -----------------------------

// Movie implementations
Movie::Movie()
    : movie_name_(kDefaultName),
    seats_available_(kDefaultSeats),
    ticket_price_(kDefaultPrice) {
    // empty body
}

Movie::Movie(const string& movie_name, int seats, double price) {
    // intentionally use this-> to resolve name conflicts as required by spec
    this->movie_name_ = movie_name;
    this->seats_available_ = seats;
    this->ticket_price_ = price;
}

Movie::~Movie() {
    cout << "Movie " << movie_name_ << " is no longer showing ..." << endl;
}

string Movie::get_movie_name() const { return movie_name_; }
int Movie::get_seats_available() const { return seats_available_; }
double Movie::get_ticket_price() const { return ticket_price_; }

void Movie::set_movie_name(const string& name) { movie_name_ = name; }
void Movie::set_seats_available(int seats) { seats_available_ = seats; }
void Movie::set_ticket_price(double price) { ticket_price_ = price; }

double Movie::PurchaseTicket(int number_of_tickets) {
    if (number_of_tickets <= 0) return -1; // invalid request
    if (number_of_tickets > seats_available_) {
        return -1; // not enough seats
    }
    double total_cost = number_of_tickets * ticket_price_;
    seats_available_ -= number_of_tickets; // x -= y style
    return total_cost;
}

void Movie::Display() const {
    cout << left << setw(30) << "Title: " << movie_name_ << endl;
    cout << left << setw(30) << "Seats Available: " << seats_available_ << endl;
    cout << left << setw(30) << "Ticket Price: $" << fixed << setprecision(2) << ticket_price_ << endl;
    cout << "----------------------------------------------" << endl;
}

// MovieTicketMaster implementations

MovieTicketMaster::MovieTicketMaster()
    : theater_name_(kDefaultTheaterName),
    theater_location_(kDefaultTheaterLocation),
    movie_count_(kDefaultMovieCount) {
    // movie_list elements are default-constructed automatically
}

MovieTicketMaster::MovieTicketMaster(const string& theater_name, const string& theater_location, int movie_count)
    : theater_name_(theater_name),
    theater_location_(theater_location),
    movie_count_(movie_count) {
    // movie_list default-constructed
}

MovieTicketMaster::~MovieTicketMaster() {
    cout << "Theater " << theater_name_ << " at " << theater_location_ << " is currently closed." << endl;
}

string MovieTicketMaster::get_theater_name() const { return theater_name_; }
string MovieTicketMaster::get_theater_location() const { return theater_location_; }
int MovieTicketMaster::get_movie_count() const { return movie_count_; }

void MovieTicketMaster::set_theater_name(const string& name) { theater_name_ = name; }
void MovieTicketMaster::set_theater_location(const string& location) { theater_location_ = location; }
void MovieTicketMaster::set_movie_count(int count) { movie_count_ = count; }

// Init: populate first 8 movies using pointers to local arrays and pointer-moving
void MovieTicketMaster::Init() {
    const int kSize = 8;
    // Provide your own meaningful data here (example data shown)
    string movie_name_list[kSize] = {
        "Astra: The Last Voyage",
        "Nightfall in Orion",
        "Laughing River",
        "Hidden Fortress",
        "Cyber Edge",
        "The Long Return",
        "Beneath the Sky",
        "Echoes of Tomorrow"
    };
    int seat_list[kSize] = { 120, 85, 60, 50, 40, 100, 75, 20 };
    double price_list[kSize] = { 12.50, 10.00, 9.99, 11.50, 14.00, 8.99, 13.25, 15.00 };

    // Define pointers and initialize to first element
    Movie* p_movie = nullptr;
    p_movie = movie_list; // points to first Movie in member array

    string* p_name = nullptr; p_name = movie_name_list;
    int* p_seats = nullptr; p_seats = seat_list;
    double* p_price = nullptr; p_price = price_list;

    // Loop and set values using pointers only (-> and pointer increment)
    for (int i = 0; i < kSize; ++i) {
        p_movie->set_movie_name(*p_name);
        p_movie->set_seats_available(*p_seats);
        p_movie->set_ticket_price(*p_price);

        ++p_movie;
        ++p_name;
        ++p_seats;
        ++p_price;
    }

    // Set the movie count to number of meaningful entries
    movie_count_ = kSize;
}

// Show menu header
void MovieTicketMaster::Menu() const {
    cout << "----------------------------------------------" << endl;
    cout << "MOVIE TICKET MASTER" << endl;
    cout << "Theater: " << theater_name_ << " at " << theater_location_ << endl;
    cout << "***** Friendly banner: Two tickets mean twice the fun! *****" << endl;
    cout << "1) View all showing movies" << endl;
    cout << "2) Search a movie" << endl;
    cout << "3) Purchase a ticket" << endl;
    cout << "4) Quit" << endl;
    cout << "Enter option (1-4): ";
}

void MovieTicketMaster::ViewShowingMovies() const {
    if (movie_count_ <= 0) {
        cout << "No movies are currently showing." << endl;
        return;
    }

    const Movie* p_movie = movie_list; // const pointer since method is const
    cout << "Showing movies (" << movie_count_ << "):" << endl;
    cout << "----------------------------------------------" << endl;
    for (int i = 0; i < movie_count_; ++i) {
        // display only movies with meaningful data (name != default)
        if (p_movie->get_movie_name() != Movie::kDefaultName) {
            p_movie->Display();
        }
        ++p_movie;
    }
}

Movie* MovieTicketMaster::FindMovie(const string& movie_name) {
    Movie* p_movie = movie_list;
    for (int i = 0; i < movie_count_; ++i) {
        if (p_movie->get_movie_name() == movie_name) {
            return p_movie;
        }
        ++p_movie;
    }
    return nullptr;
}

void MovieTicketMaster::SearchMovie() const {
    cout << "Enter movie name to search (exact match): ";
    string name;
    getline(cin, name);
    // find cannot be const method that returns non-const pointer, so we'll cast const away here:
    // But to abide by the spec, call the non-const function by casting away constness
    MovieTicketMaster* nc_this = const_cast<MovieTicketMaster*>(this);
    Movie* found = nc_this->FindMovie(name);
    if (found == nullptr) {
        cout << "Movie \"" << name << "\" not found." << endl;
    }
    else {
        cout << "Movie found:" << endl;
        found->Display();
    }
}

void MovieTicketMaster::PurchaseTicketByName() {
    cout << "Enter movie name to purchase tickets for (exact match): ";
    string name;
    getline(cin, name);

    // Important: FindMovie should be invoked only once per spec.
    Movie* found = FindMovie(name);
    if (found == nullptr) {
        cout << "Movie \"" << name << "\" not found." << endl;
        return;
    }

    cout << "Enter number of tickets to purchase: ";
    int n;
    if (!(cin >> n)) {
        cout << "Invalid number entered." << endl;
        cin.clear();
        cin.ignore(numeric_limits<streamsize>::max(), '\n');
        return;
    }
    cin.ignore(numeric_limits<streamsize>::max(), '\n'); // clear newline

    double total = found->PurchaseTicket(n);
    if (total < 0) {
        cout << "The show has been sold out or not enough tickets available per your request!" << endl;
    }
    else {
        cout << "Purchase successful. Total cost: $" << fixed << setprecision(2) << total << endl;
    }
}

void MovieTicketMaster::Run() {
    int choice = 0;
    do {
        Menu();
        if (!(cin >> choice)) {
            cout << "Invalid input. Try again." << endl;
            cin.clear();
            cin.ignore(numeric_limits<streamsize>::max(), '\n');
            choice = 0;
            continue;
        }
        cin.ignore(numeric_limits<streamsize>::max(), '\n'); // remove newline

        switch (choice) {
        case 1:
            ViewShowingMovies();
            break;
        case 2:
            SearchMovie();
            break;
        case 3:
            PurchaseTicketByName();
            break;
        case 4:
            cout << "Quitting program..." << endl;
            break;
        default:
            cout << "Please choose a valid option (1-4)." << endl;
            break;
        }
    } while (choice != 4);
}

// -----------------------------
// main
// -----------------------------
int main() {
    // Declare pointer and initialize to nullptr
    MovieTicketMaster* p_ttm = nullptr;

    // Dynamically allocate MovieTicketMaster object (use non-default ctor)
    p_ttm = new MovieTicketMaster("CinePlace", "Downtown", 0);

    // Initialize movies
    p_ttm->Init();

    // Run the interactive menu
    p_ttm->Run();

    // Free memory
    delete p_ttm;
    p_ttm = nullptr;

    return 0;
}
