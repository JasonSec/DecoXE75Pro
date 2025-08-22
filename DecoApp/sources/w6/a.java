package w6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&J7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0011\u001a\u00020\u0010H\u0016J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\u0018\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016J\b\u0010)\u001a\u00020\u0010H\u0016J\b\u0010*\u001a\u00020\u0002H\u0016J\b\u0010+\u001a\u00020\u0010H\u0016J\b\u0010,\u001a\u00020\u0002H\u0016¨\u0006-À\u0006\u0003"}, d2 = {"Lw6/a;", "", "", "periodMode", "", "startDate", "endDate", "Lio/reactivex/z;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "b", "(Ljava/lang/String;JLjava/lang/Long;)Lio/reactivex/z;", "n", "clientMac", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "e", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;)Lio/reactivex/z;", "", "g", "mac", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "a", "y", "enable", "Lio/reactivex/a;", "c", "Landroidx/lifecycle/LiveData;", "I", "m", "", "A", "time", "Lkotlin/d1;", "q", "p", "s", "l", "d", "clientBean", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "appCategoryBean", "E", "j", "i", "L", "k", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: w6.a$a  reason: collision with other inner class name */
    public static final class C0323a {
        @Deprecated
        public static int a(@NotNull a aVar) {
            return a.super.A();
        }

        @NotNull
        @Deprecated
        public static z<DetailTrafficUsageBean> b(@NotNull a aVar, @NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
            f0.p(str, "periodMode");
            f0.p(str2, "mac");
            return a.super.a(str, j10, l10, str2);
        }

        @NotNull
        @Deprecated
        public static z<TrafficUsageClientBean> c(@NotNull a aVar, @NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
            f0.p(str, "periodMode");
            f0.p(str2, "clientMac");
            return a.super.e(str, j10, l10, str2);
        }

        @NotNull
        @Deprecated
        public static String d(@NotNull a aVar) {
            return a.super.i();
        }

        @NotNull
        @Deprecated
        public static z<Boolean> e(@NotNull a aVar) {
            return a.super.y();
        }

        @NotNull
        @Deprecated
        public static LiveData<Boolean> f(@NotNull a aVar) {
            return a.super.I();
        }

        @NotNull
        @Deprecated
        public static String g(@NotNull a aVar) {
            return a.super.k();
        }

        @NotNull
        @Deprecated
        public static String h(@NotNull a aVar) {
            return a.super.m();
        }

        @Deprecated
        public static long i(@NotNull a aVar) {
            return a.super.p();
        }

        @Deprecated
        public static boolean j(@NotNull a aVar) {
            return a.super.l();
        }

        @Deprecated
        public static boolean k(@NotNull a aVar) {
            return a.super.d();
        }

        @Deprecated
        public static boolean l(@NotNull a aVar) {
            return a.super.s();
        }

        @Deprecated
        public static boolean m(@NotNull a aVar, @NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean) {
            f0.p(trafficUsageClientBean, "clientBean");
            f0.p(trafficUsageAppCategoryBean, "appCategoryBean");
            return a.super.E(trafficUsageClientBean, trafficUsageAppCategoryBean);
        }

        @Deprecated
        public static boolean n(@NotNull a aVar) {
            return a.super.L();
        }

        @Deprecated
        public static boolean o(@NotNull a aVar) {
            return a.super.j();
        }

        @Deprecated
        public static boolean p(@NotNull a aVar) {
            return a.super.g();
        }

        @Deprecated
        public static void q(@NotNull a aVar, long j10) {
            a.super.q(j10);
        }

        @NotNull
        @Deprecated
        public static io.reactivex.a r(@NotNull a aVar, boolean z10) {
            return a.super.c(z10);
        }
    }

    int A() {
        return 0;
    }

    boolean E(@NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean) {
        f0.p(trafficUsageClientBean, "clientBean");
        f0.p(trafficUsageAppCategoryBean, "appCategoryBean");
        return false;
    }

    @NotNull
    LiveData<Boolean> I() {
        return new androidx.lifecycle.f0(Boolean.FALSE);
    }

    boolean L() {
        return false;
    }

    @NotNull
    z<DetailTrafficUsageBean> a(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
        f0.p(str, "periodMode");
        f0.p(str2, "mac");
        z<DetailTrafficUsageBean> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    z<TrafficUsageBean> b(@NotNull String str, long j10, @Nullable Long l10);

    @NotNull
    io.reactivex.a c(boolean z10) {
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    boolean d() {
        return false;
    }

    @NotNull
    z<TrafficUsageClientBean> e(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
        f0.p(str, "periodMode");
        f0.p(str2, "clientMac");
        z<TrafficUsageClientBean> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    boolean g() {
        return false;
    }

    @NotNull
    String i() {
        return "";
    }

    boolean j() {
        return false;
    }

    @NotNull
    String k() {
        return "";
    }

    boolean l() {
        return false;
    }

    @NotNull
    String m() {
        return "";
    }

    @NotNull
    z<Long> n();

    long p() {
        return 0;
    }

    void q(long j10) {
    }

    boolean s() {
        return false;
    }

    @NotNull
    z<Boolean> y() {
        z<Boolean> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }
}
