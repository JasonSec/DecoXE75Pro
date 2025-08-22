package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001By\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J{\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0018R*\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006,"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureDataBean;", "", "groupId", "", "networkName", "groupName", "location", "role", "topologyUpdateTime", "reList", "Ljava/util/ArrayList;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspDeviceFeatureReInfo;", "Lkotlin/collections/ArrayList;", "extraIsp", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspProviderExtraBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspProviderExtraBean;)V", "getExtraIsp", "()Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspProviderExtraBean;", "getGroupId", "()Ljava/lang/String;", "getGroupName", "getLocation", "getNetworkName", "setNetworkName", "(Ljava/lang/String;)V", "getReList", "()Ljava/util/ArrayList;", "getRole", "getTopologyUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IspDeviceFeatureDataBean {
    @SerializedName("extra_isp")
    @Nullable
    private final IspProviderExtraBean extraIsp;
    @SerializedName("group_id")
    @Nullable
    private final String groupId;
    @SerializedName("group_name")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private final String groupName;
    @Nullable
    private final String location;
    @SerializedName("network_name")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private String networkName;
    @SerializedName("re_list")
    @Nullable
    private final ArrayList<IspDeviceFeatureReInfo> reList;
    @Nullable
    private final String role;
    @SerializedName("topology_update_time")
    @Nullable
    private final String topologyUpdateTime;

    @JvmOverloads
    public IspDeviceFeatureDataBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ArrayList) null, (IspProviderExtraBean) null, 255, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (ArrayList) null, (IspProviderExtraBean) null, 254, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (ArrayList) null, (IspProviderExtraBean) null, 252, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (ArrayList) null, (IspProviderExtraBean) null, f.f95292i, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (ArrayList) null, (IspProviderExtraBean) null, 240, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (ArrayList) null, (IspProviderExtraBean) null, p1.f96724s4, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (ArrayList) null, (IspProviderExtraBean) null, 192, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable ArrayList<IspDeviceFeatureReInfo> arrayList) {
        this(str, str2, str3, str4, str5, str6, arrayList, (IspProviderExtraBean) null, 128, (u) null);
    }

    @JvmOverloads
    public IspDeviceFeatureDataBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable ArrayList<IspDeviceFeatureReInfo> arrayList, @Nullable IspProviderExtraBean ispProviderExtraBean) {
        this.groupId = str;
        this.networkName = str2;
        this.groupName = str3;
        this.location = str4;
        this.role = str5;
        this.topologyUpdateTime = str6;
        this.reList = arrayList;
        this.extraIsp = ispProviderExtraBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IspDeviceFeatureDataBean(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.util.ArrayList r16, com.tplink.apps.network.cloud.basic.repo.device.bo.IspProviderExtraBean r17, int r18, kotlin.jvm.internal.u r19) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.bo.IspDeviceFeatureDataBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, com.tplink.apps.network.cloud.basic.repo.device.bo.IspProviderExtraBean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IspDeviceFeatureDataBean copy$default(IspDeviceFeatureDataBean ispDeviceFeatureDataBean, String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, IspProviderExtraBean ispProviderExtraBean, int i10, Object obj) {
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean2 = ispDeviceFeatureDataBean;
        int i11 = i10;
        return ispDeviceFeatureDataBean.copy((i11 & 1) != 0 ? ispDeviceFeatureDataBean2.groupId : str, (i11 & 2) != 0 ? ispDeviceFeatureDataBean2.networkName : str2, (i11 & 4) != 0 ? ispDeviceFeatureDataBean2.groupName : str3, (i11 & 8) != 0 ? ispDeviceFeatureDataBean2.location : str4, (i11 & 16) != 0 ? ispDeviceFeatureDataBean2.role : str5, (i11 & 32) != 0 ? ispDeviceFeatureDataBean2.topologyUpdateTime : str6, (i11 & 64) != 0 ? ispDeviceFeatureDataBean2.reList : arrayList, (i11 & 128) != 0 ? ispDeviceFeatureDataBean2.extraIsp : ispProviderExtraBean);
    }

    @Nullable
    public final String component1() {
        return this.groupId;
    }

    @Nullable
    public final String component2() {
        return this.networkName;
    }

    @Nullable
    public final String component3() {
        return this.groupName;
    }

    @Nullable
    public final String component4() {
        return this.location;
    }

    @Nullable
    public final String component5() {
        return this.role;
    }

    @Nullable
    public final String component6() {
        return this.topologyUpdateTime;
    }

    @Nullable
    public final ArrayList<IspDeviceFeatureReInfo> component7() {
        return this.reList;
    }

    @Nullable
    public final IspProviderExtraBean component8() {
        return this.extraIsp;
    }

    @NotNull
    public final IspDeviceFeatureDataBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable ArrayList<IspDeviceFeatureReInfo> arrayList, @Nullable IspProviderExtraBean ispProviderExtraBean) {
        return new IspDeviceFeatureDataBean(str, str2, str3, str4, str5, str6, arrayList, ispProviderExtraBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IspDeviceFeatureDataBean)) {
            return false;
        }
        IspDeviceFeatureDataBean ispDeviceFeatureDataBean = (IspDeviceFeatureDataBean) obj;
        return f0.g(this.groupId, ispDeviceFeatureDataBean.groupId) && f0.g(this.networkName, ispDeviceFeatureDataBean.networkName) && f0.g(this.groupName, ispDeviceFeatureDataBean.groupName) && f0.g(this.location, ispDeviceFeatureDataBean.location) && f0.g(this.role, ispDeviceFeatureDataBean.role) && f0.g(this.topologyUpdateTime, ispDeviceFeatureDataBean.topologyUpdateTime) && f0.g(this.reList, ispDeviceFeatureDataBean.reList) && f0.g(this.extraIsp, ispDeviceFeatureDataBean.extraIsp);
    }

    @Nullable
    public final IspProviderExtraBean getExtraIsp() {
        return this.extraIsp;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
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
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    public final ArrayList<IspDeviceFeatureReInfo> getReList() {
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
        String str = this.groupId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.networkName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupName;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.location;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.role;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.topologyUpdateTime;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ArrayList<IspDeviceFeatureReInfo> arrayList = this.reList;
        int hashCode7 = (hashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        IspProviderExtraBean ispProviderExtraBean = this.extraIsp;
        if (ispProviderExtraBean != null) {
            i10 = ispProviderExtraBean.hashCode();
        }
        return hashCode7 + i10;
    }

    public final void setNetworkName(@Nullable String str) {
        this.networkName = str;
    }

    @NotNull
    public String toString() {
        return "IspDeviceFeatureDataBean(groupId=" + this.groupId + ", networkName=" + this.networkName + ", groupName=" + this.groupName + ", location=" + this.location + ", role=" + this.role + ", topologyUpdateTime=" + this.topologyUpdateTime + ", reList=" + this.reList + ", extraIsp=" + this.extraIsp + ')';
    }
}
