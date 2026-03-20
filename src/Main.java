//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        Library library = new Library();

        Book b1 = new Book(1, "java", "James");
        Book b2 = new Book(2, "spring", "Rod");

        library.addBook(b1);
        library.addBook(b2);

        Member m1 = new Member("Uma", 101);
        Member m2 = new Member("Mahesh",102);

        library.addMember(m1);
        library.addMember(m2);
        try {
              library.borrowBook(101, 1);
              library.borrowBook(102, 1);
        }
        catch(Exception e){
                           System.out.println(e.getMessage());
        }
        library.returnBook(101,1);


    }
}