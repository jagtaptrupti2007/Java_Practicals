import java.util.Scanner;

public class string {
    public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    String str1= "Anushka";
    String str2= "Khamankar";
    String name=str1 + " " + str2;
    System.out.println("String          : " + name);
    System.out.println("Length          : " + name.length());
    System.out.println("Uppercase       : " + name.toUpperCase());
    System.out.println("Lowercase       : " + name.toLowerCase());
    System.out.println("Character at 3  : " + name.charAt(3));
    int num = 100;
    Integer boxedNum = num;
    System.out.println("\nBoxing:");
    System.out.println("Primitive int  : " + num);
    System.out.println("Integer object : " + boxedNum);
    Integer obj = 200;
    int unboxedNum = obj;
    System.out.println("\nUnboxing:");
    System.out.println("Integer object  : " + obj);
    System.out.println("Primitive int   : " + unboxedNum);
    String reversed = new StringBuilder(name).reverse().toString();
    System.out.println("Original String: " + name);
    System.out.println("Reversed String: " + reversed);
    }
}
