package q5;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.lan.ip.lanip.model.d;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.extensions.resource.k;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00110\u0010H\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00110\u0010H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lq5/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "a", "lanIpBean", "", "needRebootAfterSuccess", "Lio/reactivex/a;", "m", "x", "d", "Lcom/tplink/apps/data/lan/ip/lanip/model/d;", "k", "param", "y", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "e", "h", "", "u", "j", "v", "l", "w", "q", "i", "ip_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: q5.a$a  reason: collision with other inner class name */
    public static final class C0314a {
        @Nullable
        @Deprecated
        public static String a(@NotNull a aVar) {
            return a.super.j();
        }

        @Nullable
        @Deprecated
        public static String b(@NotNull a aVar) {
            return a.super.u();
        }

        @NotNull
        @Deprecated
        public static z<d> c(@NotNull a aVar) {
            return a.super.k();
        }

        @NotNull
        @Deprecated
        public static LiveData<k<d>> d(@NotNull a aVar) {
            return a.super.h();
        }

        @NotNull
        @Deprecated
        public static LiveData<k<e>> e(@NotNull a aVar) {
            return a.super.e();
        }

        @Deprecated
        public static boolean f(@NotNull a aVar) {
            return a.super.q();
        }

        @Deprecated
        public static boolean g(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean h(@NotNull a aVar) {
            return a.super.i();
        }

        @Deprecated
        public static boolean i(@NotNull a aVar) {
            return a.super.w();
        }

        @Deprecated
        public static boolean j(@NotNull a aVar) {
            return a.super.v();
        }

        @Deprecated
        public static boolean k(@NotNull a aVar) {
            return a.super.l();
        }

        @NotNull
        @Deprecated
        public static z<d> l(@NotNull a aVar, @NotNull d dVar) {
            f0.p(dVar, "param");
            return a.super.y(dVar);
        }
    }

    @NotNull
    z<e> a();

    boolean d() {
        return true;
    }

    @NotNull
    LiveData<k<e>> e() {
        return new androidx.lifecycle.f0();
    }

    @NotNull
    LiveData<k<d>> h() {
        return new androidx.lifecycle.f0();
    }

    boolean i() {
        return false;
    }

    @Nullable
    String j() {
        return null;
    }

    @NotNull
    z<d> k() {
        z<d> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    boolean l() {
        return false;
    }

    @NotNull
    io.reactivex.a m(@NotNull e eVar, boolean z10);

    boolean q() {
        return false;
    }

    @Nullable
    String u() {
        return null;
    }

    boolean v() {
        return false;
    }

    boolean w() {
        return false;
    }

    @Nullable
    e x();

    @NotNull
    z<d> y(@NotNull d dVar) {
        f0.p(dVar, "param");
        z<d> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }
}
