import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.reflections.Reflections;

import java.util.Set;

public class TestRunner {

    public static void runAllTestsInPackage(String packageName) {
        Reflections reflections = new Reflections(packageName);

        Set<Class<?>> testClasses = reflections.getTypesAnnotatedWith(org.junit.Test.class);

        if (testClasses.isEmpty()) {
            System.out.println("⚠️ No test classes found in package: " + packageName);
            return;
        }

        System.out.println("✅ Running tests in package: " + packageName);
        Result result = JUnitCore.runClasses(testClasses.toArray(new Class[0]));

        for (Failure failure : result.getFailures()) {
            System.out.println("❌ Test failed: " + failure.toString());
        }

        System.out.println("\n✅ All tests passed? " + result.wasSuccessful());
    }
}
