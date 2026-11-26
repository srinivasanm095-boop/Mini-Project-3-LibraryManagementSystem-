
import java.util.*;

public class Library extends LibraryOperations {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();
    private LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();
    private HashSet<Integer> issuedBooks = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextIssueId = 1;

    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists!");
            return;
        }

        if (book.getAvailableCopies() < 0) {
            System.out.println("Invalid Copies!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\nID\tName\tAuthor\tCategory\tCopies");

        for (Book b : books) {
            b.displayBook();
        }

        System.out.println("Total Books: " + books.size());

        System.out.println("\nBooks With Zero Copies:");

        for (Book b : books) {
            if (b.getAvailableCopies() == 0) {
                System.out.println(b.getBookName());
            }
        }
    }

    public void registerStudent(String name, String contact,
                                String department, int year) {

        members.add(new Student(nextMemberId, name, contact,
                department, year));

        System.out.println("Student Registered Successfully!");
        System.out.println("Member ID: " + nextMemberId);

        nextMemberId++;
    }

    public void registerFaculty(String name, String contact,
                                String department, String designation) {

        members.add(new Faculty(nextMemberId, name, contact,
                department, designation));

        System.out.println("Faculty Registered Successfully!");
        System.out.println("Member ID: " + nextMemberId);

        nextMemberId++;
    }

    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Found!");
            return;
        }

        for (LibraryMember m : members) {
            m.displayMemberDetails();
        }
    }

    public LibraryMember findMember(int id) {

        for (LibraryMember m : members) {
            if (m.getMemberId() == id) {
                return m;
            }
        }

        return null;
    }

    public void searchMember(int id) {

        LibraryMember m = findMember(id);

        if (m == null) {
            System.out.println("Member Not Found!");
        } else {
            m.displayMemberDetails();
        }
    }

    public void searchBook(int id) {

        Book b = bookMap.get(id);

        if (b == null) {
            System.out.println("Book Not Found!");
        } else {
            System.out.println("\nBook Found!");
            b.displayBook();
        }
    }

    public void issueBook(int bookId, int memberId) {

        Book b = bookMap.get(bookId);
        LibraryMember m = findMember(memberId);

        if (m == null) {
            System.out.println("Member Not Found!");
            return;
        }

        if (b == null) {
            System.out.println("Book Not Found!");
            return;
        }

        if (b.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available!");
            return;
        }

        b.setAvailableCopies(b.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                bookId, memberId, b.getBookName());

        issueRecords.put(nextIssueId++, record);
        issuedBooks.add(bookId);

        System.out.println("Book Issued Successfully!");
        System.out.println("Member: " + m.getMemberName());
        System.out.println("Book: " + b.getBookName());
        System.out.println("Available Copies: " + b.getAvailableCopies());
    }

    public void returnBook(int bookId, int memberId) {

        Book b = bookMap.get(bookId);

        if (b == null || findMember(memberId) == null) {
            System.out.println("Invalid Book or Member ID!");
            return;
        }

        for (IssueRecord r : issueRecords.values()) {

            if (r.getBookId() == bookId &&
                r.getMemberId() == memberId &&
                r.isActive()) {

                r.setActive(false);
                b.setAvailableCopies(b.getAvailableCopies() + 1);

                boolean stillIssued = false;

                for (IssueRecord record : issueRecords.values()) {
                    if (record.getBookId() == bookId &&
                        record.isActive()) {
                        stillIssued = true;
                        break;
                    }
                }

                if (!stillIssued) {
                    issuedBooks.remove(bookId);
                }

                System.out.println("Book Returned Successfully!");
                System.out.println("Available Copies: " +
                        b.getAvailableCopies());

                return;
            }
        }

        System.out.println("No Active Issue Record Found!");
    }

    public void displayIssuedBooks(boolean activeOnly) {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Found!");
            return;
        }

        System.out.println("\nISSUE RECORDS");

        for (Map.Entry<Integer, IssueRecord> entry :
                issueRecords.entrySet()) {

            IssueRecord r = entry.getValue();

            if (!activeOnly || r.isActive()) {

                System.out.println("Issue ID: " + entry.getKey());
                System.out.println("Member ID: " + r.getMemberId());
                System.out.println("Book ID: " + r.getBookId());
                System.out.println("Book Name: " + r.getBookName());
                System.out.println("Status: " +
                        (r.isActive() ? "Active" : "Returned"));
                System.out.println("-------------------------");
            }
        }
    }

    public void libraryReport() {

        int totalCopies = 0;
        int activeIssues = 0;

        for (Book b : books) {
            totalCopies += b.getAvailableCopies();
        }

        for (IssueRecord r : issueRecords.values()) {
            if (r.isActive()) {
                activeIssues++;
            }
        }

        System.out.println("\n===== LIBRARY REPORT =====");
        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Active Issues: " + activeIssues);
        System.out.println("Available Book Copies: " + totalCopies);
        System.out.println("Books Currently Unavailable:");

        for (Book b : books) {
            if (b.getAvailableCopies() == 0) {
                System.out.println(b.getBookName());
            }
        }

        System.out.println("Unique Issued Book IDs: " + issuedBooks.size());
    }
}
