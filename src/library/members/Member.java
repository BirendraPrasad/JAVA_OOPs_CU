package library.members;

public class Member {

    public String name;

    // Constructor
    public Member(String n) {
        name = n;
    }

    // Method
    public void displayMemberInfo() {

        System.out.println("Welcome to Chanakya University Library Member Name: " + name);
    }
}