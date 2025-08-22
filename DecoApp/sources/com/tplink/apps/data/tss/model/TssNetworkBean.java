package com.tplink.apps.data.tss.model;

import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.tpm5.component.analysis.bean.ChannelWidthAnalysisBean;
import gm.l;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\u0006\u00108\u001a\u00020\u0003J\u0006\u00109\u001a\u00020\u0003J\t\u0010:\u001a\u00020\nHÖ\u0001J\u000e\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020\u0003J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014¨\u0006>"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "Ljava/io/Serializable;", "brandType", "", "deviceId", "deviceMac", "deviceType", "systemMode", "deviceModel", "deviceImageRes", "", "ssid", "functionType", "meshType", "", "modemType", "deviceHwVer", "countryCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBrandType", "()Ljava/lang/String;", "getCountryCode", "setCountryCode", "(Ljava/lang/String;)V", "getDeviceHwVer", "setDeviceHwVer", "getDeviceId", "getDeviceImageRes", "()I", "getDeviceMac", "getDeviceModel", "getDeviceType", "getFunctionType", "getMeshType", "()Ljava/util/List;", "getModemType", "getSsid", "getSystemMode", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getDeviceDisplayMacAddress", "getDeviceDisplayName", "hashCode", "isSupportSpecificMesh", "mesh", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TssNetworkBean implements Serializable {
    @NotNull
    private final String brandType;
    @NotNull
    private String countryCode;
    @NotNull
    private String deviceHwVer;
    @NotNull
    private final String deviceId;
    private final int deviceImageRes;
    @NotNull
    private final String deviceMac;
    @NotNull
    private final String deviceModel;
    @NotNull
    private final String deviceType;
    @NotNull
    private final String functionType;
    @NotNull
    private final List<String> meshType;
    @NotNull
    private final List<String> modemType;
    @NotNull
    private final String ssid;
    @NotNull
    private final String systemMode;

    public TssNetworkBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str9, @NotNull String str10) {
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "systemMode");
        f0.p(str6, "deviceModel");
        f0.p(str7, SmartBulb.KEY_SSID);
        f0.p(str8, "functionType");
        f0.p(list, "meshType");
        f0.p(list2, "modemType");
        f0.p(str9, "deviceHwVer");
        f0.p(str10, "countryCode");
        this.brandType = str;
        this.deviceId = str2;
        this.deviceMac = str3;
        this.deviceType = str4;
        this.systemMode = str5;
        this.deviceModel = str6;
        this.deviceImageRes = i10;
        this.ssid = str7;
        this.functionType = str8;
        this.meshType = list;
        this.modemType = list2;
        this.deviceHwVer = str9;
        this.countryCode = str10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssNetworkBean(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26, java.util.List r27, java.util.List r28, java.lang.String r29, java.lang.String r30, int r31, kotlin.jvm.internal.u r32) {
        /*
            r17 = this;
            r0 = r31
            r1 = r0 & 2048(0x800, float:2.87E-42)
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r15 = r2
            goto L_0x000c
        L_0x000a:
            r15 = r29
        L_0x000c:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0013
            r16 = r2
            goto L_0x0015
        L_0x0013:
            r16 = r30
        L_0x0015:
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssNetworkBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.util.List, java.util.List, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssNetworkBean copy$default(TssNetworkBean tssNetworkBean, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, String str8, List list, List list2, String str9, String str10, int i11, Object obj) {
        TssNetworkBean tssNetworkBean2 = tssNetworkBean;
        int i12 = i11;
        return tssNetworkBean.copy((i12 & 1) != 0 ? tssNetworkBean2.brandType : str, (i12 & 2) != 0 ? tssNetworkBean2.deviceId : str2, (i12 & 4) != 0 ? tssNetworkBean2.deviceMac : str3, (i12 & 8) != 0 ? tssNetworkBean2.deviceType : str4, (i12 & 16) != 0 ? tssNetworkBean2.systemMode : str5, (i12 & 32) != 0 ? tssNetworkBean2.deviceModel : str6, (i12 & 64) != 0 ? tssNetworkBean2.deviceImageRes : i10, (i12 & 128) != 0 ? tssNetworkBean2.ssid : str7, (i12 & 256) != 0 ? tssNetworkBean2.functionType : str8, (i12 & 512) != 0 ? tssNetworkBean2.meshType : list, (i12 & 1024) != 0 ? tssNetworkBean2.modemType : list2, (i12 & 2048) != 0 ? tssNetworkBean2.deviceHwVer : str9, (i12 & 4096) != 0 ? tssNetworkBean2.countryCode : str10);
    }

    @NotNull
    public final String component1() {
        return this.brandType;
    }

    @NotNull
    public final List<String> component10() {
        return this.meshType;
    }

    @NotNull
    public final List<String> component11() {
        return this.modemType;
    }

    @NotNull
    public final String component12() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String component13() {
        return this.countryCode;
    }

    @NotNull
    public final String component2() {
        return this.deviceId;
    }

    @NotNull
    public final String component3() {
        return this.deviceMac;
    }

    @NotNull
    public final String component4() {
        return this.deviceType;
    }

    @NotNull
    public final String component5() {
        return this.systemMode;
    }

    @NotNull
    public final String component6() {
        return this.deviceModel;
    }

    public final int component7() {
        return this.deviceImageRes;
    }

    @NotNull
    public final String component8() {
        return this.ssid;
    }

    @NotNull
    public final String component9() {
        return this.functionType;
    }

    @NotNull
    public final TssNetworkBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str9, @NotNull String str10) {
        String str11 = str;
        f0.p(str11, "brandType");
        String str12 = str2;
        f0.p(str12, "deviceId");
        String str13 = str3;
        f0.p(str13, "deviceMac");
        String str14 = str4;
        f0.p(str14, "deviceType");
        String str15 = str5;
        f0.p(str15, "systemMode");
        String str16 = str6;
        f0.p(str16, "deviceModel");
        String str17 = str7;
        f0.p(str17, SmartBulb.KEY_SSID);
        String str18 = str8;
        f0.p(str18, "functionType");
        List<String> list3 = list;
        f0.p(list3, "meshType");
        List<String> list4 = list2;
        f0.p(list4, "modemType");
        String str19 = str9;
        f0.p(str19, "deviceHwVer");
        String str20 = str10;
        f0.p(str20, "countryCode");
        return new TssNetworkBean(str11, str12, str13, str14, str15, str16, i10, str17, str18, list3, list4, str19, str20);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssNetworkBean)) {
            return false;
        }
        TssNetworkBean tssNetworkBean = (TssNetworkBean) obj;
        return f0.g(this.brandType, tssNetworkBean.brandType) && f0.g(this.deviceId, tssNetworkBean.deviceId) && f0.g(this.deviceMac, tssNetworkBean.deviceMac) && f0.g(this.deviceType, tssNetworkBean.deviceType) && f0.g(this.systemMode, tssNetworkBean.systemMode) && f0.g(this.deviceModel, tssNetworkBean.deviceModel) && this.deviceImageRes == tssNetworkBean.deviceImageRes && f0.g(this.ssid, tssNetworkBean.ssid) && f0.g(this.functionType, tssNetworkBean.functionType) && f0.g(this.meshType, tssNetworkBean.meshType) && f0.g(this.modemType, tssNetworkBean.modemType) && f0.g(this.deviceHwVer, tssNetworkBean.deviceHwVer) && f0.g(this.countryCode, tssNetworkBean.countryCode);
    }

    @NotNull
    public final String getBrandType() {
        return this.brandType;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDeviceDisplayMacAddress() {
        return this.deviceMac.length() == 0 ? "" : this.deviceMac.length() == 12 ? CollectionsKt___CollectionsKt.h3(StringsKt___StringsKt.t6(this.deviceMac, 2), "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null) : this.deviceMac;
    }

    @NotNull
    public final String getDeviceDisplayName() {
        if ((this.brandType.length() == 0) || f0.g(TssDeviceType.RANGE_EXTENDER.getDeviceType(), this.deviceType)) {
            return this.deviceModel;
        }
        return this.brandType + ' ' + this.deviceModel;
    }

    @NotNull
    public final String getDeviceHwVer() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final int getDeviceImageRes() {
        return this.deviceImageRes;
    }

    @NotNull
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final String getFunctionType() {
        return this.functionType;
    }

    @NotNull
    public final List<String> getMeshType() {
        return this.meshType;
    }

    @NotNull
    public final List<String> getModemType() {
        return this.modemType;
    }

    @NotNull
    public final String getSsid() {
        return this.ssid;
    }

    @NotNull
    public final String getSystemMode() {
        return this.systemMode;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.brandType.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.deviceMac.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.systemMode.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + Integer.hashCode(this.deviceImageRes)) * 31) + this.ssid.hashCode()) * 31) + this.functionType.hashCode()) * 31) + this.meshType.hashCode()) * 31) + this.modemType.hashCode()) * 31) + this.deviceHwVer.hashCode()) * 31) + this.countryCode.hashCode();
    }

    public final boolean isSupportSpecificMesh(@NotNull String str) {
        f0.p(str, ChannelWidthAnalysisBean.NoticeType.MESH);
        return this.meshType.contains(str);
    }

    public final void setCountryCode(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setDeviceHwVer(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceHwVer = str;
    }

    @NotNull
    public String toString() {
        return "TssNetworkBean(brandType=" + this.brandType + ", deviceId=" + this.deviceId + ", deviceMac=" + this.deviceMac + ", deviceType=" + this.deviceType + ", systemMode=" + this.systemMode + ", deviceModel=" + this.deviceModel + ", deviceImageRes=" + this.deviceImageRes + ", ssid=" + this.ssid + ", functionType=" + this.functionType + ", meshType=" + this.meshType + ", modemType=" + this.modemType + ", deviceHwVer=" + this.deviceHwVer + ", countryCode=" + this.countryCode + ')';
    }
}
