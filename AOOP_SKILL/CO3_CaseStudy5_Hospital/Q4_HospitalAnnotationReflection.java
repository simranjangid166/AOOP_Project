// your code goes here
import java.lang.annotation.*;
import java.lang.reflect.*;
public class Q4_HospitalAnnotationReflection {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface DomainService {}
    @DomainService
    static class PatientService { void register() {} }
    static class GodService { void doEverything() {} }
    static void validate(Class<?> c) {
        if (c.isAnnotationPresent(DomainService.class)) System.out.println(c.getSimpleName() + " follows declared service rule");
        else System.out.println(c.getSimpleName() + " is missing @DomainService");
        for (Method m : c.getDeclaredMethods()) System.out.println("Method found by reflection: " + m.getName());
    }
    public static void main(String[] args) {
        validate(PatientService.class);
        validate(GodService.class);
    }
}
