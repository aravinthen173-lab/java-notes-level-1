class methods {
    // WITH ARGUMENT , WITHOUT RETURN TYPE :
    static void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
    // WITHOUT ARGUMENTS , WITH RETURN TYPE :
    static int Sum() {
        int a = 10;
        int b = 20;
        return a + b;
    }
    // WITHOUT ARGUMENT , WITHOUT RETURN TYPE :
    static void content() {
        System.out.println("Hello! Welcome to Java methods.");
    }
    // WITH ARGUMENT , WITH RETURN TYPE :
    static int multiply(int a, int b){
        return a * b;
    }
    public static void main(String args[]) {
        // WITH ARGUMENT , WITHOUT RETURN TYPE
        add(5, 6);                                              //  Sum: 11
        // WITHOUT ARGUMENTS , WITH RETURN TYPE
        int result = Sum();
        System.out.println("Sum: " + result);                   //  Sum: 30
        // WITHOUT ARGUMENT , WITHOUT RETURN TYPE
        content();                                              //  Hello! Welcome to Java methods.
        // WITH ARGUMENT , WITH RETURN TYPE
        int answer = multiply(2, 6);
        System.out.println("multiplied value is :" + answer);   // multiplied value is : 12
    }
}

