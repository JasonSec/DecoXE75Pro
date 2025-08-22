package kotlin.jvm.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.reflect.KVariance;
import kotlin.reflect.r;
import kotlin.reflect.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u000fB)\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u001c\u001a\u00020\u0017\u0012\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b(\u0010)J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\"R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028VX\u0004¢\u0006\f\u0012\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lkotlin/jvm/internal/u0;", "Lkotlin/reflect/s;", "", "Lkotlin/reflect/r;", "upperBounds", "Lkotlin/d1;", "f", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/Object;", "container", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lkotlin/reflect/KVariance;", "c", "Lkotlin/reflect/KVariance;", "i", "()Lkotlin/reflect/KVariance;", "variance", "d", "Z", "e", "()Z", "isReified", "Ljava/util/List;", "bounds", "getUpperBounds", "()Ljava/util/List;", "getUpperBounds$annotations", "()V", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/reflect/KVariance;Z)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.4")
public final class u0 implements s {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f92574f = new a((u) null);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Object f92575a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f92576b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final KVariance f92577c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f92578d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private volatile List<? extends r> f92579e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lkotlin/jvm/internal/u0$a;", "", "Lkotlin/reflect/s;", "typeParameter", "", "a", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: kotlin.jvm.internal.u0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0578a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f92580a;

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
                    f92580a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.u0.a.C0578a.<clinit>():void");
            }
        }

        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final String a(@NotNull s sVar) {
            String str;
            f0.p(sVar, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i10 = C0578a.f92580a[sVar.i().ordinal()];
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "out ";
                }
                sb2.append(sVar.getName());
                String sb3 = sb2.toString();
                f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
                return sb3;
            }
            str = "in ";
            sb2.append(str);
            sb2.append(sVar.getName());
            String sb32 = sb2.toString();
            f0.o(sb32, "StringBuilder().apply(builderAction).toString()");
            return sb32;
        }
    }

    public u0(@Nullable Object obj, @NotNull String str, @NotNull KVariance kVariance, boolean z10) {
        f0.p(str, "name");
        f0.p(kVariance, "variance");
        this.f92575a = obj;
        this.f92576b = str;
        this.f92577c = kVariance;
        this.f92578d = z10;
    }

    public static /* synthetic */ void b() {
    }

    public boolean e() {
        return this.f92578d;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            return f0.g(this.f92575a, u0Var.f92575a) && f0.g(getName(), u0Var.getName());
        }
    }

    public final void f(@NotNull List<? extends r> list) {
        f0.p(list, "upperBounds");
        if (this.f92579e == null) {
            this.f92579e = list;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    @NotNull
    public String getName() {
        return this.f92576b;
    }

    @NotNull
    public List<r> getUpperBounds() {
        List<? extends r> list = this.f92579e;
        if (list != null) {
            return list;
        }
        List<? extends r> l10 = u.l(n0.n(Object.class));
        this.f92579e = l10;
        return l10;
    }

    public int hashCode() {
        Object obj = this.f92575a;
        return ((obj != null ? obj.hashCode() : 0) * 31) + getName().hashCode();
    }

    @NotNull
    public KVariance i() {
        return this.f92577c;
    }

    @NotNull
    public String toString() {
        return f92574f.a(this);
    }
}
