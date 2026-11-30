
//importing important libraries
import java.util.ArrayList;//to store book details and author detalis
import java.util.Collections;// to add multiple authors and books at once
import java.util.HashMap;//to map each author to their books
import java.util.List;//to keep code flexible so we can use ArrayList or LinkedList in future
import java.util.Scanner;//to take input like book name, choice from user

//Main class 
public class LibraryManagementSystem {

    // main method from where execution starts
    public static void main(String[] args) {

        // object creation for scanner class
        Scanner in = new Scanner(System.in);

        // string initialisations to store book name and autor name
        String b = "";
        String a = "";
        // messages print to the console
        System.out.println("Hello! WELCOME to our library");
        System.out.println("These are the books available in our library");
        // empty line is printed
        System.out.println();

        // object created for library class
        Library library = new Library();

        // obj of book class
        Book book = new Book(library);

        // obj of libarian class
        Librarian librarian = new Librarian(library, book);

        // obj of user class
        User user = new User(book, librarian);

        // asking user their role
        System.out.println("Who are you? \n 1.User.\n 2.Librarian.");

        // stored in a variable
        int choice = in.nextInt();
        in.nextLine();

        // infinite loop to keep program running
        while (true) {

            // checking if user selected user
            if (choice == 1) {

                // displaying user menu options
                System.out.println(
                        "Choose one:\n 1.Check the availability of a book.\n 2.Borrow a book.\n 3.Return a book.\n 4.Get details (Author name).\n 5.Exit.");

                // taking user choice for operations
                int temp = in.nextInt();
                in.nextLine();

                // switch case to perform operation based on user choice
                switch (temp) {

                    // checking availability of book user will enter the book name
                    case 1:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.println(user.checkAvailability(b));// calling method call the checkavailbility method
                        break;

                    // borrowing book (removing from library)
                    case 2:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        user.borrowBook(b);// borrowbook method is called
                        break;

                    // returning book (adding back to library)
                    case 3:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.print("Enter the author name: ");
                        a = in.nextLine();
                        user.returnBook(a, b);
                        break;

                    // getting author details of book
                    case 4:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.println(user.details(b));
                        break;

                    // exit from program (end the while loop)
                    case 5:
                        System.out.print("Have a nice day");
                        return;

                    // if choice not matched with any case then default is executed.
                    default:
                        System.out.println("Invalid choice. Please select a valid option.");
                }

                // checking if user selected "Librarian"
            } else if (choice == 2) {

                // displaying librarian menu options
                System.out.println(
                        "Choose one:\n 1.Check the availability of a book.\n 2.Add a book.\n 3.Remove a book.\n 4.Get details.\n 5.Add a new Book.\n 6.Exit.");
                int temp = in.nextInt();
                in.nextLine();
                switch (temp) {
                    case 1:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.println(librarian.checkAvailability(b));
                        break;
                    case 2:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        librarian.addBook(b);
                        System.out.println();
                        break;
                    case 3:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        librarian.removeBook(b);
                        System.out.println();
                        break;
                    case 4:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.println(librarian.details(b));
                        break;

                    // adding completely new book with author
                    case 5:
                        System.out.print("Enter the book name:");
                        b = in.nextLine();
                        System.out.print("Enter the author name:");
                        a = in.nextLine();
                        librarian.addNewBook(a, b);
                        break;
                    case 6:
                        System.out.print("Have a nice day");
                        return;
                    default:
                        System.out.println("Invalid choice. Please select a valid option.");
                }
            } else {
                System.out.println("Invalid role selection. Try again.");
                break;
            }
        }
    }// end of main method
}

// class to manage all book storage and operations
class Library {

    // private access modifier to protect or data encapsulation is used allow
    // controlled access through methods
    private ArrayList<String> author = new ArrayList<>();
    private ArrayList<String> book = new ArrayList<>();
    HashMap<String, List<String>> mapping = new HashMap<>();
    private HashMap<String, List<String>> originalMapping = new HashMap<>();// to store original hashmap 

