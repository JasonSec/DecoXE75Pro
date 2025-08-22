package p5;

import com.tplink.apps.data.lan.ip.dhcp.model.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\bH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H&J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lp5/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "l", "dhcpBean", "", "B", "", "c", "Lcom/tplink/apps/data/lan/ip/dhcp/model/b;", "a", "u", "C", "m", "z", "q", "h", "A", "o", "k", "e", "v", "p", "ip_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: p5.a$a  reason: collision with other inner class name */
    public static final class C0312a {
        @Deprecated
        public static int a(@NotNull a aVar) {
            return a.super.q();
        }

        @Deprecated
        public static boolean b(@NotNull a aVar) {
            return a.super.p();
        }

        @NotNull
        @Deprecated
        public static z<Boolean> c(@NotNull a aVar) {
            return a.super.k();
        }

        @Deprecated
        public static boolean d(@NotNull a aVar) {
            return a.super.o();
        }

        @Deprecated
        public static boolean e(@NotNull a aVar) {
            return a.super.v();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.h();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.A();
        }

        @Deprecated
        public static boolean h(@NotNull a aVar) {
            return a.super.u();
        }

        @Deprecated
        public static boolean i(@NotNull a aVar) {
            return a.super.z();
        }

        @Deprecated
        public static boolean j(@NotNull a aVar) {
            return a.super.m();
        }

        @Deprecated
        public static boolean k(@NotNull a aVar) {
            return a.super.C();
        }

        @Deprecated
        public static boolean l(@NotNull a aVar) {
            return a.super.e();
        }
    }

    boolean A() {
        return true;
    }

    @NotNull
    z<Integer> B(@NotNull com.tplink.apps.data.lan.ip.dhcp.model.a aVar);

    boolean C() {
        return true;
    }

    @NotNull
    z<b> a();

    boolean c();

    boolean e() {
        return true;
    }

    boolean h() {
        return true;
    }

    @NotNull
    z<Boolean> k() {
        z<Boolean> just = z.just(Boolean.FALSE);
        f0.o(just, "just(false)");
        return just;
    }

    @NotNull
    z<com.tplink.apps.data.lan.ip.dhcp.model.a> l();

    boolean m() {
        return true;
    }

    boolean o() {
        return true;
    }

    boolean p() {
        return false;
    }

    int q() {
        return 2880;
    }

    boolean u() {
        return true;
    }

    boolean v() {
        return false;
    }

    boolean z() {
        return false;
    }
}
