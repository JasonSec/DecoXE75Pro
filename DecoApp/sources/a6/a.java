package a6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.data.nat.portforwarding.model.b;
import com.tplink.apps.data.nat.portforwarding.model.c;
import com.tplink.apps.data.nat.portforwarding.model.d;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\f\u001a\u00020\u000bH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H&J\b\u0010\u0017\u001a\u00020\u0002H\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"La6/a;", "", "", "d", "Lio/reactivex/z;", "Lcom/tplink/apps/data/nat/portforwarding/model/b;", "b", "Lcom/tplink/apps/data/nat/portforwarding/model/c;", "h", "Landroidx/lifecycle/LiveData;", "k", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "portForwardingInfo", "Lcom/tplink/apps/data/nat/portforwarding/model/d;", "g", "l", "", "portForwardingId", "Lio/reactivex/a;", "i", "", "Lcom/tplink/apps/data/nat/portforwarding/model/a;", "a", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: a6.a$a  reason: collision with other inner class name */
    public static final class C0253a {
        @Deprecated
        public static boolean a(@NotNull a aVar) {
            return a.super.j();
        }

        @Deprecated
        public static boolean b(@NotNull a aVar) {
            return a.super.d();
        }
    }

    @NotNull
    List<com.tplink.apps.data.nat.portforwarding.model.a> a();

    @NotNull
    z<b> b();

    boolean d() {
        return false;
    }

    @NotNull
    z<d> g(@NotNull PortForwardingInfo portForwardingInfo);

    @NotNull
    z<c> h();

    @NotNull
    io.reactivex.a i(@NotNull String str);

    boolean j() {
        return false;
    }

    @NotNull
    LiveData<c> k();

    @NotNull
    z<d> l(@NotNull PortForwardingInfo portForwardingInfo);
}
