package com.tplink.apps.network.cloud.nbu.repo.isp;

import androidx.lifecycle.LiveData;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import com.tplink.nbu.bean.provider.IspContactInfoResult;
import com.tplink.nbu.bean.provider.IspPpTouFaqUrlResult;
import com.tplink.nbu.bean.provider.IspSpeedTestConfigResult;
import com.tplink.nbu.bean.provider.LoginResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t0\bH&J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\tH&J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H&J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\tH&J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\u001c\u001a\u00020\u0005H&J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000f2\u0006\u0010\u001c\u001a\u00020\u0005H&J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000f2\u0006\u0010\u001c\u001a\u00020\u0005H&¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/isp/o;", "", "", "d2", "a", "", "networkId", "w1", "Landroidx/lifecycle/LiveData;", "", "C", "", "throwable", "Lkotlin/d1;", "a2", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/provider/LoginResult;", "Q", "Lcom/tplink/nbu/bean/provider/DeviceBindBean;", "allDeviceMap", "Lcom/tplink/nbu/bean/provider/DeviceBindResult;", "i", "", "deviceIdList", "Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;", "c2", "bindDeviceMap", "k0", "deviceId", "Lio/reactivex/a;", "U1", "Lcom/tplink/nbu/bean/provider/IspContactInfoResult;", "O", "Lcom/tplink/nbu/bean/provider/IspPpTouFaqUrlResult;", "n", "Lcom/tplink/nbu/bean/provider/IspSpeedTestConfigResult;", "s0", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface o {
    @NotNull
    LiveData<Map<String, String>> C();

    @NotNull
    z<IspContactInfoResult> O(@NotNull String str);

    @NotNull
    z<LoginResult> Q();

    @NotNull
    a U1(@NotNull String str, @NotNull String str2);

    boolean a();

    void a2(@Nullable Throwable th2);

    @NotNull
    z<DeviceBindStatusResult> c2(@NotNull List<String> list);

    boolean d2();

    @NotNull
    z<DeviceBindResult> i(@NotNull Map<String, ? extends DeviceBindBean> map);

    @NotNull
    z<DeviceBindResult> k0(@NotNull Map<String, ? extends DeviceBindBean> map, @NotNull Map<String, ? extends DeviceBindBean> map2);

    @NotNull
    z<IspPpTouFaqUrlResult> n(@NotNull String str);

    @NotNull
    z<IspSpeedTestConfigResult> s0(@NotNull String str);

    @Nullable
    String w1(@NotNull String str);
}
