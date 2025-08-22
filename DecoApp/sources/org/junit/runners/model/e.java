package org.junit.runners.model;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.List;

class e {

    /* renamed from: a  reason: collision with root package name */
    private final Method f103458a;

    e(Method method) {
        this.f103458a = method;
    }

    private void b(GenericArrayType genericArrayType, List<Throwable> list) {
        d(genericArrayType.getGenericComponentType(), list);
    }

    private void c(ParameterizedType parameterizedType, List<Throwable> list) {
        for (Type d10 : parameterizedType.getActualTypeArguments()) {
            d(d10, list);
        }
    }

    private void d(Type type, List<Throwable> list) {
        if (type instanceof TypeVariable) {
            list.add(new Exception("Method " + this.f103458a.getName() + "() contains unresolved type variable " + type));
        } else if (type instanceof ParameterizedType) {
            c((ParameterizedType) type, list);
        } else if (type instanceof WildcardType) {
            e((WildcardType) type, list);
        } else if (type instanceof GenericArrayType) {
            b((GenericArrayType) type, list);
        }
    }

    private void e(WildcardType wildcardType, List<Throwable> list) {
        for (Type d10 : wildcardType.getUpperBounds()) {
            d(d10, list);
        }
        for (Type d11 : wildcardType.getLowerBounds()) {
            d(d11, list);
        }
    }

    /* access modifiers changed from: package-private */
    public void a(List<Throwable> list) {
        for (Type d10 : this.f103458a.getGenericParameterTypes()) {
            d(d10, list);
        }
    }
}
