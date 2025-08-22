package junit.framework;

import org.junit.runner.Description;
import org.junit.runner.b;

public class c implements Test, b {

    /* renamed from: a  reason: collision with root package name */
    private final Description f92185a;

    c(Description description) {
        this.f92185a = description;
    }

    public int countTestCases() {
        return 1;
    }

    public Description getDescription() {
        return this.f92185a;
    }

    public void run(g gVar) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public String toString() {
        return getDescription().toString();
    }
}
