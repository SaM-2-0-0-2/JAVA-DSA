public class IntToRom {
    public static void main(String[] args) {
        int I = 28688;
        System.out.println(I + "->" + IntegerToRoman(I));
    }

    public static String IntegerToRoman(int X){
        String S = "";
        while(X>0){
            if(X>1000){
                S += "M";
                X -= 1000;
            } else if(X>900){
                S += "CM";
                X -= 900;
            } else if(X>500) {
                S += "D";
                X -= 500;
            } else if(X>400){
                S += "CD";
                X -= 400;
            } else if(X>100){
                S += "C";
                X -= 100;
            } else if(X>90){
                S += "XC";
                X -= 0;
            } else if(X>50){
                S += "L";
                X -= 50;
            } else if(X>40){
                S += "XL";
                X -= 40;
            } else if(X>10){
                S += "X";
                X -= 10;
            } else if(X==9){
                S += "IX";
                X -= 9;
            } else if(X>=5){
                S += "V";
                X -= 5;
            } else if(X==4){
                S += "IV";
                X -= 4;
            } else {
                S += "I";
                X -= 1;
            } 
        }
        return S;
    }
}