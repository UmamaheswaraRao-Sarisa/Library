public class Book {

    int id;
    String title;
    String author;
    boolean isBorrowed;
    Member borrowedBy;

    public Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
        this.borrowedBy = null;
    }

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public boolean isBorrowed(){
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed){
        this.isBorrowed = borrowed;
    }

    public Member getBorrowedBy(){
        return borrowedBy;
    }

    public void setBorrowedBy(Member member){
        this.borrowedBy = member;
    }



}
