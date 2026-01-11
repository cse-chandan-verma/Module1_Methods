class NumberDisplayerSystem{
	public static void series(int start, int end){
		
		if(start < end){
			System.out.print("Forward Series: ");
			for(int i = start; i <= end; i++){
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else if(start > end){
			System.out.print("Backward Series: ");
			for(int i = start; i >= end; i--){	
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else {
			System.out.println("Invalid Inputs!!!");
		}
	}
}