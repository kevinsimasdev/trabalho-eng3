import java.io.*;
import java.nio.file.*;

public class RemoveComments {
    public static void main(String[] args) throws IOException {
        Files.walk(Paths.get("."))
            .filter(Files::isRegularFile)
            .filter(p -> p.toString().endsWith(".java"))
            .filter(p -> !p.getFileName().toString().equals("RemoveComments.java"))
            .forEach(RemoveComments::processFile);
    }

    private static void processFile(Path path) {
        try {
            String content = new String(Files.readAllBytes(path));
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(
                "(\"(?:\\\\[^\"]|\\\\\"|.)*?\")|(/\\*[\\s\\S]*?\\*/)|(//.*)"
            );
            java.util.regex.Matcher matcher = pattern.matcher(content);
            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                if (matcher.group(1) != null) {
                    matcher.appendReplacement(sb, java.util.regex.Matcher.quoteReplacement(matcher.group(1)));
                } else {
                    matcher.appendReplacement(sb, "");
                }
            }
            matcher.appendTail(sb);
            Files.write(path, sb.toString().getBytes());
            System.out.println("Processed " + path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
