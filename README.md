# CENG 201 Lab 3 – Doubly Linked List: Real Music Player Playlist

**Name:** SAFİYE ZEYNEP DEMİRYÜLEK  
**Student ID:** 240440010  
**Date:** 28/12/2026

## Overview

This Java project models a music playlist as a doubly linked list. Each `SongNode` stores a song title and references to the previous and next nodes. `MusicPlaylist` maintains `head`, `tail`, and `current` pointers.

## Files

- `SongNode.java` – node structure (`title`, `prev`, `next`).
- `MusicPlaylist.java` – playlist operations and pointer management.
- `MusicPlayerDemo.java` – demonstration of adding, navigating, removing, and displaying songs.

## Pointer transition diagram

For the four-song playlist:

```text
NULL <- [Shape of You - Ed Sheeran] <-> [Save Me - BTS]
     <-> [Snap - Manifest] <-> [like JENNIE - JENNIE] -> NULL
        head                                         tail
        current (initially)
```

When inserting after a node `A` whose successor is `B`:

```text
Before: A <-> B
After:  A <-> NEW <-> B
```

The new node receives `prev = A` and `next = B`; then `A.next` and (when present) `B.prev` are updated. If `A` was the tail, `tail` becomes the new node.

## Compile and run

Run these commands from the `CENG201_LAB3` directory:

```bash
javac SongNode.java MusicPlaylist.java MusicPlayerDemo.java
java MusicPlayerDemo
```

Expected output:

```text
=== PLAYLIST ===
Shape of You - Ed Sheeran <-> Save Me - BTS <-> Snap - Manifest <-> like JENNIE - JENNIE <-> END
=== CURRENT SONG PLAYING ===
Current Song: Shape of You - Ed Sheeran
Playing: Save Me - BTS
Playing: Snap - Manifest
Playing: like JENNIE - JENNIE
Playing: Snap - Manifest
Removed: Shape of You - Ed Sheeran
Removed: Snap - Manifest
=== PLAYLIST ===
Save Me - BTS <-> like JENNIE - JENNIE <-> END
=== CURRENT SONG PLAYING ===
Current Song: like JENNIE - JENNIE
```

## Complexity analysis

| Method | Time | Extra space | Reason |
|---|---:|---:|---|
| `addSong()` | O(1) | O(1) | The `tail` pointer gives direct access to the insertion position. |
| `addSongAfter()` | O(n) | O(1) | Searches for the existing title, then performs constant-time pointer updates. |
| `removeSong()` | O(n) | O(1) | Searches for the title; unlinking the found node is O(1). |
| `nextSong()` | O(1) | O(1) | Checks and follows one `next` reference. |
| `previousSong()` | O(1) | O(1) | Checks and follows one `prev` reference. |
| `displayPlaylist()` | O(n) | O(1) | Visits every node once. |

## Edge cases

| Case | Expected behavior |
|---|---|
| Add to an empty playlist | `head`, `tail`, and `current` point to the new node. |
| Add after an unknown title | Prints `The song isn't in the playlist`; list remains unchanged. |
| Add after the tail | Updates `tail` to the inserted node. |
| Remove an unknown title | Prints `The song isn't in the playlist`; list remains unchanged. |
| Remove the only song | Sets `head`, `tail`, and `current` to `null`. |
| Remove the head or tail | Updates the endpoint and clears the new endpoint's outward link. |
| Remove the current song | Selects its next song, or its previous song if no next song exists. |
| Navigate beyond either end | Prints the corresponding boundary message and keeps `current` unchanged. |
| Navigate an empty playlist | Prints the corresponding boundary message safely. |

## Git and GitHub submission

Run from this project directory:

```bash
git init
git checkout -b lab3-doubly-linked-list
git add SongNode.java MusicPlaylist.java MusicPlayerDemo.java README.md .gitignore
git commit -m "feat: implement doubly linked music playlist"
git remote add origin https://github.com/zeynepdemiryyy/CENG201_LAB3.git
git push -u origin lab3-doubly-linked-list
```

If the repository already has a remote named `origin`, use `git remote set-url origin https://github.com/zeynepdemiryyy/CENG201_LAB3.git` instead of `git remote add origin`.

## Submission checklist

- [x] Add student name, student ID, and submission date.
- [ ] Compile and run the demo.
- [ ] Confirm `head`, `tail`, and `current` remain correct after operations.
- [ ] Verify `addSongAfter()` updates `tail` when inserting after the last song.
- [ ] Push the `lab3-doubly-linked-list` branch to GitHub.
