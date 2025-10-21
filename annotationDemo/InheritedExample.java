package annotationDemo;

import java.lang.annotation.*;
import java.lang.annotation.Annotation;;

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE,ElementType.METHOD})
@interface InheritedAnnotationOne {
    String [] values();
    int number();
}

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE,ElementType.METHOD})
@interface InheritedAnnotationTwo {
    String [] values();
    int number();
}

@InheritedAnnotationOne(values = {"annotationOne"}, number = 10)
@InheritedAnnotationTwo(values = {"annotationTwo"}, number = 20)
class Person {
}

class Student extends Person{
    
}

public class InheritedExample {
    public static void main(String[] args){
        Class clazz = Student.class;
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println(annotation.toString());
        }
    }
}
