public class CountObj{
	static int object_counter=0;
	CountObj(){
		object_counter++;
	}

	public static void main(String[] args){
		for(int i=0; i<=5; i++){
			CountObj co = new CountObj();
		}
		System.out.println(CountObj.object_counter);
	}
}

