import java.time.LocalTime;
class time{
    public static void main(String args[]){
        // LOCAL TIME :

        LocalTime time=LocalTime.now();
        System.out.println("CURRENT TIME : "+ time);
        System.out.println("CURRENT TIME : "+ time.getHour());
        System.out.println("CURRENT TIME : "+ time.getMinute());
        System.out.println("CURRENT TIME : "+ time.getSecond());


    }
}