package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fJ\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\""}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureReInfo;", "", "deviceId", "", "mac", "location", "customLocation", "deviceModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomLocation", "()Ljava/lang/String;", "getDeviceId", "getDeviceModel", "getLocation", "getMac", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "getAlias", "hashCode", "", "toDeviceFeature", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureBean;", "ownerDeviceFeature", "toDeviceInfo", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "ownerDeviceInfo", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IspDeviceFeatureReInfo {
    @SerializedName("custom_location")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private final String customLocation;
    @SerializedName("device_id")
    @Nullable
    private final String deviceId;
    @SerializedName("device_model")
    @Nullable
    private final String deviceModel;
    @Nullable
    private final String location;
    @Nullable
    private final String mac;

    @JvmOverloads
    public IspDeviceFeatureReInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureReInfo(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, 30, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureReInfo(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, 28, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, 24, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, 16, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.deviceId = str;
        this.mac = str2;
        this.location = str3;
        this.customLocation = str4;
        this.deviceModel = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IspDeviceFeatureReInfo(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureReInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IspDeviceFeatureReInfo copy$default(IspDeviceFeatureReInfo ispDeviceFeatureReInfo, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ispDeviceFeatureReInfo.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = ispDeviceFeatureReInfo.mac;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = ispDeviceFeatureReInfo.location;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = ispDeviceFeatureReInfo.customLocation;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = ispDeviceFeatureReInfo.deviceModel;
        }
        return ispDeviceFeatureReInfo.copy(str, str6, str7, str8, str5);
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
        return this.location;
    }

    @Nullable
    public final String component4() {
        return this.customLocation;
    }

    @Nullable
    public final String component5() {
        return this.deviceModel;
    }

    @NotNull
    public final IspDeviceFeatureReInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        return new IspDeviceFeatureReInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IspDeviceFeatureReInfo)) {
            return false;
        }
        IspDeviceFeatureReInfo ispDeviceFeatureReInfo = (IspDeviceFeatureReInfo) obj;
        return f0.g(this.deviceId, ispDeviceFeatureReInfo.deviceId) && f0.g(this.mac, ispDeviceFeatureReInfo.mac) && f0.g(this.location, ispDeviceFeatureReInfo.location) && f0.g(this.customLocation, ispDeviceFeatureReInfo.customLocation) && f0.g(this.deviceModel, ispDeviceFeatureReInfo.deviceModel);
    }

    @Nullable
    public final String getAlias() {
        String str = this.location;
        return (str == null || f0.g(str, "Custom")) ? this.customLocation : this.location;
    }

    @Nullable
    public final String getCustomLocation() {
        return this.customLocation;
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
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        String str = this.deviceId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mac;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customLocation;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceModel;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public final IspDeviceFeatureBean toDeviceFeature(@Nullable IspDeviceFeatureBean ispDeviceFeatureBean) {
        IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean;
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean;
        IspDeviceFeatureTmpDataBean ispDeviceFeatureTmpDataBean2 = null;
        Integer version = ispDeviceFeatureBean != null ? ispDeviceFeatureBean.getVersion() : null;
        IspDeviceFeatureDataBean copy$default = (ispDeviceFeatureBean == null || (ispDeviceFeatureDataBean = ispDeviceFeatureBean.getIspDeviceFeatureDataBean()) == null) ? null : IspDeviceFeatureDataBean.copy$default(ispDeviceFeatureDataBean, (String) null, (String) null, (String) null, getAlias(), "agent", (String) null, new ArrayList(), (IspProviderExtraBean) null, 167, (Object) null);
        if (!(ispDeviceFeatureBean == null || (ispDeviceFeatureTmpDataBean = ispDeviceFeatureBean.getIspDeviceFeatureTmpDataBean()) == null)) {
            ispDeviceFeatureTmpDataBean2 = IspDeviceFeatureTmpDataBean.copy$default(ispDeviceFeatureTmpDataBean, (String) null, (String) null, (IspFeatureComponentNego) null, 5, (Object) null);
        }
        return new IspDeviceFeatureBean(version, copy$default, ispDeviceFeatureTmpDataBean2);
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
        return "IspDeviceFeatureReInfo(deviceId=" + this.deviceId + ", mac=" + this.mac + ", location=" + this.location + ", customLocation=" + this.customLocation + ", deviceModel=" + this.deviceModel + ')';
    }
}
