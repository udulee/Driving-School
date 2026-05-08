package lk.ijse.drivingschool.bo;

import lk.ijse.drivingschool.BO.custom.SuperBO;
import lk.ijse.drivingschool.bo.custom.impl.*;

public class BOFactory {

    private static BOFactory boFactory;

    private BOFactory() {
    }

    public static BOFactory getBoFactory() {
        if (boFactory == null) {
            boFactory = new BOFactory();
        }
        return boFactory;
    }

    public enum BOTypes {
        STUDENT,
        COURSE,
        INSTRUCTOR,
        LESSON,
        PAYMENT,
        USER
    }

    public SuperBO getBO(BOTypes boType) {
        switch (boType) {
            case STUDENT:
                return new StudentBOImpl();
            case COURSE:
                return new CourseBOImpl();
            case INSTRUCTOR:
                return new InstructorBOImpl();
            case LESSON:
                return new LessonBOImpl();
            case PAYMENT:
                return new PaymentBOImpl();
            case USER:
                return new UserBOImpl();
            default:
                return null;
        }
    }
}