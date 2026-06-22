import java.sql.*;
import java.util.*;
public class StudentManagementSystemV2{
    public static void main(String[] args){
        System.out.println("\n");
        System.out.println("***********************************************");
        System.out.println("            STUDENT MANAGEMENT SYSTEM     ");
        System.out.println("***********************************************");
        System.out.println(" ");
        System.out.println("(1)Add Student");
        System.out.println("(2)View Student");
        System.out.println("(3)Update Student");
        System.out.println("(4)Delete Student");
        System.out.println("(5)Exit");
             String url="jdbc:mysql://localhost:3306/college";
            String user="root";
            String password="Geetanjali@01";
            try{
                Connection conn=DriverManager.getConnection(url,user,password);
        while(true){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter choice:");
        int ch=sc.nextInt();
         switch(ch){
             case 1: System.out.println("(1)Add Student Selected");
            //System.out.println("Enter Student ID:");
            //int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Student Name:");
            String name=sc.nextLine().trim();
            //System.out.println("ID"+"="+id);
            if(name.isEmpty()||!name.matches("[a-zA-Z\\s]+")){
                System.out.println("Invalid name");
                continue;
            }
            else{
            System.out.println("Name"+"="+name);
            }
                PreparedStatement st=conn.prepareStatement("INSERT INTO Student(name) VALUES(?)");
                if(conn!=null){
                   // System.out.println("connect successfully");
                }
                //String query="INSERT INTO Student(name) VALUES('" +name+ "')";
                st.setString(1,name);
                st.executeUpdate();
                System.out.println("Student added successfully");  
            break;
            case 2: System.out.println("(2)View Student Selected");
            PreparedStatement st1=conn.prepareStatement("SELECT * FROM Student");
            //Statement st1=conn.createStatement();
            //String query1="SELECT * FROM Student";
             ResultSet rs=st1.executeQuery();
             while(rs.next()){
               int studentid=rs.getInt("id");
                String studentname=rs.getString("name");
                System.out.println(studentid+" "+studentname);
             }
            break;
            case 3: System.out.println("(3)Update Student Selected");
            System.out.println("Enter ID:");
            int id1=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Student Name:");
            String name1=sc.nextLine().trim();
            if(name1.isEmpty()||!name1.matches("[a-zA-Z]+")){
                System.out.println("invalid name");
                continue;
            }
          //Statement st2=conn.createStatement();
            //String query2="UPDATE Student SET name='" + name1+ "' WHERE id=" +id1;
            PreparedStatement st2=conn.prepareStatement("UPDATE Student SET name=? WHERE id=?");
            st2.setString(1,name1);
            st2.setInt(2,id1);
            st2.executeUpdate();
            break;
            case 4: System.out.println("(4)Delete Student Selected");
            System.out.println("Enter Student ID:");
            int id2=sc.nextInt();
           //Statement st3=conn.createStatement();
            //String query3="DELETE FROM Student WHERE id=" +id2;
            PreparedStatement st3=conn.prepareStatement("DELETE FROM Student WHERE id=?");
            st3.setInt(1,id2);
            st3.executeUpdate();
            break; 
            case 5: System.out.println("(5)Exit Selected");
            System.out.println("  Thank You ");
            System.out.println("*************");
            conn.close();
            return ;
            default: System.out.println("invalid number");
        }
    }
    }
        catch(java.lang.Exception e){
                System.out.println("error");
                e.printStackTrace();
                        } 
    }
} 
