package com.foodelthy.springjdbch2.student.repository;

import com.foodelthy.springjdbch2.student.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student student) {
        int rowsAffected = jdbcTemplate.update("INSERT INTO student VALUES(?,?,?)", student.getId(), student.getRollNumber(), student.getName());
        System.out.println("Rows affected: " + rowsAffected);
    }

    public List<Student> findAll() {

        // Normal Way.
        /*RowMapper<Student> rowMapper = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student student = new Student();
                student.setId(rs.getLong("id"));
                student.setRollNumber(rs.getString("roll_number"));
                student.setName(rs.getString("name"));

                return student;
            }
        };

        return jdbcTemplate.query("select * from student", rowMapper);
        
        */

        // Using Lambda Expression
        return jdbcTemplate.query("select * from student", (rs, rowNum) -> {
            Student student = new Student();
            student.setId(rs.getLong("id"));
            student.setRollNumber(rs.getString("roll_number"));
            student.setName(rs.getString("name"));

            return student;
        });
    }
}
