import java.util.Scanner;



// @SpringBootConfiguration
public class DemoCliApplication {

	public static void main(String[] args) {

		TasksRepository tasksRepository = new TasksRepository();
		
		Scanner sc = new Scanner(System.in);
		String command = args[0];
		
		switch(command){
			case "list":	
			{	if(args.length < 2)
					tasksRepository.getAllTasks();
				else{
					tasksRepository.getFilteredTasks(args[1]);
				}
				break;
			}
			case "mark-progress":	
			{
				tasksRepository.setInprogress(args[1]);
				break;
			}
			case "mark-done":	
			{
				tasksRepository.setDone(args[1]);
				break;
			}
			case "add":	
			{
				tasksRepository.addNewTask(args[1]);
				break;
			}
			case "update":	
			{
				tasksRepository.updateTask(args[1], args[2]);
				break;
			}
			case "delete":	
			{
				tasksRepository.deleteTask(args[1]);
				break;
			}
			default:
				System.out.println("Unknown command");

		}
		tasksRepository.saveTasks();
		sc.close();

	}

}
