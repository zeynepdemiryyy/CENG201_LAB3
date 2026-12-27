public class MusicPlaylist {
    private SongNode head;
    private SongNode tail;
    private SongNode current;

    /*
     * Appending uses the tail pointer, so addSong() takes O(1) time
     * and O(1) extra space.
     */
    public void addSong(String title) {
        SongNode newNode = new SongNode(title);

        if (head == null) {
            head = tail = current = newNode;
            return;
        }

        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    /*
     * Searching for existingTitle takes O(n); inserting after the
     * located node takes O(1). Overall: O(n) time, O(1) extra space.
     */
    public void addSongAfter(String existingTitle, String newTitle) {
        SongNode existing = findSong(existingTitle);

        if (existing == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        SongNode newNode = new SongNode(newTitle);
        SongNode successor = existing.next;

        newNode.prev = existing;
        newNode.next = successor;
        existing.next = newNode;

        if (successor != null) {
            successor.prev = newNode;
        } else {
            tail = newNode;
        }
    }

    /*
     * Searching for the title takes O(n); pointer updates take O(1).
     * Overall: O(n) time, O(1) extra space.
     * If current is removed, it moves to the next song, or to the
     * previous song when there is no next song.
     */
    public void removeSong(String title) {
        SongNode target = findSong(title);

        if (target == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        SongNode next = target.next;
        SongNode previous = target.prev;

        if (target == current) {
            current = (next != null) ? next : previous;
        }

        if (target == head && target == tail) {
            head = tail = current = null;
        } else if (target == head) {
            head = head.next;
            head.prev = null;
        } else if (target == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            previous.next = next;
            next.prev = previous;
        }

        target.prev = null;
        target.next = null;
        System.out.println("Removed: " + title);
    }

    /*
     * nextSong() and previousSong() each perform one pointer check
     * and at most one pointer move: O(1) time and O(1) extra space.
     */
    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }

    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }

    public void displayCurrentSong() {
        System.out.println("=== CURRENT SONG PLAYING ===");
        if (current == null) {
            System.out.println("No song is currently playing.");
        } else {
            System.out.println("Current Song: " + current.title);
        }
    }

    public void displayPlaylist() {
        System.out.println("=== PLAYLIST ===");
        SongNode node = head;

        if (node == null) {
            System.out.println("The playlist is empty.");
            return;
        }

        while (node != null) {
            System.out.print(node.title + (node.next == null ? " <-> END" : " <-> "));
            node = node.next;
        }
        System.out.println();
    }

    private SongNode findSong(String title) {
        SongNode node = head;
        while (node != null) {
            if (node.title.equals(title)) {
                return node;
            }
            node = node.next;
        }
        return null;
    }
}
