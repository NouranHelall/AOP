import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

public class LoggingHandler implements InvocationHandler {

    private final Object target;

    LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(
            Object proxy,
            Method method,
            Object[] args
    ) throws Throwable {

        System.out.println("Method: " + method.getName());

        System.out.println("Args: " + Arrays.toString(args));

        Object result = method.invoke(target, args);

        System.out.println("Return result: " + result);

        return result;
    }
}