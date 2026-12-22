import java.util.*;
class compare {
    public static void main(String[] args) {
        String s1="Nandu";
        String s2="Nandu";
        String s3=new String("Nandu");
        if(s1==s2){
            System.out.print("both are equal");
        }
        else{
            System.out.print("both are not equal");
        }
        if(s1==s3){
            System.out.print("both are equal");
        }else{
            System.out.print("both are not equal");
        }
        //this prints both are equal first and both are not equal next where == only compares object type
        if(s1.equals(s3)){
            System.out.print("both are equal");
        }
        //this equals function compares the value of both strings
    }
}
