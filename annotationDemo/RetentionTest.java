package annotationDemo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
@interface SourcePolicy {
 
}
@Retention(RetentionPolicy.CLASS)
@interface ClassPolicy {
 
}
@Retention(RetentionPolicy.RUNTIME)
@interface RuntimePolicy {
 
}

public class RetentionTest {

   @SourcePolicy
	public void sourcePolicy() {
	}
 
	@ClassPolicy
	public void classPolicy() {
	}
 
	@RuntimePolicy
	public void runtimePolicy() {
        
	}
}