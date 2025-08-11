import java.util.Arrays;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //Declaring arrays and variables
        int[][] numbers = {{8,2,5},{5,5,3},{7,7,2},{8,9,10},{7,4,3},{7,8,9}};
        String[] months = {"JAN","FEB","MAR","APR","MAY","JUN"};
        String[] section = {"Bathroom","Kitchen","Garden"};
        int totals = 0;
        System.out.println("----------------------------------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("----------------------------------------------------------------------");
        System.out.print("\t");
        //Loop to display the sections with formatting
        for( int k=0; k < section.length; k++)
        {
            System.out.print("\t\t" + section[k] + "\t" );
        }
        System.out.println();
        //Nested loop to display home makeover report
        for (int i = 0; i < numbers.length; i++)
        {
            System.out.print(months[i]);
            for (int j = 0; j < numbers[i].length; j++)
            {
                System.out.print("\t\t\t" + numbers[i][j] + "\t\t");

            }
            System.out.println();
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("----------------------------------------------------------------------");
        //For loop and if statement for the totals
        for (int i = 0; i < months.length; i++)
        {
            totals = numbers[i][0] + numbers[i][1] + numbers[i][2];
            System.out.print(months[i] +"\t\t\t"+ totals);
            if (totals>=15)
            {
                System.out.print("   ***");
            }
            System.out.println();

        }

    }

}