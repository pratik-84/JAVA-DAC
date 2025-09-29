import java.util.Scanner;
class WithoutStatic{

	public  static int factorial(int n){
		if(n<=1)
		return 1;
		else{
		int f=1;
		for (int i=1;i<=n;i++){
		f= f*i;
		}
		return f;
	}
	}
	
	public static void main(String []args){
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
//WithoutStatic fact = new WithoutStatic();
		//int ab=fact.factorial(n);
		
		int ab=WithoutStatic.factorial(n);
		System.out.println("factorial is :"+ab);
	}
}
