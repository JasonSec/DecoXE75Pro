package org.junit.experimental.categories;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.runners.model.d;
import org.junit.validator.a;

public final class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<Class<? extends Annotation>> f103247b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Class[]{BeforeClass.class, AfterClass.class, Before.class, After.class})));

    private void d(List<Exception> list, Class<?> cls) {
        list.add(new Exception(String.format("@%s can not be combined with @Category", new Object[]{cls.getSimpleName()})));
    }

    public List<Exception> c(d dVar) {
        ArrayList arrayList = new ArrayList();
        for (Annotation annotation : dVar.getAnnotations()) {
            for (Class next : f103247b) {
                if (annotation.annotationType().isAssignableFrom(next)) {
                    d(arrayList, next);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
