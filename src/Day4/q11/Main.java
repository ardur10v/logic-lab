package Capgemini.Day4.q11;

public class Main {
    public static void main(String[] args) {
        LibraryBook b = new LibraryBook("1984", "Orwell");

        b.issue();       
        b.issue();       
        b.returnBook();  

        System.out.println(LibraryBook.totalBooks); 
    }
}
