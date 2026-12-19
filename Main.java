public class Main {
    public static void main(String[] args) {
        Library a = new Library("Main Library", 500);
        Library b = new Library("Science Library", 320);
        Library c = new Library("Law Library", 210);
        a.showInfo();
        b.showInfo();
        c.showInfo();
        a.calculateBorrowRate(125);
        Library.showTotalBooks();
    }
}
