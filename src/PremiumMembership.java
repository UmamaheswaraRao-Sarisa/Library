import Exceptions.BookLimitExceededException;

public class PremiumMembership extends Member {
    private int maxBooksAllowed;

    public PremiumMembership(String name, int memberId){
        super(name,memberId);
        this.maxBooksAllowed = 10;
    }

    @Override
    public void borrowBook(Book book){
        if(getBorrowedBooks().size()>=maxBooksAllowed){
           throw new BookLimitExceededException("Limit reached");
        }
        super.borrowBook(book);
    }



}
