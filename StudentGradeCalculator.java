import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String []args)
    { 
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter the  Marks of the Subjects:");
        
        int s1 = scan.nextInt();
        int s2 = scan.nextInt();
        int s3 = scan.nextInt();
        int s4 = scan.nextInt();
        int s5 = scan.nextInt();
        int totalmark = s1+s2+s3+s4+s5;
        int average = totalmark/5;
        char grade;
         System.out.println("Total Marks:"+totalmark);
        System.out.println("Average:"+average);
        
        if(average<35)
        {
            System.out.print("Grade:Fail");
        }
        else if(average>90)
        {
           System.out.print("Grade:A1");
        }
        else if(average>80)
        {
            System.out.print("Grade:A");
        }
        else if(average>70)
        {
            System.out.print("Grade:B1");
        }
        else if(average>60)
        {
            System.out.print("Grade:B");
        }
        else if(average>50)
        {
            System.out.print("Grade:C");
        }
        else if(average>40)
            {
            System.out.print("Grade:D");
        }
       else 
       {
        System.out.print("Grade:E");
       }
        



    }
    
}
