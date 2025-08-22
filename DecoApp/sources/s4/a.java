package s4;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H&J\b\u0010\u0015\u001a\u00020\u0012H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\b\u0010\u0019\u001a\u00020\u0018H&J\b\u0010\u001a\u001a\u00020\u0018H&J\b\u0010\u001b\u001a\u00020\u0012H&J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002H&J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0012H&J\b\u0010 \u001a\u00020\u0012H\u0016¨\u0006!À\u0006\u0003"}, d2 = {"Ls4/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/ecomode/general/model/a;", "b", "Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "d", "Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;", "s", "params", "Lio/reactivex/a;", "n", "k", "t", "Landroidx/lifecycle/LiveData;", "q", "", "e", "", "c", "o", "g", "p", "f", "", "j", "r", "l", "m", "isShow", "Lkotlin/d1;", "h", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: s4.a$a  reason: collision with other inner class name */
    public static final class C0316a {
        @Deprecated
        public static boolean a(@NotNull a aVar) {
            return a.super.a();
        }
    }

    boolean a() {
        return false;
    }

    @NotNull
    z<com.tplink.apps.data.ecomode.general.model.a> b();

    boolean c();

    @NotNull
    z<WifiScheduleBean> d();

    @NotNull
    LiveData<String> e();

    @NotNull
    LiveData<WifiScheduleBean> f();

    boolean g();

    void h(boolean z10);

    int j();

    @NotNull
    io.reactivex.a k(@NotNull WifiScheduleBean wifiScheduleBean);

    boolean l();

    @NotNull
    z<Boolean> m();

    @NotNull
    io.reactivex.a n(@NotNull com.tplink.apps.data.ecomode.general.model.a aVar);

    boolean o();

    @NotNull
    LiveData<LedControlBean> p();

    @NotNull
    LiveData<com.tplink.apps.data.ecomode.general.model.a> q();

    int r();

    @NotNull
    z<LedControlBean> s();

    @NotNull
    io.reactivex.a t(@NotNull LedControlBean ledControlBean);
}
