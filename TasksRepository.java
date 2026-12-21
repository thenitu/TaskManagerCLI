import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TasksRepository{

    private final  Path FILE_PATH = Path.of("task_names.json");
    private List<Task> tasks;
    
    TasksRepository(){
        this.tasks = readTasksFromJson();
    }
    public List<Task> readTasksFromJson(){
        // if(!Files.exists(FILE_PATH)) return tasks;
        List<Task> storedValue=  new ArrayList<>();
        try {
            String content = Files.readString(FILE_PATH);

            // if(content.isEmpty()) return tasks;
            // System.out.println(content);
            String contentList = content.replace("[", "").replace("]","").replace("\"","");
            String[] taskList = contentList.split("},");
            for(int i=0; i< taskList.length ; i++){
                if(!taskList[i].endsWith("}")){
                    taskList[i] = taskList[i] + "}";
                    storedValue.add(Task.fromJson(taskList[i]));
                }
                else{
                    storedValue.add(Task.fromJson(taskList[i]));
                    
                }
                
                
            }

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }



        return storedValue;

    }

    public void addNewTask(String description){
        try {
            
            Task task = new Task(description);
            // System.out.println(task.getId());
            tasks.add(task);
            
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        

    }

    public void saveTasks(){

        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for(int i=0; i< tasks.size(); i++){
            sb.append(tasks.get(i).toJson());
            if(i<tasks.size()-1){
                sb.append(",\n");
            }
        }

        sb.append("\n]");

        String content = sb.toString();
        try {
            Files.writeString(FILE_PATH, content);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        
        
    }
    public void updateTask(String id, String newDesc){
        for(Task task: tasks){
            if(task.getId() == Integer.parseInt(id)){
                task.setDescription(newDesc);
            }
        }
    }
    public void deleteTask(String id){
        int index = Integer.parseInt(id);
        for(Task task: tasks){
            if(task.getId() == index){
                tasks.remove(task);
                return;
            }
        }
    }

    public void getAllTasks() throws ArrayIndexOutOfBoundsException{
        
        for(Task task :tasks){
            System.out.println(task.getId() + " "+ task.getDescription() + " "+ task.getStatus());
        }
        
    }

    public void getFilteredTasks(String status) throws ArrayIndexOutOfBoundsException{

        List<Task> filtered = tasks.stream().filter((item) -> (Objects.equals(item.getStatus(), status))).toList();
        
        for(Task task :filtered){
            System.out.println(task.getId() + " "+ task.getDescription() + " "+ task.getStatus());
        }
        
    }

    public void setInprogress(String id){
        
        Task task = getTaskById(id);
        if (task == null) {
            System.out.println("Task not found");
            return;
        }
        task.setStatus("In Progress");
            
    }

    public void setDone(String id){
        
        Task task = getTaskById(id);
        if (task == null) {
            System.out.println("Task not found");
            return;
        }
        task.setStatus("Done");
            
        
    }

    public Task getTaskById(String id){
        return tasks.stream().filter((task) -> task.getId() == Integer.parseInt(id)).findFirst().orElse(null);
    }

}
