package kotlin.jvm.internal;

import java.util.List;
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

public class o0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f92544a = "kotlin.jvm.functions.";

    public d a(Class cls) {
        return new s(cls);
    }

    public d b(Class cls, String str) {
        return new s(cls);
    }

    public i c(FunctionReference functionReference) {
        return functionReference;
    }

    public d d(Class cls) {
        return new s(cls);
    }

    public d e(Class cls, String str) {
        return new s(cls);
    }

    public h f(Class cls, String str) {
        return new l0(cls, str);
    }

    @SinceKotlin(version = "1.6")
    public r g(r rVar) {
        TypeReference typeReference = (TypeReference) rVar;
        return new TypeReference(rVar.n(), rVar.b(), typeReference.C(), typeReference.z() | 2);
    }

    public k h(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public l i(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public m j(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    @SinceKotlin(version = "1.6")
    public r k(r rVar) {
        TypeReference typeReference = (TypeReference) rVar;
        return new TypeReference(rVar.n(), rVar.b(), typeReference.C(), typeReference.z() | 4);
    }

    @SinceKotlin(version = "1.6")
    public r l(r rVar, r rVar2) {
        return new TypeReference(rVar.n(), rVar.b(), rVar2, ((TypeReference) rVar).z());
    }

    public o m(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public p n(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public q o(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    @SinceKotlin(version = "1.3")
    public String p(b0 b0Var) {
        String obj = b0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith(f92544a) ? obj.substring(21) : obj;
    }

    @SinceKotlin(version = "1.1")
    public String q(Lambda lambda) {
        return p(lambda);
    }

    @SinceKotlin(version = "1.4")
    public void r(s sVar, List<r> list) {
        ((u0) sVar).f(list);
    }

    @SinceKotlin(version = "1.4")
    public r s(g gVar, List<t> list, boolean z10) {
        return new TypeReference(gVar, list, z10);
    }

    @SinceKotlin(version = "1.4")
    public s t(Object obj, String str, KVariance kVariance, boolean z10) {
        return new u0(obj, str, kVariance, z10);
    }
}
