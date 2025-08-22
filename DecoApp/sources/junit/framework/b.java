package junit.framework;

import java.util.Iterator;
import java.util.List;
import org.junit.Ignore;
import org.junit.runner.Description;
import org.junit.runner.f;
import org.junit.runner.g;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.a;
import org.junit.runner.manipulation.c;
import org.junit.runner.manipulation.d;

public class b implements Test, org.junit.runner.manipulation.b, c, org.junit.runner.b {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f92182a;

    /* renamed from: b  reason: collision with root package name */
    private final g f92183b;

    /* renamed from: c  reason: collision with root package name */
    private final JUnit4TestAdapterCache f92184c;

    public b(Class<?> cls) {
        this(cls, JUnit4TestAdapterCache.getDefault());
    }

    public b(Class<?> cls, JUnit4TestAdapterCache jUnit4TestAdapterCache) {
        this.f92184c = jUnit4TestAdapterCache;
        this.f92182a = cls;
        this.f92183b = f.b(cls).h();
    }

    private boolean e(Description description) {
        return description.getAnnotation(Ignore.class) != null;
    }

    private Description f(Description description) {
        if (e(description)) {
            return Description.EMPTY;
        }
        Description childlessCopy = description.childlessCopy();
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            Description f10 = f(it2.next());
            if (!f10.isEmpty()) {
                childlessCopy.addChild(f10);
            }
        }
        return childlessCopy;
    }

    public void a(d dVar) {
        dVar.a(this.f92183b);
    }

    public void b(a aVar) throws NoTestsRemainException {
        aVar.a(this.f92183b);
    }

    public Class<?> c() {
        return this.f92182a;
    }

    public int countTestCases() {
        return this.f92183b.d();
    }

    public List<Test> d() {
        return this.f92184c.asTestList(getDescription());
    }

    public Description getDescription() {
        return f(this.f92183b.getDescription());
    }

    public void run(g gVar) {
        this.f92183b.c(this.f92184c.getNotifier(gVar, this));
    }

    public String toString() {
        return this.f92182a.getName();
    }
}
