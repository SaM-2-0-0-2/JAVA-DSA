public class RomanToInteger {
    public static void main(String[] args) {
        String roman = "MCXLVIGI";
        int res = RTI(roman);
        if(res!=-1)
            System.out.println(roman + "->" + res );
        else 
            System.out.println("Invalid Input");
    }    

    public static int RTI(String R){
        int num = 0;
        for(int i=R.length()-1; i>=0; i--){
            switch(R.charAt(i)){
                case 'M': num = num + 1000;
                          break;
                case 'D': num = num + 500;
                          break;
                case 'C': num = num + 100 * (num>500?-1:1);
                          break;
                case 'L': num = num + 50;
                          break;
                case 'X': num = num + 10 * (num>50?-1:1);
                          break;
                case 'V': num = num + 5;
                          break;
                case 'I': num = num + 1 * (num>5?-1:1);
                          break;
                default:  num=-1; i=0;  
                          break;

            }
        }
        return num;
    }
}
