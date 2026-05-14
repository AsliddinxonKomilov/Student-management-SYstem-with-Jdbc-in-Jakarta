package project;

import org.postgresql.Driver;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private Connection getConnection() throws Exception {
        DriverManager.registerDriver(new Driver());
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "12345");
    }


    public List<Student> getStudents() {
        List<Student> students = new ArrayList<>();
        String query = "select * from students order by id";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                Student student = Student.builder()
                        .id(resultSet.getInt("id"))
                        .fullName(resultSet.getString("full_name"))
                        .age(resultSet.getInt("age"))
                        .country(resultSet.getString("country"))
                        .build();
                students.add(student);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return students;
    }

    public void saveStudent(Student student) {
        String sql = "INSERT INTO students (full_name, age, country) VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, student.getFullName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCountry());

            int update = preparedStatement.executeUpdate();
            System.out.println(update + " ta qator qo'shildi.");

        } catch (Exception e) {
            throw new RuntimeException("Talabani saqlashda xatolik: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            int rowsDeleted = preparedStatement.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Muvaffaqiyatli o'chirildi!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateStudent(Student student) {
        String sql = "UPDATE students SET full_name = ?, age = ?, country = ? where id = ?";
        try (Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ) {
            preparedStatement.setString(1,student.getFullName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCountry());
            preparedStatement.setInt(4, student.getId());

            int update = preparedStatement.executeUpdate();
            System.out.println(update + " ma'lumot o'zgartirildi");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                return Student.builder()
                        .id(rs.getInt("id"))
                        .fullName(rs.getString("full_name"))
                        .age(rs.getInt("age"))
                        .country(rs.getString("country"))
                        .build();
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}

