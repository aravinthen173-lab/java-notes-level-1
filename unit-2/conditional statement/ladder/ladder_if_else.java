class LadderIfElse {
    public static void main(String[] args) {
        // GRADE OF STUDENTS :
        int mark = 78;
        if (mark < 42) {
            System.out.println("FAIL");
        } else if (mark <= 60) {
            System.out.println("You are Pass");
        } else if (mark <= 70) {
            System.out.println("Your Grade is C");
        } else if (mark < 85) {
            System.out.println("Your Grade is B");
        } else {
            System.out.println("Your Grade is A");
        }
        // DAY OF THE WEEK (1 TO 7) :
        int day = 5;
        if (day == 1) System.out.println("MONDAY");
        else if (day == 2) System.out.println("TUESDAY");
        else if (day == 3) System.out.println("WEDNESDAY");
        else if (day == 4) System.out.println("THURSDAY");
        else if (day == 5) System.out.println("FRIDAY");
        else if (day == 6) System.out.println("SATURDAY");
        else if (day == 7) System.out.println("SUNDAY");
        else System.out.println("NOT A VALID DAY");
    }
}
