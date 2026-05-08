package lk.ijse.drivingschool.BO.custom;

import lk.ijse.drivingschool.BO.custom.SuperBO;
import lk.ijse.drivingschool.dto.CourseDTO;
import java.util.List;

public interface CourseBO extends SuperBO {

      boolean saveCourse(CourseDTO courseDTO) throws Exception;

      boolean updateCourse(CourseDTO courseDTO) throws Exception;

      boolean deleteCourse(String courseId) throws Exception;

      List<CourseDTO> getAllCourse();

      CourseDTO getCourseById(String courseId) throws Exception;
}