package annotationDemo;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 使用@Documented标记的注解
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyDocumentedAnnotation {
    String value() default "";
}

// 未使用@Documented标记的注解
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyUndocumentedAnnotation {
    String value() default "";
}

public class DocumentedExample {
    
    /**
     * 这个方法使用了@Documented标记的注解
     * 在JavaDoc中会显示@MyDocumentedAnnotation
     */
    @MyDocumentedAnnotation("this annotation appears in JavaDoc")
    public void documentedMethod() {
        System.out.println("Documented method");
    }
    
    /**
     * 这个方法使用了未被@Documented标记的注解
     * 在JavaDoc中不会显示@MyUndocumentedAnnotation
     */
    @MyUndocumentedAnnotation("this annotation does not appear in JavaDoc")
    public void undocumentedMethod() {
        System.out.println("Undocumented method");
    }
}