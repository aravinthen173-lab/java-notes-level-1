class errors {
    public static void main(String[] args) {

        // TYPES OF ERROR :

        // 1) Compile-Time Errors : // During compilation

        int a = 10                  // Error: ';' expected
        System.out.println(a);

        // 2) Runtime Errors :      // During execution

        int num1 = 10;
        int num2 = 0;               // error : ArithmeticException: / by zero
        int c = num1 / num2;        // Division by zero
        System.out.println(c);


        // 3) Logical Errors :      // During program logic

        for(int i = 1; i > 5; i++){ // Wrong condition (should be i <= 5)
            System.out.println(i);
        }


    }
}