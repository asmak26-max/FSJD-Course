import java.util.Scanner;

public class TekTrack {
    public static void main(String a[]){
        String title= "";
        int prio =0;
        char doneS= 'n';

        Scanner sc = new Scanner(System.in);

        int ch;

        do {
        System.out.println("\nSelect an option : ");
        System.out.println("1. Add Tasks \n2. View Tasks \n3. Exit");

        ch = sc.nextInt();

    switch (ch) {
        case 1:
            System.out.println("Enter Task title: ");
            title = sc.next();

            System.out.println("Enter Task priority : ");
            prio = sc.nextInt();

            System.out.println("Enter Task Done Status (Y/N) : ");
            doneS = sc.next().charAt(0);

            break;

        case 2:
            System.out.println("Task Details : ");
            System.out.println("Title: " + title + "\n" + "Priority: " + prio + "\n" + "Done status: " + doneS);

            break;

        case 3:
            System.out.println("Bye");

            break;

        default:
            System.out.println("Invalid input");
    }

          }while(ch!=3);

    }
}

/*

Select an option :
        1. Add Tasks
2. View Tasks
3. Exit
1
Enter Task title:
t1
Enter Task priority :
        1
Enter Task Done Status (Y/N) :
n

Select an option :
        1. Add Tasks
2. View Tasks
3. Exit
2
Task Details :
Title: t1
Priority: 1
Done status: n

Select an option :
        1. Add Tasks
2. View Tasks
3. Exit
3
Bye

*/
