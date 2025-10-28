class Operators{
    public static void main(String args[]){
        // OPERATORS :
        
        // ARITHMETIC OPERATORS : (+ , - , * , / , %)

        int num1=10;
        int num2=2;

        System.out.println("ARITHMETIC OPERATORS : (+ , - , * , / , %)");

        int add=num1+num2;
        System.out.println(add);    

        int sub= num1-num2;
        System.out.println(sub);

        int mul=num1*num2;
        System.out.println(mul);

        int div=num1/num2;
        System.out.println(div);

        int mod=num1 % num2;
        System.out.println(mod);








        // ASSIGNMENT OPERATORS : (= , += , -= , *= , /= , %= )

        System.out.println("ASSIGNMENT OPERATORS : (= , += , -= , *= , /= , %= )");

        int num3=20;
        num3+=12;
        System.out.println(num3);

        int num4=30;
        num4-=5;
        System.out.println(num4);

        int num5=40;
        num5/=20;
        System.out.println(num5);

        int num6=50;
        num6%=2;
        System.out.println(num6);

        int num7=5;
        num7*=5;
        System.out.println(num7);






        // RELATIONAL OPERATORS : ( <, <=, >, >=, ==, !=)

        System.out.println("RELATIONAL OPERATORS : ( <, <=, >, >=, ==, !=)");

        int val1=20;
        int val2=15;
        int val3=20;

        System.out.println(val1>val2);
        System.out.println(val1>=val3);
        System.out.println(val1<val2);
        System.out.println(val1<=val2);
        System.out.println(val1==val2);
        System.out.println(val1!=val2);

        // LOGICAL OPERATORS : ( AND - && , OR - || , NOT - ! )

        System.out.println("LOGICAL OPERATORS : ( AND - && , OR - || , NOT - ! )");

        System.out.println((val1>val2)&&(val2!=val1));
        System.out.println((val1>val2)||(val2!=val1));
        System.out.println(!(val2!=val1));







        

        // INCREMENT AND DECREMENT : (POST,PRE - INCREMENT | POST,PRE - DECREMENT)

        System.out.println("INCREMENT AND DECREMENT : (POST,PRE - INCREMENT | POST,PRE - DECREMENT)");

        int a=10;
        int postInc=a++;
        System.out.println("POST INCREMENT :" + postInc);

        int b=10;
        int preInc=++b;
        System.out.println("PRE INCREMENT :" + preInc);

        int c=10;
        int postDec=c--;
        System.out.println("POST DECREMENT :" + postDec);

        int d=10;
        int preDec=--d;
        System.out.println("PRE DECREMENT :" + preDec);

}
}