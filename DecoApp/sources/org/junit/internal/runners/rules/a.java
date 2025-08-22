package org.junit.internal.runners.rules;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.rules.l;

public class a {

    /* renamed from: d  reason: collision with root package name */
    public static final a f103326d = d().f(new c()).f(new h()).f(new g()).f(new e()).d();

    /* renamed from: e  reason: collision with root package name */
    public static final a f103327e = h().f(new f()).f(new g()).f(new d()).d();

    /* renamed from: f  reason: collision with root package name */
    public static final a f103328f = d().e().f(new c()).f(new h()).f(new g()).f(new j()).d();

    /* renamed from: g  reason: collision with root package name */
    public static final a f103329g = h().e().f(new f()).f(new g()).f(new i()).d();

    /* renamed from: a  reason: collision with root package name */
    private final Class<? extends Annotation> f103330a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f103331b;

    /* renamed from: c  reason: collision with root package name */
    private final List<k> f103332c;

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Class<? extends Annotation> f103333a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f103334b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final List<k> f103335c;

        private b(Class<? extends Annotation> cls) {
            this.f103333a = cls;
            this.f103334b = false;
            this.f103335c = new ArrayList();
        }

        /* access modifiers changed from: package-private */
        public a d() {
            return new a(this);
        }

        /* access modifiers changed from: package-private */
        public b e() {
            this.f103334b = true;
            return this;
        }

        /* access modifiers changed from: package-private */
        public b f(k kVar) {
            this.f103335c.add(kVar);
            return this;
        }
    }

    private static final class c implements k {
        private c() {
        }

        private boolean b(org.junit.runners.model.c<?> cVar) {
            return Modifier.isPublic(cVar.a().getModifiers());
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!b(cVar)) {
                list.add(new ValidationError(cVar, cls, "must be declared in a public class."));
            }
        }
    }

    private static final class d implements k {
        private d() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!a.f(cVar)) {
                list.add(new ValidationError(cVar, cls, "must implement MethodRule or TestRule."));
            }
        }
    }

    private static final class e implements k {
        private e() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!a.g(cVar)) {
                list.add(new ValidationError(cVar, cls, "must implement TestRule."));
            }
        }
    }

    private static final class f implements k {
        private f() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            boolean a10 = a.e(cVar);
            boolean z10 = cVar.getAnnotation(ClassRule.class) != null;
            if (!cVar.h()) {
                return;
            }
            if (a10 || !z10) {
                list.add(new ValidationError(cVar, cls, a.e(cVar) ? "must not be static." : "must not be static or it must be annotated with @ClassRule."));
            }
        }
    }

    private static final class g implements k {
        private g() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!cVar.e()) {
                list.add(new ValidationError(cVar, cls, "must be public."));
            }
        }
    }

    private static final class h implements k {
        private h() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!cVar.h()) {
                list.add(new ValidationError(cVar, cls, "must be static."));
            }
        }
    }

    private static final class i implements k {
        private i() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!a.f(cVar)) {
                list.add(new ValidationError(cVar, cls, "must return an implementation of MethodRule or TestRule."));
            }
        }
    }

    private static final class j implements k {
        private j() {
        }

        public void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list) {
            if (!a.g(cVar)) {
                list.add(new ValidationError(cVar, cls, "must return an implementation of TestRule."));
            }
        }
    }

    interface k {
        void a(org.junit.runners.model.c<?> cVar, Class<? extends Annotation> cls, List<Throwable> list);
    }

    a(b bVar) {
        this.f103330a = bVar.f103333a;
        this.f103331b = bVar.f103334b;
        this.f103332c = bVar.f103335c;
    }

    private static b d() {
        return new b(ClassRule.class);
    }

    /* access modifiers changed from: private */
    public static boolean e(org.junit.runners.model.c<?> cVar) {
        return org.junit.rules.f.class.isAssignableFrom(cVar.d());
    }

    /* access modifiers changed from: private */
    public static boolean f(org.junit.runners.model.c<?> cVar) {
        return e(cVar) || g(cVar);
    }

    /* access modifiers changed from: private */
    public static boolean g(org.junit.runners.model.c<?> cVar) {
        return l.class.isAssignableFrom(cVar.d());
    }

    private static b h() {
        return new b(Rule.class);
    }

    private void j(org.junit.runners.model.c<?> cVar, List<Throwable> list) {
        for (k a10 : this.f103332c) {
            a10.a(cVar, this.f103330a, list);
        }
    }

    public void i(org.junit.runners.model.i iVar, List<Throwable> list) {
        for (org.junit.runners.model.c j10 : this.f103331b ? iVar.i(this.f103330a) : iVar.e(this.f103330a)) {
            j(j10, list);
        }
    }
}
