package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J \u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00020\t0\u0005H&J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0013\u001a\u00020\nH&J\b\u0010\u0014\u001a\u00020\u000fH&J\b\u0010\u0015\u001a\u00020\u000fH&J\u0016\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H&J\u0016\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H&J\u0016\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0016¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/tss/repository/c;", "Lcom/tplink/apps/data/tss/repository/g;", "", "Lcom/tplink/cloud/bean/device/params/DeviceTSSV2ProvisioneeNotifyParams;", "params", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2NotifyListResult;", "a", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "n", "mac", "systemMode", "", "gateway", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "C", "g", "y", "B", "", "tssDeviceList", "A", "i", "", "D", "d", "tss_release"}, k = 1, mv = {1, 7, 1})
public interface c extends g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static int a(@NotNull c cVar, @NotNull List<TssDeviceBean> list) {
            f0.p(list, "tssDeviceList");
            return c.super.D(list);
        }

        @Deprecated
        public static boolean b(@NotNull c cVar) {
            return c.super.d();
        }

        @Deprecated
        public static boolean c(@NotNull c cVar) {
            return c.super.r();
        }

        @Deprecated
        public static void d(@NotNull c cVar) {
            c.super.o();
        }
    }

    boolean A(@NotNull List<TssDeviceBean> list);

    boolean B();

    @NotNull
    List<TssNetworkBean> C(@NotNull String str, @NotNull String str2, boolean z10);

    int D(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        if (list.isEmpty()) {
            return 0;
        }
        return list.get(0).getDeviceImageRes();
    }

    @NotNull
    z<CloudResult<DeviceTSSV2NotifyListResult>> a(@NotNull List<DeviceTSSV2ProvisioneeNotifyParams> list);

    boolean d() {
        return false;
    }

    @NotNull
    String g();

    boolean i(@NotNull List<TssDeviceBean> list);

    @NotNull
    z<Map<String, List<TssDeviceBean>>> n();

    boolean y();
}
