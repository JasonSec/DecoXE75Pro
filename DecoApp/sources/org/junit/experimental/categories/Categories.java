package org.junit.experimental.categories;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.junit.runner.Description;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.f;

public class Categories extends Suite {

    @Retention(RetentionPolicy.RUNTIME)
    public @interface ExcludeCategory {
        boolean matchAny() default true;

        Class<?>[] value() default {};
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface IncludeCategory {
        boolean matchAny() default true;

        Class<?>[] value() default {};
    }

    public static class a extends org.junit.runner.manipulation.a {

        /* renamed from: b  reason: collision with root package name */
        private final Set<Class<?>> f103243b;

        /* renamed from: c  reason: collision with root package name */
        private final Set<Class<?>> f103244c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f103245d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f103246e;

        protected a(boolean z10, Set<Class<?>> set, boolean z11, Set<Class<?>> set2) {
            this.f103245d = z10;
            this.f103246e = z11;
            this.f103243b = h(set);
            this.f103244c = h(set2);
        }

        private static Set<Class<?>> f(Description description) {
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, i(description));
            Collections.addAll(hashSet, i(t(description)));
            return hashSet;
        }

        public static a g(boolean z10, Set<Class<?>> set, boolean z11, Set<Class<?>> set2) {
            return new a(z10, set, z11, set2);
        }

        private static Set<Class<?>> h(Set<Class<?>> set) {
            HashSet hashSet = new HashSet();
            if (set != null) {
                hashSet.addAll(set);
            }
            hashSet.remove((Object) null);
            return hashSet;
        }

        private static Class<?>[] i(Description description) {
            if (description == null) {
                return new Class[0];
            }
            Category category = (Category) description.getAnnotation(Category.class);
            return category == null ? new Class[0] : category.value();
        }

        public static a j(Class<?> cls) {
            return k(true, cls);
        }

        public static a k(boolean z10, Class<?>... clsArr) {
            if (!n(clsArr)) {
                return g(true, (Set<Class<?>>) null, z10, Categories.O(clsArr));
            }
            throw new NullPointerException("has null category");
        }

        public static a l(Class<?>... clsArr) {
            return k(true, clsArr);
        }

        private boolean m(Description description) {
            Set<Class<?>> f10 = f(description);
            if (f10.isEmpty()) {
                return this.f103243b.isEmpty();
            }
            if (!this.f103244c.isEmpty()) {
                if (this.f103246e) {
                    if (s(f10, this.f103244c)) {
                        return false;
                    }
                } else if (r(f10, this.f103244c)) {
                    return false;
                }
            }
            if (this.f103243b.isEmpty()) {
                return true;
            }
            return this.f103245d ? s(f10, this.f103243b) : r(f10, this.f103243b);
        }

        private static boolean n(Class<?>... clsArr) {
            if (clsArr == null) {
                return false;
            }
            for (Class<?> cls : clsArr) {
                if (cls == null) {
                    return true;
                }
            }
            return false;
        }

        public static a o(Class<?> cls) {
            return p(true, cls);
        }

        public static a p(boolean z10, Class<?>... clsArr) {
            if (!n(clsArr)) {
                return g(z10, Categories.O(clsArr), true, (Set<Class<?>>) null);
            }
            throw new NullPointerException("has null category");
        }

        public static a q(Class<?>... clsArr) {
            return p(true, clsArr);
        }

        private boolean r(Set<Class<?>> set, Set<Class<?>> set2) {
            for (Class<?> K : set2) {
                if (!Categories.R(set, K)) {
                    return false;
                }
            }
            return true;
        }

        private boolean s(Set<Class<?>> set, Set<Class<?>> set2) {
            for (Class<?> K : set2) {
                if (Categories.R(set, K)) {
                    return true;
                }
            }
            return false;
        }

        private static Description t(Description description) {
            Class<?> testClass = description.getTestClass();
            if (testClass == null) {
                return null;
            }
            return Description.createSuiteDescription(testClass);
        }

        public String b() {
            return toString();
        }

        public boolean e(Description description) {
            if (m(description)) {
                return true;
            }
            Iterator<Description> it2 = description.getChildren().iterator();
            while (it2.hasNext()) {
                if (e(it2.next())) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("categories ");
            sb2.append(this.f103243b.isEmpty() ? "[all]" : this.f103243b);
            if (!this.f103244c.isEmpty()) {
                sb2.append(" - ");
                sb2.append(this.f103244c);
            }
            return sb2.toString();
        }
    }

    public Categories(Class<?> cls, f fVar) throws InitializationError {
        super(cls, fVar);
        try {
            b(a.g(T(cls), Q(cls), S(cls), P(cls)));
            L(getDescription());
        } catch (NoTestsRemainException e10) {
            throw new InitializationError((Throwable) e10);
        }
    }

    private static void L(Description description) throws InitializationError {
        if (!N(description)) {
            M(description);
        }
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            L(it2.next());
        }
    }

    private static void M(Description description) throws InitializationError {
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            Description next = it2.next();
            if (next.getAnnotation(Category.class) == null) {
                M(next);
            } else {
                throw new InitializationError("Category annotations on Parameterized classes are not supported on individual methods.");
            }
        }
    }

    private static boolean N(Description description) {
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            if (it2.next().getTestClass() == null) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static Set<Class<?>> O(Class<?>... clsArr) {
        HashSet hashSet = new HashSet();
        if (clsArr != null) {
            Collections.addAll(hashSet, clsArr);
        }
        return hashSet;
    }

    private static Set<Class<?>> P(Class<?> cls) {
        ExcludeCategory excludeCategory = (ExcludeCategory) cls.getAnnotation(ExcludeCategory.class);
        return O(excludeCategory == null ? null : excludeCategory.value());
    }

    private static Set<Class<?>> Q(Class<?> cls) {
        IncludeCategory includeCategory = (IncludeCategory) cls.getAnnotation(IncludeCategory.class);
        return O(includeCategory == null ? null : includeCategory.value());
    }

    /* access modifiers changed from: private */
    public static boolean R(Set<Class<?>> set, Class<?> cls) {
        for (Class<?> isAssignableFrom : set) {
            if (cls.isAssignableFrom(isAssignableFrom)) {
                return true;
            }
        }
        return false;
    }

    private static boolean S(Class<?> cls) {
        ExcludeCategory excludeCategory = (ExcludeCategory) cls.getAnnotation(ExcludeCategory.class);
        return excludeCategory == null || excludeCategory.matchAny();
    }

    private static boolean T(Class<?> cls) {
        IncludeCategory includeCategory = (IncludeCategory) cls.getAnnotation(IncludeCategory.class);
        return includeCategory == null || includeCategory.matchAny();
    }
}
