
public class patterns {

    public static void Pattern1(){
        int row = 5;
        int col = 5;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void Pattern2(){
        int row = 5;
        int col = 5;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void Pattern3(){
        int row = 5;
        int col = 5;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void Pattern4(){
        int row = 5;
        int col = 5;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void Pattern5(){
        int row = 5;
        int col = 5;
        for (int i = 0; i <= row; i++) {
            for (int j = col-1; j >=0; j--) {
                System.out.print("*");
            }
            col--;
            System.out.println();
        }
    }

    public static void Pattern6(){
        int row = 5;
        int col = 5;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col ; j++) {
                System.out.print(j);
            }
            col--;
            System.out.println();
        }
    }

    public static void Pattern7(){
        int row = 5;
        int col = 9;
        int k = col/2;


        for (int i = 0; i < row; i++) {

            for (int v = 0; v < k -i ; v++) {
                System.out.print(" ");
            }
            
            for (int j = k - i; j <= k + i; j++) {
                System.out.print("*"); 
            }

            for(int u = k + i ; u < col ; u++){
                 System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void Pattern8(){
        int row = 5;
        int col = 5;

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < 2*col - 1; j++) {
                System.out.print("*");
            }
            
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
            col = col - 1;
        }
        
    }

    public static void Pattern9(){
        Pattern7();
        Pattern8();
    }

    public static void Pattern10(){
        int row = 5;
        int col = 5;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        col--;

         for (int i = 0; i <= row; i++) {
            for (int j = col-1; j >=0; j--) {
                System.out.print("*");
            }
            col--;
            System.out.println();
        }
        
    }

    public static void Pattern11(){
        int row = 5;
        int col = 5;
        int var = 0;

        for (int i = 0; i < row; i++) {
       
           for (int j = 0; j <= i; j++) {
            var = (var == 0) ? 1 : 0;
            System.out.print(var);
           }
           var = (i % 2==0 ) ? 1 : 0;
           System.out.println();
        }
        
    }
    
    public static void Pattern12(){
        int n = 4;
        int row = 4;

        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            for (int j = 1; j <= 2*n - 2; j++) {
                System.out.print(" ");
            }
            for (int j = i; j >=1; j--) {
                System.out.print(j);
            }
           System.out.println();
           n--;
        
        }
        
    }

    public static void Pattern13(){
        int n = 4;
        int row = 5;
        int start = 1;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(start++ + " ");

            }
            System.out.println();
        }
        
    }

    public static void Pattern14(){
        int n = 4;
        int row = 4;

        for (int i = 0; i <= row; i++) {
           for( char ch = 'A' ; ch<='A' + i ; ch++){
            System.out.print(ch);
           }
           System.out.println();
        }
    }

    public static void Pattern15(){
        int n = 4;
        int row = 4;

        for (int i = 0; i <= row; i++) {
           for( char ch = 'A' ; ch<='A' + n ; ch++){
            System.out.print(ch);
           }
           n--;
           System.out.println();
        }
    }

    public static void Pattern16(){
        int n = 4;
        int row = 4;
        char ch = 'A';
        for (int i = 0; i <= row; i++) {
           
           for(int j =0 ; j<=i ; j++){
            System.out.print(ch);
           }
           ch++;
           System.out.println();
        }
    }

    public static void Pattern17(){
        int n = 4;
        int row = 4;
        
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }

         char ch = 'A';
          int breakpoint = (2*i+1)/2;
          for(int j=1;j<=2*i+1;j++){
              
              System.out.print(ch);
              if(j <= breakpoint) ch++;
              else ch--;
          }
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void Pattern18(){
        int n = 5;
        int row = 5;
        for (int i = 0; i <= row; i++) {
           for (char ch = (char) ('A' + n -i) ; ch<='E' ; ch++) {
            System.out.print(ch);
           }
           System.out.println();
        }
    }

    public static void Upper19(){
        int n = 5;
        int row = 5;
        for (int i = 0; i <= row; i++) {
           for ( int j = 0 ; j< n - i  ; j++) {
            System.out.print("*");
           }
        for ( int j = 0 ; j< 2*i  ; j++) {
            System.out.print(" ");
           }
        for ( int j = 0 ; j< n - i  ; j++) {
            System.out.print("*");
           }
           System.out.println();
        }
    }

    public static void Bottom19(){
        int n = 5;
        int row = 5;
        for (int i = 0; i < row; i++) {
           for (int j = 0; j <= i; j++) {
            System.out.print("*");
           }

           for(int j =0 ; j < 2*(n-1) ; j++){
            System.out.print(" ");
           }

           for (int j = 0; j <= i; j++) {
            System.out.print("*");
           }
           n--;
           System.out.println();
        }
    }

    public static void Pattern19(){
        Upper19();
        Bottom19();
    }

    public static void Pattern20(){
        Bottom19();
       int row = 5;
       int n = 5;
       for (int i = 1; i <= row; i++) {
           for ( int j = 0 ; j< n - i  ; j++) {
            System.out.print("*");
           }
           for ( int j = 0 ; j< 2*i  ; j++) {
            System.out.print(" ");
           }
           for ( int j = 0 ; j< n - i  ; j++) {
            System.out.print("*");
           }
           System.out.println();
        }
    }
    
    public static void Pattern21(){
        int row = 4;
        int n = 4;

        for (int i = 0; i < row; i++) {

          for (int j = 0; j < n; j++) {

            if (i== 0 || i==n-1 ||  j==0 || j == n-1) {
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
           
            }
            System.out.println();
        }
    }

    public static void Pattern22(){
        int n = 5;
         for(int i=0;i<2*n-1;i++){
         
         // inner loop for no. of columns.
         for(int j=0;j<2*n-1;j++){
             
             // Initialising the top, down, left and right indices of a cell.
             int top = i;
             int bottom = j;
             int right = (2*n - 2) - j;
             int left = (2*n - 2) - i;
             
             // Min of 4 directions and then we subtract from n
             // because previously we would get a pattern whose border
             // has 0's, but we want with border N's and then decrease inside.
             System.out.print(n- Math.min(Math.min(top,bottom), Math.min(left,right)) + " ");
         }
         
         // As soon as the numbers for each iteration are printed, we move to the
         // next row and give a line break otherwise all numbers
         // would get printed in 1 line.
         System.out.println();
     }
    }

    public static void main(String[] args) {
        // Pattern1();
        // Pattern2();
        // Pattern3();
        // Pattern4();
        // Pattern5();
        // Pattern6();
        // Pattern7();
        // Pattern8();
        // Pattern9();
        // Pattern10();
        // Pattern11();
        // Pattern12();
        // Pattern13();
        // Pattern14();
        // Pattern15();
        // Pattern16();
        // Pattern17();
        // Pattern18();
        // Pattern19();
        // Pattern20();
        // Pattern21();
        Pattern22();

         
    }
}