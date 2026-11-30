import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StreamText {

    public static void main(String[] args) throws IOException {
        ArrayList<String> artists = new ArrayList<String>();
        ArrayList<Long> totalMsList = new ArrayList<Long>();
        ArrayList<Integer> streamCountList = new ArrayList<Integer>();

        Pattern objectPattern = Pattern.compile("\\{[^\\{\\}]*\\}");
        Pattern artistPattern = Pattern.compile("\"master_metadata_album_artist_name\"\\s*:\\s*(null|\"((?:\\\\.|[^\"])*)\")");
        Pattern msPattern = Pattern.compile("\"ms_played\"\\s*:\\s*(\\d+)");

        File folder = new File(".");
        File[] filesInFolder = folder.listFiles();

        if (filesInFolder != null) {
            for (int i = 0; i < filesInFolder.length; i++) {
                File f = filesInFolder[i];
                String fileName = f.getName();

                if (f.isFile() && fileName.startsWith("Streaming_History_")) {
                    String content = Files.readString(f.toPath(), StandardCharsets.UTF_8);
                    Matcher objMatcher = objectPattern.matcher(content);

                    while (objMatcher.find()) {
                        String oneStream = objMatcher.group();
                        Matcher artistMatcher = artistPattern.matcher(oneStream);
                        Matcher msMatcher = msPattern.matcher(oneStream);

                        if (artistMatcher.find() && msMatcher.find()) {
                            String artistName = "Unknown Artist";
                            if (artistMatcher.group(2) != null) {
                                String rawArtist = artistMatcher.group(2).trim();
                                if (!rawArtist.isEmpty()) {
                                    artistName = rawArtist.replace("\\\"", "\"")
                                                          .replace("\\\\", "\\")
                                                          .replace("\\/", "/");
                                }
                            }

                            long msPlayed = Long.parseLong(msMatcher.group(1));

                            int foundIndex = -1;
                            for (int j = 0; j < artists.size(); j++) {
                                if (artists.get(j).equals(artistName)) {
                                    foundIndex = j;
                                    break;
                                }
                            }

                            if (foundIndex == -1) {
                                artists.add(artistName);
                                totalMsList.add(msPlayed);
                                streamCountList.add(1);
                            } else {
                                long newMs = totalMsList.get(foundIndex) + msPlayed;
                                int newCount = streamCountList.get(foundIndex) + 1;
                                totalMsList.set(foundIndex, newMs);
                                streamCountList.set(foundIndex, newCount);
                            }
                        }
                    }
                }
            }
        }

        // Sort from most minutes to least minutes (simple selection sort)
        for (int i = 0; i < artists.size(); i++) {
            int bestIndex = i;
            for (int j = i + 1; j < artists.size(); j++) {
                if (totalMsList.get(j) > totalMsList.get(bestIndex)) {
                    bestIndex = j;
                }
            }

            if (bestIndex != i) {
                String tempArtist = artists.get(i);
                artists.set(i, artists.get(bestIndex));
                artists.set(bestIndex, tempArtist);

                long tempMs = totalMsList.get(i);
                totalMsList.set(i, totalMsList.get(bestIndex));
                totalMsList.set(bestIndex, tempMs);

                int tempCount = streamCountList.get(i);
                streamCountList.set(i, streamCountList.get(bestIndex));
                streamCountList.set(bestIndex, tempCount);
            }
        }

        FileWriter writer = new FileWriter("artist_stats.txt", StandardCharsets.UTF_8);
        for (int i = 0; i < artists.size(); i++) {
            long minutes = Math.round(totalMsList.get(i) / 60000.0);
            writer.write("Artist: " + artists.get(i) + System.lineSeparator());
            writer.write("Time Listened: " + minutes + " Minutes" + System.lineSeparator());
            writer.write("Number of Streams: " + streamCountList.get(i) + System.lineSeparator());
            writer.write(System.lineSeparator());
        }
        writer.close();

        System.out.println("Done! Wrote artist_stats.txt");
    }
}