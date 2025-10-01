package models;

import java.util.ArrayList;

public class Project {
    public String name;
    public String id;
    private ArrayList<Task> tasks;
    
    public Project(String name, String id) {
        this.name = name;
        this.id = id;
        this.tasks = new ArrayList<>();
    }
    
    public void addTask(Task task) {
        tasks.add(task);
    }
    
    public ArrayList<Task> getAllTasks() {
        return tasks;
    }
}
