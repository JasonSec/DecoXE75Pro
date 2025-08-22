package com.tplink.apps.feature.smart.onboarding.bean;

import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001a\b\b\u0018\u0000 42\u00020\u0001:\u00015Bm\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b2\u00103J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jq\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\"\u0010!R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b#\u0010!\"\u0004\b$\u0010%R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010%R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010%R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010%R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b,\u0010!\"\u0004\b-\u0010%R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010%R$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b0\u0010!\"\u0004\b1\u0010%¨\u00066"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean;", "Ljava/io/Serializable;", "", "isQrCodeResultValid", "isDefaultSsidValid", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "rawText", "qrText", "deviceModel", "ssid", "password", "type", "deviceMac", "deviceCountry", "deviceHwVer", "copy", "", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getRawText", "()Ljava/lang/String;", "getQrText", "getDeviceModel", "setDeviceModel", "(Ljava/lang/String;)V", "getSsid", "setSsid", "getPassword", "setPassword", "getType", "setType", "getDeviceMac", "setDeviceMac", "getDeviceCountry", "setDeviceCountry", "getDeviceHwVer", "setDeviceHwVer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Companion", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class OcrAnalyzeResultBean implements Serializable {
    @NotNull
    private static final a Companion = new a((u) null);
    @NotNull
    @Deprecated
    public static final String OCR_SSID_REGEX = "^(Deco_)[a-fA-F\\d]{4}$";
    @NotNull
    @Deprecated
    public static final String WIFI_QR_CODE_TEXT_REGEX = "^(WIFI:)(T:[\\s\\S]+;)(S:[\\s\\S]+;)(P:[\\s\\S]*;)(M:[\\s\\S]+;)(C:[\\s\\S]+;)(V:[\\s\\S]+;);([\\s\\S]*)$";
    @Nullable
    private String deviceCountry;
    @Nullable
    private String deviceHwVer;
    @Nullable
    private String deviceMac;
    @NotNull
    private String deviceModel;
    @Nullable
    private String password;
    @Nullable
    private final String qrText;
    @NotNull
    private final String rawText;
    @Nullable
    private String ssid;
    @Nullable
    private String type;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean$a;", "", "", "OCR_SSID_REGEX", "Ljava/lang/String;", "WIFI_QR_CODE_TEXT_REGEX", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public OcrAnalyzeResultBean(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        f0.p(str, "rawText");
        f0.p(str3, "deviceModel");
        this.rawText = str;
        this.qrText = str2;
        this.deviceModel = str3;
        this.ssid = str4;
        this.password = str5;
        this.type = str6;
        this.deviceMac = str7;
        this.deviceCountry = str8;
        this.deviceHwVer = str9;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ OcrAnalyzeResultBean(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19, kotlin.jvm.internal.u r20) {
        /*
            r9 = this;
            r0 = r19
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 4
            java.lang.String r4 = ""
            if (r3 == 0) goto L_0x0012
            r3 = r4
            goto L_0x0013
        L_0x0012:
            r3 = r12
        L_0x0013:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0019
            r5 = r2
            goto L_0x001a
        L_0x0019:
            r5 = r13
        L_0x001a:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x001f
            goto L_0x0020
        L_0x001f:
            r4 = r14
        L_0x0020:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0027
        L_0x0026:
            r6 = r15
        L_0x0027:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r16
        L_0x002f:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r17
        L_0x0037:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r2 = r18
        L_0x003e:
            r11 = r9
            r12 = r10
            r13 = r1
            r14 = r3
            r15 = r5
            r16 = r4
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.bean.OcrAnalyzeResultBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ OcrAnalyzeResultBean copy$default(OcrAnalyzeResultBean ocrAnalyzeResultBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        OcrAnalyzeResultBean ocrAnalyzeResultBean2 = ocrAnalyzeResultBean;
        int i11 = i10;
        return ocrAnalyzeResultBean.copy((i11 & 1) != 0 ? ocrAnalyzeResultBean2.rawText : str, (i11 & 2) != 0 ? ocrAnalyzeResultBean2.qrText : str2, (i11 & 4) != 0 ? ocrAnalyzeResultBean2.deviceModel : str3, (i11 & 8) != 0 ? ocrAnalyzeResultBean2.ssid : str4, (i11 & 16) != 0 ? ocrAnalyzeResultBean2.password : str5, (i11 & 32) != 0 ? ocrAnalyzeResultBean2.type : str6, (i11 & 64) != 0 ? ocrAnalyzeResultBean2.deviceMac : str7, (i11 & 128) != 0 ? ocrAnalyzeResultBean2.deviceCountry : str8, (i11 & 256) != 0 ? ocrAnalyzeResultBean2.deviceHwVer : str9);
    }

    @NotNull
    public final String component1() {
        return this.rawText;
    }

    @Nullable
    public final String component2() {
        return this.qrText;
    }

    @NotNull
    public final String component3() {
        return this.deviceModel;
    }

    @Nullable
    public final String component4() {
        return this.ssid;
    }

    @Nullable
    public final String component5() {
        return this.password;
    }

    @Nullable
    public final String component6() {
        return this.type;
    }

    @Nullable
    public final String component7() {
        return this.deviceMac;
    }

    @Nullable
    public final String component8() {
        return this.deviceCountry;
    }

    @Nullable
    public final String component9() {
        return this.deviceHwVer;
    }

    @NotNull
    public final OcrAnalyzeResultBean copy(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        f0.p(str, "rawText");
        f0.p(str3, "deviceModel");
        return new OcrAnalyzeResultBean(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OcrAnalyzeResultBean)) {
            return false;
        }
        OcrAnalyzeResultBean ocrAnalyzeResultBean = (OcrAnalyzeResultBean) obj;
        return f0.g(this.rawText, ocrAnalyzeResultBean.rawText) && f0.g(this.qrText, ocrAnalyzeResultBean.qrText) && f0.g(this.deviceModel, ocrAnalyzeResultBean.deviceModel) && f0.g(this.ssid, ocrAnalyzeResultBean.ssid) && f0.g(this.password, ocrAnalyzeResultBean.password) && f0.g(this.type, ocrAnalyzeResultBean.type) && f0.g(this.deviceMac, ocrAnalyzeResultBean.deviceMac) && f0.g(this.deviceCountry, ocrAnalyzeResultBean.deviceCountry) && f0.g(this.deviceHwVer, ocrAnalyzeResultBean.deviceHwVer);
    }

    @Nullable
    public final String getDeviceCountry() {
        return this.deviceCountry;
    }

    @Nullable
    public final String getDeviceHwVer() {
        return this.deviceHwVer;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    public final String getQrText() {
        return this.qrText;
    }

    @NotNull
    public final String getRawText() {
        return this.rawText;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.rawText.hashCode() * 31;
        String str = this.qrText;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deviceModel.hashCode()) * 31;
        String str2 = this.ssid;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.password;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceMac;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceCountry;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceHwVer;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return hashCode7 + i10;
    }

    public final boolean isDefaultSsidValid() {
        String str = this.ssid;
        if (str == null) {
            return false;
        }
        Pattern compile = Pattern.compile("^(Deco_)[a-fA-F\\d]{4}$");
        f0.o(compile, "compile(OCR_SSID_REGEX)");
        return new Regex(compile).matches(str);
    }

    public final boolean isQrCodeResultValid() {
        String str = this.qrText;
        if (str != null) {
            Pattern compile = Pattern.compile("^(WIFI:)(T:[\\s\\S]+;)(S:[\\s\\S]+;)(P:[\\s\\S]*;)(M:[\\s\\S]+;)(C:[\\s\\S]+;)(V:[\\s\\S]+;);([\\s\\S]*)$");
            f0.o(compile, "compile(WIFI_QR_CODE_TEXT_REGEX)");
            return new Regex(compile).matches(str);
        }
    }

    public final void setDeviceCountry(@Nullable String str) {
        this.deviceCountry = str;
    }

    public final void setDeviceHwVer(@Nullable String str) {
        this.deviceHwVer = str;
    }

    public final void setDeviceMac(@Nullable String str) {
        this.deviceMac = str;
    }

    public final void setDeviceModel(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceModel = str;
    }

    public final void setPassword(@Nullable String str) {
        this.password = str;
    }

    public final void setSsid(@Nullable String str) {
        this.ssid = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "OcrAnalyzeResult(deviceModel='" + this.deviceModel + "', ssid=" + this.ssid + ", password=" + this.password + ", type=" + this.type + ", deviceMac=" + this.deviceMac + ", deviceCountry=" + this.deviceCountry + ", deviceHwVer=" + this.deviceHwVer + ')';
    }
}
