package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003\u001a\"\u0010\n\u001a\u00020\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003\u001a\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002\"\u001e\u0010\u0012\u001a\u00020\u0003*\u00020\u00008FX\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0012\u001a\u00020\u0003*\u00020\b8BX\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkotlin/reflect/r;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "Ljava/lang/Class;", "jClass", "", "Lkotlin/reflect/t;", "arguments", "e", "type", "", "j", "f", "(Lkotlin/reflect/r;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lkotlin/reflect/r;)V", "javaType", "g", "(Lkotlin/reflect/t;)Ljava/lang/reflect/Type;", "(Lkotlin/reflect/t;)V", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class TypesJVMKt {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f92716a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.KVariance[] r0 = kotlin.reflect.KVariance.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.IN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f92716a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    @ExperimentalStdlibApi
    public static final Type c(r rVar, boolean z10) {
        g n10 = rVar.n();
        if (n10 instanceof s) {
            return new w((s) n10);
        }
        if (n10 instanceof d) {
            d dVar = (d) n10;
            Class g10 = z10 ? fm.a.g(dVar) : fm.a.e(dVar);
            List<t> b10 = rVar.b();
            if (b10.isEmpty()) {
                return g10;
            }
            if (!g10.isArray()) {
                return e(g10, b10);
            }
            if (g10.getComponentType().isPrimitive()) {
                return g10;
            }
            t tVar = (t) CollectionsKt___CollectionsKt.f5(b10);
            if (tVar != null) {
                KVariance a10 = tVar.a();
                r b11 = tVar.b();
                int i10 = a10 == null ? -1 : a.f92716a[a10.ordinal()];
                if (i10 == -1 || i10 == 1) {
                    return g10;
                }
                if (i10 == 2 || i10 == 3) {
                    f0.m(b11);
                    Type d10 = d(b11, false, 1, (Object) null);
                    return d10 instanceof Class ? g10 : new a(d10);
                }
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + rVar);
        }
        throw new UnsupportedOperationException("Unsupported type classifier: " + rVar);
    }

    static /* synthetic */ Type d(r rVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(rVar, z10);
    }

    @ExperimentalStdlibApi
    private static final Type e(Class<?> cls, List<t> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            Iterable<t> iterable = list;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (t g10 : iterable) {
                arrayList.add(g(g10));
            }
            return new ParameterizedTypeImpl(cls, (Type) null, arrayList);
        } else if (Modifier.isStatic(cls.getModifiers())) {
            Iterable<t> iterable2 = list;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (t g11 : iterable2) {
                arrayList2.add(g(g11));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        } else {
            int length = cls.getTypeParameters().length;
            Type e10 = e(declaringClass, list.subList(length, list.size()));
            Iterable<t> subList = list.subList(0, length);
            ArrayList arrayList3 = new ArrayList(v.Z(subList, 10));
            for (t g12 : subList) {
                arrayList3.add(g(g12));
            }
            return new ParameterizedTypeImpl(cls, e10, arrayList3);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = ((kotlin.jvm.internal.g0) r3).k();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.reflect.Type f(@org.jetbrains.annotations.NotNull kotlin.reflect.r r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r3, r0)
            boolean r0 = r3 instanceof kotlin.jvm.internal.g0
            if (r0 == 0) goto L_0x0013
            r0 = r3
            kotlin.jvm.internal.g0 r0 = (kotlin.jvm.internal.g0) r0
            java.lang.reflect.Type r0 = r0.k()
            if (r0 == 0) goto L_0x0013
            return r0
        L_0x0013:
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.reflect.Type r3 = d(r3, r2, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.f(kotlin.reflect.r):java.lang.reflect.Type");
    }

    private static final Type g(t tVar) {
        KVariance h10 = tVar.h();
        if (h10 == null) {
            return x.f92725c.a();
        }
        r g10 = tVar.g();
        f0.m(g10);
        int i10 = a.f92716a[h10.ordinal()];
        if (i10 == 1) {
            return new x((Type) null, c(g10, true));
        }
        if (i10 == 2) {
            return c(g10, true);
        }
        if (i10 == 3) {
            return new x(c(g10, true), (Type) null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalStdlibApi
    @LowPriorityInOverloadResolution
    public static /* synthetic */ void h(r rVar) {
    }

    @ExperimentalStdlibApi
    private static /* synthetic */ void i(t tVar) {
    }

    /* access modifiers changed from: private */
    public static final String j(Type type) {
        String str;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            m n10 = SequencesKt__SequencesKt.n(type, TypesJVMKt$typeToString$unwrap$1.f92717a);
            str = ((Class) SequencesKt___SequencesKt.f1(n10)).getName() + u.g2("[]", SequencesKt___SequencesKt.g0(n10));
        } else {
            str = cls.getName();
        }
        f0.o(str, "{\n        if (type.isArr…   } else type.name\n    }");
        return str;
    }
}