    // constructor to initialize books and authors
    public Library() {

        // in author arraylist all are added at a time
        Collections.addAll(author, "R K Narayan", "Rabindra Nath Tagore", "R K Narayan", "Mulk Raj Anand",
                "Mulk Raj Anand", "Khushwant singh", "Munshi premchand", "Satyajit Ray", "Manohar Malgonkar",
                "Niradh C. Chaudhari", "Arundhati Roy", "Arvind Adiga", "Kiran Desai", "Vikram Seth", "Amitav Ghosh",
                "Jeet Thayil", "Shashi Tharoor", "Anita Desai", "David Davidar", "Anees Salim", "Romila Thapar",
                "Satish Chandra", "Shekhar Bandyopadhyay", "Bipan chandra", "Shashi tharoor", "Swami Vivekananda",
                "C. Rajagopalachari", "Pratibha roy", "Ashok K.Banker", "Devdutt Pattanaik", "Arun Shourie",
                "Khushwant Singh", "N A Palkhivala", "Khushwant Singh", "Lala Lajpat Rai", "Thackeray", "R K Narayan",
                "V V Giri", "R K Narayan", "Rabindra Nath Tagore", "Pranab Mukherjee", "Pranab Mukherjee",
                "Sarojini Naidu", "Aurobindo Ghosh", "Kalidasa", "Harbhajan Singh", "S.S. Kholi", "Abul Fazal",
                "Jawahar Lal Nehru", "Kautilya", "Vikram Seth", "Sarojini Naidu", "Bankim Chandra Chatterjee",
                "Jawahar Lal Nehru", "Mahatma Gandhi", "Rabindra Nath Tagore");
        Collections.addAll(book, "The guide", "The Post Office", "Malgudi day", "The private life of an indian prince",
                "Untouchable", "Train to pakistan", "Godan", "The complete adventures of feluda", "Combat of shadows",
                "Autobiography of an unknown india", "The god of small things", "The white tiger",
                "The inheritance of loss", "A suitable boy", "Sea of poppies", "Narcopolis", "The Great Indian Novel",
                "Fasting, feasting", "The house of blue mangoes", "Vanity bagh",
                "Early India from the origins to AD 1300", "History of medieval India",
                "From Plassey to partition: a history of modern India", "India’s struggle for independence",
                "An era of darkness: the british empire in India", "The complete works", "Mahabharata",
                "Yajnaseni: the story of Draupadi", "Ramayan", "My hanuman Chalisa", "Worshiping false gods",
                "Women and men in my life", "We, the people", "We, Indians", "Unhappy India", "Vanity Fair",
                "Vendor of sweets", "Voice of Conscience", "Waiting for the Mahatma", "The wreck", "The congress",
                "The making of Indian nation", "Sceptred Flute", "Savitri", "Ritu Samhara", "Rukh te rishi",
                "A conceptual encyclopedia of Guru Granth Sahib Ji", "Akbarnama", "An autobiography", "Arthashastra",
                "Arion and the dolphin", "Broken Wings", "Anandmath", "Bunch of old letters", "Conquest of self",
                "Chandalika");

        // HashMap means it has key and a value pairs, where we have one key and so many
        // values are mapped to that key. So here, one author can have so many books. So
        // that's why author is string type and books are here we take it as ArrayList.
        // So in the first loop, we are checking if that key, means that author is
        // present, then add that book in that ArrayList. If that author is not present,
        // then we need to create a new key and value pair.

        // loop to map each author with their books
        for (int i = 0; i < book.size(); i++) {
            String a = author.get(i);
            String b = book.get(i);
            if (!mapping.containsKey(a)) {
                mapping.put(a, new ArrayList<>());
            }
            mapping.get(a).add(b);
        }

        //adding all the key, value pairs in another hashmap
        for (String i : mapping.keySet()) {
            originalMapping.put(i, new ArrayList<>(mapping.get(i)));
        }

        // printing all authors and their books
        for (String i : mapping.keySet()) {
            System.out.println("Author: " + i);
            System.out.println("Books: " + mapping.get(i));
            System.out.println();
        }
    }
   

    //method that return author name by taking book name  parameter to check the avalibilty of book
    String getOriginalAuthor(String b) {
        for (String i : originalMapping.keySet()) {
            List<String> books = originalMapping.get(i);
            for (String j : books) {
                if (j.equalsIgnoreCase(b)) {
                    return i;
                }
            }
        }
        return "Book with that title is not found";
    }

