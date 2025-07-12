package com.exercise5;

class TaskNode {
    Task task;
    TaskNode next;

    public TaskNode(Task task) {
        this.task = task;
        this.next = null;
    }
}

public class TaskManager {
    static TaskNode head = null;

    public static void addTask(int id, String name, String status) {
        Task newTask = new Task(id, name, status);
        TaskNode newNode = new TaskNode(newTask);

        if (head == null) {
            head = newNode;
        } else {
            TaskNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        System.out.println("Task added.");
    }

    public static void searchTask(int id) {
        TaskNode current = head;
        while (current != null) {
            if (current.task.taskId == id) {
                System.out.println("Task found:");
                current.task.printTask();
                return;
            }
            current = current.next;
        }
        System.out.println("Task not found.");
    }

    public static void displayTasks() {
        if (head == null) {
            System.out.println("No tasks to display.");
            return;
        }
        System.out.println("Task List:");
        TaskNode current = head;
        while (current != null) {
            current.task.printTask();
            current = current.next;
        }
    }

    public static void deleteTask(int id) {
        if (head == null) {
            System.out.println("No tasks to delete.");
            return;
        }

        if (head.task.taskId == id) {
            head = head.next;
            System.out.println("Task deleted.");
            return;
        }

        TaskNode current = head;
        while (current.next != null) {
            if (current.next.task.taskId == id) {
                current.next = current.next.next;
                System.out.println("Task deleted.");
                return;
            }
            current = current.next;
        }

        System.out.println("Task not found.");
    }

    public static void main(String[] args) {
        addTask(1, "Design UI", "Pending");
        addTask(2, "Write backend", "In Progress");
        addTask(3, "Testing", "Pending");

        System.out.println();
        displayTasks();

        System.out.println();
        searchTask(2);

        System.out.println();
        deleteTask(2);

        System.out.println();
        displayTasks();
    }
}
