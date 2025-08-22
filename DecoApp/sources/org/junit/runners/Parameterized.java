package org.junit.runners;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.runner.g;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.i;
import org.junit.runners.parameterized.b;
import org.junit.runners.parameterized.c;
import org.junit.runners.parameterized.d;

public class Parameterized extends Suite {

    /* renamed from: h  reason: collision with root package name */
    private static final c f103434h = new b();

    /* renamed from: i  reason: collision with root package name */
    private static final List<g> f103435i = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    private final List<g> f103436g;

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Parameter {
        int value() default 0;
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Parameters {
        String name() default "{index}";
    }

    @Inherited
    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface UseParametersRunnerFactory {
        Class<? extends c> value() default b.class;
    }

    public Parameterized(Class<?> cls) throws Throwable {
        super(cls, f103435i);
        this.f103436g = Collections.unmodifiableList(K(J(), ((Parameters) O().getAnnotation(Parameters.class)).name(), P(cls)));
    }

    private Iterable<Object> J() throws Throwable {
        Object m10 = O().m((Object) null, new Object[0]);
        if (m10 instanceof Iterable) {
            return (Iterable) m10;
        }
        if (m10 instanceof Object[]) {
            return Arrays.asList((Object[]) m10);
        }
        throw Q();
    }

    private List<g> K(Iterable<Object> iterable, String str, c cVar) throws InitializationError, Exception {
        try {
            List<d> N = N(iterable, str);
            ArrayList arrayList = new ArrayList();
            for (d a10 : N) {
                arrayList.add(cVar.a(a10));
            }
            return arrayList;
        } catch (ClassCastException unused) {
            throw Q();
        }
    }

    private d L(String str, int i10, Object obj) {
        Object[] objArr;
        if (obj instanceof Object[]) {
            objArr = (Object[]) obj;
        } else {
            objArr = new Object[]{obj};
        }
        return M(s(), str, i10, objArr);
    }

    private static d M(i iVar, String str, int i10, Object[] objArr) {
        String format = MessageFormat.format(str.replaceAll("\\{index\\}", Integer.toString(i10)), objArr);
        return new d("[" + format + "]", iVar, Arrays.asList(objArr));
    }

    private List<d> N(Iterable<Object> iterable, String str) throws Exception {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object L : iterable) {
            arrayList.add(L(str, i10, L));
            i10++;
        }
        return arrayList;
    }

    private org.junit.runners.model.d O() throws Exception {
        for (org.junit.runners.model.d next : s().i(Parameters.class)) {
            if (next.h() && next.e()) {
                return next;
            }
        }
        throw new Exception("No public static parameters method on class " + s().k());
    }

    private c P(Class<?> cls) throws InstantiationException, IllegalAccessException {
        UseParametersRunnerFactory useParametersRunnerFactory = (UseParametersRunnerFactory) cls.getAnnotation(UseParametersRunnerFactory.class);
        return useParametersRunnerFactory == null ? f103434h : (c) useParametersRunnerFactory.value().newInstance();
    }

    private Exception Q() throws Exception {
        return new Exception(MessageFormat.format("{0}.{1}() must return an Iterable of arrays.", new Object[]{s().k(), O().c()}));
    }

    /* access modifiers changed from: protected */
    public List<g> o() {
        return this.f103436g;
    }
}
