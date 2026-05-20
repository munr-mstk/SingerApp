import java.util.Scanner;

public class Main {

    private static SingerManager singerManager = new SingerManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void printMenu() {

        System.out.println("\n===== SINGER APPLICATION =====");
        System.out.println("0 - Show Menu");
        System.out.println("1 - Show Singers");
        System.out.println("2 - Add Singer");
        System.out.println("3 - Update Singer");
        System.out.println("4 - Delete Singer");
        System.out.println("5 - Search Singer");
        System.out.println("6 - Exit");
    }

    public static void showSingers() {
        singerManager.printSingers();
    }

    public static void addSinger() {

        System.out.print("Enter singer name: ");
        String name = scanner.nextLine();

        singerManager.addSinger(name);
    }

    public static void updateSinger() {

        System.out.print("Enter singer position to update: ");
        int position = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new singer name: ");
        String newName = scanner.nextLine();

        singerManager.updateSinger(position - 1, newName);
    }

    public static void deleteSinger() {

        System.out.print("Enter singer position to delete: ");
        int position = scanner.nextInt();
        scanner.nextLine();

        singerManager.deleteSinger(position - 1);
    }

    public static void searchSinger() {

        System.out.print("Enter singer name to search: ");
        String name = scanner.nextLine();

        singerManager.searchSinger(name);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to the Singer Application!");

        printMenu();

        boolean exit = false;

        while (!exit) {

            System.out.print("\nSelect an operation: ");

            int operation = scanner.nextInt();
            scanner.nextLine();

            switch (operation) {

                case 0:
                    printMenu();
                    break;

                case 1:
                    showSingers();
                    break;

                case 2:
                    addSinger();
                    break;

                case 3:
                    updateSinger();
                    break;

                case 4:
                    deleteSinger();
                    break;

                case 5:
                    searchSinger();
                    break;

                case 6:
                    exit = true;
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid operation!");
            }
        }
    }
}