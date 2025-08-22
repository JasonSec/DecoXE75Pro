package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.AnyRes;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.v;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b&\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006\u001e\u001f !\"#B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H¦\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00058\u0016XD¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006$"}, d2 = {"Landroidx/navigation/j0;", "T", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "i", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "h", "(Ljava/lang/String;)Ljava/lang/Object;", "g", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "toString", "", "a", "Z", "f", "()Z", "isNullableAllowed", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", "<init>", "(Z)V", "l", "m", "n", "o", "p", "q", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public abstract class j0<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final l f12677c = new l((u) null);
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public static final j0<Integer> f12678d = new f();
    @NotNull
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    public static final j0<Integer> f12679e = new i();
    @NotNull
    @JvmField

    /* renamed from: f  reason: collision with root package name */
    public static final j0<int[]> f12680f = new e();
    @NotNull
    @JvmField

    /* renamed from: g  reason: collision with root package name */
    public static final j0<Long> f12681g = new h();
    @NotNull
    @JvmField

    /* renamed from: h  reason: collision with root package name */
    public static final j0<long[]> f12682h = new g();
    @NotNull
    @JvmField

    /* renamed from: i  reason: collision with root package name */
    public static final j0<Float> f12683i = new d();
    @NotNull
    @JvmField

    /* renamed from: j  reason: collision with root package name */
    public static final j0<float[]> f12684j = new c();
    @NotNull
    @JvmField

    /* renamed from: k  reason: collision with root package name */
    public static final j0<Boolean> f12685k = new b();
    @NotNull
    @JvmField

    /* renamed from: l  reason: collision with root package name */
    public static final j0<boolean[]> f12686l = new a();
    @NotNull
    @JvmField

    /* renamed from: m  reason: collision with root package name */
    public static final j0<String> f12687m = new k();
    @NotNull
    @JvmField

    /* renamed from: n  reason: collision with root package name */
    public static final j0<String[]> f12688n = new j();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f12689a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f12690b = "nav_type";

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u0014\u0010\u000e\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/navigation/j0$a", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "k", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends j0<boolean[]> {
        a() {
            super(true);
        }

        @NotNull
        public String c() {
            return "boolean[]";
        }

        @Nullable
        /* renamed from: j */
        public boolean[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (boolean[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public boolean[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable boolean[] zArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putBooleanArray(str, zArr);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\"\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/j0$b", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "k", "(Ljava/lang/String;)Ljava/lang/Boolean;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class b extends j0<Boolean> {
        b() {
            super(false);
        }

        @NotNull
        public String c() {
            return v.b.f6154f;
        }

        public /* bridge */ /* synthetic */ void i(Bundle bundle, String str, Object obj) {
            l(bundle, str, ((Boolean) obj).booleanValue());
        }

        @Nullable
        /* renamed from: j */
        public Boolean b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (Boolean) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public Boolean h(@NotNull String str) {
            boolean z10;
            f0.p(str, "value");
            if (f0.g(str, ok.a.f87262g)) {
                z10 = true;
            } else if (f0.g(str, ok.a.f87261f)) {
                z10 = false;
            } else {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            return Boolean.valueOf(z10);
        }

        public void l(@NotNull Bundle bundle, @NotNull String str, boolean z10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putBoolean(str, z10);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u0014\u0010\u000e\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/navigation/j0$c", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "k", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class c extends j0<float[]> {
        c() {
            super(true);
        }

        @NotNull
        public String c() {
            return "float[]";
        }

        @Nullable
        /* renamed from: j */
        public float[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (float[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public float[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable float[] fArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putFloatArray(str, fArr);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/j0$d", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Float;", "k", "(Ljava/lang/String;)Ljava/lang/Float;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class d extends j0<Float> {
        d() {
            super(false);
        }

        @NotNull
        public String c() {
            return v.b.f6151c;
        }

        public /* bridge */ /* synthetic */ void i(Bundle bundle, String str, Object obj) {
            l(bundle, str, ((Number) obj).floatValue());
        }

        @NotNull
        /* renamed from: j */
        public Float b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Float.valueOf(((Float) obj).floatValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        @NotNull
        /* renamed from: k */
        public Float h(@NotNull String str) {
            f0.p(str, "value");
            return Float.valueOf(Float.parseFloat(str));
        }

        public void l(@NotNull Bundle bundle, @NotNull String str, float f10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putFloat(str, f10);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u0014\u0010\u000e\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/navigation/j0$e", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "k", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class e extends j0<int[]> {
        e() {
            super(true);
        }

        @NotNull
        public String c() {
            return "integer[]";
        }

        @Nullable
        /* renamed from: j */
        public int[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (int[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public int[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable int[] iArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putIntArray(str, iArr);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/j0$f", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "k", "(Ljava/lang/String;)Ljava/lang/Integer;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class f extends j0<Integer> {
        f() {
            super(false);
        }

        @NotNull
        public String c() {
            return v.b.f6150b;
        }

        public /* bridge */ /* synthetic */ void i(Bundle bundle, String str, Object obj) {
            l(bundle, str, ((Number) obj).intValue());
        }

        @NotNull
        /* renamed from: j */
        public Integer b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @NotNull
        /* renamed from: k */
        public Integer h(@NotNull String str) {
            int i10;
            f0.p(str, "value");
            if (u.u2(str, "0x", false, 2, (Object) null)) {
                String substring = str.substring(2);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                i10 = Integer.parseInt(substring, b.a(16));
            } else {
                i10 = Integer.parseInt(str);
            }
            return Integer.valueOf(i10);
        }

        public void l(@NotNull Bundle bundle, @NotNull String str, int i10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putInt(str, i10);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u0014\u0010\u000e\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/navigation/j0$g", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "k", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class g extends j0<long[]> {
        g() {
            super(true);
        }

        @NotNull
        public String c() {
            return "long[]";
        }

        @Nullable
        /* renamed from: j */
        public long[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (long[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public long[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable long[] jArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putLongArray(str, jArr);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/j0$h", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "k", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class h extends j0<Long> {
        h() {
            super(false);
        }

        @NotNull
        public String c() {
            return "long";
        }

        public /* bridge */ /* synthetic */ void i(Bundle bundle, String str, Object obj) {
            l(bundle, str, ((Number) obj).longValue());
        }

        @NotNull
        /* renamed from: j */
        public Long b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Long.valueOf(((Long) obj).longValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        @NotNull
        /* renamed from: k */
        public Long h(@NotNull String str) {
            String str2;
            long j10;
            f0.p(str, "value");
            if (u.J1(str, "L", false, 2, (Object) null)) {
                str2 = str.substring(0, str.length() - 1);
                f0.o(str2, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str2 = str;
            }
            if (u.u2(str, "0x", false, 2, (Object) null)) {
                String substring = str2.substring(2);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                j10 = Long.parseLong(substring, b.a(16));
            } else {
                j10 = Long.parseLong(str2);
            }
            return Long.valueOf(j10);
        }

        public void l(@NotNull Bundle bundle, @NotNull String str, long j10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putLong(str, j10);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/j0$i", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "k", "(Ljava/lang/String;)Ljava/lang/Integer;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class i extends j0<Integer> {
        i() {
            super(false);
        }

        @NotNull
        public String c() {
            return "reference";
        }

        public /* bridge */ /* synthetic */ void i(Bundle bundle, String str, Object obj) {
            l(bundle, str, ((Number) obj).intValue());
        }

        @NotNull
        @AnyRes
        /* renamed from: j */
        public Integer b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @NotNull
        /* renamed from: k */
        public Integer h(@NotNull String str) {
            int i10;
            f0.p(str, "value");
            if (u.u2(str, "0x", false, 2, (Object) null)) {
                String substring = str.substring(2);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                i10 = Integer.parseInt(substring, b.a(16));
            } else {
                i10 = Integer.parseInt(str);
            }
            return Integer.valueOf(i10);
        }

        public void l(@NotNull Bundle bundle, @NotNull String str, @AnyRes int i10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putInt(str, i10);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/navigation/j0$j", "Landroidx/navigation/j0;", "", "", "Landroid/os/Bundle;", "bundle", "key", "value", "Lkotlin/d1;", "l", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "j", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "k", "(Ljava/lang/String;)[Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class j extends j0<String[]> {
        j() {
            super(true);
        }

        @NotNull
        public String c() {
            return "string[]";
        }

        @Nullable
        /* renamed from: j */
        public String[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (String[]) bundle.get(str);
        }

        @Nullable
        /* renamed from: k */
        public String[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable String[] strArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putStringArray(str, strArr);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\r\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/navigation/j0$k", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "key", "value", "Lkotlin/d1;", "l", "j", "k", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class k extends j0<String> {
        k() {
            super(true);
        }

        @NotNull
        public String c() {
            return v.b.f6153e;
        }

        @Nullable
        /* renamed from: j */
        public String b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (String) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public String h(@NotNull String str) {
            f0.p(str, "value");
            return str;
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable String str2) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            bundle.putString(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J \u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0017J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0007J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0007R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\fR\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c0\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\fR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\f¨\u0006!"}, d2 = {"Landroidx/navigation/j0$l;", "", "", "type", "packageName", "Landroidx/navigation/j0;", "a", "value", "b", "c", "", "BoolArrayType", "Landroidx/navigation/j0;", "", "BoolType", "", "FloatArrayType", "", "FloatType", "", "IntArrayType", "", "IntType", "", "LongArrayType", "", "LongType", "ReferenceType", "", "StringArrayType", "StringType", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class l {
        private l() {
        }

        public /* synthetic */ l(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public j0<?> a(@Nullable String str, @Nullable String str2) {
            String str3;
            j0<Integer> j0Var = j0.f12678d;
            if (f0.g(j0Var.c(), str)) {
                return j0Var;
            }
            j0<int[]> j0Var2 = j0.f12680f;
            if (f0.g(j0Var2.c(), str)) {
                return j0Var2;
            }
            j0<Long> j0Var3 = j0.f12681g;
            if (f0.g(j0Var3.c(), str)) {
                return j0Var3;
            }
            j0<long[]> j0Var4 = j0.f12682h;
            if (f0.g(j0Var4.c(), str)) {
                return j0Var4;
            }
            j0<Boolean> j0Var5 = j0.f12685k;
            if (f0.g(j0Var5.c(), str)) {
                return j0Var5;
            }
            j0<boolean[]> j0Var6 = j0.f12686l;
            if (f0.g(j0Var6.c(), str)) {
                return j0Var6;
            }
            j0<String> j0Var7 = j0.f12687m;
            if (f0.g(j0Var7.c(), str)) {
                return j0Var7;
            }
            j0<String[]> j0Var8 = j0.f12688n;
            if (f0.g(j0Var8.c(), str)) {
                return j0Var8;
            }
            j0<Float> j0Var9 = j0.f12683i;
            if (f0.g(j0Var9.c(), str)) {
                return j0Var9;
            }
            j0<float[]> j0Var10 = j0.f12684j;
            if (f0.g(j0Var10.c(), str)) {
                return j0Var10;
            }
            j0<Integer> j0Var11 = j0.f12679e;
            if (f0.g(j0Var11.c(), str)) {
                return j0Var11;
            }
            if (str == null || str.length() == 0) {
                return j0Var7;
            }
            try {
                if (!u.u2(str, com.alibaba.android.arouter.utils.b.f17338h, false, 2, (Object) null) || str2 == null) {
                    str3 = str;
                } else {
                    str3 = str2 + str;
                }
                Class<Serializable> cls = Serializable.class;
                Class<Parcelable> cls2 = Parcelable.class;
                if (u.J1(str, "[]", false, 2, (Object) null)) {
                    str3 = str3.substring(0, str3.length() - 2);
                    f0.o(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                    Class<?> cls3 = Class.forName(str3);
                    if (cls2.isAssignableFrom(cls3)) {
                        return new n(cls3);
                    }
                    if (cls.isAssignableFrom(cls3)) {
                        return new p(cls3);
                    }
                } else {
                    Class<?> cls4 = Class.forName(str3);
                    if (cls2.isAssignableFrom(cls4)) {
                        return new o(cls4);
                    }
                    if (Enum.class.isAssignableFrom(cls4)) {
                        return new m(cls4);
                    }
                    if (cls.isAssignableFrom(cls4)) {
                        return new q(cls4);
                    }
                }
                throw new IllegalArgumentException(str3 + " is not Serializable or Parcelable.");
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(3:4|5|6) */
        /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|9) */
        /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
            r0 = androidx.navigation.j0.f12685k;
            r0.h(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x001f, code lost:
            return androidx.navigation.j0.f12687m;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:?, code lost:
            r0 = androidx.navigation.j0.f12681g;
            r0.h(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
            r0 = androidx.navigation.j0.f12683i;
            r0.h(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0016, code lost:
            return r0;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0017 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x000b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
        @kotlin.jvm.JvmStatic
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final androidx.navigation.j0<java.lang.Object> b(@org.jetbrains.annotations.NotNull java.lang.String r2) {
            /*
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.f0.p(r2, r0)
                androidx.navigation.j0<java.lang.Integer> r0 = androidx.navigation.j0.f12678d     // Catch:{ IllegalArgumentException -> 0x000b }
                r0.h(r2)     // Catch:{ IllegalArgumentException -> 0x000b }
                return r0
            L_0x000b:
                androidx.navigation.j0<java.lang.Long> r0 = androidx.navigation.j0.f12681g     // Catch:{ IllegalArgumentException -> 0x0011 }
                r0.h(r2)     // Catch:{ IllegalArgumentException -> 0x0011 }
                return r0
            L_0x0011:
                androidx.navigation.j0<java.lang.Float> r0 = androidx.navigation.j0.f12683i     // Catch:{ IllegalArgumentException -> 0x0017 }
                r0.h(r2)     // Catch:{ IllegalArgumentException -> 0x0017 }
                return r0
            L_0x0017:
                androidx.navigation.j0<java.lang.Boolean> r0 = androidx.navigation.j0.f12685k     // Catch:{ IllegalArgumentException -> 0x001d }
                r0.h(r2)     // Catch:{ IllegalArgumentException -> 0x001d }
                return r0
            L_0x001d:
                androidx.navigation.j0<java.lang.String> r2 = androidx.navigation.j0.f12687m
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.j0.l.b(java.lang.String):androidx.navigation.j0");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @JvmStatic
        @NotNull
        public final j0<Object> c(@Nullable Object obj) {
            j0<Object> j0Var;
            if (obj instanceof Integer) {
                return j0.f12678d;
            }
            if (obj instanceof int[]) {
                return j0.f12680f;
            }
            if (obj instanceof Long) {
                return j0.f12681g;
            }
            if (obj instanceof long[]) {
                return j0.f12682h;
            }
            if (obj instanceof Float) {
                return j0.f12683i;
            }
            if (obj instanceof float[]) {
                return j0.f12684j;
            }
            if (obj instanceof Boolean) {
                return j0.f12685k;
            }
            if (obj instanceof boolean[]) {
                return j0.f12686l;
            }
            if ((obj instanceof String) || obj == null) {
                return j0.f12687m;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                return j0.f12688n;
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                f0.m(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    if (componentType2 != null) {
                        j0Var = new n<>(componentType2);
                        return j0Var;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                f0.m(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    if (componentType4 != null) {
                        j0Var = new p<>(componentType4);
                        return j0Var;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                }
            }
            if (obj instanceof Parcelable) {
                j0Var = new o<>(obj.getClass());
            } else if (obj instanceof Enum) {
                j0Var = new m<>(obj.getClass());
            } else if (obj instanceof Serializable) {
                j0Var = new q<>(obj.getClass());
            } else {
                throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
            }
            return j0Var;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/navigation/j0$m;", "", "D", "Landroidx/navigation/j0$q;", "", "value", "m", "(Ljava/lang/String;)Ljava/lang/Enum;", "Ljava/lang/Class;", "p", "Ljava/lang/Class;", "type", "c", "()Ljava/lang/String;", "name", "<init>", "(Ljava/lang/Class;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class m<D extends Enum<?>> extends q<D> {
        @NotNull

        /* renamed from: p  reason: collision with root package name */
        private final Class<D> f12691p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public m(@NotNull Class<D> cls) {
            super(false, cls);
            f0.p(cls, "type");
            if (cls.isEnum()) {
                this.f12691p = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @NotNull
        public String c() {
            String name = this.f12691p.getName();
            f0.o(name, "type.name");
            return name;
        }

        @NotNull
        /* renamed from: m */
        public D k(@NotNull String str) {
            D d10;
            f0.p(str, "value");
            D[] enumConstants = this.f12691p.getEnumConstants();
            f0.o(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    d10 = null;
                    break;
                }
                d10 = enumConstants[i10];
                if (u.K1(((Enum) d10).name(), str, true)) {
                    break;
                }
                i10++;
            }
            D d11 = (Enum) d10;
            if (d11 != null) {
                return d11;
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + this.f12691p.getName() + '.');
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017¢\u0006\u0004\b\u001f\u0010 J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Landroidx/navigation/j0$n;", "Landroid/os/Parcelable;", "D", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", "j", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "k", "(Ljava/lang/String;)[Landroid/os/Parcelable;", "", "other", "", "equals", "", "hashCode", "Ljava/lang/Class;", "o", "Ljava/lang/Class;", "arrayType", "c", "()Ljava/lang/String;", "name", "type", "<init>", "(Ljava/lang/Class;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class n<D extends Parcelable> extends j0<D[]> {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final Class<D[]> f12692o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public n(@NotNull Class<D> cls) {
            super(true);
            f0.p(cls, "type");
            if (Parcelable.class.isAssignableFrom(cls)) {
                try {
                    this.f12692o = Class.forName("[L" + cls.getName() + ';');
                } catch (ClassNotFoundException e10) {
                    throw new RuntimeException(e10);
                }
            } else {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
        }

        @NotNull
        public String c() {
            String name = this.f12692o.getName();
            f0.o(name, "arrayType.name");
            return name;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f0.g(n.class, obj.getClass())) {
                return false;
            }
            return f0.g(this.f12692o, ((n) obj).f12692o);
        }

        public int hashCode() {
            return this.f12692o.hashCode();
        }

        @Nullable
        /* renamed from: j */
        public D[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (Parcelable[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public D[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @Nullable D[] dArr) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            this.f12692o.cast(dArr);
            bundle.putParcelableArray(str, dArr);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/navigation/j0$o;", "D", "Landroidx/navigation/j0;", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "i", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "h", "(Ljava/lang/String;)Ljava/lang/Object;", "", "other", "", "equals", "", "hashCode", "Ljava/lang/Class;", "o", "Ljava/lang/Class;", "type", "c", "()Ljava/lang/String;", "name", "<init>", "(Ljava/lang/Class;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class o<D> extends j0<D> {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final Class<D> f12693o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public o(@NotNull Class<D> cls) {
            super(true);
            f0.p(cls, "type");
            boolean z10 = true;
            if (!Parcelable.class.isAssignableFrom(cls) && !Serializable.class.isAssignableFrom(cls)) {
                z10 = false;
            }
            if (z10) {
                this.f12693o = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Nullable
        public D b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return bundle.get(str);
        }

        @NotNull
        public String c() {
            String name = this.f12693o.getName();
            f0.o(name, "type.name");
            return name;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f0.g(o.class, obj.getClass())) {
                return false;
            }
            return f0.g(this.f12693o, ((o) obj).f12693o);
        }

        public D h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        public int hashCode() {
            return this.f12693o.hashCode();
        }

        public void i(@NotNull Bundle bundle, @NotNull String str, D d10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            this.f12693o.cast(d10);
            if (d10 == null || (d10 instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) d10);
            } else if (d10 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) d10);
            }
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017¢\u0006\u0004\b\u001f\u0010 J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Landroidx/navigation/j0$p;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/j0;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/io/Serializable;)V", "j", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/io/Serializable;", "k", "(Ljava/lang/String;)[Ljava/io/Serializable;", "", "other", "", "equals", "", "hashCode", "Ljava/lang/Class;", "o", "Ljava/lang/Class;", "arrayType", "c", "()Ljava/lang/String;", "name", "type", "<init>", "(Ljava/lang/Class;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class p<D extends Serializable> extends j0<D[]> {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final Class<D[]> f12694o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public p(@NotNull Class<D> cls) {
            super(true);
            f0.p(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                try {
                    this.f12694o = Class.forName("[L" + cls.getName() + ';');
                } catch (ClassNotFoundException e10) {
                    throw new RuntimeException(e10);
                }
            } else {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
        }

        @NotNull
        public String c() {
            String name = this.f12694o.getName();
            f0.o(name, "arrayType.name");
            return name;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f0.g(p.class, obj.getClass())) {
                return false;
            }
            return f0.g(this.f12694o, ((p) obj).f12694o);
        }

        public int hashCode() {
            return this.f12694o.hashCode();
        }

        @Nullable
        /* renamed from: j */
        public D[] b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (Serializable[]) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public D[] h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARNING: type inference failed for: r4v0, types: [D[], java.lang.Object, java.io.Serializable] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* renamed from: l */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void i(@org.jetbrains.annotations.NotNull android.os.Bundle r2, @org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.Nullable D[] r4) {
            /*
                r1 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.f0.p(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.f0.p(r3, r0)
                java.lang.Class<D[]> r0 = r1.f12694o
                r0.cast(r4)
                r2.putSerializable(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.j0.p.i(android.os.Bundle, java.lang.String, java.io.Serializable[]):void");
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\b\u0016\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0004\b\u001d\u0010\u001eB\u001f\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u0012\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0004\b\u001d\u0010 J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Landroidx/navigation/j0$q;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/j0;", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lkotlin/d1;", "l", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "j", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "k", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "", "equals", "", "hashCode", "Ljava/lang/Class;", "o", "Ljava/lang/Class;", "type", "c", "()Ljava/lang/String;", "name", "<init>", "(Ljava/lang/Class;)V", "nullableAllowed", "(ZLjava/lang/Class;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static class q<D extends Serializable> extends j0<D> {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final Class<D> f12695o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public q(@NotNull Class<D> cls) {
            super(true);
            f0.p(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            } else if (true ^ cls.isEnum()) {
                this.f12695o = cls;
            } else {
                throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public q(boolean z10, @NotNull Class<D> cls) {
            super(z10);
            f0.p(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f12695o = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }

        @NotNull
        public String c() {
            String name = this.f12695o.getName();
            f0.o(name, "type.name");
            return name;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            return f0.g(this.f12695o, ((q) obj).f12695o);
        }

        public int hashCode() {
            return this.f12695o.hashCode();
        }

        @Nullable
        /* renamed from: j */
        public D b(@NotNull Bundle bundle, @NotNull String str) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            return (Serializable) bundle.get(str);
        }

        @NotNull
        /* renamed from: k */
        public D h(@NotNull String str) {
            f0.p(str, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        /* renamed from: l */
        public void i(@NotNull Bundle bundle, @NotNull String str, @NotNull D d10) {
            f0.p(bundle, "bundle");
            f0.p(str, "key");
            f0.p(d10, "value");
            this.f12695o.cast(d10);
            bundle.putSerializable(str, d10);
        }
    }

    public j0(boolean z10) {
        this.f12689a = z10;
    }

    @JvmStatic
    @NotNull
    public static j0<?> a(@Nullable String str, @Nullable String str2) {
        return f12677c.a(str, str2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @JvmStatic
    @NotNull
    public static final j0<Object> d(@NotNull String str) {
        return f12677c.b(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @JvmStatic
    @NotNull
    public static final j0<Object> e(@Nullable Object obj) {
        return f12677c.c(obj);
    }

    @Nullable
    public abstract T b(@NotNull Bundle bundle, @NotNull String str);

    @NotNull
    public String c() {
        return this.f12690b;
    }

    public boolean f() {
        return this.f12689a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final T g(@NotNull Bundle bundle, @NotNull String str, @NotNull String str2) {
        f0.p(bundle, "bundle");
        f0.p(str, "key");
        f0.p(str2, "value");
        T h10 = h(str2);
        i(bundle, str, h10);
        return h10;
    }

    public abstract T h(@NotNull String str);

    public abstract void i(@NotNull Bundle bundle, @NotNull String str, T t10);

    @NotNull
    public String toString() {
        return c();
    }
}
