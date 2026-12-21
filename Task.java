import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    int id;
    String description;
    String status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    String deleted;
    static int lastId = 0;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public String getDeleted() {
        return deleted;
    }

    public void setDeleted(String deleted) {
        this.deleted = deleted;
    }

    public Task(int id, String description, String status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Task() {
    }

    public Task(String description) {
        id = ++lastId;
        this.description = description;
        status = "TODO";
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public static Task fromJson(String jsonTask) throws ArrayIndexOutOfBoundsException{
        
        String details = jsonTask.replace("{", "").replace("}", "");
        String[] json = details.split(",");
        // System.out.print(json[0].split(":")[1].trim());
        String id = json[0].split(":")[1].trim();  //// How did adding trim() solved arrayIndexOutOfBoundException
        String description = json[1].split(":")[1].strip();
        String status = json[2].split(":")[1].strip();
        String createdAt = json[3].split("[a-z]:")[1].strip();
        String updatedAt = json[4].split("[a-z]:")[1].strip();
        // String deleted = json[5].split(":")[1].strip();

            

        Task task = new Task();
        task.id= Integer.parseInt(id);
        task.description = description;
        task.status = status;
        task.createdAt = LocalDateTime.parse(createdAt, formatter);
        task.updatedAt = LocalDateTime.parse(updatedAt, formatter);
        if (Integer.parseInt(id) > lastId) {
            lastId = Integer.parseInt(id);
        }
        
        return task;
    }

    public String toJson() {
        return "{\"id\":\"" + id + "\", \"description\":\"" + description.strip() + "\", \"status\":\"" + status.toString() +
                "\", \"createdAt\":\"" + createdAt.format(formatter) + "\", \"updatedAt\":\"" + updatedAt.format(formatter) + "\"}";
    }
    



}
