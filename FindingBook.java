package Test3;

    class FindingBook {
        String isbn;
        String title;
        boolean isAvailable;

        FindingBook(String i, String t, boolean a) {
            isbn = i;
            title = t;
            isAvailable = a;
        }
    }
    class Library {
        int totalBooksCount = 0;
        void addBook(FindingBook b) {
            if (b.isAvailable)
                totalBooksCount++;
        }

    public class Main {

        public static void main(String[] args) {

            Library lib = new Library();

            lib.addBook(new FindingBook("ISBN123", "Java Basics", true));
            lib.addBook(new FindingBook("ISBN456", "DSA", false));
            }

            System.out.println("Available Books: " +totalBooksCount);
        }
    }
}
