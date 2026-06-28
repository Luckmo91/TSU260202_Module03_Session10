import java.util.HashMap;

public class BookManager {
    private HashMap<String , Book> books;
    public BookManager (){
        books = new HashMap<>();
    }
    public void addBook(Book book){
        books.put(book.getTitle(),book);
    }
    public Book findBook(String title) throws Exception{
        if (!books.containsKey(title)){
            throw new Exception("Sach khong ton tai");
        }
        return books.get(title);
    }
    public void displayBooks() {
        if (books.isEmpty()){
            System.out.println("chua co sach");
        } else {
            for (Book book : books.values()){
                System.out.println(book);
            }
        }
    }
}
