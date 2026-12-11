package Cognifyz;

import java.util.ArrayList;
import java.util.Scanner;

public class CRUD {
   final int id;
        private String title;
        private String description;

        public CRUD(int id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }
        public int getId() { return id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        @Override
        public String toString() {
            return "ID: " + id + " | Title: " + title + " | Description: " + description;
        }
    }

    class Taskoperation {
        private static ArrayList<CRUD> taskList = new ArrayList<>();
        private static int nextId = 1;
        private static Scanner scanner = new Scanner(System.in);

        public static void main(String[] args) {
            int choice;
            do {
                System.out.println("\n=== Task Management System (CRUD) ===");
                System.out.println("1. Create Task");
                System.out.println("2. Read/View All Tasks");
                System.out.println("3. Update Task");
                System.out.println("4. Delete Task");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1: createTask(); break;
                    case 2: readTasks(); break;
                    case 3: updateTask(); break;
                    case 4: deleteTask(); break;
                    case 5: System.out.println("Exiting application. Goodbye!"); break;
                    default: System.out.println("Invalid choice! Please enter a number between 1 and 5.");
                }
            } while (choice != 5);
        }
        private static void createTask() {
            System.out.print("Enter task title: ");
            String title = scanner.nextLine();
            System.out.print("Enter task description: ");
            String description = scanner.nextLine();

           CRUD newTask = new CRUD(nextId++, title, description);
            taskList.add(newTask);
            System.out.println("Task created successfully with ID: " + newTask.getId());
        }
        private static void readTasks() {
            if (taskList.isEmpty()) {
                System.out.println("No tasks found. Your task list is empty.");
                return;
            }
            System.out.println("\n--- Current Tasks ---");
            for (CRUD task : taskList) {
                System.out.println(task);
            }
        }
        private static void updateTask() {
            if (taskList.isEmpty()) {
                System.out.println("No tasks available to update.");
                return;
            }
            System.out.print("Enter the ID of the task to update: ");
            int idToUpdate = scanner.nextInt();
            scanner.nextLine();

           CRUD taskToUpdate = findTaskById(idToUpdate);
            if (taskToUpdate != null) {
                System.out.print("Enter new title (or press Enter to keep current): ");
                String newTitle = scanner.nextLine();
                if (!newTitle.trim().isEmpty()) {
                    taskToUpdate.setTitle(newTitle);
                }

                System.out.print("Enter new description (or press Enter to keep current): ");
                String newDesc = scanner.nextLine();
                if (!newDesc.trim().isEmpty()) {
                    taskToUpdate.setDescription(newDesc);
                }
                System.out.println("Task ID " + idToUpdate + " updated successfully!");
            } else {
                System.out.println("Task with ID " + idToUpdate + " not found.");
            }
        }

        private static void deleteTask() {
            if (taskList.isEmpty()) {
                System.out.println("No tasks available to delete.");
                return;
            }
            System.out.print("Enter the ID of the task to delete: ");
            int idToDelete = scanner.nextInt();
            scanner.nextLine();

           CRUD taskToDelete = findTaskById(idToDelete);
            if (taskToDelete != null) {
                taskList.remove(taskToDelete);
                System.out.println("Task ID " + idToDelete + " deleted successfully!");
            } else {
                System.out.println("Task with ID " + idToDelete + " not found.");
            }
        }


        private static CRUD findTaskById(int id) {
            for (CRUD task : taskList) {
                if (task.getId() == id) {
                    return task;
                }
            }
            return null;
        }
    }
