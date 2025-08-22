package org.junit.validator;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.runners.model.i;

public final class c implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final List<b<?>> f103472a = Arrays.asList(new b[]{new C0726c(), new e(), new d()});

    private static abstract class b<T extends org.junit.runners.model.a> {

        /* renamed from: a  reason: collision with root package name */
        private static final b f103473a = new b();

        private b() {
        }

        private List<Exception> b(T t10) {
            ArrayList arrayList = new ArrayList();
            for (Annotation annotationType : t10.getAnnotations()) {
                ValidateWith validateWith = (ValidateWith) annotationType.annotationType().getAnnotation(ValidateWith.class);
                if (validateWith != null) {
                    arrayList.addAll(c(f103473a.a(validateWith), t10));
                }
            }
            return arrayList;
        }

        /* access modifiers changed from: package-private */
        public abstract Iterable<T> a(i iVar);

        /* access modifiers changed from: package-private */
        public abstract List<Exception> c(a aVar, T t10);

        public List<Exception> d(i iVar) {
            ArrayList arrayList = new ArrayList();
            for (org.junit.runners.model.a b10 : a(iVar)) {
                arrayList.addAll(b(b10));
            }
            return arrayList;
        }
    }

    /* renamed from: org.junit.validator.c$c  reason: collision with other inner class name */
    private static class C0726c extends b<i> {
        private C0726c() {
            super();
        }

        /* access modifiers changed from: package-private */
        public Iterable<i> a(i iVar) {
            return Collections.singletonList(iVar);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: e */
        public List<Exception> c(a aVar, i iVar) {
            return aVar.a(iVar);
        }
    }

    private static class d extends b<org.junit.runners.model.b> {
        private d() {
            super();
        }

        /* access modifiers changed from: package-private */
        public Iterable<org.junit.runners.model.b> a(i iVar) {
            return iVar.d();
        }

        /* access modifiers changed from: package-private */
        /* renamed from: e */
        public List<Exception> c(a aVar, org.junit.runners.model.b bVar) {
            return aVar.b(bVar);
        }
    }

    private static class e extends b<org.junit.runners.model.d> {
        private e() {
            super();
        }

        /* access modifiers changed from: package-private */
        public Iterable<org.junit.runners.model.d> a(i iVar) {
            return iVar.h();
        }

        /* access modifiers changed from: package-private */
        /* renamed from: e */
        public List<Exception> c(a aVar, org.junit.runners.model.d dVar) {
            return aVar.c(dVar);
        }
    }

    public List<Exception> a(i iVar) {
        ArrayList arrayList = new ArrayList();
        for (b<?> d10 : f103472a) {
            arrayList.addAll(d10.d(iVar));
        }
        return arrayList;
    }
}
