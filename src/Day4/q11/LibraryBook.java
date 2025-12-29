package practice.Day4.q11;

public class LibraryBook {
    private String title,author;
    private boolean issued;
    public static int totalBooks=0;
    public LibraryBook(String title, String author){
        this.title=title;
        this.author=author;
        totalBooks++;
        this.issued=false;
    }
    public void issue(){
        if(!issued) issued=true;
    }
    public void returnBook(){
        if(issued) issued=false;
    }
    public boolean isIssued() {
        return issued;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}
