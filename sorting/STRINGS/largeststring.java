import java.util.*;
class largeststring {
    public static void main(String[] args) {
        String fruits[]={"apple","mango","banana"};
        String largest=fruits[0];
        for(int i=1;i<fruits.length;i++){
            if(largest.compareTo(fruits[i])<0){
                largest=fruits[i];
            }
        }
        System.out.println(largest);
    }
}
        //This is lexographical comparison
        //compareTo we can use thsi for comparison  where 
        //if the output is 0 both are equal 
        //if the output is <0 str1<str2
        //if the output is >0 str1>str2

        //we can also use comparetoignoreCase
        //capital and small letetrs are treated same
