import java.io.*;
import java.nio.file.*; // for displaying file content

public class Test{
    public static void main(String[] args) throws Exception{
//////////REVERSE & PALINDROME
        String text = "Mom";
        String reversed = 
            new StringBuilder(text).reverse().toString();
        if (text.equalsIgnoreCase(reversed)) 
            System.out.println("Palindrome");

////////// UPPER & LOWER conversion
        text = "Hello"; System.out.println(text);
        text = text.toLowerCase(); System.out.println(text);
        text = text.toUpperCase(); System.out.println(text);
        
////////// isUpperCase & isLowerCase
        boolean upper = text.chars()
            .filter(Character::isLetter)
            .allMatch(Character::isUpperCase);
        if (upper) System.out.println("Upper case");

        boolean lower = text.equals(text.toLowerCase());
        if (lower) System.out.println("Lower case");

////////// COUNTING
        text = "this is a text where aeiou are vowels.";
        long count = text.chars().count();
        long vowels = text.chars()
            .filter(c -> "aeiouAEIOU".indexOf(c) != -1)
            .count();
        System.out.println("Count: " + count + "\nVowels: " + vowels);

//////// FILES
        String filename = "text.txt";
        File f = new File(filename);
        if (f.exists()) {
            System.out.println(
                "File exists" +
                "\nName: " + f.getName() +
                "\nSize: " + f.length() +
                "\nPath: " + f.getAbsolutePath() +
                "\nReadable: " + f.canRead()
            );
        }
        // file contents
        String contents = Files.readString(Path.of(filename));
        System.out.println(contents);

        BufferedReader br = 
            new BufferedReader(new FileReader(filename));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line + " | ");
        }
        br.close();
    }
}