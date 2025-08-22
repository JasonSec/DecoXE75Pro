package androidx.navigation;

import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.IdRes;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB[\b\u0000\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$BS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b#\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0013\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u000f\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u0017\u0010\u001d\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R(\u0010\"\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@BX\u000e¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006&"}, d2 = {"Landroidx/navigation/h0;", "", "", "e", "", "i", "k", "h", "j", "other", "equals", "hashCode", "a", "Z", "singleTop", "b", "restoreState", "c", "I", "f", "()I", "popUpToId", "d", "popUpToInclusive", "popUpToSaveState", "enterAnim", "g", "exitAnim", "popEnterAnim", "popExitAnim", "", "<set-?>", "Ljava/lang/String;", "()Ljava/lang/String;", "popUpToRoute", "<init>", "(ZZIZZIIII)V", "(ZZLjava/lang/String;ZZIIII)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f12654a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12655b;
    @IdRes

    /* renamed from: c  reason: collision with root package name */
    private final int f12656c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f12657d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f12658e;

    /* renamed from: f  reason: collision with root package name */
    private final int f12659f;

    /* renamed from: g  reason: collision with root package name */
    private final int f12660g;

    /* renamed from: h  reason: collision with root package name */
    private final int f12661h;

    /* renamed from: i  reason: collision with root package name */
    private final int f12662i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f12663j;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J$\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002H\u0007J$\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002H\u0007J\u0010\u0010\u0010\u001a\u00020\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001a¨\u0006$"}, d2 = {"Landroidx/navigation/h0$a;", "", "", "singleTop", "d", "restoreState", "m", "", "destinationId", "inclusive", "saveState", "h", "", "route", "j", "enterAnim", "b", "exitAnim", "c", "popEnterAnim", "e", "popExitAnim", "f", "Landroidx/navigation/h0;", "a", "Z", "I", "popUpToId", "Ljava/lang/String;", "popUpToRoute", "popUpToInclusive", "popUpToSaveState", "g", "i", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f12664a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f12665b;
        @IdRes

        /* renamed from: c  reason: collision with root package name */
        private int f12666c = -1;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f12667d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f12668e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f12669f;
        @AnimRes
        @AnimatorRes

        /* renamed from: g  reason: collision with root package name */
        private int f12670g = -1;
        @AnimRes
        @AnimatorRes

        /* renamed from: h  reason: collision with root package name */
        private int f12671h = -1;
        @AnimRes
        @AnimatorRes

        /* renamed from: i  reason: collision with root package name */
        private int f12672i = -1;
        @AnimRes
        @AnimatorRes

        /* renamed from: j  reason: collision with root package name */
        private int f12673j = -1;

        public static /* synthetic */ a k(a aVar, int i10, boolean z10, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            return aVar.h(i10, z10, z11);
        }

        public static /* synthetic */ a l(a aVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.j(str, z10, z11);
        }

        @NotNull
        public final h0 a() {
            h0 h0Var;
            String str = this.f12667d;
            if (str != null) {
                boolean z10 = this.f12664a;
                boolean z11 = this.f12665b;
                boolean z12 = this.f12668e;
                boolean z13 = this.f12669f;
                int i10 = this.f12670g;
                int i11 = this.f12671h;
                int i12 = this.f12672i;
                int i13 = this.f12673j;
            } else {
                new h0(this.f12664a, this.f12665b, this.f12666c, this.f12668e, this.f12669f, this.f12670g, this.f12671h, this.f12672i, this.f12673j);
            }
            return h0Var;
        }

        @NotNull
        public final a b(@AnimRes @AnimatorRes int i10) {
            this.f12670g = i10;
            return this;
        }

        @NotNull
        public final a c(@AnimRes @AnimatorRes int i10) {
            this.f12671h = i10;
            return this;
        }

        @NotNull
        public final a d(boolean z10) {
            this.f12664a = z10;
            return this;
        }

        @NotNull
        public final a e(@AnimRes @AnimatorRes int i10) {
            this.f12672i = i10;
            return this;
        }

        @NotNull
        public final a f(@AnimRes @AnimatorRes int i10) {
            this.f12673j = i10;
            return this;
        }

        @NotNull
        @JvmOverloads
        public final a g(@IdRes int i10, boolean z10) {
            return k(this, i10, z10, false, 4, (Object) null);
        }

        @NotNull
        @JvmOverloads
        public final a h(@IdRes int i10, boolean z10, boolean z11) {
            this.f12666c = i10;
            this.f12667d = null;
            this.f12668e = z10;
            this.f12669f = z11;
            return this;
        }

        @NotNull
        @JvmOverloads
        public final a i(@Nullable String str, boolean z10) {
            return l(this, str, z10, false, 4, (Object) null);
        }

        @NotNull
        @JvmOverloads
        public final a j(@Nullable String str, boolean z10, boolean z11) {
            this.f12667d = str;
            this.f12666c = -1;
            this.f12668e = z10;
            this.f12669f = z11;
            return this;
        }

        @NotNull
        public final a m(boolean z10) {
            this.f12665b = z10;
            return this;
        }
    }

    public h0(boolean z10, boolean z11, @IdRes int i10, boolean z12, boolean z13, @AnimRes @AnimatorRes int i11, @AnimRes @AnimatorRes int i12, @AnimRes @AnimatorRes int i13, @AnimRes @AnimatorRes int i14) {
        this.f12654a = z10;
        this.f12655b = z11;
        this.f12656c = i10;
        this.f12657d = z12;
        this.f12658e = z13;
        this.f12659f = i11;
        this.f12660g = i12;
        this.f12661h = i13;
        this.f12662i = i14;
    }

    public h0(boolean z10, boolean z11, @Nullable String str, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, NavDestination.f12551j.a(str).hashCode(), z12, z13, i10, i11, i12, i13);
        this.f12663j = str;
    }

    @AnimRes
    @AnimatorRes
    public final int a() {
        return this.f12659f;
    }

    @AnimRes
    @AnimatorRes
    public final int b() {
        return this.f12660g;
    }

    @AnimRes
    @AnimatorRes
    public final int c() {
        return this.f12661h;
    }

    @AnimRes
    @AnimatorRes
    public final int d() {
        return this.f12662i;
    }

    @Deprecated(message = "Use popUpToId instead.", replaceWith = @ReplaceWith(expression = "popUpToId", imports = {}))
    @IdRes
    public final int e() {
        return this.f12656c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(h0.class, obj.getClass())) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f12654a == h0Var.f12654a && this.f12655b == h0Var.f12655b && this.f12656c == h0Var.f12656c && f0.g(this.f12663j, h0Var.f12663j) && this.f12657d == h0Var.f12657d && this.f12658e == h0Var.f12658e && this.f12659f == h0Var.f12659f && this.f12660g == h0Var.f12660g && this.f12661h == h0Var.f12661h && this.f12662i == h0Var.f12662i;
    }

    @IdRes
    public final int f() {
        return this.f12656c;
    }

    @Nullable
    public final String g() {
        return this.f12663j;
    }

    public final boolean h() {
        return this.f12657d;
    }

    public int hashCode() {
        int i10 = (((((i() ? 1 : 0) * true) + (k() ? 1 : 0)) * 31) + this.f12656c) * 31;
        String str = this.f12663j;
        return ((((((((((((i10 + (str != null ? str.hashCode() : 0)) * 31) + (h() ? 1 : 0)) * 31) + (j() ? 1 : 0)) * 31) + this.f12659f) * 31) + this.f12660g) * 31) + this.f12661h) * 31) + this.f12662i;
    }

    public final boolean i() {
        return this.f12654a;
    }

    public final boolean j() {
        return this.f12658e;
    }

    public final boolean k() {
        return this.f12655b;
    }
}
