package lk.ijse.drivingschool.bo.custom.impl;

import lk.ijse.drivingschool.bo.custom.CourseBO;
import lk.ijse.drivingschool.dao.BOFactory;
import lk.ijse.drivingschool.dao.custom.CourseDAO;
import lk.ijse.drivingschool.dao.DAOFactory;
import lk.ijse.drivingschool.dto.CourseDTO;
import lk.ijse.drivingschool.entity.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseBOImpl implements CourseBO {

    CourseDAO courseDAO = (CourseDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.COURSE);

    @Override
    public boolean saveCourse(CourseDTO dto) throws Exception {
        Course course = new Course(
                dto.getCourseName(),
                dto.getDuration(),
                dto.getFee(),
                dto.getStatus(),
                dto.getDescription()
        );
        return courseDAO.save(course);
    }

    @Override
    public boolean updateCourse(CourseDTO dto) throws Exception {
        Course course = new Course(
                dto.getCourseId(),
                dto.getCourseName(),
                dto.getDuration(),
                dto.getFee(),
                dto.getStatus(),
                dto.getDescription()
        );
        return courseDAO.update(course);
    }

    @Override
    public boolean deleteCourse(String courseId) throws Exception {
        return courseDAO.delete(courseId);
    }

    @Override
    public List<CourseDTO> getAllCourse() {
        try {
            List<Course> courses = courseDAO.getAll();
            List<CourseDTO> courseDTOs = new ArrayList<>();
            for (Course c : courses) {
                courseDTOs.add(new CourseDTO(
                        c.getCourseId(),
                        c.getCourseName(),
                        c.getDuration(),
                        c.getFee(),
                        c.getStatus(),
                        c.getDescription()
                ));
            }
            return courseDTOs;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public CourseDTO getCourseById(String courseId) throws Exception {
        Course c = courseDAO.get(courseId);
        if (c == null) return null;
        return new CourseDTO(
                c.getCourseId(),
                c.getCourseName(),
                c.getDuration(),
                c.getFee(),
                c.getStatus(),
                c.getDescription()
        );
    }
}