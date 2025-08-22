package org.junit.runners.parameterized;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.List;
import org.junit.runners.Parameterized;
import org.junit.runners.b;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.d;
import org.junit.runners.model.h;

public class a extends b {

    /* renamed from: g  reason: collision with root package name */
    private final Object[] f103465g;

    /* renamed from: h  reason: collision with root package name */
    private final String f103466h;

    public a(d dVar) throws InitializationError {
        super(dVar.c().j());
        this.f103465g = dVar.b().toArray(new Object[dVar.b().size()]);
        this.f103466h = dVar.a();
    }

    private Object j0() throws Exception {
        return s().l().newInstance(this.f103465g);
    }

    private Object k0() throws Exception {
        List<org.junit.runners.model.b> m02 = m0();
        if (m02.size() == this.f103465g.length) {
            Object newInstance = s().j().newInstance();
            for (org.junit.runners.model.b j10 : m02) {
                Field j11 = j10.j();
                int value = ((Parameterized.Parameter) j11.getAnnotation(Parameterized.Parameter.class)).value();
                try {
                    j11.set(newInstance, this.f103465g[value]);
                } catch (IllegalArgumentException e10) {
                    throw new Exception(s().k() + ": Trying to set " + j11.getName() + " with the value " + this.f103465g[value] + " that is not the right type (" + this.f103465g[value].getClass().getSimpleName() + " instead of " + j11.getType().getSimpleName() + ").", e10);
                }
            }
            return newInstance;
        }
        throw new Exception("Wrong number of parameters and @Parameter fields. @Parameter fields counted: " + m02.size() + ", available parameters: " + this.f103465g.length + com.alibaba.android.arouter.utils.b.f17338h);
    }

    private boolean l0() {
        return !m0().isEmpty();
    }

    private List<org.junit.runners.model.b> m0() {
        return s().e(Parameterized.Parameter.class);
    }

    public Object G() throws Exception {
        return l0() ? k0() : j0();
    }

    /* access modifiers changed from: protected */
    public String U(d dVar) {
        return dVar.c() + q();
    }

    /* access modifiers changed from: protected */
    public void V(List<Throwable> list) {
        a0(list);
        if (l0()) {
            c0(list);
        }
    }

    /* access modifiers changed from: protected */
    public void W(List<Throwable> list) {
        super.W(list);
        if (l0()) {
            List<org.junit.runners.model.b> m02 = m0();
            int size = m02.size();
            int[] iArr = new int[size];
            for (org.junit.runners.model.b j10 : m02) {
                int value = ((Parameterized.Parameter) j10.j().getAnnotation(Parameterized.Parameter.class)).value();
                if (value < 0 || value > m02.size() - 1) {
                    list.add(new Exception("Invalid @Parameter value: " + value + ". @Parameter fields counted: " + m02.size() + ". Please use an index between 0 and " + (m02.size() - 1) + com.alibaba.android.arouter.utils.b.f17338h));
                } else {
                    iArr[value] = iArr[value] + 1;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                int i11 = iArr[i10];
                if (i11 == 0) {
                    list.add(new Exception("@Parameter(" + i10 + ") is never used."));
                } else if (i11 > 1) {
                    list.add(new Exception("@Parameter(" + i10 + ") is used more than once (" + i11 + ")."));
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public h i(org.junit.runner.notification.a aVar) {
        return h(aVar);
    }

    /* access modifiers changed from: protected */
    public String q() {
        return this.f103466h;
    }

    /* access modifiers changed from: protected */
    public Annotation[] r() {
        return new Annotation[0];
    }
}
