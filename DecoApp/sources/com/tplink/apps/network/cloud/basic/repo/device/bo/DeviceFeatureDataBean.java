package com.tplink.apps.network.cloud.basic.repo.device.bo;

import androidx.annotation.Keep;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import fr.bmartel.protocol.http.utils.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J¢\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u00068"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;", "", "groupId", "", "groupKey", "groupName", "groupInfo", "location", "masterDeviceId", "role", "zigBeeRole", "reList", "", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureReDataBean;", "extraISP", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "deviceColor", "topologyLimit", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDeviceColor", "()Ljava/lang/String;", "getExtraISP", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;", "getGroupId", "getGroupInfo", "getGroupKey", "getGroupName", "getLocation", "getMasterDeviceId", "getReList", "()Ljava/util/List;", "getRole", "getTopologyLimit", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getZigBeeRole", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ProviderExtraBean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/apps/network/cloud/basic/repo/device/bo/DeviceFeatureDataBean;", "equals", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DeviceFeatureDataBean {
    @SerializedName("device_color")
    @Nullable
    private final String deviceColor;
    @SerializedName("extra_isp")
    @Nullable
    private final ProviderExtraBean extraISP;
    @SerializedName("group_id")
    @Nullable
    private final String groupId;
    @SerializedName("group_info")
    @Nullable
    private final String groupInfo;
    @SerializedName("group_key")
    @Nullable
    private final String groupKey;
    @SerializedName("group_name")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private final String groupName;
    @Nullable
    private final String location;
    @SerializedName("master_device_id")
    @Nullable
    private final String masterDeviceId;
    @SerializedName("re_list")
    @NotNull
    private final List<DeviceFeatureReDataBean> reList;
    @Nullable
    private final String role;
    @SerializedName("topology_limit")
    @Nullable
    private final Boolean topologyLimit;
    @SerializedName("zigbee_role")
    @Nullable
    private final String zigBeeRole;

    @JvmOverloads
    public DeviceFeatureDataBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, c.f80366b, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4094, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4092, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4088, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4080, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4064, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 4032, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (String) null, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 3968, (u) null);
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (List) null, (ProviderExtraBean) null, (String) null, (Boolean) null, 3840, (u) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DeviceFeatureDataBean(@org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, @org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable java.lang.String r23, @org.jetbrains.annotations.Nullable java.lang.String r24, @org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean> r25) {
        /*
            r16 = this;
            java.lang.String r0 = "reList"
            r10 = r25
            kotlin.jvm.internal.f0.p(r10, r0)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 3584(0xe00, float:5.022E-42)
            r15 = 0
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DeviceFeatureDataBean(@org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, @org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable java.lang.String r23, @org.jetbrains.annotations.Nullable java.lang.String r24, @org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean> r25, @org.jetbrains.annotations.Nullable com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean r26) {
        /*
            r16 = this;
            java.lang.String r0 = "reList"
            r10 = r25
            kotlin.jvm.internal.f0.p(r10, r0)
            r12 = 0
            r13 = 0
            r14 = 3072(0xc00, float:4.305E-42)
            r15 = 0
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r11 = r26
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DeviceFeatureDataBean(@org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, @org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable java.lang.String r23, @org.jetbrains.annotations.Nullable java.lang.String r24, @org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureReDataBean> r25, @org.jetbrains.annotations.Nullable com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean r26, @org.jetbrains.annotations.Nullable java.lang.String r27) {
        /*
            r16 = this;
            java.lang.String r0 = "reList"
            r10 = r25
            kotlin.jvm.internal.f0.p(r10, r0)
            r13 = 0
            r14 = 2048(0x800, float:2.87E-42)
            r15 = 0
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r11 = r26
            r12 = r27
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean, java.lang.String):void");
    }

    @JvmOverloads
    public DeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull List<DeviceFeatureReDataBean> list, @Nullable ProviderExtraBean providerExtraBean, @Nullable String str9, @Nullable Boolean bool) {
        f0.p(list, "reList");
        this.groupId = str;
        this.groupKey = str2;
        this.groupName = str3;
        this.groupInfo = str4;
        this.location = str5;
        this.masterDeviceId = str6;
        this.role = str7;
        this.zigBeeRole = str8;
        this.reList = list;
        this.extraISP = providerExtraBean;
        this.deviceColor = str9;
        this.topologyLimit = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DeviceFeatureDataBean(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.util.List r22, com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean r23, java.lang.String r24, java.lang.Boolean r25, int r26, kotlin.jvm.internal.u r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            java.lang.String r8 = "master"
            goto L_0x003a
        L_0x0038:
            r8 = r20
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            java.lang.String r9 = "none"
            goto L_0x0043
        L_0x0041:
            r9 = r21
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004d
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            goto L_0x004f
        L_0x004d:
            r10 = r22
        L_0x004f:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0055
            r11 = r2
            goto L_0x0057
        L_0x0055:
            r11 = r23
        L_0x0057:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005d
            r12 = r2
            goto L_0x005f
        L_0x005d:
            r12 = r24
        L_0x005f:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0064
            goto L_0x0066
        L_0x0064:
            r2 = r25
        L_0x0066:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.DeviceFeatureDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.tplink.apps.network.cloud.basic.repo.device.bo.ProviderExtraBean, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ DeviceFeatureDataBean copy$default(DeviceFeatureDataBean deviceFeatureDataBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, ProviderExtraBean providerExtraBean, String str9, Boolean bool, int i10, Object obj) {
        DeviceFeatureDataBean deviceFeatureDataBean2 = deviceFeatureDataBean;
        int i11 = i10;
        return deviceFeatureDataBean.copy((i11 & 1) != 0 ? deviceFeatureDataBean2.groupId : str, (i11 & 2) != 0 ? deviceFeatureDataBean2.groupKey : str2, (i11 & 4) != 0 ? deviceFeatureDataBean2.groupName : str3, (i11 & 8) != 0 ? deviceFeatureDataBean2.groupInfo : str4, (i11 & 16) != 0 ? deviceFeatureDataBean2.location : str5, (i11 & 32) != 0 ? deviceFeatureDataBean2.masterDeviceId : str6, (i11 & 64) != 0 ? deviceFeatureDataBean2.role : str7, (i11 & 128) != 0 ? deviceFeatureDataBean2.zigBeeRole : str8, (i11 & 256) != 0 ? deviceFeatureDataBean2.reList : list, (i11 & 512) != 0 ? deviceFeatureDataBean2.extraISP : providerExtraBean, (i11 & 1024) != 0 ? deviceFeatureDataBean2.deviceColor : str9, (i11 & 2048) != 0 ? deviceFeatureDataBean2.topologyLimit : bool);
    }

    @Nullable
    public final String component1() {
        return this.groupId;
    }

    @Nullable
    public final ProviderExtraBean component10() {
        return this.extraISP;
    }

    @Nullable
    public final String component11() {
        return this.deviceColor;
    }

    @Nullable
    public final Boolean component12() {
        return this.topologyLimit;
    }

    @Nullable
    public final String component2() {
        return this.groupKey;
    }

    @Nullable
    public final String component3() {
        return this.groupName;
    }

    @Nullable
    public final String component4() {
        return this.groupInfo;
    }

    @Nullable
    public final String component5() {
        return this.location;
    }

    @Nullable
    public final String component6() {
        return this.masterDeviceId;
    }

    @Nullable
    public final String component7() {
        return this.role;
    }

    @Nullable
    public final String component8() {
        return this.zigBeeRole;
    }

    @NotNull
    public final List<DeviceFeatureReDataBean> component9() {
        return this.reList;
    }

    @NotNull
    public final DeviceFeatureDataBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull List<DeviceFeatureReDataBean> list, @Nullable ProviderExtraBean providerExtraBean, @Nullable String str9, @Nullable Boolean bool) {
        List<DeviceFeatureReDataBean> list2 = list;
        f0.p(list2, "reList");
        return new DeviceFeatureDataBean(str, str2, str3, str4, str5, str6, str7, str8, list2, providerExtraBean, str9, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFeatureDataBean)) {
            return false;
        }
        DeviceFeatureDataBean deviceFeatureDataBean = (DeviceFeatureDataBean) obj;
        return f0.g(this.groupId, deviceFeatureDataBean.groupId) && f0.g(this.groupKey, deviceFeatureDataBean.groupKey) && f0.g(this.groupName, deviceFeatureDataBean.groupName) && f0.g(this.groupInfo, deviceFeatureDataBean.groupInfo) && f0.g(this.location, deviceFeatureDataBean.location) && f0.g(this.masterDeviceId, deviceFeatureDataBean.masterDeviceId) && f0.g(this.role, deviceFeatureDataBean.role) && f0.g(this.zigBeeRole, deviceFeatureDataBean.zigBeeRole) && f0.g(this.reList, deviceFeatureDataBean.reList) && f0.g(this.extraISP, deviceFeatureDataBean.extraISP) && f0.g(this.deviceColor, deviceFeatureDataBean.deviceColor) && f0.g(this.topologyLimit, deviceFeatureDataBean.topologyLimit);
    }

    @Nullable
    public final String getDeviceColor() {
        return this.deviceColor;
    }

    @Nullable
    public final ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getGroupInfo() {
        return this.groupInfo;
    }

    @Nullable
    public final String getGroupKey() {
        return this.groupKey;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    @NotNull
    public final List<DeviceFeatureReDataBean> getReList() {
        return this.reList;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    @Nullable
    public final Boolean getTopologyLimit() {
        return this.topologyLimit;
    }

    @Nullable
    public final String getZigBeeRole() {
        return this.zigBeeRole;
    }

    public int hashCode() {
        String str = this.groupId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupKey;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupName;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.groupInfo;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.location;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.masterDeviceId;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.role;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zigBeeRole;
        int hashCode8 = (((hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.reList.hashCode()) * 31;
        ProviderExtraBean providerExtraBean = this.extraISP;
        int hashCode9 = (hashCode8 + (providerExtraBean == null ? 0 : providerExtraBean.hashCode())) * 31;
        String str9 = this.deviceColor;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.topologyLimit;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode10 + i10;
    }

    @NotNull
    public String toString() {
        return "DeviceFeatureDataBean(groupId=" + this.groupId + ", groupKey=" + this.groupKey + ", groupName=" + this.groupName + ", groupInfo=" + this.groupInfo + ", location=" + this.location + ", masterDeviceId=" + this.masterDeviceId + ", role=" + this.role + ", zigBeeRole=" + this.zigBeeRole + ", reList=" + this.reList + ", extraISP=" + this.extraISP + ", deviceColor=" + this.deviceColor + ", topologyLimit=" + this.topologyLimit + ')';
    }
}
