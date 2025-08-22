package com.tplink.apps.data.parentalcontrols.athome.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.h;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003J\b\u0010\u0003\u001a\u00020\u0002H&J\u0016\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004H&J\u0016\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00050\u0004H&J\u0016\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00050\u0004H&J\b\u0010\u000b\u001a\u00020\u0002H&J\b\u0010\r\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H&J\b\u0010\u0017\u001a\u00020\fH&J\b\u0010\u0018\u001a\u00020\fH&J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\fH&J\u0010\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004H&J\b\u0010\u001d\u001a\u00020\fH&J\b\u0010\u001e\u001a\u00020\fH&J\b\u0010\u001f\u001a\u00020\fH&J\b\u0010 \u001a\u00020\fH&J\b\u0010!\u001a\u00020\fH&J\b\u0010\"\u001a\u00020\fH\u0016J\b\u0010#\u001a\u00020\fH&J\b\u0010$\u001a\u00020\fH&J\b\u0010%\u001a\u00020\fH&J\b\u0010&\u001a\u00020\fH&J\b\u0010'\u001a\u00020\fH&J\b\u0010(\u001a\u00020\fH&J\b\u0010)\u001a\u00020\fH&J\b\u0010*\u001a\u00020\fH&J\b\u0010+\u001a\u00020\fH&J\b\u0010,\u001a\u00020\fH&J\b\u0010-\u001a\u00020\fH&J\b\u0010.\u001a\u00020\fH&J\b\u0010/\u001a\u00020\fH&J\b\u00100\u001a\u00020\fH&J\b\u00101\u001a\u00020\fH&J\u0010\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0011H&J\u0010\u00104\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0011H&J\u0010\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0011H&J\b\u00107\u001a\u000206H&J\b\u00108\u001a\u000206H&J\b\u00109\u001a\u000206H&J\b\u0010:\u001a\u000206H&J\b\u0010;\u001a\u000206H&J\u0014\u0010=\u001a\u0004\u0018\u00010\u00112\b\u0010<\u001a\u0004\u0018\u00010\u0011H&J\u0014\u0010>\u001a\u0004\u0018\u00010\u00112\b\u0010<\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010?\u001a\u0002062\b\u0010<\u001a\u0004\u0018\u00010\u0011H&J\b\u0010@\u001a\u00020\u0011H\u0016J\n\u0010A\u001a\u0004\u0018\u00010\u0011H&J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H&J\u0014\u0010C\u001a\u0004\u0018\u00010\u00062\b\u0010<\u001a\u0004\u0018\u00010\u0011H&J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0014\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050EH&J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110E2\u0006\u0010G\u001a\u00020\u0006H&J\u0010\u0010J\u001a\u00020I2\u0006\u0010G\u001a\u00020\u0006H&J\u0010\u0010K\u001a\u00020I2\u0006\u0010G\u001a\u00020\u0006H&J\u0010\u0010L\u001a\u00020I2\u0006\u0010G\u001a\u00020\u0006H&J\u001a\u0010N\u001a\u00020I2\b\u0010<\u001a\u0004\u0018\u00010\u00112\u0006\u0010M\u001a\u00020\fH&J$\u0010P\u001a\u00020I2\b\u0010<\u001a\u0004\u0018\u00010\u00112\u0006\u0010M\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010\u0011H&J\u0018\u0010R\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010Q\u001a\u000206H&J\f\u0010S\u001a\u0006\u0012\u0002\b\u00030EH&J\u001e\u0010U\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H&J\u001e\u0010V\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H&J\u0018\u0010Y\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010X\u001a\u00020WH&J\u0018\u0010Z\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010X\u001a\u00020WH&J\u001e\u0010\\\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\f\u0010[\u001a\b\u0012\u0004\u0012\u0002060\u0005H&J\b\u0010]\u001a\u00020\u0011H\u0016J\u0018\u0010_\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u0011H&J\u0012\u0010`\u001a\u0004\u0018\u00010\u00112\u0006\u0010<\u001a\u00020\u0011H&J\"\u0010d\u001a\u00020I2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010a\u001a\u00020\u00112\b\u0010c\u001a\u0004\u0018\u00010bH&J\b\u0010e\u001a\u000206H&J\b\u0010f\u001a\u00020\fH\u0016J\b\u0010g\u001a\u000206H&J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u0002060EH\u0016J\u0010\u0010j\u001a\u00020\u00022\u0006\u0010i\u001a\u000206H\u0016J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u00020\f0EH\u0016J\b\u0010l\u001a\u00020\u0002H\u0016J\b\u0010m\u001a\u00020\fH\u0016J\b\u0010n\u001a\u00020\fH\u0016J\b\u0010o\u001a\u00020\fH\u0016J\b\u0010p\u001a\u00020\fH\u0016J\u0016\u0010r\u001a\b\u0012\u0004\u0012\u00020q0E2\u0006\u0010<\u001a\u00020\u0011H&J\u0010\u0010s\u001a\u00020I2\u0006\u0010<\u001a\u00020\u0011H&J\u000e\u0010t\u001a\b\u0012\u0004\u0012\u00020q0\u0004H&¨\u0006uÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/repository/g0;", "", "Lkotlin/d1;", "a", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "k", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "X", "e", "F0", "", "P", "ownerBean", "D", "w0", "", "v0", "", "throwable", "h", "L0", "b", "d", "B", "C1", "g", "A", "y0", "M0", "J0", "q0", "f1", "d1", "E0", "z", "e1", "o0", "k0", "p", "j0", "A1", "x0", "z0", "B0", "L", "X0", "y", "F1", "mode", "r1", "N", "F", "", "O", "n1", "i1", "g0", "t0", "ownerId", "Q0", "j1", "s0", "j", "c", "w", "y1", "J", "Lio/reactivex/z;", "f", "owner", "O0", "Lio/reactivex/a;", "P0", "D1", "T", "isBlock", "l0", "blockType", "Q", "time", "Y", "v", "websites", "d0", "m0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "dpiAppLimitBean", "K0", "S0", "appLimitIdList", "U", "G", "info", "i0", "i", "avatarType", "", "avatarData", "T0", "W0", "c1", "Z", "f0", "flag", "U0", "k1", "b0", "q", "A0", "x1", "p0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "s", "a1", "R0", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface g0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28800a = a.f28802a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f28801b = "https://www.tp-link.com/en/support/faq/2951/";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/repository/g0$a;", "", "", "b", "Ljava/lang/String;", "RANDOM_MAC_FAQ_URL", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28802a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28803b = "https://www.tp-link.com/en/support/faq/2951/";

        private a() {
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        @NotNull
        @Deprecated
        public static z<Boolean> a(@NotNull g0 g0Var) {
            return g0.super.k1();
        }

        @NotNull
        @Deprecated
        public static z<Integer> b(@NotNull g0 g0Var) {
            return g0.super.f0();
        }

        @Deprecated
        public static void c(@NotNull g0 g0Var) {
            g0.super.b0();
        }

        @Deprecated
        public static void d(@NotNull g0 g0Var, int i10) {
            g0.super.U0(i10);
        }

        @NotNull
        @Deprecated
        public static String e(@NotNull g0 g0Var) {
            return g0.super.G();
        }

        @NotNull
        @Deprecated
        public static String f(@NotNull g0 g0Var) {
            return g0.super.j();
        }

        @Deprecated
        public static boolean g(@NotNull g0 g0Var) {
            return g0.super.q();
        }

        @Deprecated
        public static boolean h(@NotNull g0 g0Var) {
            return g0.super.A0();
        }

        @Deprecated
        public static boolean i(@NotNull g0 g0Var) {
            return g0.super.B();
        }

        @Deprecated
        public static boolean j(@NotNull g0 g0Var) {
            return g0.super.d1();
        }

        @Deprecated
        public static boolean k(@NotNull g0 g0Var) {
            return g0.super.C1();
        }

        @Deprecated
        public static boolean l(@NotNull g0 g0Var) {
            return g0.super.c1();
        }

        @Deprecated
        public static boolean m(@NotNull g0 g0Var) {
            return g0.super.p0();
        }

        @Deprecated
        public static boolean n(@NotNull g0 g0Var) {
            return g0.super.x1();
        }
    }

    @NotNull
    LiveData<Boolean> A();

    boolean A0() {
        return false;
    }

    boolean A1();

    boolean B() {
        return true;
    }

    boolean B0();

    boolean C1() {
        return false;
    }

    boolean D(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    @NotNull
    io.reactivex.a D1(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    boolean E0();

    boolean F(@NotNull String str);

    void F0();

    boolean F1();

    @NotNull
    String G() {
        return "https://www.tp-link.com/en/support/faq/2951/";
    }

    @NotNull
    List<com.tplink.apps.data.parentalcontrols.athome.model.a> J();

    boolean J0();

    @NotNull
    io.reactivex.a K0(@NotNull String str, @NotNull e eVar);

    boolean L();

    boolean L0(@NotNull Throwable th2);

    boolean M0();

    boolean N(@NotNull String str);

    int O();

    @NotNull
    z<String> O0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    boolean P();

    @NotNull
    io.reactivex.a P0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    @NotNull
    io.reactivex.a Q(@Nullable String str, boolean z10, @Nullable String str2);

    @Nullable
    String Q0(@Nullable String str);

    @NotNull
    LiveData<h> R0();

    @NotNull
    io.reactivex.a S0(@NotNull String str, @NotNull e eVar);

    @NotNull
    io.reactivex.a T(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    @NotNull
    io.reactivex.a T0(@NotNull String str, @NotNull String str2, @Nullable byte[] bArr);

    @NotNull
    io.reactivex.a U(@NotNull String str, @NotNull List<Integer> list);

    void U0(int i10) {
    }

    int W0();

    @NotNull
    LiveData<List<ProfileAppMetadata>> X();

    boolean X0();

    @NotNull
    io.reactivex.a Y(@NotNull String str, int i10);

    int Z();

    void a();

    @NotNull
    io.reactivex.a a1(@NotNull String str);

    boolean b();

    void b0() {
    }

    @Nullable
    String c();

    boolean c1() {
        return false;
    }

    boolean d();

    @NotNull
    io.reactivex.a d0(@NotNull String str, @NotNull List<String> list);

    boolean d1() {
        return f1();
    }

    @NotNull
    LiveData<List<ProfileAppMetadata>> e();

    boolean e1();

    @NotNull
    z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> f();

    @NotNull
    z<Integer> f0() {
        z<Integer> just = z.just(2);
        f0.o(just, "just(2)");
        return just;
    }

    boolean f1();

    boolean g();

    int g0();

    boolean h(@NotNull Throwable th2);

    @Nullable
    String i(@NotNull String str);

    void i0(@NotNull String str, @NotNull String str2);

    int i1();

    @NotNull
    String j() {
        return "";
    }

    boolean j0();

    @Nullable
    String j1(@Nullable String str);

    @NotNull
    LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> k();

    boolean k0();

    @NotNull
    z<Boolean> k1() {
        z<Boolean> just = z.just(Boolean.FALSE);
        f0.o(just, "just(false)");
        return just;
    }

    @NotNull
    io.reactivex.a l0(@Nullable String str, boolean z10);

    @NotNull
    io.reactivex.a m0(@NotNull String str, @NotNull List<String> list);

    int n1();

    boolean o0();

    boolean p();

    boolean p0() {
        return true;
    }

    boolean q() {
        return false;
    }

    boolean q0();

    boolean r1(@NotNull String str);

    @NotNull
    z<h> s(@NotNull String str);

    int s0(@Nullable String str);

    int t0();

    @NotNull
    z<?> v();

    @NotNull
    List<String> v0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    @NotNull
    List<String> w();

    void w0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    boolean x0();

    boolean x1() {
        return false;
    }

    boolean y();

    boolean y0();

    @Nullable
    com.tplink.apps.data.parentalcontrols.athome.model.a y1(@Nullable String str);

    boolean z();

    boolean z0();
}
