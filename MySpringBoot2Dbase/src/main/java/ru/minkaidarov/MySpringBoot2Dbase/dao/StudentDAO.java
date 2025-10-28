package ru.minkaidarov.MySpringBoot2Dbase.dao;

import org.springframework.stereotype.Repository;
import ru.minkaidarov.MySpringBoot2Dbase.entity.Student;

import java.util.List;

@Repository
public interface StudentDAO {
    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudent(int id);

    int deleteStudent(int id);
}
