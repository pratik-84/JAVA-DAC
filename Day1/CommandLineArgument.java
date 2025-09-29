class CommandLineArgument{
	public static void printTable(int n){
		for(int i=1;i<10;i++){
			System.out.println(n+"*"+i+"="+(n*i));
	
		}
	}
	public static void main(String [] args){
		System.out.println("args lenght"+args.length);
		if(args.length<0)
		System.out.println("error: no should not be 0");
		else{
				printTable(Integer.parseInt(args[0]));
		}

	}

}