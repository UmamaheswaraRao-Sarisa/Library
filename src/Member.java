import java.util.ArrayList;
import java.util.List;


public class Member implements Borrowable{

    private String name;
    private int member_ID;

    private List<Book> borrowedBooks;

    public Member(String name, int member_ID){
        this.name=name;
        this.member_ID = member_ID;
        this.borrowedBooks = new ArrayList<>();
    }
    @Override
    public void borrowBook(Book book){
        borrowedBooks.add(book);
    }
    @Override
    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

    public int getMember_ID(){
        return member_ID;
    }

    public String getName(){
        return name;
    }

    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

//    public void displayBooks(){
//        if(borrowedBooks.isEmpty()){
//            System.out.println("No books borrowed");
//            return;
//        }
//        for(Book b : borrowedBooks){
//            System.out.println(b.title);
//        }
//    }


}
