package library;
import library.books.Book;
import library.members.Member;

public class Main_lib {
    public static void main(String[] args) {
        Book b = new Book("Wings of Fire", "Dr. A.P.J. Abdul Kalam");
        Member m = new Member("Ravi Kumar");
        b.displayBookInfo();
        m.displayMemberInfo();
    }
}
