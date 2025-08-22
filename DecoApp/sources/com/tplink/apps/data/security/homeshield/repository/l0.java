package com.tplink.apps.data.security.homeshield.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import com.tplink.apps.data.security.homeshield.model.AntivirusSettings;
import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.j;
import com.tplink.apps.data.security.homeshield.model.l;
import com.tplink.apps.data.security.homeshield.model.m;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 X2\u00020\u0001:\u0001XJ\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0002H&J\b\u0010\u0012\u001a\u00020\u0002H&J\b\u0010\u0013\u001a\u00020\u0002H&J\b\u0010\u0014\u001a\u00020\u0002H&J\b\u0010\u0015\u001a\u00020\u0002H&J\b\u0010\u0016\u001a\u00020\u0002H&J\b\u0010\u0017\u001a\u00020\u0002H&J\b\u0010\u0018\u001a\u00020\u0002H&J\b\u0010\u0019\u001a\u00020\u0002H\u0016J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0002H&J\b\u0010\u001d\u001a\u00020\u0002H&J\b\u0010\u001e\u001a\u00020\u0002H&J\b\u0010\u001f\u001a\u00020\rH&J\b\u0010 \u001a\u00020\rH&J\b\u0010!\u001a\u00020\rH&J\b\u0010\"\u001a\u00020\u0002H&J\b\u0010#\u001a\u00020\u0002H&J\b\u0010$\u001a\u00020\u0002H&J\b\u0010%\u001a\u00020\rH&J\b\u0010&\u001a\u00020\rH&J\b\u0010'\u001a\u00020\rH&J\b\u0010(\u001a\u00020\u0002H&J\b\u0010*\u001a\u00020)H&J\u0010\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0+H&J\n\u0010.\u001a\u0004\u0018\u00010-H&J\u0010\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0+H&J\u0010\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020+H&J\u0010\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020+H&J\u0010\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020+H&J\u0010\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040+H&J\u0010\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060+H&J\u0010\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060+H&J\u0010\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0+H&J\u0010\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0+H&J\u0010\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0+H&J\u0010\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020+H&J\u0012\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030>0=H&J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020@0>H&J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020B0>H&J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u0002040>H&J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u0002040>H&J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020G0>2\u0006\u0010F\u001a\u00020\u0002H&J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u0002060>H&J\b\u0010K\u001a\u00020JH&J\u000e\u0010L\u001a\b\u0012\u0004\u0012\u0002060>H&J\b\u0010M\u001a\u00020JH&J\u0018\u0010Q\u001a\u00020J2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u0002H&J \u0010U\u001a\u00020J2\u0006\u0010R\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u0002H&J\u0010\u0010W\u001a\u00020J2\u0006\u0010V\u001a\u00020\u0002H&J\b\u0010X\u001a\u00020\u000fH\u0016J\b\u0010Y\u001a\u00020JH&J\u000e\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020>H&J\u0016\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020>2\u0006\u0010[\u001a\u00020\u000fH&J\n\u0010^\u001a\u0004\u0018\u00010]H\u0016¨\u0006_À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/l0;", "", "", "e", "k0", "b", "d", "I", "i", "h", "h0", "accepted", "autoClose", "Lkotlin/d1;", "U", "", "c0", "T", "b0", "j0", "n0", "o", "c", "i0", "f", "q0", "C", "K", "H", "v", "m0", "p0", "r0", "a0", "F", "v0", "s", "l0", "P", "L", "w0", "", "m", "Landroidx/lifecycle/LiveData;", "B", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "N", "g", "u", "g0", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "A", "Lcom/tplink/apps/data/security/homeshield/model/e;", "D", "Lcom/tplink/apps/data/security/homeshield/model/l;", "p", "E", "Q", "n", "w", "O", "", "Lio/reactivex/z;", "r", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "V", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;", "S", "t0", "s0", "isIntrusion", "Lcom/tplink/apps/data/security/homeshield/model/m;", "e0", "J", "Lio/reactivex/a;", "l", "Y", "q", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSecurityType;", "type", "isEnable", "k", "webProtection", "intrusionPrevention", "iotPrevention", "G", "enable", "d0", "a", "j", "Z", "deviceId", "x", "Lcom/tplink/apps/data/security/homeshield/model/j;", "t", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface l0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29147a = a.f29149a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f29148b = "https://www.tp-link.com/en/support/faq/3293/";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/l0$a;", "", "", "b", "Ljava/lang/String;", "SUBSCRIPTION_FAQ_URL", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29149a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29150b = "https://www.tp-link.com/en/support/faq/3293/";

        private a() {
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        @Nullable
        @Deprecated
        public static j a(@NotNull l0 l0Var) {
            return l0.super.t();
        }

        @NotNull
        @Deprecated
        public static String b(@NotNull l0 l0Var) {
            return l0.super.c0();
        }

        @NotNull
        @Deprecated
        public static String c(@NotNull l0 l0Var) {
            return l0.super.a();
        }

        @Deprecated
        public static boolean d(@NotNull l0 l0Var) {
            return l0.super.q0();
        }

        @Deprecated
        public static boolean e(@NotNull l0 l0Var) {
            return l0.super.h0();
        }

        @Deprecated
        public static boolean f(@NotNull l0 l0Var) {
            return l0.super.h();
        }

        @Deprecated
        public static boolean g(@NotNull l0 l0Var) {
            return l0.super.i();
        }

        @Deprecated
        public static boolean h(@NotNull l0 l0Var) {
            return l0.super.C();
        }

        @Deprecated
        public static boolean i(@NotNull l0 l0Var) {
            return l0.super.K();
        }
    }

    @NotNull
    LiveData<AntivirusDetail> A();

    @NotNull
    LiveData<Integer> B();

    boolean C() {
        return true;
    }

    @NotNull
    LiveData<e> D();

    @NotNull
    LiveData<l> E();

    boolean F();

    @NotNull
    io.reactivex.a G(boolean z10, boolean z11, boolean z12);

    boolean H();

    boolean I();

    @NotNull
    z<l> J();

    boolean K() {
        return true;
    }

    void L();

    @Nullable
    AntivirusModel N();

    @NotNull
    LiveData<Boolean> O();

    void P();

    @NotNull
    LiveData<Integer> Q();

    @NotNull
    z<AntivirusSettings> S();

    boolean T();

    void U(boolean z10, boolean z11);

    @NotNull
    z<AntivirusSeparateSettings> V();

    @NotNull
    z<l> Y();

    @NotNull
    z<Boolean> Z();

    @NotNull
    String a() {
        return "https://www.tp-link.com/en/support/faq/3293/";
    }

    void a0();

    boolean b();

    boolean b0();

    boolean c();

    @NotNull
    String c0() {
        return "";
    }

    boolean d();

    @NotNull
    io.reactivex.a d0(boolean z10);

    boolean e();

    @NotNull
    z<m> e0(boolean z10);

    boolean f();

    @NotNull
    LiveData<AntivirusModel> g();

    @NotNull
    LiveData<Boolean> g0();

    boolean h() {
        return false;
    }

    boolean h0() {
        return false;
    }

    boolean i() {
        return false;
    }

    boolean i0();

    @NotNull
    io.reactivex.a j();

    boolean j0();

    @NotNull
    io.reactivex.a k(@NotNull AntivirusSecurityType antivirusSecurityType, boolean z10);

    boolean k0();

    @NotNull
    io.reactivex.a l();

    void l0();

    int m();

    boolean m0();

    @NotNull
    LiveData<String> n();

    boolean n0();

    boolean o();

    @NotNull
    LiveData<l> p();

    void p0();

    @NotNull
    io.reactivex.a q();

    boolean q0() {
        return false;
    }

    @NotNull
    List<z<?>> r();

    void r0();

    boolean s();

    @NotNull
    z<e> s0();

    @Nullable
    j t() {
        return null;
    }

    @NotNull
    z<e> t0();

    @NotNull
    LiveData<Boolean> u();

    boolean v();

    boolean v0();

    @NotNull
    LiveData<Integer> w();

    boolean w0();

    @NotNull
    z<Boolean> x(@NotNull String str);
}
