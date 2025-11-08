import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        //Taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your string: ");
        String str =sc.nextLine();

        // Getting the length of the string
        int size =str.length();

        //Creating an array to hold the characters of the string
        char [] chr= new char[size];

        //Saving characters to the array
        chr = str.toCharArray();

        //printing the characters
        for(int i=0; i<size; i++ )
        {
            System.out.print(chr[i]+" ");
        }


    }
}
