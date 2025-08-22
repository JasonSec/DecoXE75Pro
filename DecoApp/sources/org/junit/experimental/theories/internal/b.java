package org.junit.experimental.theories.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.experimental.theories.ParametersSuppliedBy;
import org.junit.experimental.theories.PotentialAssignment;
import org.junit.experimental.theories.a;
import org.junit.runners.model.i;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final List<PotentialAssignment> f103281a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f103282b;

    /* renamed from: c  reason: collision with root package name */
    private final i f103283c;

    private b(List<PotentialAssignment> list, List<a> list2, i iVar) {
        this.f103282b = list2;
        this.f103281a = list;
        this.f103283c = iVar;
    }

    public static b a(Method method, i iVar) {
        List<a> o10 = a.o(iVar.l());
        o10.addAll(a.m(method));
        return new b(new ArrayList(), o10, iVar);
    }

    private org.junit.experimental.theories.b c(Class<? extends org.junit.experimental.theories.b> cls) throws Exception {
        Object newInstance;
        Constructor[] constructors = cls.getConstructors();
        int length = constructors.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                newInstance = cls.newInstance();
                break;
            }
            Constructor constructor = constructors[i10];
            Class[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(i.class)) {
                newInstance = constructor.newInstance(new Object[]{this.f103283c});
                break;
            }
            i10++;
        }
        return (org.junit.experimental.theories.b) newInstance;
    }

    private List<PotentialAssignment> d(a aVar) {
        Class<?> i10 = aVar.i();
        return i10.isEnum() ? new d(i10).a(aVar) : (i10.equals(Boolean.class) || i10.equals(Boolean.TYPE)) ? new c().a(aVar) : Collections.emptyList();
    }

    private int i() {
        return a.o(this.f103283c.l()).size();
    }

    private org.junit.experimental.theories.b k(a aVar) throws Exception {
        ParametersSuppliedBy parametersSuppliedBy = (ParametersSuppliedBy) aVar.e(ParametersSuppliedBy.class);
        return parametersSuppliedBy != null ? c(parametersSuppliedBy.value()) : new a(this.f103283c);
    }

    public b b(PotentialAssignment potentialAssignment) {
        ArrayList arrayList = new ArrayList(this.f103281a);
        arrayList.add(potentialAssignment);
        List<a> list = this.f103282b;
        return new b(arrayList, list.subList(1, list.size()), this.f103283c);
    }

    public Object[] e(int i10, int i11) throws PotentialAssignment.CouldNotGenerateValueException {
        Object[] objArr = new Object[(i11 - i10)];
        for (int i12 = i10; i12 < i11; i12++) {
            objArr[i12 - i10] = this.f103281a.get(i12).c();
        }
        return objArr;
    }

    public Object[] f() throws PotentialAssignment.CouldNotGenerateValueException {
        return e(0, this.f103281a.size());
    }

    public Object[] g(boolean z10) throws PotentialAssignment.CouldNotGenerateValueException {
        int size = this.f103281a.size();
        Object[] objArr = new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = this.f103281a.get(i10).b();
        }
        return objArr;
    }

    public Object[] h() throws PotentialAssignment.CouldNotGenerateValueException {
        return e(0, i());
    }

    public Object[] j() throws PotentialAssignment.CouldNotGenerateValueException {
        return e(i(), this.f103281a.size());
    }

    public boolean l() {
        return this.f103282b.size() == 0;
    }

    public a m() {
        return this.f103282b.get(0);
    }

    public List<PotentialAssignment> n() throws Throwable {
        a m10 = m();
        List<PotentialAssignment> a10 = k(m10).a(m10);
        return a10.size() == 0 ? d(m10) : a10;
    }
}
