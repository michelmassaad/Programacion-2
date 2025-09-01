/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package massaad.michel;

import java.util.Comparator;

public class BookAuthorComparator implements Comparator<Book>{

    @Override
    public int compare(Book libro1, Book libro2) {
        return libro1.author.compareTo(libro2.author);
    }
    
}
