class Nested_if_else{
    public static void main(String args[]){

        // LARGEST OF TWO NUMBERS :
        int num1=20;
        int num2=13;
        if(num1>num2){
            System.out.println(num1 + " is the largest number");
        }
        else{
          System.out.println(num2 + " is the largest number");  
        }

        // LARGEST OF THREE NUMBERS :
        int val1 = 100;
        int val2 = 25;
        int val3 = 15;

        if (val1 >= val2) { 
            if (val1 >= val3) { 
                System.out.println(val1 + " is the largest number.");
            } else { 
                System.out.println(val3 + " is the largest number.");
            }
        } else { 
            if (val2 >= val3) { 
                System.out.println(val2 + " is the largest number.");
            } else {
                System.out.println(val3 + " is the largest number.");
            }
        
        }

        // GRADE - A/B/FAIL :

        int mark = 40;
        int total = 100;
        if (mark >= 35) {
            if (mark >= 85 && mark <= 100) {
                System.out.println("total mark :" + total + ".  your score :" + mark + ". A grade");
            } else if (mark >= 75 && mark < 85) {
                System.out.println("total mark :" + total + ".  your score :" + mark + ". B grade");
            } else {
                System.out.println("total mark :" + total + ".  your score :" + mark + ". Pass");
            }
        } else {
            System.out.println("total mark :" + total + ".  your score :" + mark + ". FAIL");
            }

    }
}