    // in library class these all are the methods

    // method to add book to library, prevents duplicate books
    public void addBook(String a, String b) {
        if (!mapping.containsKey(a)) {
            mapping.put(a, new ArrayList<>());
        }
        if (!mapping.get(a).contains(b)) {
            mapping.get(a).add(b);
            System.out.println(b + " returned to library.");
            if (!originalMapping.containsKey(a)) {
                originalMapping.put(a, new ArrayList<>());
            }

            if (!originalMapping.get(a).contains(b)) {
                originalMapping.get(a).add(b);
            }
        } else {
            System.out.println("Book already exists. Duplicate not added.");
        }
    }

    // method to remove book from library when borrowed
    public void removeBook(String a, String b) {
        List<String> book = mapping.get(a);
        if (book != null) {
            boolean removed = false;

            for (int i = 0; i < book.size(); i++) {
                if (book.get(i).equalsIgnoreCase(b)) {
                    book.remove(i);
                    removed = true;
                    break;
                }
            }

            if (removed) {
                System.out.println(b + " taken from library.");
            } else {
                System.out.println("Book not found for removal.");
            }
        }
    }

    // checks if a book is available in library
    String checkAvailability(String b) {
        for (String i : mapping.keySet()) {
            List<String> books = mapping.get(i);
            for (String j : books) {
                if (j.equalsIgnoreCase(b)) {
                    return "Book is available";
                }
            }
        }
        return "Book is currently not available";
    }

    // returns author name of given book
    public String details(String b) {
        for (String i : mapping.keySet()) {
            List<String> books = mapping.get(i);
            for (String j : books) {
                if (j.equalsIgnoreCase(b)) {
                    return i;
                }
            }
        }
        return "Book with that title is not found";
    }
}

// class to perform librarian operations
class Librarian {
    private Library library;
    private Book book;

    public Librarian(Library library, Book book) {
        this.library = library;
        this.book = book;
    }

    public boolean addBook(String b) {
        String a = book.details(b);

        if (a.equals("Book with that title is not found")) {
            System.out.println("Book not found. Use 'Add New Book' option.");
            return false;
        }

        library.addBook(a, b);
        return true;
    }

    public void removeBook(String b) {
        String a = book.details(b);
        if (a.equals("Book with that title is not found")) {
            System.out.println("Book does not exist in library.");
            return;
        }
        library.removeBook(a, b);
    }

    public String checkAvailability(String b) {
        return library.checkAvailability(b);
    }

    String details(String b) {
        return book.details(b);
    }

    void addNewBook(String a, String b) {
        library.addBook(a, b);
    }

    void returnBookRequest(String a, String b) {

        String existingAuthor = library.getOriginalAuthor(b);

        // Check if book exists in system
        if (existingAuthor.equals("Book with that title is not found")) {
            System.out.println("This book does not belong to this library.");
            return;
        }

        // Check author correctness
        if (!existingAuthor.equalsIgnoreCase(a)) {
            System.out.println("Author name does not match our records.");
            return;
        }

        // Check if already present
        String status = library.checkAvailability(b);

        if (status.equals("Book is available")) {
            System.out.println("This book was not borrowed.");
        } else {
            library.addBook(a, b); // librarian adds back
            System.out.println("Book returned successfully.");
        }
    }
}

// class used to fetch book details from library
class Book {
    private Library library;

    public Book(Library library) {
        this.library = library;
    }

    String details(String b) {
        return library.details(b);
    }
}

// class to handle user operations
class User {
    private Book book;
    private Librarian librarian;

    public User(Book book, Librarian librarian) {
        this.book = book;
        this.librarian = librarian;
    }

    String checkAvailability(String b) {
        return librarian.checkAvailability(b);
    }

    void borrowBook(String b) {
        String status = librarian.checkAvailability(b);
        if (status.equals("Book is available")) {
            librarian.removeBook(b);
        } else {
            System.out.println("Book not available. Cannot borrow.");
        }
    }

    void returnBook(String a, String b) {
        librarian.returnBookRequest(a, b);
    }

    String details(String b) {
        return book.details(b);
    }

}
