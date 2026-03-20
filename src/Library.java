import Exceptions.BookAlreadyBorrowedException;
import Exceptions.BookNotFoundException;
import Exceptions.MemberNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {

    private List<Book> books= new ArrayList<>();
//    public void addBook(Book book) {
//        books.add(book);
//    }
    private Map<Integer, Book> bookMap = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();

    public void addBook(Book book){
        books.add(book);
        bookMap.put(book.getId(),book); //fast lookup
    }

    public void addMember(Member member){
        members.put(member.getMember_ID(),member);
    }

    public void borrowBook(int memberId, int bookId){
        Member member = members.get(memberId);
        Book book = bookMap.get(bookId);

        if(member == null){
            throw new BookNotFoundException("Book not found "+memberId);
        }

        if(book.isBorrowed){
            throw new BookAlreadyBorrowedException("Book already borrowed by: "+book.getBorrowedBy().getName());
        }

        member.borrowBook(book); //give book to member
        //books.remove(book);//remove from library
        book.setBorrowed(true);
        book.setBorrowedBy(member);

        System.out.println("Book borrowed successfully");

    }

    public void returnBook(int memberId, int bookId){
        Member member = members.get(memberId);
        Book book = books.get(bookId);
        if(member==null || book == null){
            throw new MemberNotFoundException("Member not found "+memberId);
        }

        if(!member.getBorrowedBooks().contains(book)){
            throw new BookAlreadyBorrowedException("Already borrowed "+book.getBorrowedBy());
        }
//
//        if(!member.borrowedBooks.contains(book)){
//            System.out.println("This member doesn't borrowed this book");
//            return;
//        }

        member.returnBook(book);
        //books.add(book);
        book.setBorrowed(false);
        book.setBorrowedBy(null);

        System.out.println("Book returned to library");

    }

    public void searchBook(int bookId){

        Book book = bookMap.get(bookId);

//        for(Book book : books){
//            if(book.title.equalsIgnoreCase(title)){
//                System.out.println("Book found: "+book.title);
//                return;
//            }
//        }

        if(book != null){
            System.out.println("Book found "+ book.getTitle());
        }
        else {
            System.out.println("Book not found");
        }
    }


}
