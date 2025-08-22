package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J[\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010 \u001a\u0004\u0018\u00010\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006*"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReDataBean;", "", "deviceId", "", "mac", "nickname", "customNickname", "deviceModel", "isGatewaySupport", "", "extraInfo", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReExtraInfoBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReExtraInfoBean;)V", "getCustomNickname", "()Ljava/lang/String;", "getDeviceId", "getDeviceModel", "getExtraInfo", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReExtraInfoBean;", "()Z", "getMac", "getNickname", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "getAlias", "hashCode", "", "toDeviceFeature", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureBean;", "ownerDeviceFeature", "toDeviceInfo", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "ownerDeviceInfo", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DeviceFeatureReDataBean {
    @SerializedName("custom_nickname")
    @Nullable
    private final String customNickname;
    @SerializedName("device_id")
    @Nullable
    private final String deviceId;
    @SerializedName("device_model")
    @Nullable
    private final String deviceModel;
    @SerializedName("extra_info")
    @Nullable
    private final DeviceFeatureReExtraInfoBean extraInfo;
    @SerializedName("set_gateway_support")
    private final boolean isGatewaySupport;
    @Nullable
    private final String mac;
    @Nullable
    private final String nickname;

    @JvmOverloads
    public DeviceFeatureReDataBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (DeviceFeatureReExtraInfoBean) null, 127, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (DeviceFeatureReExtraInfoBean) null, 126, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (DeviceFeatureReExtraInfoBean) null, 124, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (DeviceFeatureReExtraInfoBean) null, 120, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (DeviceFeatureReExtraInfoBean) null, 112, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (DeviceFeatureReExtraInfoBean) null, 96, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (DeviceFeatureReExtraInfoBean) null, 64, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureReDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean) {
        this.deviceId = str;
        this.mac = str2;
        this.nickname = str3;
        this.customNickname = str4;
        this.deviceModel = str5;
        this.isGatewaySupport = z10;
        this.extraInfo = deviceFeatureReExtraInfoBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DeviceFeatureReDataBean(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12, com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReExtraInfoBean r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x0029
            r12 = 0
        L_0x0029:
            r5 = r12
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0030
            r14 = r0
            goto L_0x0031
        L_0x0030:
            r14 = r13
        L_0x0031:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReExtraInfoBean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ DeviceFeatureReDataBean copy$default(DeviceFeatureReDataBean deviceFeatureReDataBean, String str, String str2, String str3, String str4, String str5, boolean z10, DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceFeatureReDataBean.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = deviceFeatureReDataBean.mac;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = deviceFeatureReDataBean.nickname;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = deviceFeatureReDataBean.customNickname;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = deviceFeatureReDataBean.deviceModel;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            z10 = deviceFeatureReDataBean.isGatewaySupport;
        }
        boolean z11 = z10;
        if ((i10 & 64) != 0) {
            deviceFeatureReExtraInfoBean = deviceFeatureReDataBean.extraInfo;
        }
        return deviceFeatureReDataBean.copy(str, str6, str7, str8, str9, z11, deviceFeatureReExtraInfoBean);
    }

    @Nullable
    public final String component1() {
        return this.deviceId;
    }

    @Nullable
    public final String component2() {
        return this.mac;
    }

    @Nullable
    public final String component3() {
        return this.nickname;
    }

    @Nullable
    public final String component4() {
        return this.customNickname;
    }

    @Nullable
    public final String component5() {
        return this.deviceModel;
    }

    public final boolean component6() {
        return this.isGatewaySupport;
    }

    @Nullable
    public final DeviceFeatureReExtraInfoBean component7() {
        return this.extraInfo;
    }

    @NotNull
    public final DeviceFeatureReDataBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean) {
        return new DeviceFeatureReDataBean(str, str2, str3, str4, str5, z10, deviceFeatureReExtraInfoBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureReDataBean)) {
            return false;
        }
        DeviceFeatureReDataBean deviceFeatureReDataBean = (DeviceFeatureReDataBean) obj;
        return f0.g(this.deviceId, deviceFeatureReDataBean.deviceId) && f0.g(this.mac, deviceFeatureReDataBean.mac) && f0.g(this.nickname, deviceFeatureReDataBean.nickname) && f0.g(this.customNickname, deviceFeatureReDataBean.customNickname) && f0.g(this.deviceModel, deviceFeatureReDataBean.deviceModel) && this.isGatewaySupport == deviceFeatureReDataBean.isGatewaySupport && f0.g(this.extraInfo, deviceFeatureReDataBean.extraInfo);
    }

    @Nullable
    public final String getAlias() {
        String str = this.nickname;
        return (str == null || f0.g(str, "custom")) ? this.customNickname : this.nickname;
    }

    @Nullable
    public final String getCustomNickname() {
        return this.customNickname;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final DeviceFeatureReExtraInfoBean getExtraInfo() {
        return this.extraInfo;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    public int hashCode() {
        String str = this.deviceId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mac;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickname;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customNickname;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceModel;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z10 = this.isGatewaySupport;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode5 + (z10 ? 1 : 0)) * 31;
        DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean = this.extraInfo;
        if (deviceFeatureReExtraInfoBean != null) {
            i10 = deviceFeatureReExtraInfoBean.hashCode();
        }
        return i11 + i10;
    }

    public final boolean isGatewaySupport() {
        return this.isGatewaySupport;
    }

    @NotNull
    public final DeviceFeatureBean toDeviceFeature(@NotNull DeviceFeatureBean deviceFeatureBean) {
        DeviceFeatureDataBean deviceFeatureDataBean;
        f0.p(deviceFeatureBean, "ownerDeviceFeature");
        int version = deviceFeatureBean.getVersion();
        DeviceFeatureDataBean data = deviceFeatureBean.getData();
        if (data != null) {
            String alias = getAlias();
            ArrayList arrayList = new ArrayList();
            DeviceFeatureReExtraInfoBean deviceFeatureReExtraInfoBean = this.extraInfo;
            deviceFeatureDataBean = DeviceFeatureDataBean.copy$default(data, (String) null, (String) null, (String) null, (String) null, alias, (String) null, "slave", (String) null, arrayList, (ProviderExtraBean) null, deviceFeatureReExtraInfoBean != null ? deviceFeatureReExtraInfoBean.getDeviceColor() : null, (Boolean) null, 687, (Object) null);
        } else {
            deviceFeatureDataBean = null;
        }
        DeviceFeatureTMPDataBean tmpData = deviceFeatureBean.getTmpData();
        return new DeviceFeatureBean(version, deviceFeatureDataBean, tmpData != null ? DeviceFeatureTMPDataBean.copy$default(tmpData, (String) null, (DeviceFeatureComponentBean) null, 3, (Object) null) : null);
    }

    @NotNull
    public final DeviceInfoResult toDeviceInfo(@NotNull DeviceInfoResult deviceInfoResult) {
        f0.p(deviceInfoResult, "ownerDeviceInfo");
        DeviceInfoResult deviceInfoResult2 = new DeviceInfoResult();
        deviceInfoResult2.setDeviceId(this.deviceId);
        deviceInfoResult2.setDeviceModel(this.deviceModel);
        deviceInfoResult2.setDeviceMac(this.mac);
        deviceInfoResult2.setAlias(getAlias());
        deviceInfoResult2.setStatus(deviceInfoResult.getStatus());
        deviceInfoResult2.setDeviceType(deviceInfoResult.getDeviceType());
        deviceInfoResult2.setAppServerUrl(deviceInfoResult.getAppServerUrl());
        deviceInfoResult2.setRole(deviceInfoResult.getRole());
        deviceInfoResult2.setSameRegion(deviceInfoResult.isSameRegion());
        return deviceInfoResult2;
    }

    @NotNull
    public String toString() {
        return "DeviceFeatureReDataBean(deviceId=" + this.deviceId + ", mac=" + this.mac + ", nickname=" + this.nickname + ", customNickname=" + this.customNickname + ", deviceModel=" + this.deviceModel + ", isGatewaySupport=" + this.isGatewaySupport + ", extraInfo=" + this.extraInfo + ')';
    }
}
