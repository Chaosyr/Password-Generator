import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

/*Purpose: PASSWORD GENERATOR BABY!!!!!
Author: SaxbyMod
Version: 3.0.9 - Date: 10/21/2025
 */
public class Main {
    public static Scanner Reader = new Scanner(System.in);

    public static String readInputStr () {
        return Reader.nextLine();
    }

    public static int GetPasswordLength() {
        System.out.println("What is the preficed length of your password?");
        int len = Integer.parseInt(readInputStr());
        while (len < 6) {
            System.out.println("Too short, a longer password is required!");
            len = Integer.parseInt(readInputStr());
        }
        return len;
    }

    public static String GetRandomPass(int Length) {
        String Password = "";
        while (!Pattern.matches("(?=.*\\w)(?=.*[!@#$%^&*(){}\\[\\]\\\\\\/\\-=_+])[A-Za-z0-9!@#$%^&*(){}\\[\\]\\\\\\/\\-=_+]+", Password)) {
            Password = "";
            Random randy = new Random();
            for (int i = 0; i<Length; i++) {
                char Unicode = (char)(randy.nextInt(33,126));
                Password += Unicode;
            }
        }
        return Password;
    }
    public static boolean HasRan = false;
    public static int Index = 0;
    public static void SavePasswordToFile (File file, String Password) throws IOException {
        ArrayList<String> passwords = fileReading(file);
        PrintWriter writer = new PrintWriter(file);
        if (!passwords.isEmpty() && HasRan) {
            for (int i = 0; i < passwords.size(); i++) {
                writer.println(passwords.get(i));
            }
        }
        writer.println(Password);
        writer.close();
        Index++;
        HasRan = true;
    }

    public static ArrayList<String> fileReading (File file) throws IOException
    {
        Scanner fileCheck = new Scanner(file);
        ArrayList<String> data = new ArrayList<String>();
        while (fileCheck.hasNextLine()) {
            data.add(fileCheck.nextLine());
        }
        return data;
    }

    public static void DisplayPasswordGenerations (ArrayList<String> passwords) {
        for (int i = 0; i < passwords.size(); i++) {
            System.out.println(String.format("Password %d]: %s", i, passwords.get(i)));
        }
    }

    public static void main(String[] args) throws IOException {
        File file = new File("Data/Passwords.txt");
        boolean MorePasswords = true;
        while (MorePasswords) {
            int length = GetPasswordLength();
            String password = GetRandomPass(length);
            SavePasswordToFile(file, password);
            System.out.println("Do you need more passwords Yes or No?");
            String input = readInputStr();
            if (input.toLowerCase().equals("yes")) {
                MorePasswords = true;
            } else if (input.toLowerCase().equals("no")) {
                MorePasswords = false;
            }
        }
        ArrayList<String> toReadPasswords = fileReading(file);
        DisplayPasswordGenerations(toReadPasswords);
    }
}