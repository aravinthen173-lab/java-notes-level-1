import java.util.Scanner;

class array{
    public static void main(String args[]){

        // ARRAY :
        // 1st type : 
        String names[]={"arun","bala","ramesh"};
        System.out.println(names[0]);

        // 2nd type:
        String friuts[]= new String[3];
        friuts[0]="apple";
        friuts[1]="banana";
        friuts[2]="orange";
        System.out.println(friuts[0]+" " +friuts[1]+" " +friuts[2]);

        // 3rd type: [USING SCANNER] 
        Scanner sc = new Scanner(System.in);
        int values[] = new int[3];
        System.out.print("enter num 1 : ");
        values[0]=sc.nextInt();
        System.out.print("enter num 2 : ");
        values[1]=sc.nextInt();
        System.out.print("enter num 3 : ");
        values[2]=sc.nextInt();
        System.out.print("entered values : ");
        for(int i=0;i<values.length;i++){
            System.out.print( values[i]+ ", ");
        }


    }
}