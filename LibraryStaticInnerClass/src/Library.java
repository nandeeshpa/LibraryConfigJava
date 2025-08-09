public class Library {
    public static class Configuration {
        private static String libraryName;
        private static String address;
        private static int maxBooksAllowed;

        public static void setConfig(String name, String addr, int maxBooks) {
            libraryName = name;
            address = addr;
            maxBooksAllowed = maxBooks;
        }

        public static void displayConfig() {
            System.out.println("Library Name: " + libraryName);
            System.out.println("Address: " + address);
            System.out.println("Max Books Allowed: " + maxBooksAllowed);
        }
    }

    public void showLibraryInfo() {
        System.out.println("Showing Library Info...");
        Configuration.displayConfig();
    }

    public static void main(String[] args) {
        Library.Configuration.setConfig("City Central Library", "MG Road, Bengaluru", 5);
        Library library = new Library();
        library.showLibraryInfo();
    }
}