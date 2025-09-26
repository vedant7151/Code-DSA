public class StringConcept {

    public static void main(String[] args) {
        // String fname = "Vedant";
        // String lname = "Gada";
        // String fullName = fname + " " + lname;

        // // System.out.println(fname + " " + lname );

        // int len = lname.length();
        // System.out.println(len);

        // for (int i = 0; i < fullName.length(); i++) {
        //     System.out.println(fullName.charAt(i));
        // }


        //compare
        String name1 = "Gada";
        String name2 = "Vedant";

        // s1 > s2 : +ve value return
        // s1==s2 // 0 value return
        //s1< s2 : -ve value return

        if (name1.compareTo(name2) == 0) {
            System.out.println("Equal");
        }
        else if(name1.compareTo(name2) > 0){
            System.out.println("string 1 greater");
        }
        else{
            System.out.println("String 1 smaller");
        }
         




    }
}