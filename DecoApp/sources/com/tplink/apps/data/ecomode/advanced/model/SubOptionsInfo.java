package com.tplink.apps.data.ecomode.advanced.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b6\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0012J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jª\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0002\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0005\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0004\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"¨\u0006F"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;", "Ljava/io/Serializable;", "isSupportLedDim", "", "isSupportVoip", "isSupportUsb", "auto", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "standby", "custom", "wifiPerformance", "", "wifi56gPerformance", "wanPort", "lanPort", "led", "voip", "usb", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuto", "()Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "setAuto", "(Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;)V", "getCustom", "setCustom", "()Ljava/lang/Boolean;", "setSupportLedDim", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setSupportUsb", "setSupportVoip", "getLanPort", "()Ljava/lang/String;", "setLanPort", "(Ljava/lang/String;)V", "getLed", "setLed", "getStandby", "setStandby", "getUsb", "setUsb", "getVoip", "setVoip", "getWanPort", "setWanPort", "getWifi56gPerformance", "setWifi56gPerformance", "getWifiPerformance", "setWifiPerformance", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;", "equals", "other", "", "hashCode", "", "toString", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SubOptionsInfo implements Serializable {
    @Nullable
    private FeatureInfo auto;
    @Nullable
    private FeatureInfo custom;
    @Nullable
    private Boolean isSupportLedDim;
    @Nullable
    private Boolean isSupportUsb;
    @Nullable
    private Boolean isSupportVoip;
    @Nullable
    private String lanPort;
    @Nullable
    private String led;
    @Nullable
    private FeatureInfo standby;
    @Nullable
    private String usb;
    @Nullable
    private String voip;
    @Nullable
    private String wanPort;
    @Nullable
    private String wifi56gPerformance;
    @Nullable
    private String wifiPerformance;

    public SubOptionsInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable FeatureInfo featureInfo, @Nullable FeatureInfo featureInfo2, @Nullable FeatureInfo featureInfo3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.isSupportLedDim = bool;
        this.isSupportVoip = bool2;
        this.isSupportUsb = bool3;
        this.auto = featureInfo;
        this.standby = featureInfo2;
        this.custom = featureInfo3;
        this.wifiPerformance = str;
        this.wifi56gPerformance = str2;
        this.wanPort = str3;
        this.lanPort = str4;
        this.led = str5;
        this.voip = str6;
        this.usb = str7;
    }

    public static /* synthetic */ SubOptionsInfo copy$default(SubOptionsInfo subOptionsInfo, Boolean bool, Boolean bool2, Boolean bool3, FeatureInfo featureInfo, FeatureInfo featureInfo2, FeatureInfo featureInfo3, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        SubOptionsInfo subOptionsInfo2 = subOptionsInfo;
        int i11 = i10;
        return subOptionsInfo.copy((i11 & 1) != 0 ? subOptionsInfo2.isSupportLedDim : bool, (i11 & 2) != 0 ? subOptionsInfo2.isSupportVoip : bool2, (i11 & 4) != 0 ? subOptionsInfo2.isSupportUsb : bool3, (i11 & 8) != 0 ? subOptionsInfo2.auto : featureInfo, (i11 & 16) != 0 ? subOptionsInfo2.standby : featureInfo2, (i11 & 32) != 0 ? subOptionsInfo2.custom : featureInfo3, (i11 & 64) != 0 ? subOptionsInfo2.wifiPerformance : str, (i11 & 128) != 0 ? subOptionsInfo2.wifi56gPerformance : str2, (i11 & 256) != 0 ? subOptionsInfo2.wanPort : str3, (i11 & 512) != 0 ? subOptionsInfo2.lanPort : str4, (i11 & 1024) != 0 ? subOptionsInfo2.led : str5, (i11 & 2048) != 0 ? subOptionsInfo2.voip : str6, (i11 & 4096) != 0 ? subOptionsInfo2.usb : str7);
    }

    @Nullable
    public final Boolean component1() {
        return this.isSupportLedDim;
    }

    @Nullable
    public final String component10() {
        return this.lanPort;
    }

    @Nullable
    public final String component11() {
        return this.led;
    }

    @Nullable
    public final String component12() {
        return this.voip;
    }

    @Nullable
    public final String component13() {
        return this.usb;
    }

    @Nullable
    public final Boolean component2() {
        return this.isSupportVoip;
    }

    @Nullable
    public final Boolean component3() {
        return this.isSupportUsb;
    }

    @Nullable
    public final FeatureInfo component4() {
        return this.auto;
    }

    @Nullable
    public final FeatureInfo component5() {
        return this.standby;
    }

    @Nullable
    public final FeatureInfo component6() {
        return this.custom;
    }

    @Nullable
    public final String component7() {
        return this.wifiPerformance;
    }

    @Nullable
    public final String component8() {
        return this.wifi56gPerformance;
    }

    @Nullable
    public final String component9() {
        return this.wanPort;
    }

    @NotNull
    public final SubOptionsInfo copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable FeatureInfo featureInfo, @Nullable FeatureInfo featureInfo2, @Nullable FeatureInfo featureInfo3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        return new SubOptionsInfo(bool, bool2, bool3, featureInfo, featureInfo2, featureInfo3, str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubOptionsInfo)) {
            return false;
        }
        SubOptionsInfo subOptionsInfo = (SubOptionsInfo) obj;
        return f0.g(this.isSupportLedDim, subOptionsInfo.isSupportLedDim) && f0.g(this.isSupportVoip, subOptionsInfo.isSupportVoip) && f0.g(this.isSupportUsb, subOptionsInfo.isSupportUsb) && f0.g(this.auto, subOptionsInfo.auto) && f0.g(this.standby, subOptionsInfo.standby) && f0.g(this.custom, subOptionsInfo.custom) && f0.g(this.wifiPerformance, subOptionsInfo.wifiPerformance) && f0.g(this.wifi56gPerformance, subOptionsInfo.wifi56gPerformance) && f0.g(this.wanPort, subOptionsInfo.wanPort) && f0.g(this.lanPort, subOptionsInfo.lanPort) && f0.g(this.led, subOptionsInfo.led) && f0.g(this.voip, subOptionsInfo.voip) && f0.g(this.usb, subOptionsInfo.usb);
    }

    @Nullable
    public final FeatureInfo getAuto() {
        return this.auto;
    }

    @Nullable
    public final FeatureInfo getCustom() {
        return this.custom;
    }

    @Nullable
    public final String getLanPort() {
        return this.lanPort;
    }

    @Nullable
    public final String getLed() {
        return this.led;
    }

    @Nullable
    public final FeatureInfo getStandby() {
        return this.standby;
    }

    @Nullable
    public final String getUsb() {
        return this.usb;
    }

    @Nullable
    public final String getVoip() {
        return this.voip;
    }

    @Nullable
    public final String getWanPort() {
        return this.wanPort;
    }

    @Nullable
    public final String getWifi56gPerformance() {
        return this.wifi56gPerformance;
    }

    @Nullable
    public final String getWifiPerformance() {
        return this.wifiPerformance;
    }

    public int hashCode() {
        Boolean bool = this.isSupportLedDim;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isSupportVoip;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isSupportUsb;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        FeatureInfo featureInfo = this.auto;
        int hashCode4 = (hashCode3 + (featureInfo == null ? 0 : featureInfo.hashCode())) * 31;
        FeatureInfo featureInfo2 = this.standby;
        int hashCode5 = (hashCode4 + (featureInfo2 == null ? 0 : featureInfo2.hashCode())) * 31;
        FeatureInfo featureInfo3 = this.custom;
        int hashCode6 = (hashCode5 + (featureInfo3 == null ? 0 : featureInfo3.hashCode())) * 31;
        String str = this.wifiPerformance;
        int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.wifi56gPerformance;
        int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.wanPort;
        int hashCode9 = (hashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lanPort;
        int hashCode10 = (hashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.led;
        int hashCode11 = (hashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.voip;
        int hashCode12 = (hashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.usb;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return hashCode12 + i10;
    }

    @Nullable
    public final Boolean isSupportLedDim() {
        return this.isSupportLedDim;
    }

    @Nullable
    public final Boolean isSupportUsb() {
        return this.isSupportUsb;
    }

    @Nullable
    public final Boolean isSupportVoip() {
        return this.isSupportVoip;
    }

    public final void setAuto(@Nullable FeatureInfo featureInfo) {
        this.auto = featureInfo;
    }

    public final void setCustom(@Nullable FeatureInfo featureInfo) {
        this.custom = featureInfo;
    }

    public final void setLanPort(@Nullable String str) {
        this.lanPort = str;
    }

    public final void setLed(@Nullable String str) {
        this.led = str;
    }

    public final void setStandby(@Nullable FeatureInfo featureInfo) {
        this.standby = featureInfo;
    }

    public final void setSupportLedDim(@Nullable Boolean bool) {
        this.isSupportLedDim = bool;
    }

    public final void setSupportUsb(@Nullable Boolean bool) {
        this.isSupportUsb = bool;
    }

    public final void setSupportVoip(@Nullable Boolean bool) {
        this.isSupportVoip = bool;
    }

    public final void setUsb(@Nullable String str) {
        this.usb = str;
    }

    public final void setVoip(@Nullable String str) {
        this.voip = str;
    }

    public final void setWanPort(@Nullable String str) {
        this.wanPort = str;
    }

    public final void setWifi56gPerformance(@Nullable String str) {
        this.wifi56gPerformance = str;
    }

    public final void setWifiPerformance(@Nullable String str) {
        this.wifiPerformance = str;
    }

    @NotNull
    public String toString() {
        return "SubOptionsInfo(isSupportLedDim=" + this.isSupportLedDim + ", isSupportVoip=" + this.isSupportVoip + ", isSupportUsb=" + this.isSupportUsb + ", auto=" + this.auto + ", standby=" + this.standby + ", custom=" + this.custom + ", wifiPerformance=" + this.wifiPerformance + ", wifi56gPerformance=" + this.wifi56gPerformance + ", wanPort=" + this.wanPort + ", lanPort=" + this.lanPort + ", led=" + this.led + ", voip=" + this.voip + ", usb=" + this.usb + ')';
    }
}
