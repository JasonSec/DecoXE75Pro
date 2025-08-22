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
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010!\u001a\u0004\u0018\u00010\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0010\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010%J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006+"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureReInfo;", "", "deviceId", "", "mac", "location", "customLocation", "deviceModel", "deviceType", "regionCode", "hardwareVer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomLocation", "()Ljava/lang/String;", "getDeviceId", "getDeviceModel", "getDeviceType", "getHardwareVer", "getLocation", "getMac", "getRegionCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "getAlias", "hashCode", "", "toDeviceFeature", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ArcherDeviceFeatureBean;", "ownerDeviceFeature", "toDeviceInfo", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "ownerDeviceInfo", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FeatureReInfo {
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
    @SerializedName("device_type")
    @Nullable
    private final String deviceType;
    @SerializedName("hardware_version")
    @Nullable
    private final String hardwareVer;
    @Nullable
    private final String location;
    @Nullable
    private final String mac;
    @SerializedName("region_code")
    @Nullable
    private final String regionCode;

    @JvmOverloads
    public FeatureReInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 255, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 254, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 252, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (String) null, f.f95292i, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, 240, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (String) null, p1.f96724s4, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (String) null, 192, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (String) null, 128, (u) null);
    }

    @JvmOverloads
    public FeatureReInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.deviceId = str;
        this.mac = str2;
        this.location = str3;
        this.customLocation = str4;
        this.deviceModel = str5;
        this.deviceType = str6;
        this.regionCode = str7;
        this.hardwareVer = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FeatureReInfo(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.u r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureReInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ FeatureReInfo copy$default(FeatureReInfo featureReInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        FeatureReInfo featureReInfo2 = featureReInfo;
        int i11 = i10;
        return featureReInfo.copy((i11 & 1) != 0 ? featureReInfo2.deviceId : str, (i11 & 2) != 0 ? featureReInfo2.mac : str2, (i11 & 4) != 0 ? featureReInfo2.location : str3, (i11 & 8) != 0 ? featureReInfo2.customLocation : str4, (i11 & 16) != 0 ? featureReInfo2.deviceModel : str5, (i11 & 32) != 0 ? featureReInfo2.deviceType : str6, (i11 & 64) != 0 ? featureReInfo2.regionCode : str7, (i11 & 128) != 0 ? featureReInfo2.hardwareVer : str8);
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

    @Nullable
    public final String component6() {
        return this.deviceType;
    }

    @Nullable
    public final String component7() {
        return this.regionCode;
    }

    @Nullable
    public final String component8() {
        return this.hardwareVer;
    }

    @NotNull
    public final FeatureReInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return new FeatureReInfo(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureReInfo)) {
            return false;
        }
        FeatureReInfo featureReInfo = (FeatureReInfo) obj;
        return f0.g(this.deviceId, featureReInfo.deviceId) && f0.g(this.mac, featureReInfo.mac) && f0.g(this.location, featureReInfo.location) && f0.g(this.customLocation, featureReInfo.customLocation) && f0.g(this.deviceModel, featureReInfo.deviceModel) && f0.g(this.deviceType, featureReInfo.deviceType) && f0.g(this.regionCode, featureReInfo.regionCode) && f0.g(this.hardwareVer, featureReInfo.hardwareVer);
    }

    @Nullable
    public final String getAlias() {
        return f0.g(this.location, "custom") ? this.customLocation : this.location;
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
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getRegionCode() {
        return this.regionCode;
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
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceType;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.regionCode;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hardwareVer;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return hashCode7 + i10;
    }

    @NotNull
    public final ArcherDeviceFeatureBean toDeviceFeature(@Nullable ArcherDeviceFeatureBean archerDeviceFeatureBean) {
        FeatureInfoTmpData tmpData;
        FeatureInfoData data;
        FeatureInfoTmpData featureInfoTmpData = null;
        Integer version = archerDeviceFeatureBean != null ? archerDeviceFeatureBean.getVersion() : null;
        FeatureInfoData copy$default = (archerDeviceFeatureBean == null || (data = archerDeviceFeatureBean.getData()) == null) ? null : FeatureInfoData.copy$default(data, this.mac, this.location, this.customLocation, "Satellite", (String) null, new ArrayList(), 16, (Object) null);
        if (!(archerDeviceFeatureBean == null || (tmpData = archerDeviceFeatureBean.getTmpData()) == null)) {
            featureInfoTmpData = FeatureInfoTmpData.copy$default(tmpData, (ComponentNegoInfo) null, 1, (Object) null);
        }
        return new ArcherDeviceFeatureBean(version, copy$default, featureInfoTmpData);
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
        return "FeatureReInfo(deviceId=" + this.deviceId + ", mac=" + this.mac + ", location=" + this.location + ", customLocation=" + this.customLocation + ", deviceModel=" + this.deviceModel + ", deviceType=" + this.deviceType + ", regionCode=" + this.regionCode + ", hardwareVer=" + this.hardwareVer + ')';
    }
}
