// do-while loop in Java is a control flow statement
//  that executes a block of code at least once, and then
//  repeatedly executes the block as long as a given condition is true.
//  The condition is checked after each iteration.

class do_while {
    public static void main(String args[]) {
        int i = 1;
        do {
            System.out.println("Value of i: " + i);
            i++;
        } while (i <= 5);
    }
}