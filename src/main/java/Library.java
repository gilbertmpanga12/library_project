import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    public Library() {
        books = new ArrayList<Book>();
        members = new ArrayList<Member>();
        loans = new ArrayList<Loan>();
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public void setMembers(ArrayList<Member> members) {
        this.members = members;
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }

    public void setLoans(ArrayList<Loan> loans) {
        this.loans = loans;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void lendBook(String isbn, String memberId, String borrowDate, String dueDate) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Book was not found.");
            return;
        }

        if (member == null) {
            System.out.println("Member was not found.");
            return;
        }

        if (book.isAvailable() == false) {
            System.out.println("Cannot lend this book because it is already on loan.");
            return;
        }

        Loan loan = new Loan(member, book, borrowDate, dueDate);
        loans.add(loan);
        member.addLoan(loan);
        book.setAvailable(false);

        System.out.println("Book lent successfully: " + book.getTitle());
    }

    public void returnBook(String isbn) {
        Loan loanToRemove = null;

        for (int i = 0; i < loans.size(); i++) {
            Loan loan = loans.get(i);

            if (loan.getBook().getIsbn().equals(isbn)) {
                loanToRemove = loan;
            }
        }

        if (loanToRemove == null) {
            System.out.println("No active loan was found for this book.");
            return;
        }

        loanToRemove.getBook().setAvailable(true);
        loanToRemove.getMember().removeLoan(loanToRemove);
        loans.remove(loanToRemove);

        System.out.println("Book returned successfully: " + loanToRemove.getBook().getTitle());
    }

    public Book searchBookByTitle(String title) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }

        return null;
    }

    private Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);

            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    private Member findMemberById(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            Member member = members.get(i);

            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        String text = "LIBRARY STATE\n";

        text = text + "Books:\n";
        for (int i = 0; i < books.size(); i++) {
            text = text + books.get(i) + "\n";
        }

        text = text + "Members:\n";
        for (int i = 0; i < members.size(); i++) {
            text = text + members.get(i) + "\n";
        }

        text = text + "Active Loans:\n";
        for (int i = 0; i < loans.size(); i++) {
            text = text + loans.get(i) + "\n";
        }

        return text;
    }
}
