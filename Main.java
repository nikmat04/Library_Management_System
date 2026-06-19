import java.util.ArrayList;
import java.util.Scanner;

class Book{
    int id;
    String title;
    String author;
    int copies;
    int issued;

    Book(int id, String title, String author, int copies){
        this.id = id;
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.issued=0;
    }
}

class Library{
    ArrayList<Book> books=new ArrayList<>();
    void addBook(Scanner sc){

        System.out.println("Enter Book ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        for (Book b: books){
        if (id == b.id){
            System.out.println("Book with ID " + id + " already exists!");
            System.out.println("Current: " + b.title + " by " + b.author);
            System.out.print("Do you want to add more copies? (yes/no): ");
            String response = sc.nextLine();
            
            if (response.equalsIgnoreCase("yes")){
                System.out.print("Enter number of copies to add: ");
                int additionalCopies = sc.nextInt();
                sc.nextLine();
                b.copies += additionalCopies;
                System.out.println("Added " + additionalCopies + " copies. Total: " + b.copies);
            }
            return;
        }
    }
        System.out.println("Enter Title: ");
        String title = sc.nextLine();
        System.out.println("Enter Author: ");
        String author = sc.nextLine();
        System.out.println("Enter the number of copies: ");
        int copies = sc.nextInt();
        sc.nextLine();

    
        books.add(new Book(id,title,author,copies));
    }

    void viewBooks(){
        if (books.isEmpty()){
            System.out.println("No Books Available\n");
            return;
        }
        boolean avail=false;
        for (Book b: books){
            if (b.copies > 0){
                if(!avail){
                    System.out.printf("\n%-10s %-25s %-25s\n", "Book ID", "Title", "Author");
                    avail=true;
                }
                System.out.printf("%-10d %-25s %-25s\n", b.id, b.title, b.author);
            }
        }
    }
    void viewAll(){
        if (books.isEmpty()){
            System.out.println("No Books Available\n");
            return;
        }
        System.out.printf("\n%-10s %-25s %-25s %-10s\n", "Book ID", "Title", "Author", "Total No. of Copies");
        for (Book b: books){
            System.out.printf("%-10d %-25s %-25s %-10s\n", b.id, b.title, b.author, b.copies+b.issued);
        }
        System.out.println();
    }

    void viewIssued(){
        boolean found = false;
        for (Book b : books){
            if (b.issued > 0){
                if(!found){
                    System.out.printf("\n%-10s %-25s %-25s %-10s\n", "Book ID", "Title", "Author", "Issued Copies");
                    found=true;
                }
                System.out.printf("%-10d %-25s %-25s %-10d\n", b.id, b.title, b.author, b.issued);
            }
        }
        System.out.println();
        if(!found){
            System.out.println("No Books Issued\n");
        }
    }

    void removeBook(int id){
        for (Book b:books){
            if (b.id == id){
                books.remove(b);
                System.out.println("Book removed successfully\n");
                return;
            }
        System.out.println("Book not Found");
        }
    }

    void issueBook(int id){
        for (Book b: books){
            if (b.id == id){
                if (b.copies > 0){
                    b.issued+=1;
                    b.copies-=1;
                    System.out.println("Book Issued Successfully\n");
                    return;
                }
                else{
                    System.out.println("No copies Available\n");
                }
            }
        }
        System.out.println("Book not Found\n");
    }

    void returnBook(int id){
        for (Book b : books){
            if (b.id==id && b.issued>0){
                b.issued-=1;
                b.copies+=1;
                System.out.println("Book returned Successfully\n");
                return;
            }
        }
        System.out.println("Incorrect Book ID\n");
    }
}

public class Main {
    static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();
        if (!password.equals(ADMIN_PASSWORD)) {
            System.out.println("Invalid Password! Access Denied.");
            return;
        }
        System.out.println("\nLogin Successful!\n");

        int choice;
        do {
            System.out.println("===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Available Books");
            System.out.println("3. View All Books");
            System.out.println("4. View Issued Books");
            System.out.println("5. Remove Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    lib.addBook(sc);
                    break;
                case 2:
                    lib.viewBooks();
                    break;
                case 3:
                    lib.viewAll();
                    break;
                case 4:
                    lib.viewIssued();
                    break;
                case 5:
                    System.out.print("Enter Book ID to remove: ");
                    lib.removeBook(sc.nextInt());
                    break;
                case 6:
                    System.out.print("Enter Book ID to Issue: ");
                    lib.issueBook(sc.nextInt());
                    break;
                case 7:
                    System.out.print("Enter Book ID to return: ");
                    lib.returnBook(sc.nextInt());
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!\n");
            }

        } while (choice != 0);
        sc.close();
    }
}