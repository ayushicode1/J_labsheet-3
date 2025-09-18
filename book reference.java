
class Book {

    String title;

    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Programming";

        Book b2 = b1;
        b2.title = "JAVA Programming";

        System.out.println("b1 Title: " + b1.title);
        System.out.println("b2 Title: " + b2.title);
    }
}
