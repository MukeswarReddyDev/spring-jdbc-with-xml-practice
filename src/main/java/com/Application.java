package com;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.entity.Student;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext ctx = new ClassPathXmlApplicationContext("beans.xml");

		JdbcTemplate template = ctx.getBean("template", JdbcTemplate.class);

		// template.update("insert into student values(?,?,?)",2,"mukeswar",22);

		// template.update("update student set age = ? where id = ?",21,4);

		// template.update("delete from student where id = ?",4);

		Student s = template.queryForObject("select * from student where id = 2 ", new RowMapper<Student>() {

			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
				// TODO Auto-generated method stub
				return new Student(rs.getInt(1), rs.getString(2), rs.getInt(3));
			}

		});
		System.out.println(s);

		List<Student> ss = (List<Student>) template.query("select * from student ", new RowMapper<Student>() {

			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
				// TODO Auto-generated method stub
				return new Student(rs.getInt(1), rs.getString(2), rs.getInt(3));
			}

		});
		System.out.println(ss);

	}

}
