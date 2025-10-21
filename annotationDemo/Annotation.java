package annotationDemo;

import java.util.ArrayList;
import java.util.List;


public class Annotation{
    public void test() {
        
    }
}

class B extends Annotation{

    /**
        * 重载父类的test方法
        */
    @Override
    public void test() {
    }

    @Deprecated
    public void oldMethod() {
    }

    /**
        * 忽略告警
        * 
        * @return
        */
    @SuppressWarnings("rawtypes")
    public List processList() {
        List list = new ArrayList();
        return list;
    }

    public static void main(String[] args) {
        B b = new B();
        b.oldMethod();
    }
}
