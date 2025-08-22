package kotlin.reflect;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0005B\u001b\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lkotlin/reflect/t;", "", "", "toString", "Lkotlin/reflect/KVariance;", "a", "Lkotlin/reflect/r;", "b", "variance", "type", "d", "", "hashCode", "other", "", "equals", "Lkotlin/reflect/KVariance;", "h", "()Lkotlin/reflect/KVariance;", "Lkotlin/reflect/r;", "g", "()Lkotlin/reflect/r;", "<init>", "(Lkotlin/reflect/KVariance;Lkotlin/reflect/r;)V", "c", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.1")
public final class t {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f92719c = new a((u) null);
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public static final t f92720d = new t((KVariance) null, (r) null);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final KVariance f92721a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final r f92722b;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u0012\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/t$a;", "", "Lkotlin/reflect/r;", "type", "Lkotlin/reflect/t;", "e", "a", "b", "c", "()Lkotlin/reflect/t;", "STAR", "star", "Lkotlin/reflect/t;", "getStar$annotations", "()V", "<init>", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @PublishedApi
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        @NotNull
        public final t a(@NotNull r rVar) {
            f0.p(rVar, "type");
            return new t(KVariance.IN, rVar);
        }

        @JvmStatic
        @NotNull
        public final t b(@NotNull r rVar) {
            f0.p(rVar, "type");
            return new t(KVariance.OUT, rVar);
        }

        @NotNull
        public final t c() {
            return t.f92720d;
        }

        @JvmStatic
        @NotNull
        public final t e(@NotNull r rVar) {
            f0.p(rVar, "type");
            return new t(KVariance.INVARIANT, rVar);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f92723a;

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
                f92723a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.t.b.<clinit>():void");
        }
    }

    public t(@Nullable KVariance kVariance, @Nullable r rVar) {
        String str;
        this.f92721a = kVariance;
        this.f92722b = rVar;
        if (!((kVariance == null) != (rVar == null) ? false : true)) {
            if (kVariance == null) {
                str = "Star projection must have no type specified.";
            } else {
                str = "The projection variance " + kVariance + " requires type to be specified.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @JvmStatic
    @NotNull
    public static final t c(@NotNull r rVar) {
        return f92719c.a(rVar);
    }

    public static /* synthetic */ t e(t tVar, KVariance kVariance, r rVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kVariance = tVar.f92721a;
        }
        if ((i10 & 2) != 0) {
            rVar = tVar.f92722b;
        }
        return tVar.d(kVariance, rVar);
    }

    @JvmStatic
    @NotNull
    public static final t f(@NotNull r rVar) {
        return f92719c.b(rVar);
    }

    @JvmStatic
    @NotNull
    public static final t i(@NotNull r rVar) {
        return f92719c.e(rVar);
    }

    @Nullable
    public final KVariance a() {
        return this.f92721a;
    }

    @Nullable
    public final r b() {
        return this.f92722b;
    }

    @NotNull
    public final t d(@Nullable KVariance kVariance, @Nullable r rVar) {
        return new t(kVariance, rVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f92721a == tVar.f92721a && f0.g(this.f92722b, tVar.f92722b);
    }

    @Nullable
    public final r g() {
        return this.f92722b;
    }

    @Nullable
    public final KVariance h() {
        return this.f92721a;
    }

    public int hashCode() {
        KVariance kVariance = this.f92721a;
        int i10 = 0;
        int hashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        r rVar = this.f92722b;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2;
        KVariance kVariance = this.f92721a;
        int i10 = kVariance == null ? -1 : b.f92723a[kVariance.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.f92722b);
        }
        if (i10 == 2) {
            sb2 = new StringBuilder();
            str = "in ";
        } else if (i10 == 3) {
            sb2 = new StringBuilder();
            str = "out ";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        sb2.append(str);
        sb2.append(this.f92722b);
        return sb2.toString();
    }
}
