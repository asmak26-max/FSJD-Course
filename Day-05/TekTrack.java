// OOP structure (classes, objects, constructor, encapsulation

import java.util.Scanner;

class Task {
    private String title = "";
    private int prio = 0;
    private char doneS = 'n';

    Task(String title, int prio, char doneS) {
        this.title = title;
        this.prio = prio;
        this.doneS = doneS;
    }
    public void displayT(){
        System.out.println("Title: "+title+ " | Priority: "+prio+" | Done Status: "+doneS);
    }
}

    public class TekTrack {
        private Task[] tasks = new Task[5];
        private int count;

        public void addTasks(Task newT){
        if (count <tasks.length){
            tasks[count]= newT;
            count++;
            System.out.println("Task added !");
        }
    }


        public void listTasks() {
            if (count == 0) {
                System.out.println("List is empty.. ");
            }

            for (int i = 0; i < count; i++) {

                System.out.print(i + 1 + ".");
                tasks[i].displayT();
            }
        }


        public static void main(String[] a) {
            Scanner sc = new Scanner(System.in);
            TekTrack tr = new TekTrack();
            int ch;

            do {
                System.out.println("\nSelect an option : ");
                System.out.println("1. Add Tasks \n2. View Tasks \n3. Exit");

                ch = sc.nextInt();
                sc.nextLine();


                switch (ch) {
                    case 1:
                        if (tr.count >= tr.tasks.length) {
                            System.out.println("Tasks limit full ! ");
                            break;
                        }

                        System.out.println("Enter Task title: ");
                        String title = sc.nextLine();

                        System.out.println("Enter Task priority : ");
                        int prio = sc.nextInt();

                        System.out.println("Enter Task Done Status (Y/N) : ");
                        char doneS = sc.next().charAt(0);

                        Task t1 = new Task(title, prio, doneS);
                        tr.addTasks(t1);
                        break;

                    case 2:
                        System.out.println("Task Details : ");
                        tr.listTasks();

                        break;

                    case 3:
                        System.out.println("Bye");

                        break;

                    default:
                        System.out.println("Invalid input");
                }

            } while (ch != 3);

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
Install jdk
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
Mop floor
Enter Task priority : 
4
Enter Task Done Status (Y/N) : 
y
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
1
Enter Task title: 
study 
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
Cook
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
Tasks limit full ! 

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
2
Task Details : 
1.Title: Buy Milk | Priority: 2 | Done Status: n
2.Title: Install jdk | Priority: 3 | Done Status: y
3.Title: Mop floor | Priority: 4 | Done Status: y
4.Title: study  | Priority: 2 | Done Status: n
5.Title: Cook | Priority: 2 | Done Status: y

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Exit
3
Bye
    
    */
