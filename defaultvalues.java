
public class defaultvalues
{
     byte b;//all of these are instance variables
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bo;

    public static void main(String[] args) {
        defaultvalues obj = new defaultvalues();

        
        System.out.println("byte    : " + obj.b);
        System.out.println("short   : " + obj.s);
        System.out.println("int     : " + obj.i);
        System.out.println("long    : " + obj.l);
        System.out.println("float   : " + obj.f);
        System.out.println("double  : " + obj.d);
        System.out.println("char    : " + obj.c ); 
        System.out.println("boolean : " + obj.bo);
        
        //it cannot be initialized in local variable
    }
}
