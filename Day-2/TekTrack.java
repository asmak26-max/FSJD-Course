import java.util.Scanner;

public class TekTrack {
    public static void main(String a[]){
        String title;
        int prio ;
        char doneS;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Task title: ");
        title = sc.next();

        System.out.println("Enter Task priority : ");
        prio = sc.nextInt();

        System.out.println("Enter Task Done Status (Y/N) : ");
        doneS = sc.next().charAt(0);

        System.out.println("Task Details : ");
        System.out.println("Title: "+ title + "\n" + "Priority: "+ prio+ "\n" + "Done status: "+ doneS);

    }
}

/*
Enter Task title:
T1
Enter Task priority :
        1
Enter Task Done Status (Y/N) :
N
Task Details :
Title: T1
Priority: 1
Done status: N
*/
