package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.SinceKotlin;
import kotlin.reflect.KVariance;
import kotlin.reflect.d;
import kotlin.reflect.g;
import kotlin.reflect.h;
import kotlin.reflect.i;
import kotlin.reflect.k;
import kotlin.reflect.l;
import kotlin.reflect.m;
import kotlin.reflect.o;
import kotlin.reflect.p;
import kotlin.reflect.q;
import kotlin.reflect.r;
import kotlin.reflect.s;
import kotlin.reflect.t;

public class n0 {

    /* renamed from: a  reason: collision with root package name */
    private static final o0 f92540a;

    /* renamed from: b  reason: collision with root package name */
    static final String f92541b = " (Kotlin reflection is not available)";

    /* renamed from: c  reason: collision with root package name */
    private static final d[] f92542c = new d[0];

    static {
        o0 o0Var = null;
        try {
            o0Var = (o0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (o0Var == null) {
            o0Var = new o0();
        }
        f92540a = o0Var;
    }

    @SinceKotlin(version = "1.4")
    public static r A(Class cls) {
        return f92540a.s(d(cls), Collections.emptyList(), false);
    }

    @SinceKotlin(version = "1.4")
    public static r B(Class cls, t tVar) {
        return f92540a.s(d(cls), Collections.singletonList(tVar), false);
    }

    @SinceKotlin(version = "1.4")
    public static r C(Class cls, t tVar, t tVar2) {
        return f92540a.s(d(cls), Arrays.asList(new t[]{tVar, tVar2}), false);
    }

    @SinceKotlin(version = "1.4")
    public static r D(Class cls, t... tVarArr) {
        return f92540a.s(d(cls), ArraysKt___ArraysKt.kz(tVarArr), false);
    }

    @SinceKotlin(version = "1.4")
    public static r E(g gVar) {
        return f92540a.s(gVar, Collections.emptyList(), false);
    }

    @SinceKotlin(version = "1.4")
    public static s F(Object obj, String str, KVariance kVariance, boolean z10) {
        return f92540a.t(obj, str, kVariance, z10);
    }

    public static d a(Class cls) {
        return f92540a.a(cls);
    }

    public static d b(Class cls, String str) {
        return f92540a.b(cls, str);
    }

    public static i c(FunctionReference functionReference) {
        return f92540a.c(functionReference);
    }

    public static d d(Class cls) {
        return f92540a.d(cls);
    }

    public static d e(Class cls, String str) {
        return f92540a.e(cls, str);
    }

    public static d[] f(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return f92542c;
        }
        d[] dVarArr = new d[length];
        for (int i10 = 0; i10 < length; i10++) {
            dVarArr[i10] = d(clsArr[i10]);
        }
        return dVarArr;
    }

    @SinceKotlin(version = "1.4")
    public static h g(Class cls) {
        return f92540a.f(cls, "");
    }

    public static h h(Class cls, String str) {
        return f92540a.f(cls, str);
    }

    @SinceKotlin(version = "1.6")
    public static r i(r rVar) {
        return f92540a.g(rVar);
    }

    public static k j(MutablePropertyReference0 mutablePropertyReference0) {
        return f92540a.h(mutablePropertyReference0);
    }

    public static l k(MutablePropertyReference1 mutablePropertyReference1) {
        return f92540a.i(mutablePropertyReference1);
    }

    public static m l(MutablePropertyReference2 mutablePropertyReference2) {
        return f92540a.j(mutablePropertyReference2);
    }

    @SinceKotlin(version = "1.6")
    public static r m(r rVar) {
        return f92540a.k(rVar);
    }

    @SinceKotlin(version = "1.4")
    public static r n(Class cls) {
        return f92540a.s(d(cls), Collections.emptyList(), true);
    }

    @SinceKotlin(version = "1.4")
    public static r o(Class cls, t tVar) {
        return f92540a.s(d(cls), Collections.singletonList(tVar), true);
    }

    @SinceKotlin(version = "1.4")
    public static r p(Class cls, t tVar, t tVar2) {
        return f92540a.s(d(cls), Arrays.asList(new t[]{tVar, tVar2}), true);
    }

    @SinceKotlin(version = "1.4")
    public static r q(Class cls, t... tVarArr) {
        return f92540a.s(d(cls), ArraysKt___ArraysKt.kz(tVarArr), true);
    }

    @SinceKotlin(version = "1.4")
    public static r r(g gVar) {
        return f92540a.s(gVar, Collections.emptyList(), true);
    }

    @SinceKotlin(version = "1.6")
    public static r s(r rVar, r rVar2) {
        return f92540a.l(rVar, rVar2);
    }

    public static o t(PropertyReference0 propertyReference0) {
        return f92540a.m(propertyReference0);
    }

    public static p u(PropertyReference1 propertyReference1) {
        return f92540a.n(propertyReference1);
    }

    public static q v(PropertyReference2 propertyReference2) {
        return f92540a.o(propertyReference2);
    }

    @SinceKotlin(version = "1.3")
    public static String w(b0 b0Var) {
        return f92540a.p(b0Var);
    }

    @SinceKotlin(version = "1.1")
    public static String x(Lambda lambda) {
        return f92540a.q(lambda);
    }

    @SinceKotlin(version = "1.4")
    public static void y(s sVar, r rVar) {
        f92540a.r(sVar, Collections.singletonList(rVar));
    }

    @SinceKotlin(version = "1.4")
    public static void z(s sVar, r... rVarArr) {
        f92540a.r(sVar, ArraysKt___ArraysKt.kz(rVarArr));
    }
}
