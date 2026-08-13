import java.sql.*; 
public class StudentDAO { 
    Connection con = DBConnection.getConnection(); 
    // Add Student 
    public void addStudent(Student s){ 
        try{ 
            String sql="INSERT INTO student VALUES(?,?,?,?)"; 
            PreparedStatement ps=con.prepareStatement(sql); 
            ps.setInt(1,s.getId()); 
            ps.setString(2,s.getName()); 
            ps.setString(3,s.getDepartment()); 
            ps.setDouble(4,s.getMarks()); 
 
            ps.executeUpdate(); 
            System.out.println("Student Added Successfully"); 
        } 
 
        catch(Exception e){ 
            e.printStackTrace(); 
        } 
 
    } 
     
    // view student 
    public void viewStudents() { 
        try { 
            String sql = "SELECT * FROM student"; 
            PreparedStatement ps = con.prepareStatement(sql); 
            ResultSet rs = ps.executeQuery(); 
            System.out.println("--------------------------------------------"); 
            System.out.println("ID\tName\tDepartment\tMarks"); 
            System.out.println("--------------------------------------------"); 
            while (rs.next()) { 
                System.out.println( 
                        rs.getInt("id") + "\t" + 
                        rs.getString("name") + "\t" + 
                        rs.getString("department") + "\t\t" + 
                        rs.getDouble("marks")); 
            } 
 
            System.out.println("--------------------------------------------"); 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
    // Update Student 
    public void updateStudent(int id,double marks){ 
        try{ 
            String sql="UPDATE student SET marks=? WHERE id=?"; 
            PreparedStatement ps=con.prepareStatement(sql); 
            ps.setDouble(1,marks); 
            ps.setInt(2,id); 
            int rows=ps.executeUpdate(); 
            if(rows>0) 
                System.out.println("Student Updated"); 
            else 
                System.out.println("Student Not Found"); 
        } 
        catch(Exception e){ 
            e.printStackTrace(); 
        } 
 
    } 
    // Delete Student 
    public void deleteStudent(int id){ 
        try{ 
            String sql="DELETE FROM student WHERE id=?"; 
            PreparedStatement ps=con.prepareStatement(sql); 
            ps.setInt(1,id); 
            int rows=ps.executeUpdate(); 
            if(rows>0) 
                System.out.println("Student Deleted"); 
            else 
                System.out.println("Student Not Found"); 
        } 
        catch(Exception e){ 
            e.printStackTrace(); 
 
        } 
 
    } 
 
} 