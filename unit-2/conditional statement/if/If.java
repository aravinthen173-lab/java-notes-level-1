class If{
    public static void main(String args[]){
        // CHECKING THE NUMBER IS POSITIVE OR NOT :
        int num=10;
        if(num>=0){
            System.out.println(num + " is a positive number");
        }
        if(num<0){
            System.out.println(num + " is a negative number");
        }
        // CHECKING THE NUMBER IS ODD OR EVEN :
        int num1=33;
        if(num1%2==0){
            System.out.println(num1 + " is an even number");
        }
        if(num1%2!=0){
            System.out.println(num1 + " is an odd number");
        }
        // VOTE ELIGIBILITY :
        int age=23;
        if(age>=18){
            System.out.println("you are eligible to vote");
        }
        if(age<18){
            System.out.println("you are not eligible to vote");
        }
        // PASS OR FAIL :
        // int mark=45;
        // if(mark>=40){
        //     System.out.println("you are pass");
        // }
        // if(mark<40){
        //     System.out.println("you are fail");
        // }
    }
}