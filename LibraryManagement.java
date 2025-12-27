import java.util.*;

class Book{
    String name;
    String author;
    String genre;
    Boolean isAvailable;

    public Book(String name,String author,String genre) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
    }

}

class Member{
    String name;
    List<Book> borrowedBooks;

    public Member(String name) {
        this.name = name;
        borrowedBooks =new ArrayList<>();
    }
    
}

class LibraryManagement{

    static List<Book> books = new ArrayList<>();
    static List <Member> members = new ArrayList<>();

    static Member loggedMember = null;

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){

        while(true){
            System.out.println("Enter the role (Admin/User): ");
            String role = scanner.nextLine();

            if(role.toLowerCase().equals("admin")){
                loginAsAdmin();
            }else if (role.toLowerCase().equals("user")) {
                loginAsUser();
            }else{
                System.out.println("Invalid Role\n");
            }
        }
            
    }

    // Start of Admin login methods ===================================================>

    private static void loginAsAdmin(){
        System.out.println("Enter the username: ");
        String username = scanner.nextLine();

        System.out.println("Enter the password: ");
        String password = scanner.nextLine();

        if(username.equals("admin") && password.equals("password")){
            System.out.println("Logged in as Admin.");
            displayAdminMenu();
        }else{
            System.out.println("Invalid Admin credentials.");
        }
    }

    private static void displayAdminMenu(){
        while(true){
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Add Member");
            System.out.println("5. Display All Books");
            System.out.println("6. Display All Members");
            System.out.println("7. Exit!");
            System.out.println("\n Select an option");
            int option = scanner.nextInt();
            scanner.nextLine();

        switch(option){
            case 1: addBook(); break;
            case 2: updateBook(); break;
            case 3: removeBook(); break;
            case 4: addMember(); break;
            case 5: displayAllBook(); break;
            case 6: displayAllMembers(); break;
            case 7: return;
            default:System.out.println("Invalid choice");;
        }
        }
        
    }

    private static void addBook(){
        System.out.print("\nEnter the name of the Book: ");
        String name = scanner.nextLine();
        System.out.print("\nEnter the author of the Book");
        String author = scanner.nextLine();
        System.out.print("\nEnter the genre of the book");
        String genre = scanner.nextLine();
        books.add(new Book(name, author, genre));
        System.out.println("Book added SuccessFully");
    }

    private static Book findBookByTitle(String title){
        for(Book book:books){
            if(book.name.equals(title)){
                return book;
            }
        }return null;
    }

    private static void updateBook(){
        System.out.print("\nEnter the title of the Book!");
        String title = scanner.nextLine();
        Book book = findBookByTitle(title);

        if(book == null){
            System.out.println("Invalid BookName");
            return;
        }

        System.out.println("Enter the new Name for the book");
        book.name = scanner.nextLine();
        System.out.println("Enter the new author for the book");
        book.author = scanner.nextLine();
        System.out.println("Enter the new genre for the book");
        book.genre = scanner.nextLine();

        System.out.println("Book updated Successfully!!");
    }

    private static void removeBook(){
        System.out.print("\nEnter the Title of the Book");
        String title = scanner.nextLine();

        Book book = findBookByTitle(title);

        if(book == null){
            System.out.println("Invalid Book name");
            return;
        }

        books.remove(book);
        System.out.println("Book removed Successfully!!");
    }

    private static void addMember(){
        System.out.println("Enter the name: ");
        String name = scanner.nextLine();

        members.add(new Member(name));
        System.out.println("Member Added Successfully!!");
    }

    private static void displayAllBook(){
        if (books.size() == 0){
            System.out.println("No books registered yet");
            return;
        }
        for(Book book:books){
            System.out.println("Name: "+book.name+"\nAuthor: "+book.author+"\nAvailable: "+(book.isAvailable? "yes": "no")+"\ngenre: "+book.genre+"\n\n");
        }
        return;
    }

    private static void displayAllMembers(){
        if (members.size() == 0){
            System.out.println("No members registered yet");
            return;
        }
        for(Member member:members){
            System.out.println("\nName: "+member.name);
            System.out.println("Borrowed Books:");
            for(Book book:member.borrowedBooks){
                System.out.println("Name: "+book.name+"\ngenre: "+book.genre+"\nAuthor: "+book.author);
            }
        }
    }

    // Start of loginAsUser
    private static Member findOrCreateMember(String name){
        for(Member member:members){
            if(member.name.equals(name)){
                return member;
            }
        }Member newMember = new Member(name);
        members.add(newMember);
        return newMember;
    }

    private static void loginAsUser(){
        System.out.println("Enter the username: ");
        String username = scanner.nextLine();

        Member member = findOrCreateMember(username);
        loggedMember = member;
        displayUserMenu();
    }

    private static void displayUserMenu(){
        while(true){
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Display All Members");
            System.out.println("5. Exit!");
            System.out.println("\n Select an option");
            int option = scanner.nextInt();
            scanner.nextLine();

        switch(option){
            case 1: borrowBook(); break;
            case 2: returnBook(); break;
            case 3: displayAllBook(); break;
            case 4: displayAllMembers(); break;
            case 5: return;
            default:System.out.println("Inavlid choice");;
        }
        }
        
    }

    private static void borrowBook(){
        System.out.print("Enter the title of the Book: ");
        String title = scanner.nextLine();
        Book book = findBookByTitle(title);

        if(book == null){
            System.out.println("Invalid book title");
            return;
        }

        if(loggedMember.borrowedBooks.size() < 5 && book.isAvailable){
            book.isAvailable = false;
            loggedMember.borrowedBooks.add(book);
            return;
        }

        System.out.println("Book not available or you have reached the borrowing limit");
    }

    private static void returnBook(){
        System.out.println("Enter the title of the book to return");
        String title = scanner.nextLine();

        Book theBook = null;

        for(Book book:loggedMember.borrowedBooks){
            if(book.name.equals(title)){
                theBook = book;
                break;
            }
        }

        if(theBook == null || theBook.isAvailable){
            System.out.println("This Book is not Borrowed!");
            return;
        }

        loggedMember.borrowedBooks.remove(theBook);
        theBook.isAvailable = true;
}
}