
public class tutorial
{
    int agr;//instance variable
    static int rtr;//static variable
    
    public static void main(String[] args){
        
        int age=18;//local variable
        System.out.println(age);
        
        //<classname> <variable> = new <classname>();
        
        tutorial t1 = new tutorial();
        
        System.out.println(t1.agr);
        
        //implicit typecasing
        
        double db=age;
        System.out.println(db);
        
        //explicit typecasting
        
        double dbr=10.90;
        int itr =(int)dbr;
        System.out.println(itr);
        
        //exceptions
        
        short st=10;
        short str=11;
         
        
        short sum = (short) (st + str);
        
        //maximum,minimum,bits,bytes
        
        System.out.println(Byte.MAX_VALUE); //MAXIMUM VALUE
        System.out.println(Byte.MIN_VALUE); //MINIMUM VALUE
        System.out.println(Byte.SIZE);  //BITS
        System.out.println(Byte.BYTES);  //BYTES
        
        //escape sequence
        
        System.out.println(" hello\nWorld"); //for new line
                System.out.println(" hello\tWorld"); //for tab space
                        System.out.println("She said \"hi\""); //for inline quoatation


    
    }
}