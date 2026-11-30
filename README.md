# StreamText

A program that reads Spotify extended streaming history files (`Streaming_History_*.json`), totals listening time and stream counts per artist, sorts artists from most to least time played, and writes the results to `Extended Streaming History.txt`.

## What It Does

* Scans the current folder for files starting with `Streaming_History_`.
* Extracts artist names (`"master_metadata_album_artist_name"`) and playback durations (`"ms_played"`) using manual string searching and character loops.
* Uses three parallel `ArrayList` objects (`artistNames`, `artistMillis`, and `artistStreams`) kept aligned by index.
* Sorts artists in descending order by total milliseconds played (most time played at the top, least at the bottom).
* Converts milliseconds to rounded whole minutes (`60000.0` ms per minute) and saves the report to `Extended Streaming History.txt`.

## Files in the Folder

Place these files together in the same folder along with your `Streaming_History_*.json` files:

* `StreamText.java` — Main program source code.
* `run.bat` — Windows batch script that compiles the Java code, runs `StreamText`, and opens `Extended Streaming History.txt`.
* `Streaming_History_*.json` — Your Spotify streaming history JSON files.

## How to Run (Windows)

1. Put `StreamText.java`, `run.bat`, and your `Streaming_History_*.json` files in the same folder.
2. Double-click `run.bat` (or run `run.bat` from Command Prompt).
3. `run.bat` compiles `StreamText.java`, runs `StreamText`, and opens `Extended Streaming History.txt` when finished.
