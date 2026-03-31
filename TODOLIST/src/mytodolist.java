import java.util.*;
public class mytodolist {




        public static void main(String[] args) {
            // TODO Auto-generated method stub
            Scanner sc = new Scanner(System.in);
            ArrayList <String>  tasks = new ArrayList<String>();
            boolean isTrue = true;
            while(isTrue) {
                System.out.println("-----menu-----");
                System.out.println("1 : ----add Task ----");
                System.out.println("2 : ----view Task----");
                System.out.println("3 :----remove Task----");
                System.out.println("4 :----exit Task----");
                System.out.print("enter input = ");
                int choice = sc.nextInt();
                sc.nextLine();//consuming a line
                switch(choice) {
                    case 1 :
                        System.out.print("Enter task = ");
                        String task = sc.nextLine();
                        tasks.add(task);
                        System.out.println("Task added successfully :)");
                        System.out.println("------------------------------------------------------");
                        break;
                    case 2 :
                        System.out.println("----your tasks----");
                        if(tasks.size()==0) {
                            System.out.println("---------list is empty-------------------------");

                        }
                        else {
                            for(int i = 0 ; i <tasks.size();i++) {
                                System.out.println(tasks.get(i));
                            }}
                        System.out.println("------------------------------------------------------");

                        break;
                    case 3 :
                        System.out.print("Enter number of task which you want to delete : ");
                        int index = sc.nextInt();
                        index = index -1;
                        if(index <0) {
                            System.out.println("invalid input");

                        }
                        else if(index>tasks.size()) {
                            System.out.println("invalid input");

                        }
                        else {
                            tasks.remove(index);
                            System.out.println("Task deleted successfully :)");
                            System.out.println("------------------------------------------------------");}

                        break;
                    case 4:
                        isTrue = false;
                        System.out.println("Good bye");
                        System.out.println("------------------------------------------------------");


                        break;
                    default :
                        System.out.println("invalid number input :(");
                        System.out.println("------------------------------------------------------");

				/*PROBLEMS 1)line consume 2)index = index -1 for good readability of user for removing
			    3)*/

                }
            }



    }

}
