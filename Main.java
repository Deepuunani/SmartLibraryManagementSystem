import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryManager library = new LibraryManager();

        while (true) {

            System.out.println("\n===== SMART LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Add Student");
            System.out.println("5. View Students");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Most Issued Book");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    library.addBook(
                            new LibraryBook(id, title, author, category));

                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    library.searchBook(searchId);
                    break;

                case 4:

                    System.out.print("Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Student Name: ");
                    String name = sc.nextLine();

                    library.addStudent(
                            new StudentMember(studentId, name));

                    break;

                case 5:
                    library.viewStudents();
                    break;

                case 6:

                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);
                    break;

                case 7:

                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);
                    break;

                case 8:
                    library.mostIssuedBook();
                    break;

                case 9:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}