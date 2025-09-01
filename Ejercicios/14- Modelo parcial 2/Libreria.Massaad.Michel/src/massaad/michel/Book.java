
package massaad.michel;
import java.io.Serializable;

public class Book implements Comparable<Book>, Serializable{
    public String author;
    public String title;
    public int year;
    
    
    public Book(String author, String title, int year){
        this.author = author;
        this.title = title;
        this.year = year;
    }
    
    @Override
    public String toString(){
        return this.author + " " + this.title + " " + this.year;
    }

    @Override
    public int compareTo(Book libro) {
        return this.title.compareTo(libro.title);
    }
    
    
    
}
