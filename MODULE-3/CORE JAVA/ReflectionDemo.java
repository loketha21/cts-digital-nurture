
import java.lang.reflect.Method;

class SecretAgent {
    public void executeMission(String targetLocation) {
        System.out.println("Active operative deploying to coordinates: " + targetLocation);
    }
}

public class ReflectionDemo {
    public static void main(String[] args) {
        try {
            // Load structural class metadata dynamically runtime matching string text
            Class<?> targetClass = Class.forName("SecretAgent");
            Object agentInstance = targetClass.getDeclaredConstructor().newInstance();

            System.out.println("Inspecting declared internal class components:");
            Method[] methods = targetClass.getDeclaredMethods();
            
            for (Method method : methods) {
                System.out.println("Found Method Identifier: " + method.getName());
                System.out.println("Parameter Types Required: " + method.getParameterTypes()[0].getName());

                // Invoke method dynamically runtime parameters configurations
                if (method.getName().equals("executeMission")) {
                    method.invoke(agentInstance, "Arctic Bunker Alpha");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}