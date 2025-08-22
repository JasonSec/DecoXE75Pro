package org.junit.experimental.theories.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.experimental.theories.DataPoint;
import org.junit.experimental.theories.DataPoints;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.runners.model.d;
import org.junit.runners.model.i;

public class a extends org.junit.experimental.theories.b {

    /* renamed from: a  reason: collision with root package name */
    private final i f103279a;

    static class b extends PotentialAssignment {

        /* renamed from: a  reason: collision with root package name */
        private final d f103280a;

        private b(d dVar) {
            this.f103280a = dVar;
        }

        public String b() throws PotentialAssignment.CouldNotGenerateValueException {
            return this.f103280a.c();
        }

        public Object c() throws PotentialAssignment.CouldNotGenerateValueException {
            boolean z10 = false;
            try {
                return this.f103280a.m((Object) null, new Object[0]);
            } catch (IllegalArgumentException unused) {
                throw new RuntimeException("unexpected: argument length is checked");
            } catch (IllegalAccessException unused2) {
                throw new RuntimeException("unexpected: getMethods returned an inaccessible method");
            } catch (Throwable th2) {
                DataPoint dataPoint = (DataPoint) this.f103280a.getAnnotation(DataPoint.class);
                if (dataPoint == null || !a.o(dataPoint.ignoredExceptions(), th2)) {
                    z10 = true;
                }
                org.junit.b.i(z10);
                throw new PotentialAssignment.CouldNotGenerateValueException(th2);
            }
        }
    }

    public a(i iVar) {
        this.f103279a = iVar;
    }

    private void c(org.junit.experimental.theories.a aVar, String str, List<PotentialAssignment> list, Object obj) {
        for (int i10 = 0; i10 < Array.getLength(obj); i10++) {
            Object obj2 = Array.get(obj, i10);
            if (aVar.c(obj2)) {
                list.add(PotentialAssignment.a(str + "[" + i10 + "]", obj2));
            }
        }
    }

    private void d(Class<?> cls, org.junit.experimental.theories.a aVar, String str, List<PotentialAssignment> list, Object obj) {
        if (cls.isArray()) {
            c(aVar, str, list, obj);
        } else if (Iterable.class.isAssignableFrom(cls)) {
            e(aVar, str, list, (Iterable) obj);
        }
    }

    private void e(org.junit.experimental.theories.a aVar, String str, List<PotentialAssignment> list, Iterable<?> iterable) {
        int i10 = 0;
        for (Object next : iterable) {
            if (aVar.c(next)) {
                list.add(PotentialAssignment.a(str + "[" + i10 + "]", next));
            }
            i10++;
        }
    }

    private void f(org.junit.experimental.theories.a aVar, List<PotentialAssignment> list) {
        for (Field next : j(aVar)) {
            d(next.getType(), aVar, next.getName(), list, n(next));
        }
    }

    private void g(org.junit.experimental.theories.a aVar, List<PotentialAssignment> list) throws Throwable {
        for (d next : k(aVar)) {
            Class<?> l10 = next.l();
            if ((l10.isArray() && aVar.d(l10.getComponentType())) || Iterable.class.isAssignableFrom(l10)) {
                try {
                    d(l10, aVar, next.c(), list, next.m((Object) null, new Object[0]));
                } catch (Throwable th2) {
                    DataPoints dataPoints = (DataPoints) next.getAnnotation(DataPoints.class);
                    if (dataPoints == null || !o(dataPoints.ignoredExceptions(), th2)) {
                        throw th2;
                    }
                    return;
                }
            }
        }
    }

    private void h(org.junit.experimental.theories.a aVar, List<PotentialAssignment> list) {
        for (Field next : l(aVar)) {
            Object n10 = n(next);
            if (aVar.c(n10)) {
                list.add(PotentialAssignment.a(next.getName(), n10));
            }
        }
    }

    private void i(org.junit.experimental.theories.a aVar, List<PotentialAssignment> list) {
        for (d next : m(aVar)) {
            if (aVar.b(next.d())) {
                list.add(new b(next));
            }
        }
    }

    private Object n(Field field) {
        try {
            return field.get((Object) null);
        } catch (IllegalArgumentException unused) {
            throw new RuntimeException("unexpected: field from getClass doesn't exist on object");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("unexpected: getFields returned an inaccessible field");
        }
    }

    /* access modifiers changed from: private */
    public static boolean o(Class<?>[] clsArr, Object obj) {
        for (Class<?> isAssignableFrom : clsArr) {
            if (isAssignableFrom.isAssignableFrom(obj.getClass())) {
                return true;
            }
        }
        return false;
    }

    public List<PotentialAssignment> a(org.junit.experimental.theories.a aVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        h(aVar, arrayList);
        f(aVar, arrayList);
        i(aVar, arrayList);
        g(aVar, arrayList);
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public Collection<Field> j(org.junit.experimental.theories.a aVar) {
        List<org.junit.runners.model.b> e10 = this.f103279a.e(DataPoints.class);
        ArrayList arrayList = new ArrayList();
        for (org.junit.runners.model.b j10 : e10) {
            arrayList.add(j10.j());
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public Collection<d> k(org.junit.experimental.theories.a aVar) {
        return this.f103279a.i(DataPoints.class);
    }

    /* access modifiers changed from: protected */
    public Collection<Field> l(org.junit.experimental.theories.a aVar) {
        List<org.junit.runners.model.b> e10 = this.f103279a.e(DataPoint.class);
        ArrayList arrayList = new ArrayList();
        for (org.junit.runners.model.b j10 : e10) {
            arrayList.add(j10.j());
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public Collection<d> m(org.junit.experimental.theories.a aVar) {
        return this.f103279a.i(DataPoint.class);
    }
}
