import java.util.Map;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Waypoint {
    private static String baseString = "roygbv";
    
    private static Map<String, Integer> testStrings = Map.of(
        "roygbv", 11,
        "vbgyor", 30,
        "vvvvvv", 35
    );
    private static Map<String, Integer> rearrangedTestStrings = Map.of(
        "vrvbvg", 33,
        "groovyyoyo", 55,
        "roygbvroygbvroygbv", 103
    );
    public static void main(String[] args) 
    {
        //RunTest();
        RunInput();
    }
    public static void RunTest()
    {
        for (Map.Entry<String, Integer> entry : testStrings.entrySet()) 
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + ": " + GetDistance(entry.getKey()));
        }

        for (Map.Entry<String, Integer> entry : rearrangedTestStrings.entrySet()) 
        {
            var rearrangedString = RearrangeString(entry.getKey());
            System.out.println(rearrangedString + " -> " + GetDistance(rearrangedString));
        }
    }
    public static void RunInput()
    {
        String input;
        try {
            input = GetInputString();
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
            return;
        }
        System.out.println("Base lenght: " + GetDistance(input));
        String rearrangedInput = RearrangeString(input);
        System.out.println("Rearranged lenght: " + GetDistance(rearrangedInput));
    }
    public static String GetInputString() throws IOException {
        String content = Files.readString(Path.of("Input.txt"));
        return content;
    }
    public static String RearrangeString(String input)
    {
        StringBuilder rearrangedString = new StringBuilder("");
        StringBuilder working = new StringBuilder(input);
        char currentChar = baseString.charAt(0);
        for (int i = working.length()-1; i >= 0; i--)
        {
                char ch = working.charAt(i);
                if (ch == currentChar)
                {
                    rearrangedString.append(ch);
                    working.deleteCharAt(i);                    }
        }

        for (int j = baseString.length()-1; j >= 0; j--)
        {
            currentChar = baseString.charAt(j);
            for (int i = working.length()-1; i >= 0; i--)
            {
                    char ch = working.charAt(i);
                    if (ch == currentChar)
                    {
                        rearrangedString.append(ch);
                        working.deleteCharAt(i);                    }
            }
        }
        if (working.length() != 0)
            System.out.println("Rearrangement error, characters not assigned: " + working.length());

        return rearrangedString.toString();
    }
    public static int GetDistance(String input)
    {
        Integer distance = 0;
        char currentPos = 'r';
        for (int i = 0; i < input.length(); i++)
        {
            char ch = input.charAt(i);
            distance += GetDistanceBetweenTwoPoints(ch, currentPos);
            currentPos = ch;
        }
        return distance;
    }

    public static int GetDistanceBetweenTwoPoints(char end, char current)
    {
        Integer startIndex = baseString.indexOf(current);
        Integer endIndex = baseString.indexOf(end);
        if (startIndex == endIndex)
            return baseString.length();
        if (startIndex > endIndex)
        {
            return endIndex + (baseString.length() - startIndex);
        }
        return endIndex - startIndex;
    }
}