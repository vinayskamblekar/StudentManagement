public class Main { 
 
    public static void main(String[] args) { 
        StudentDAO dao=new StudentDAO(); 
        Student s1=new Student(104,"Rahul","CSE",89); 
        System.out.println("\nStudent Records After Insert:"); 
        dao.viewStudents(); 
 
        dao.addStudent(s1); 
        System.out.println("\nStudent Records After Insert:"); 
        dao.viewStudents();    
      
        dao.updateStudent(105,95);         
System.out.println("\nStudent Records After Insert:"); 
dao.viewStudents(); 
dao.deleteStudent(105);         
System.out.println("\nStudent Records After Insert:"); 
dao.viewStudents(); 
} 
} 