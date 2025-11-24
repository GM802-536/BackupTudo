import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class SimpleUnitTester {

    public int execute(Class clazz) throws Exception {
        int failedCount = 0;

        Constructor constructor = clazz.getDeclaredConstructor();
        Object object = constructor.newInstance();

        for(Method method : clazz.getDeclaredMethods()) {
            if(method.getName().startsWith("test") && method.getReturnType().equals(boolean.class)) {
                Object result = method.invoke(object);
                if(!(Boolean)result) {
                    failedCount++;
                    System.out.println(method.getName()+ " failed");
                }
            }
        }

        return failedCount;
    }

    public static void main(String[] args) throws Exception {
        SimpleUnitTester tester = new SimpleUnitTester();
        System.out.println(tester.execute(Reflection.class));
    }

}