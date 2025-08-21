import java.util.*;

public class SpotifyPlaylistSimulator {
    private static ArrayList<String> playlist = new ArrayList<>();
    private static Stack<ArrayList<String>> undoStack = new Stack<>();
    private static Stack<ArrayList<String>> redoStack = new Stack<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = getIntegerInput("Choose an option: ");

            switch (choice) {
                case 1 -> addSong();
                case 2 -> removeLastSong();
                case 3 -> undo();
                case 4 -> redo();
                case 5 -> viewPlaylist();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }

    private static void showMenu() {
        System.out.println("\n--- Spotify Playlist Simulator ---");
        System.out.println("1. Add song");
        System.out.println("2. Remove last song");
        System.out.println("3. Undo");
        System.out.println("4. Redo");
        System.out.println("5. View playlist");
        System.out.println("6. Exit");
    }

    private static void addSong() {
        System.out.print("Enter song name to add: ");
        String song = scanner.nextLine().trim();

        if (!song.isEmpty()) {
            saveStateToUndo();
            playlist.add(song);
            redoStack.clear();  // Clear redo stack
            System.out.println("\"" + song + "\" added to the playlist.");
        } else {
            System.out.println("Song name cannot be empty.");
        }
    }

    private static void removeLastSong() {
        if (!playlist.isEmpty()) {
            saveStateToUndo();
            String removed = playlist.remove(playlist.size() - 1);
            redoStack.clear();  // Clear redo stack
            System.out.println("Removed \"" + removed + "\" from the playlist.");
        } else {
            System.out.println("Playlist is already empty.");
        }
    }

    private static void undo() {
        if (!undoStack.isEmpty()) {
            saveStateToRedo();
            playlist = undoStack.pop();
            System.out.println("Undo successful.");
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    private static void redo() {
        if (!redoStack.isEmpty()) {
            saveStateToUndo();
            playlist = redoStack.pop();
            System.out.println("Redo successful.");
        } else {
            System.out.println("Nothing to redo.");
        }
    }

    private static void viewPlaylist() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty.");
        } else {
            System.out.println("\n--- Current Playlist ---");
            for (int i = 0; i < playlist.size(); i++) {
                System.out.println((i + 1) + ". " + playlist.get(i));
            }
        }
    }

    // Helpers
    private static void saveStateToUndo() {
        undoStack.push(new ArrayList<>(playlist));  // deep copy
    }

    private static void saveStateToRedo() {
        redoStack.push(new ArrayList<>(playlist));  // deep copy
    }

    private static int getIntegerInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
