public class Book {

    private String title;
    private String isbn;
    private boolean isAvailable;
    private int daysBorrowed;

public Book(String title ,String isbn){
    this.title=title;
    this.isbn=isbn;
    this.isAvailable=true;
    this.daysBorrowed=0;

}
public boolean getisavailable(){
    return isAvailable;
}
public void sertitle(String t){
    this.title=t;
}
public void  borrow( int maxBorrowDays){

    if(isAvailable==false){
        System.out.println("Book is currently out of stock");
return;

    }
this.isAvailable=false;
    this.daysBorrowed=1;
    System.out.println("Book successfully borrowed. Due in"+ maxBorrowDays+" days.");

}
public void returnBook( ){
    if (isAvailable==true){
        System.out.println("Book is already on the shelf.");
        return;
    }
    this.isAvailable=true;
    this.daysBorrowed=0;
    System.out.println("Book successfully returned.");

}
public void advanceDay( ){
    if (isAvailable==false){
        daysBorrowed++;
    }

}
public void  printStatus( ){
    System.out.println("titel :"+title);
    System.out.println("isbn :"+isbn);
    if(isAvailable==true){
        System.out.println("Status : Available");

    }
    else {
        System.out.println("Status :Borrowed");
    }
    System.out.println("days borrowed :"+daysBorrowed);

}





}
