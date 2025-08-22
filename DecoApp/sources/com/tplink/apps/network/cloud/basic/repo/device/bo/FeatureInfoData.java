package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureInfoData;", "", "deviceMac", "", "location", "customLocation", "role", "topologyUpdateTime", "reList", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/FeatureReInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCustomLocation", "()Ljava/lang/String;", "getDeviceMac", "getLocation", "getReList", "()Ljava/util/List;", "getRole", "getTopologyUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FeatureInfoData {
    @SerializedName("custom_location")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private final String customLocation;
    @SerializedName("device_mac")
    @Nullable
    private final String deviceMac;
    @Nullable
    private final String location;
    @SerializedName("re_list")
    @Nullable
    private final List<FeatureReInfo> reList;
    @Nullable
    private final String role;
    @SerializedName("topology_update_time")
    @Nullable
    private final String topologyUpdateTime;

    @JvmOverloads
    public FeatureInfoData() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 63, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (List) null, 62, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (List) null, 60, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (List) null, 56, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (List) null, 48, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (List) null, 32, (u) null);
    }

    @JvmOverloads
    public FeatureInfoData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<FeatureReInfo> list) {
        this.deviceMac = str;
        this.location = str2;
        this.customLocation = str3;
        this.role = str4;
        this.topologyUpdateTime = str5;
        this.reList = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FeatureInfoData(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.List r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.FeatureInfoData.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ FeatureInfoData copy$default(FeatureInfoData featureInfoData, String str, String str2, String str3, String str4, String str5, List<FeatureReInfo> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = featureInfoData.deviceMac;
        }
        if ((i10 & 2) != 0) {
            str2 = featureInfoData.location;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = featureInfoData.customLocation;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = featureInfoData.role;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = featureInfoData.topologyUpdateTime;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            list = featureInfoData.reList;
        }
        return featureInfoData.copy(str, str6, str7, str8, str9, list);
    }

    @Nullable
    public final String component1() {
        return this.deviceMac;
    }

    @Nullable
    public final String component2() {
        return this.location;
    }

    @Nullable
    public final String component3() {
        return this.customLocation;
    }

    @Nullable
    public final String component4() {
        return this.role;
    }

    @Nullable
    public final String component5() {
        return this.topologyUpdateTime;
    }

    @Nullable
    public final List<FeatureReInfo> component6() {
        return this.reList;
    }

    @NotNull
    public final FeatureInfoData copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<FeatureReInfo> list) {
        return new FeatureInfoData(str, str2, str3, str4, str5, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureInfoData)) {
            return false;
        }
        FeatureInfoData featureInfoData = (FeatureInfoData) obj;
        return f0.g(this.deviceMac, featureInfoData.deviceMac) && f0.g(this.location, featureInfoData.location) && f0.g(this.customLocation, featureInfoData.customLocation) && f0.g(this.role, featureInfoData.role) && f0.g(this.topologyUpdateTime, featureInfoData.topologyUpdateTime) && f0.g(this.reList, featureInfoData.reList);
    }

    @Nullable
    public final String getCustomLocation() {
        return this.customLocation;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final List<FeatureReInfo> getReList() {
        return this.reList;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    @Nullable
    public final String getTopologyUpdateTime() {
        return this.topologyUpdateTime;
    }

    public int hashCode() {
        String str = this.deviceMac;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.location;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.customLocation;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.role;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.topologyUpdateTime;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<FeatureReInfo> list = this.reList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode5 + i10;
    }

    @NotNull
    public String toString() {
        return "FeatureInfoData(deviceMac=" + this.deviceMac + ", location=" + this.location + ", customLocation=" + this.customLocation + ", role=" + this.role + ", topologyUpdateTime=" + this.topologyUpdateTime + ", reList=" + this.reList + ')';
    }
}
