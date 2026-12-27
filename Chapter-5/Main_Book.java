public class Main_Book {
    public static void main(String[] args) {

        Book novel=new Book("The Java Code  ","978-1234567890");

        novel.borrow(7);
        novel.advanceDay();
        novel.advanceDay();
        novel.advanceDay();
novel.printStatus();
novel.borrow(7);
novel.returnBook();

novel.printStatus();




    }}
