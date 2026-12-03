import java.util.Scanner;

public class TekTrack {

    static String[] tasks = new String[5];
    static int count;

    static void addTasks(String title, int prio , char doneS){
        if (count <tasks.length){
            tasks[count]=  "Title: " + title + "\nPriority: " + prio + "\nDone status: " + doneS ;
            count++;
            System.out.println("Task added !");
        }
    }

    static void listTasks(){
        if (count==0){
            System.out.println("List is empty.. ");
        }

        for(int i=0;i<count;i++){

            System.out.println(i+1+"."+tasks[i]+"\n");

        }
    }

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
            sc.nextLine();


            switch (ch) {
        case 1:
           if(count>=tasks.length){
               System.out.println("Tasks limit full ! ");
               break;
           }

            System.out.println("Enter Task title: ");
            title = sc.nextLine();

            System.out.println("Enter Task priority : ");
            prio = sc.nextInt();

            System.out.println("Enter Task Done Status (Y/N) : ");
            doneS = sc.next().charAt(0);

            addTasks(title ,prio , doneS);
            break;

        case 2:
            System.out.println("Task Details : ");
            listTasks();

            break;

        case 3:
            System.out.println("Bye");

            break;

        default:
            System.out.println("Invalid input");
    }

          }while(ch!=3);

        sc.close();
    }
}


/*

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
Buy Milk
Enter Task priority : 
2
Enter Task Done Status (Y/N) : 
n
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
study
Enter Task priority : 
1
Enter Task Done Status (Y/N) : 
n
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
mop floor
Enter Task priority : 
3
Enter Task Done Status (Y/N) : 
y
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
fix error
Enter Task priority : 
2
Enter Task Done Status (Y/N) : 
y
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
cook
Enter Task priority : 
3
Enter Task Done Status (Y/N) : 
n
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
2
Task Details : 
1.Title: Buy Milk
Priority: 2
Done status: n

2.Title: study
Priority: 1
Done status: n

3.Title: mop floor
Priority: 3
Done status: y

4.Title: fix error
Priority: 2
Done status: y

5.Title: cook
Priority: 3
Done status: n


Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Tasks limit full ! 

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
3
Bye

*/

