public class Library {
    private String libraryName;
    private int bookCount;
    private static int totalBooks = 0;

    public Library(String name, int count) {
        this.libraryName = name;
        this.bookCount = count;
        totalBooks += count;
    }

    public void showInfo() {
        System.out.println("Library: " + libraryName);
        System.out.println("Books: " + bookCount);
    }

    public static void showTotalBooks() {
        System.out.println("Total books in all libraries: " + totalBooks);
    }

    public void calculateBorrowRate(int borrowed) {
        double rate = (double) borrowed / bookCount * 100;
        System.out.println("Borrow rate for " + libraryName + ": " + rate + "%");
    }
}
