import java.util.Scanner;
public class gradeevaluator
{
    

    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Marks obtained: ");
        int marks=scan.nextInt();
        
        String result=(marks>=40)?"Pass":"Fail";
        System.out.println(result);
    }
}
