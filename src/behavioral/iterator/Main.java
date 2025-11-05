package behavioral.iterator;

public class Main{
    public static void main(String[] args) {
        BookCollection library = new BookCollection();
        
        library.addBook(new Book("1984", "George Orwell"));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee"));
        library.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald"));

        Iterator<Book> iterator = library.createIterator();
        
        System.out.println("Books in the library:");
        while (iterator.hasNext()) {
            System.out.println("- " + iterator.next());
        }
    }
}