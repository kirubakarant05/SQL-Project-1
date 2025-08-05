package controller;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException
     {
        Scanner sc = new Scanner(System.in);
        int choice;
        do
        {
            Scanner sc1 = new Scanner(System.in);
            String url = "jdbc:mysql://localhost:3306/todo";
            String username = "root";
            String password = "Kiruba@#123";

            Connection con = null;
            con = java.sql.DriverManager.getConnection(url, username, password);
           
            System.out.println("*************** Welcome to TO-DO List *****************");
            System.out.println("1.Add New Task");
            System.out.println("2.View Task");
            System.out.println("3.Delete Task");
            System.out.println("4.Update Task");
            System.out.println("5.Exit");
            System.out.println("**********************************************************");
            System.out.println("Enter your choice by number");
            choice = sc.nextInt();
            if(choice==1)
            {
                System.out.println("****************** Add New Task *****************");
                System.out.println("Enter ID Number");
                int Id = sc1.nextInt();
                sc1.nextLine(); 
                System.out.println("Enter Task Name");
                String taskName = sc1.nextLine();
                System.out.println("Enter the author name");
                String authorName = sc1.nextLine();
                System.out.println("Enter the status of the task ");
                String status = sc1.next();

                String query = "insert into todolist values (?, ?, ?,?);";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, Id);
                ps.setString(2, taskName);
                ps.setString(3, authorName);
                ps.setString(4, status);
                ps.executeUpdate();
                System.out.println("Task added successfully!");
                
            }
            else if(choice==2)
            {
                System.out.println("****************** View Task *****************");
                System.out.println("TID \tTASK NAME\tAUTHOR NAME\tSTATUS");
                String query = "select * from todolist;";
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(query);
                while(rs.next())
                {
                    System.out.println(" " + rs.getInt(1)+ "\t" + rs.getString(2) + "\t\t" + rs.getString(3) + "\t\t" + rs.getString(4));
                }
            }
            else if(choice==3)
            {
                System.out.println("****************** Delete Task *****************");
                System.out.println("Enter ID Number");
                int Id = sc1.nextInt();
                String query = "delete from todolist where todo_id=?;";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, Id);
                ps.executeUpdate();
                System.out.println("Task deleted successfully!");
            }
            else if(choice==4)
            {
                System.out.println("****************** Update Task *****************");
                System.out.println("Enter ID Number ");
                int task_id = sc1.nextInt();
                sc1.nextLine(); 
                System.out.println("Enter new Task Name");
                String task_name = sc1.nextLine();
                System.out.println("Enter new Author Name");
                String author_name = sc1.nextLine();
                System.out.println("Enter new Status of the task ");
                String task_status = sc1.next();

                String query = "update todolist set todo_name=?, author_name=?, task_status=? where todo_id=?;";
                PreparedStatement ps = con.prepareStatement(query);
                
                ps.setString(1, task_name);
                ps.setString(2, author_name);
                ps.setString(3, task_status);
                ps.setInt(4, task_id);


                ps.executeUpdate();
                System.out.println("Task updated successfully!");
            }
        }while(choice!=5);
    }
}
