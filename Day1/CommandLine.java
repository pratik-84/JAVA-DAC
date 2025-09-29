class CommandLine{
	public static void main(String [] args){
	
		////System.out.println("no  of  argument" + args.length);
		
		if(args.length<0){
		System.out.println("error: value cannot be 0");
		}else{
			int sum=0;
		for(int i=0;i<args.length;i++){
			sum=sum+Integer.parseInt(args[i]);
		}
		System.out.println("sum : "+sum);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
}