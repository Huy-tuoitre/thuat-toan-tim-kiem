import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");

        String string = input.nextLine();
        String resultString = "" ;

        resultString += string.charAt(0);
        for (int i = 1; i < string.length(); i++) {
           if(resultString.charAt(resultString.length() - 1) < string.charAt(i)) {
               resultString += string.charAt(i);
           }
        }
        System.out.println(resultString);
    }
}
