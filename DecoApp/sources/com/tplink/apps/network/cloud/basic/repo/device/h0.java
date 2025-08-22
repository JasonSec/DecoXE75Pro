package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserListResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J.\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\t0\b0\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u001e\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&J(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&J\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\"\u0010\u001e\u001a\u00020\u00172\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\"\u0010\u001f\u001a\u00020\u00172\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010!\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010#\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\"\u001a\u00020\u0003H&J\u001c\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$H&J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010'\u001a\u00020$H&J\"\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0003H&J&\u0010-\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J&\u0010.\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\u001c\u00100\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0003H&J\u0018\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u00101\u001a\u0004\u0018\u00010\u0003H&J&\u00105\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u00104\u001a\u0004\u0018\u00010\u0003H&¨\u00066À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/h0;", "", "", "", "supportDeviceTypes", "Lio/reactivex/z;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "y0", "Lcom/tplink/apps/extensions/resource/k;", "", "c1", "deviceId", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceUserListResult;", "I", "Lcom/tplink/cloud/bean/device/params/DeviceListPageParams;", "params", "Lcom/tplink/cloud/bean/device/result/DeviceListPageResult;", "h1", "deviceIdList", "cloudUserName", "Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;", "s1", "Lio/reactivex/a;", "o", "Lcom/tplink/cloud/bean/device/result/DeviceUnbindFeatureResult;", "t0", "Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;", "X1", "userAccount", "b0", "o0", "url", "U", "dstDeviceId", "A", "", "isDeviceOwner", "l0", "isFirmwareUpgrade", "G1", "deviceID", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "W", "ownerAccount", "R1", "z0", "cloudUsername", "e2", "token", "j1", "deviceUrl", "alias", "v1", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface h0 {
    @NotNull
    a A(@Nullable String str, @NotNull String str2);

    @NotNull
    List<String> G1(boolean z10);

    @NotNull
    z<CloudResult<DeviceUserListResult>> I(@Nullable String str);

    @NotNull
    a R1(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    a U(@Nullable String str, @Nullable String str2);

    @NotNull
    z<DeviceInfoResult> W(@Nullable String str, @Nullable String str2);

    @NotNull
    z<DeviceOwnerInfoResult> X1(@Nullable String str);

    @NotNull
    a b0(@Nullable List<String> list, @Nullable String str);

    @NotNull
    z<k<Map<String, TCGenericDevice>>> c1(@NotNull List<String> list);

    @NotNull
    a e2(@Nullable String str, @Nullable String str2);

    @NotNull
    z<DeviceListPageResult> h1(@Nullable DeviceListPageParams deviceListPageParams);

    @NotNull
    z<String> j1(@Nullable String str);

    @NotNull
    z<?> l0(@NotNull String str, boolean z10);

    @NotNull
    a o(@Nullable List<String> list);

    @NotNull
    a o0(@Nullable List<String> list, @Nullable String str);

    @NotNull
    z<DeviceFeatureResult> s1(@Nullable List<String> list, @Nullable String str);

    @NotNull
    z<DeviceUnbindFeatureResult> t0(@Nullable List<String> list);

    @NotNull
    a v1(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    z<List<TCGenericDevice>> y0(@NotNull List<String> list);

    @NotNull
    a z0(@Nullable String str, @Nullable String str2, @Nullable String str3);
}
