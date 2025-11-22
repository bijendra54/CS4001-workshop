
public class MathOperations
{
     public static void main(String[] args){
         
         int a=30;
         int b=10;
         int c=7;
         
         System.out.println("arithmetic operators");
         
         int sum = a+b;
         System.out.println(" the sum is =" +sum);
         
         int difference = a-b;
         System.out.println(" the difference is =" +difference);
         
         int product = a*b;
         System.out.println(" the product is =" +product);
         int quotient = a/b;
         System.out.println(" the quotient is =" +quotient);
         
         int remainder = a%b;
         System.out.println(" the remainder is =" +remainder);
         
         System.out.println(" \n\n");
         
System.out.println("Unary (post-increment and pre-increment operators)");

int x=++a;
System.out.println(" pre increament is :" +x);

int y=a++;
System.out.println(" post increament is :" +y);

        System.out.println(" \n\n");
        
System.out.println(" assignment");


c+=10;

 System.out.println(" new a: "+c);

        // x=x+10 IS THE SAME AS x+=10
        
        System.out.println(" relational");
        
        System.out.println("a == b : " + (a == b)); //for equals to
        System.out.println("a != b : " + (a != b));  //for not equals to
        System.out.println("a > b  : " + (a > b));    //for greater than
        System.out.println("a < b  : " + (a < b));   //for less than
        System.out.println("a >= b : " + (a >= b));  //for greater or equal
        System.out.println("a <= b : " + (a <= b));   //for lesser or equal
        
         System.out.println(" \n\n");
         
           System.out.println(" logical");
        // AND
        if (a > 0 && b > 0);
        System.out.println("true");// true

        // OR
        if(a > 10 || b > 5);
        System.out.println("true"); // true

        // NOT
        if(!(a > b));
        System.out.println("true");    // true
        
        System.out.println(" \n\n");
         System.out.println(" ternary");
         int h =5449888;
         String warn = (h>=886)?"true" : "false";
         System.out.println(warn);
        }
}