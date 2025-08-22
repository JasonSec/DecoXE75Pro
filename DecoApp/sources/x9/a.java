package x9;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\u0018\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "a", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "b", "", "tssDeviceList", "", "c", "tss_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final TssResourceBean a(@NotNull TssDeviceBean tssDeviceBean) {
        f0.p(tssDeviceBean, "<this>");
        return new TssResourceBean(tssDeviceBean.getBrandType(), tssDeviceBean.getDeviceType(), tssDeviceBean.getDeviceModel(), tssDeviceBean.getDeviceHwVer(), tssDeviceBean.getCountryCode(), tssDeviceBean.getShellColor(), tssDeviceBean.getDeviceImageRes());
    }

    @NotNull
    public static final TssResourceBean b(@NotNull TssNetworkBean tssNetworkBean) {
        f0.p(tssNetworkBean, "<this>");
        return new TssResourceBean(tssNetworkBean.getBrandType(), tssNetworkBean.getDeviceType(), tssNetworkBean.getDeviceModel(), tssNetworkBean.getDeviceHwVer(), tssNetworkBean.getCountryCode(), (String) null, tssNetworkBean.getDeviceImageRes(), 32, (u) null);
    }

    public static final boolean c(@Nullable List<TssDeviceBean> list) {
        Collection collection = list;
        return !(collection == null || collection.isEmpty()) && list.get(0) != null;
    }
}
