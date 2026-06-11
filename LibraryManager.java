import java.util.ArrayList;

public class LibraryManager {

    ArrayList<LibraryBook> books = new ArrayList<>();
    ArrayList<StudentMember> students = new ArrayList<>();

    public void addBook(LibraryBook book) {
        books.add(book);
        System.out.println("Book Added Successfully");
    }

    public void viewBooks() {
        for (LibraryBook book : books) {
            System.out.println(book);
        }
    }

    public void addStudent(StudentMember student) {
        students.add(student);
        System.out.println("Student Added Successfully");
    }

    public void viewStudents() {
        for (StudentMember student : students) {
            System.out.println(student);
        }
    }

    public void searchBook(int id) {

        for (LibraryBook book : books) {

            if (book.getBookId() == id) {
                System.out.println(book);
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void issueBook(int id) {

        for (LibraryBook book : books) {

            if (book.getBookId() == id) {

                if (!book.isIssued()) {

                    book.setIssued(true);
                    book.increaseIssueCount();

                    System.out.println("Book Issued Successfully");
                } else {
                    System.out.println("Book Already Issued");
                }

                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void returnBook(int id) {

        for (LibraryBook book : books) {

            if (book.getBookId() == id) {

                if (book.isIssued()) {
                    book.setIssued(false);
                    System.out.println("Book Returned Successfully");
                } else {
                    System.out.println("Book Was Not Issued");
                }

                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void mostIssuedBook() {

        if (books.isEmpty()) {
            System.out.println("No Books Available");
            return;
        }

        LibraryBook max = books.get(0);

        for (LibraryBook book : books) {

            if (book.getIssueCount() > max.getIssueCount()) {
                max = book;
            }
        }

        System.out.println("Most Issued Book:");
        System.out.println(max);
    }
}