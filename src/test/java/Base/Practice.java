package Base;

import org.testng.annotations.Test;

@Test
public class Practice {

    public static void main(String[] args){

    String str = "I am inside automation interview";

    String[] arr = str.split(" ");
    String rev = " ";


    for(int i=str.length()-1;i>=0;i--)

    {
        rev = rev + str.charAt(i);

    }

        System.out.println(rev);

}}


