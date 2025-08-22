package k5;

import androidx.lifecycle.LiveData;
import c5.b;
import c5.e;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.d;
import com.tplink.apps.extensions.resource.k;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\nH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\r\u001a\u00020\fH&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\r\u001a\u00020\fH&J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nH&J\u0016\u0010\u0015\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0016\u0010\u0016\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0016\u0010\u0017\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n2\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\nH&J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\b\u0010\u001e\u001a\u00020\u0013H&J\u0014\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001fH&J\u001a\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#H&J\u0014\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060&H&J\u0014\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0&H&J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\n2\u0006\u0010-\u001a\u00020,H&J\u0010\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020,H&J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020,0\nH&J\u0010\u00105\u001a\u0002042\u0006\u00103\u001a\u00020,H&J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020)0&H&J\b\u00107\u001a\u000204H&J\u0018\u0010:\u001a\u0002042\u0006\u00108\u001a\u00020 2\u0006\u00109\u001a\u00020 H&¨\u0006;À\u0006\u0003"}, d2 = {"Lk5/a;", "", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "iotClientBean", "Lio/reactivex/a;", "x", "", "iotDeviceList", "p", "C", "Lio/reactivex/z;", "g", "Lc5/e;", "params", "Lc5/b;", "u", "Lc5/d;", "w", "A", "Le5/a;", "e", "h", "a", "r", "c", "B", "Lcom/tplink/apps/data/iot/client/model/d;", "i", "q", "o", "l", "", "", "z", "iotClientId", "Lcom/tplink/apps/data/iot/client/model/EnumIotModuleType;", "module", "b", "Landroidx/lifecycle/LiveData;", "j", "Lcom/tplink/apps/extensions/resource/k;", "", "f", "m", "", "iotNodeId", "Lh5/a;", "v", "nodeId", "d", "n", "time", "Lkotlin/d1;", "y", "t", "k", "clientId", "spaceId", "s", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    io.reactivex.a A(@NotNull e eVar);

    @NotNull
    z<List<IotClientBean>> B(@NotNull IotClientBean iotClientBean);

    @NotNull
    io.reactivex.a C(@NotNull List<? extends IotClientBean> list);

    @NotNull
    io.reactivex.a a(@NotNull List<? extends IotClientBean> list);

    @Nullable
    IotClientBean b(@NotNull String str, @NotNull EnumIotModuleType enumIotModuleType);

    @NotNull
    io.reactivex.a c(@NotNull IotClientBean iotClientBean);

    long d(long j10);

    @NotNull
    z<e5.a> e();

    @NotNull
    LiveData<k<Boolean>> f();

    @NotNull
    z<List<IotClientBean>> g();

    @NotNull
    io.reactivex.a h(@NotNull List<? extends IotClientBean> list);

    @NotNull
    z<d> i();

    @NotNull
    LiveData<List<IotClientBean>> j();

    void k();

    @NotNull
    e5.a l();

    @NotNull
    List<IotClientBean> m();

    @NotNull
    z<Long> n();

    @NotNull
    List<IotClientBean> o();

    @NotNull
    io.reactivex.a p(@NotNull List<? extends IotClientBean> list);

    @NotNull
    List<IotClientBean> q();

    @NotNull
    io.reactivex.a r(@NotNull List<? extends IotClientBean> list);

    void s(@NotNull String str, @NotNull String str2);

    @NotNull
    LiveData<Boolean> t();

    @NotNull
    z<b> u(@NotNull e eVar);

    @NotNull
    z<h5.a> v(long j10);

    @NotNull
    z<c5.d> w(@NotNull e eVar);

    @NotNull
    io.reactivex.a x(@NotNull IotClientBean iotClientBean);

    void y(long j10);

    @NotNull
    Map<String, IotClientBean> z();
}
