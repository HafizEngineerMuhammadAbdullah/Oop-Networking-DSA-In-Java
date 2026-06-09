public class BitWiseOperators {
    public static void main(String[] args) {
        //computers --> 01
        // int a = 5;
        // System.out.println(Integer.toBinaryString(a));
        //00000000 00000000 00000000 00000101
        /*bitwise operators is used to control(manipulate) those data which is in the form of bytes */
        //operands --> byte , short , int , long
        //and operator &
        //or operator |
        //xor operator ^
        //not operator ~
        //left shift <<
        //right shift >>
        //unsigned right shift >>>

        int c = 5 ^ 4;
        System.out.println(Integer.toBinaryString(5));
        System.out.println(Integer.toBinaryString(4));
        System.out.println(c);
    }
}
