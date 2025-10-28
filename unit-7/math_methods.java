class math_methods{
    public static void main(String args[]){
        // MATH METHODS :
        // MIN : 
        System.out.println("MIN : "+ Math.min(23,65));
        // MAX :
        System.out.println("MAX : "+ Math.max(23,65));
        // ABS : -- give the output in positive value
        System.out.println("ABS : "+ Math.abs(23-67));
        // SQRT : -- square root the value
        System.out.println("SQRT : "+ Math.sqrt(25));
        // POW :
        System.out.println("POW : "+ Math.pow(5,2));
        //ROUND : -- round up the value to the nearest 
        System.out.println("ROUND : "+ Math.round(23.2));
        // CEIL : -- round up
        System.out.println("CEIL : "+ Math.ceil(23.2));
        // FLOOR : -- round down
        System.out.println("FLOOR : "+ Math.floor(23.2));
        // RANDOM : -- generate random number 
        int random = (int )(Math.random()*9000)+1000;
        System.out.println("random 4-digit number : "+random);
        // CBRT : -- to calculate cube root 
        System.out.println("CUBE ROOT : "+ Math.cbrt(27));
        // PI :
        System.out.println("PI : "+ Math.PI);


    }
}