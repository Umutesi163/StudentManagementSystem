package dao;

import db.DBConnection;
import java.sql.*;

public class CourseDAO {

    public void addCourse(String name, String desc){

        String sql="INSERT INTO courses(course_name,course_description) VALUES(?,?)";

        try(Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setString(1,name);
            ps.setString(2,desc);

            ps.executeUpdate();

            System.out.println("Course Added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void getAllCourses(){

        String sql="SELECT * FROM courses";

        try(Connection conn=DBConnection.getConnection();
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                                rs.getString("course_name")+" "+
                                rs.getString("course_description")
                );

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void getCourseById(int id){

        String sql="SELECT * FROM courses WHERE id=?";

        try(Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                                rs.getString("course_name")+" "+
                                rs.getString("course_description")
                );

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updateCourse(int id,String name,String desc){

        String sql="UPDATE courses SET course_name=?,course_description=? WHERE id=?";

        try(Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setString(1,name);
            ps.setString(2,desc);
            ps.setInt(3,id);

            ps.executeUpdate();

            System.out.println("Course Updated");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id){

        String sql="DELETE FROM courses WHERE id=?";

        try(Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setInt(1,id);
            ps.executeUpdate();

            System.out.println("Course Deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}