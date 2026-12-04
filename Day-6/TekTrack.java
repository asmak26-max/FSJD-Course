// Inheritence, Abstract class , Interface , Polymorphism , Overriding

import java.util.Scanner;

abstract class User{
    private String name;
    private String email;

    User(String name, String email){
    this.name=name;
    this.email=email;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public abstract String getRole();

}

interface Assignable{
   void assignTasks(Task task);
}

class Intern extends User implements Assignable{
    private String college;

    Intern(String name, String email, String college){
        super(name,email);
        this.college=college;
    }
    @Override
    public String getRole(){
        return "Intern";
    }

    @Override
    public void assignTasks(Task task){
        System.out.println(task.getTitle()+" assigned !");
    }
}

class Mentor extends User{
    private String expertise;

    Mentor(String name, String email, String expertise){
        super(name,email);
        this.expertise = expertise;
    }
    @Override
    public String getRole(){
        return "Mentor";
    }
}

class Task {
    private String title = "";
    private int prio = 0;
    private char doneS = 'n';

    Task(String title, int prio, char doneS) {
        this.title = title;
        this.prio = prio;
        this.doneS = doneS;
    }

    public String getTitle(){
        return title;
    }

    public void displayT(){
        System.out.println("Title: "+title+ " | Priority: "+prio+" | Done Status: "+doneS);
    }
}

    public class TekTrack {
        private Task[] tasks = new Task[2];
        private int count=0;

        User[] users =new User[2];
        private int Ucount=0;

        public void addTasks(Task newT){
            if (count >= tasks.length) {
                System.out.println("Tasks limit full!");
                return;
            }
            tasks[count]= newT;
            count++;
            System.out.println("Task added !");
    }

        public void listTasks() {
            if (count == 0) {
                System.out.println("List is empty.. ");
                return;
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
                System.out.println("1. Add Tasks \n2. View Tasks \n3. Add User \n4. View Users \n5. Exit");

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

                    case 3 :
                        if (tr.Ucount >= tr.users.length) {
                            System.out.println("User limit full ! ");
                            break;
                        }
                        int type;
                        System.out.println("1. Add Intern \n2. Add Mentor");
                        type=sc.nextInt();
                        sc.nextLine();

                        if(type != 1 && type != 2) {
                            System.out.println("Invalid choice!");
                            break;
                        }

                        System.out.println("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter Email: ");
                        String email = sc.nextLine();

                        switch (type){
                            case 1:
                                System.out.println("Enter College: ");
                                String college = sc.nextLine();
                                tr.users[tr.Ucount]= new Intern(name,email,college);
                                tr.Ucount++;
                                System.out.println("Intern added !");
                                break;

                            case 2:
                                System.out.println("Enter Expertise: ");
                                String expertise = sc.nextLine();
                                tr.users[tr.Ucount]= new Mentor(name,email,expertise);
                                tr.Ucount++;
                                System.out.println("Mentor added !");
                                break;

                            default :
                                System.out.println("inavlid choice");
                        }

                        break;

                    case 4 :
                        if (tr.Ucount == 0) {
                            System.out.println("User List is empty.. ");
                            break;
                        }

                        for(int i=0;i<tr.Ucount;i++){
                            User u = tr.users[i];
                            System.out.println(u.getName()+" | "+ u.getEmail()+ " | "+ u.getRole());
                        }

                        break;

                    case 5:
                        System.out.println("Bye");

                        break;

                    default:
                        System.out.println("Invalid input");
                }

            } while (ch != 5);

            sc.close();
        }
    }

/*


Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
1
Enter Task title: 
install jdk
Enter Task priority : 
1
Enter Task Done Status (Y/N) : 
y
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
1
Enter Task title: 
solve erroe
Enter Task priority : 
2
Enter Task Done Status (Y/N) : 
n
Task added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
1
Tasks limit full ! 

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
2
Task Details : 
1.Title: install jdk | Priority: 1 | Done Status: y
2.Title: solve erroe | Priority: 2 | Done Status: n

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
3
1. Add Intern 
2. Add Mentor
2
Enter Name: 
Kenny Ackerman
Enter Email: 
ken@mail.com
Enter Expertise: 
Java
Mentor added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
3
1. Add Intern 
2. Add Mentor
1
Enter Name: 
John Keats
Enter Email: 
jk@mail.com
Enter College: 
A Institute
Intern added !

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
3
User limit full ! 

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
4
Kenny Ackerman | ken@mail.com | Mentor
John Keats | jk@mail.com | Intern

Select an option : 
1. Add Tasks 
2. View Tasks 
3. Add User 
4. View Users 
5. Exit
5
Bye

*/

