package z5;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo;
import com.tplink.apps.extensions.resource.k;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H&J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u0005H&J\u0016\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H&J\u0014\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u0002H&J\u001a\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u00060\u0005H&J\b\u0010\u001c\u001a\u00020\bH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lz5/a;", "", "Lio/reactivex/z;", "Ly5/a;", "k", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "d", "", "enable", "Lio/reactivex/a;", "f", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingListInfo;", "j", "a", "", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "addClientList", "m", "", "key", "e", "oldItem", "newItem", "l", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;", "h", "g", "c", "Ls5/b;", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: z5.a$a  reason: collision with other inner class name */
    public static final class C0326a {
        @Deprecated
        public static boolean a(@NotNull a aVar) {
            return a.super.c();
        }
    }

    @NotNull
    LiveData<k<IpMacBindingListInfo>> a();

    @NotNull
    z<b> b();

    boolean c() {
        return false;
    }

    @NotNull
    LiveData<k<y5.a>> d();

    @NotNull
    io.reactivex.a e(@NotNull String str);

    @NotNull
    io.reactivex.a f(boolean z10);

    @NotNull
    LiveData<k<List<IpMacBindingClient>>> g();

    @NotNull
    z<List<IpMacBindingClient>> h();

    @NotNull
    z<IpMacBindingListInfo> j();

    @NotNull
    z<y5.a> k();

    @NotNull
    io.reactivex.a l(@NotNull IpMacBindingItem ipMacBindingItem, @NotNull IpMacBindingItem ipMacBindingItem2);

    @NotNull
    io.reactivex.a m(@NotNull List<IpMacBindingItem> list);
}
