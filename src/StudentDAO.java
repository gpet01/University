import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

	private final String url = "jdbc:mysql://localhost:3306/student_db";
    private final String user = "root";
    private final String password = "12345";
    
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    //Create
    public void addStudent(Student s) {
    	String sql = "INSERT INTO students (name, age, department, gpa) VALUES (?,?,?,?)";
    	try (Connection conn = getConnection();
    		 PreparedStatement ps = conn.prepareStatement(sql)) {
    		 ps.setString(1, s.getName());
    		 ps.setInt(2, s.getAge());
    		 ps.setString(3, s.getDepartment());
    		 ps.setDouble(4, s.getGpa());
    		 ps.executeUpdate();
    		 System.out.println("Προστέθηκε φοιτητής!");
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    }
    
    //Read, Statement
    
    public List<Student> getAllStudents() {
    	List<Student> students = new ArrayList<Student>();
    	String sql = "SELECT * FROM students";
    	try( Connection conn = getConnection();
    		 Statement st = conn.createStatement();
    		 ResultSet rs = st.executeQuery(sql)) {
    		
    		while (rs.next()) {
    			Student s = new Student(
    					rs.getInt("id"),
    					rs.getString("name"),
    					rs.getInt("age"),
    					rs.getString("department"),
    					rs.getDouble("gpa"));
    			students.add(s);
    		}
    		
    	} catch(SQLException e) {
    		e.printStackTrace();
    	}
    	return students;
    }
    
    //update, PrepartedStatement
    
    public void updateStudent(Student s){ 
    	String sql = "UPDATE students SET name=?, age=?, department=?, gpa=? WHERE id=?";
    	try ( Connection conn = getConnection();
    		  PreparedStatement ps = conn.prepareStatement(sql)) {
    			ps.setString(1, s.getName());
    			ps.setInt(2, s.getAge());
    			ps.setString(3, s.getDepartment());
    			ps.setDouble(4, s.getGpa());
    			ps.setInt(5, s.getId());
    			ps.executeUpdate();
    			System.out.println("Ενημερώθηκε ο φοιτητής!");
    	} catch(SQLException e) {
    		e.printStackTrace();
    	}
    }
    
    
    //Delete
    
    public void deleteStudent(int id) {
    	String sql = "DELETE FROM students WHERE id=?";
    	try( Connection conn = getConnection();
    		PreparedStatement ps = conn.prepareStatement(sql)) {
    		ps.setInt(1, id);
    		ps.executeUpdate();
    		System.out.println("Φοιτητής Διαγράφηκε επιτυχώς");
    	} catch(SQLException e) {
    		e.printStackTrace();
    	}
    }
}










