package kotlin.jvm.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.reflect.d;
import kotlin.reflect.g;
import kotlin.reflect.r;
import kotlin.reflect.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\n\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u000fB1\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010%\u001a\u00020\u000b¢\u0006\u0004\b0\u00101B'\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0010/\u001a\u00020\u0002¢\u0006\u0004\b0\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0007\u001a\u00020\u0004*\u00020\u0006H\u0002J\u0013\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016R\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\"\u0010\u001f\u001a\u0004\u0018\u00010\u00018\u0000X\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR \u0010%\u001a\u00020\u000b8\u0000X\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001e\u001a\u0004\b\"\u0010#R\u001c\u0010)\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030&8BX\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00148VX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0017R\u0014\u0010/\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00064"}, d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/r;", "", "convertPrimitiveToWrapper", "", "p", "Lkotlin/reflect/t;", "i", "", "other", "equals", "", "hashCode", "toString", "Lkotlin/reflect/g;", "a", "Lkotlin/reflect/g;", "n", "()Lkotlin/reflect/g;", "classifier", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "arguments", "c", "Lkotlin/reflect/r;", "C", "()Lkotlin/reflect/r;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "platformTypeUpperBound", "d", "I", "z", "()I", "getFlags$kotlin_stdlib$annotations", "flags", "Ljava/lang/Class;", "y", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "", "getAnnotations", "annotations", "f", "()Z", "isMarkedNullable", "<init>", "(Lkotlin/reflect/g;Ljava/util/List;Lkotlin/reflect/r;I)V", "(Lkotlin/reflect/g;Ljava/util/List;Z)V", "e", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.4")
public final class TypeReference implements r {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f92489e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f92490f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f92491g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f92492h = 4;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f92493a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<t> f92494b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final r f92495c;

    /* renamed from: d  reason: collision with root package name */
    private final int f92496d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lkotlin/jvm/internal/TypeReference$a;", "", "", "IS_MARKED_NULLABLE", "I", "IS_MUTABLE_COLLECTION_TYPE", "IS_NOTHING_TYPE", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f92497a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.KVariance[] r0 = kotlin.reflect.KVariance.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.IN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f92497a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.TypeReference.b.<clinit>():void");
        }
    }

    @SinceKotlin(version = "1.6")
    public TypeReference(@NotNull g gVar, @NotNull List<t> list, @Nullable r rVar, int i10) {
        f0.p(gVar, "classifier");
        f0.p(list, "arguments");
        this.f92493a = gVar;
        this.f92494b = list;
        this.f92495c = rVar;
        this.f92496d = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TypeReference(@NotNull g gVar, @NotNull List<t> list, boolean z10) {
        this(gVar, list, (r) null, z10 ? 1 : 0);
        f0.p(gVar, "classifier");
        f0.p(list, "arguments");
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void B() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void D() {
    }

    /* access modifiers changed from: private */
    public final String i(t tVar) {
        String str;
        StringBuilder sb2;
        String str2;
        if (tVar.h() == null) {
            return "*";
        }
        r g10 = tVar.g();
        TypeReference typeReference = g10 instanceof TypeReference ? (TypeReference) g10 : null;
        if (typeReference == null || (str = typeReference.p(true)) == null) {
            str = String.valueOf(tVar.g());
        }
        int i10 = b.f92497a[tVar.h().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            sb2 = new StringBuilder();
            str2 = "in ";
        } else if (i10 == 3) {
            sb2 = new StringBuilder();
            str2 = "out ";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        sb2.append(str2);
        sb2.append(str);
        return sb2.toString();
    }

    private final String p(boolean z10) {
        String str;
        g n10 = n();
        Class cls = null;
        d dVar = n10 instanceof d ? (d) n10 : null;
        if (dVar != null) {
            cls = fm.a.e(dVar);
        }
        if (cls == null) {
            str = n().toString();
        } else if ((this.f92496d & 4) != 0) {
            str = "kotlin.Nothing";
        } else if (cls.isArray()) {
            str = y(cls);
        } else if (!z10 || !cls.isPrimitive()) {
            str = cls.getName();
        } else {
            g n11 = n();
            f0.n(n11, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            str = fm.a.g((d) n11).getName();
        }
        String str2 = "";
        String h32 = b().isEmpty() ? str2 : CollectionsKt___CollectionsKt.h3(b(), ", ", "<", ">", 0, (CharSequence) null, new TypeReference$asString$args$1(this), 24, (Object) null);
        if (f()) {
            str2 = "?";
        }
        String str3 = str + h32 + str2;
        r rVar = this.f92495c;
        if (!(rVar instanceof TypeReference)) {
            return str3;
        }
        String p10 = ((TypeReference) rVar).p(true);
        if (f0.g(p10, str3)) {
            return str3;
        }
        if (f0.g(p10, str3 + '?')) {
            return str3 + '!';
        }
        return '(' + str3 + ".." + p10 + ')';
    }

    private final String y(Class<?> cls) {
        return f0.g(cls, boolean[].class) ? "kotlin.BooleanArray" : f0.g(cls, char[].class) ? "kotlin.CharArray" : f0.g(cls, byte[].class) ? "kotlin.ByteArray" : f0.g(cls, short[].class) ? "kotlin.ShortArray" : f0.g(cls, int[].class) ? "kotlin.IntArray" : f0.g(cls, float[].class) ? "kotlin.FloatArray" : f0.g(cls, long[].class) ? "kotlin.LongArray" : f0.g(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Nullable
    public final r C() {
        return this.f92495c;
    }

    @NotNull
    public List<t> b() {
        return this.f92494b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            return f0.g(n(), typeReference.n()) && f0.g(b(), typeReference.b()) && f0.g(this.f92495c, typeReference.f92495c) && this.f92496d == typeReference.f92496d;
        }
    }

    public boolean f() {
        return (this.f92496d & 1) != 0;
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return CollectionsKt__CollectionsKt.F();
    }

    public int hashCode() {
        return (((n().hashCode() * 31) + b().hashCode()) * 31) + Integer.valueOf(this.f92496d).hashCode();
    }

    @NotNull
    public g n() {
        return this.f92493a;
    }

    @NotNull
    public String toString() {
        return p(false) + " (Kotlin reflection is not available)";
    }

    public final int z() {
        return this.f92496d;
    }
}
