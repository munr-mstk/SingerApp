import java.util.ArrayList;

public class SingerManager {

    private ArrayList<String> singerList = new ArrayList<>();

    public void printSingers() {

        if (singerList.isEmpty()) {
            System.out.println("Singer list is empty.");
            return;
        }

        System.out.println("\nThere are " + singerList.size() + " singers in the list.");

        for (int i = 0; i < singerList.size(); i++) {

            System.out.println((i + 1) + ". " + singerList.get(i));
        }
    }

    public void addSinger(String name) {

        singerList.add(name);

        System.out.println(name + " added successfully.");
    }

    public void updateSinger(int position, String newName) {

        if (position >= 0 && position < singerList.size()) {

            String oldName = singerList.get(position);

            singerList.set(position, newName);

            System.out.println(oldName + " updated to " + newName);
        }
        else {
            System.out.println("Invalid position!");
        }
    }

    public void deleteSinger(int position) {

        if (position >= 0 && position < singerList.size()) {

            String deletedSinger = singerList.get(position);

            singerList.remove(position);

            System.out.println(deletedSinger + " deleted successfully.");
        }
        else {
            System.out.println("Invalid position!");
        }
    }

    public void searchSinger(String singerName) {

        int position = singerList.indexOf(singerName);

        if (position >= 0) {

            System.out.println("Singer found!");
            System.out.println(singerName + " is at position " + (position + 1));
        }
        else {

            System.out.println("Singer not found!");
        }
    }
}