//to find largest of 3 number

import java.util.Scanner;
class LargestNumber{
public static void main(String [] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter 3 number");
int n1 = sc.nextInt();
int n2 = sc.nextInt();
int n3 = sc.nextInt();

if (n1==n2&&n1==n3){
System.out.println("error: all number are same");
}else if (n1>n2 && n1>n3){
System.out.println("N1:"+n1+"is largest");
} else if (n2>n3 && n2>n1){
System.out.println("N2:"+n2+"is largest");
} else System.out.println("N3:"+n3+"is largest");
}
}
