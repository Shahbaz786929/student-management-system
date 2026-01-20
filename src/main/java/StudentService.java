import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
	private static final String url = "jdbc:mysql://localhost:3306/studentmanagement";
    private static final String userName = "root";
    private static final String pswd = "Shahbaz@321";
    private static Connection con;
    
    
	public StudentService() {
		System.out.println("Student service created");
	}
    
	static {
		System.out.println("Driver loaded And connection establish");
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
	            System.out.println("Driver Loaded");
	            
	            con = DriverManager.getConnection(url,userName,pswd);
	            System.out.println("Connection establish");
	            
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public int save(Student st) {
		System.out.println("Entring save");
		int res = 0;
		String sql = "Insert into student value(?,?,?,?,?)";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			System.out.println("pstm created");
			pstm.setInt(1, st.getId());
			pstm.setString(2, st.getName());
			pstm.setInt(3,  st.getAge());
			pstm.setString(4,  st.getEmail());
			pstm.setString(5,  st.getBlood_group());
			
			System.out.println("Values assigned for Dynamic query");
			res= pstm.executeUpdate();
			System.out.println("Executed");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public int updateAge(int id, int age) {
		int res = 0;
		String sql = "update student set age=? where id=?";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, age);
			pstm.setInt(2, id);
			
			res = pstm.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	 public int updateName(int id, String name) {
	        int res = 0;
	        String sql = "update student set name=? where id=?";
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, name);
	            ps.setInt(2, id);
	            res = ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }

	    
	    public int updateEmail(int id, String email) {
	        int res = 0;
	        String sql = "update student set email=? where id=?";
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, email);
	            ps.setInt(2, id);
	            res = ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }

	    
	    public int updateBloodGroup(int id, String bg) {
	        int res = 0;
	        String sql = "update student set blood_group=? where id=?";
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, bg);
	            ps.setInt(2, id);
	            res = ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return res;
	    }

	    
	    public List<Student> fetchAll() {
	        List<Student> list = new ArrayList<>();
	        String sql = "select * from student";
	        try {
	        		 PreparedStatement pstm = con.prepareStatement(sql);
	             ResultSet rs = pstm.executeQuery();

	            while (rs.next()) {
	                Student s = new Student(
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getInt("age"),
	                        rs.getString("email"),
	                        rs.getString("blood_group")
	                );
	                list.add(s);
	            }
	             
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	    
	    public Student getStudentById(int id)  {
	        String sql = "SELECT * FROM student WHERE id=?";
	        try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return new Student(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("email"),
	                    rs.getString("blood_group")
	            );
	        }
	       
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
	    
	public Student getStudentByName(String name) {
		String sql = "Select * from student where name=?";
		 try {
		        PreparedStatement ps = con.prepareStatement(sql);
		        ps.setString(1, name);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            return new Student(
		                    rs.getInt("id"),
		                    rs.getString("name"),
		                    rs.getInt("age"),
		                    rs.getString("email"),
		                    rs.getString("blood_group")
		            );
		        }
		       
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		        return null;
		    }
	
	 public Student getStudentByAge(int age)  {
	        String sql = "SELECT * FROM student WHERE age=?";
	        try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, age);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return new Student(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("email"),
	                    rs.getString("blood_group")
	            );
	        }
	       
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
	 
	 public Student getStudentByEmail(String mail) {
			String sql = "Select * from student where mail=?";
			 try {
			        PreparedStatement ps = con.prepareStatement(sql);
			        ps.setString(1, mail);
			        ResultSet rs = ps.executeQuery();

			        if (rs.next()) {
			            return new Student(
			                    rs.getInt("id"),
			                    rs.getString("name"),
			                    rs.getInt("age"),
			                    rs.getString("email"),
			                    rs.getString("blood_group")
			            );
			        }
			       
			        } catch (SQLException e) {
			            e.printStackTrace();
			        }
			        return null;
			    }
	 
	 public Student getStudentBybg(String bg) {
			String sql = "Select * from student where blood_group=?";
			 try {
			        PreparedStatement ps = con.prepareStatement(sql);
			        ps.setString(1, bg);
			        ResultSet rs = ps.executeQuery();

			        if (rs.next()) {
			            return new Student(
			                    rs.getInt("id"),
			                    rs.getString("name"),
			                    rs.getInt("age"),
			                    rs.getString("email"),
			                    rs.getString("blood_group")
			            );
			        }
			       
			        } catch (SQLException e) {
			            e.printStackTrace();
			        }
			        return null;
			    }
	 
	// ================= COMMON SORT METHOD =================
	 public List<Student> fetchSortedData(String column, String order) {

	     List<Student> list = new ArrayList<>();
	     String sql = "SELECT * FROM student ORDER BY " + column + " " + order;

	     try {
	         PreparedStatement ps = con.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery();

	         while (rs.next()) {
	             Student s = new Student(
	                     rs.getInt("id"),
	                     rs.getString("name"),
	                     rs.getInt("age"),
	                     rs.getString("email"),
	                     rs.getString("blood_group")
	             );
	             list.add(s);
	         }
	     } catch (SQLException e) {
	         e.printStackTrace();
	     }
	     return list;
	 }

	 // ================= ID =================
	 public List<Student> fetchByIdAsc() {
	     return fetchSortedData("id", "ASC");
	 }

	 public List<Student> fetchByIdDesc() {
	     return fetchSortedData("id", "DESC");
	 }

	 // ================= NAME =================
	 public List<Student> fetchByNameAsc() {
	     return fetchSortedData("name", "ASC");
	 }

	 public List<Student> fetchByNameDesc() {
	     return fetchSortedData("name", "DESC");
	 }

	 // ================= AGE =================
	 public List<Student> fetchByAgeAsc() {
	     return fetchSortedData("age", "ASC");
	 }

	 public List<Student> fetchByAgeDesc() {
	     return fetchSortedData("age", "DESC");
	 }

	 // ================= EMAIL =================
	 public List<Student> fetchByEmailAsc() {
	     return fetchSortedData("email", "ASC");
	 }

	 public List<Student> fetchByEmailDesc() {
	     return fetchSortedData("email", "DESC");
	 }

	 // ================= BLOOD GROUP =================
	 public List<Student> fetchByBloodGroupAsc() {
	     return fetchSortedData("blood_group", "ASC");
	 }

	 public List<Student> fetchByBloodGroupDesc() {
	     return fetchSortedData("blood_group", "DESC");
	 }

	 

	
	public int delete(int id) {
		int res = 0;
		String sql = "delete from student where id=?";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			
			res = pstm.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
    
}
