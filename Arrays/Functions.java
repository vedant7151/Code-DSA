import java.util.Scanner;

public class Functions {

static void printName(String n){
        System.out.print(n);    
        }
 public static int Add(){
    return 7;
 }
    public static String Namer(){
        return "ABD";
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String name = sc.next();
            printName( name);
            int a = Add();
            System.out.println(a);
            String b = Namer();
            System.out.println(b);

            

    }    
}
