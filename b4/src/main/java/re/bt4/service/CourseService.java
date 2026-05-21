package re.bt4.service;

import org.springframework.stereotype.Service;
import re.bt4.exception.ResourceNotFoundException;

@Service
public class CourseService {

    public String getCourseById(Long id) {

        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học với id = " + id
        );
    }
}