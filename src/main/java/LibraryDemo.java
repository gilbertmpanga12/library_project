public class LibraryDemo {

    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("1001", "Java Basics", "Mary Stone");
        Book book2 = new Book("1002", "Simple Databases");
        Book book3 = new Book("1003", "Computer Networks", "John Hill");

        Member member1 = new Member("M01", "Amina");
        Member member2 = new Member("M02", "Brian");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.registerMember(member1);
        library.registerMember(member2);

        System.out.println("Before lending:");
        System.out.println(library);

        library.lendBook("1001", "M01", "2026-06-17", "2026-07-01");
        library.lendBook("1002", "M01", "2026-06-17", "2026-07-01");
        library.lendBook("1001", "M02", "2026-06-18", "2026-07-02");

        System.out.println();
        System.out.println("After lending attempts:");
        System.out.println(library);

        library.returnBook("1001");
        library.lendBook("1001", "M02", "2026-06-19", "2026-07-03");

        System.out.println();
        System.out.println("After returning and lending again:");
        System.out.println(library);

        Book found = library.searchBookByTitle("Computer Networks");
        System.out.println("Search result:");
        System.out.println(found);
    }
}
