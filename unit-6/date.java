import java.time.LocalDate;
class date{
    public static void main(String args[]){
        LocalDate date=LocalDate.now();
        System.out.println("DATE : " + date);
        System.out.println("MONTH NAME : " + date.getMonth());
        System.out.println("MONTH : " + date.getDayOfMonth());
        System.out.println("WEEK  : " + date.getDayOfWeek());
        System.out.println("DATE : " + date.getDayOfYear());
    }
}