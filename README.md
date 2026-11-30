# StreamText

A program that reads Spotify extended streaming history files (`Streaming_History_*.json`), totals listening time and stream counts per artist, sorts artists from most to least time played, and writes the results to `Extended Streaming History.txt`.

## what it does

* Scans the current folder for files starting with `Streaming_History_`.
* Takes the artist names, playtime, and number of streams from the Streaming History files' JSON objects and stores them in 3 arraylists
* Sorts artists from most to least total time played, if the time is the same then they will be ordered by number of streams
* Outputs the report to `Extended Streaming History.txt`.

## How to run windows only

1. Put `StreamText.java`, `run.bat`, and your `Streaming_History_*.json` files in the same folder.
2. Double-click `run.bat` (or run `run.bat` from Command Prompt).
3. `run.bat` compiles `StreamText.java`, runs `StreamText`, and opens `Extended Streaming History.txt` when finished.
