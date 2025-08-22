package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wj.c;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001a\b\b\u0018\u0000 92\u00020\u0001:\u0001:Bm\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b7\u00108J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0002J\b\u0010\u000b\u001a\u00020\bH\u0016J\t\u0010\f\u001a\u00020\bHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u000e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003Jq\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010 \u001a\u00020\u001fHÖ\u0001J\u0013\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003R\u0017\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b'\u0010&R\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010$\u001a\u0004\b(\u0010&\"\u0004\b)\u0010*R$\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010*R$\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010*R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010$\u001a\u0004\b/\u0010&\"\u0004\b0\u0010*R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010$\u001a\u0004\b1\u0010&\"\u0004\b2\u0010*R$\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010$\u001a\u0004\b3\u0010&\"\u0004\b4\u0010*R$\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010$\u001a\u0004\b5\u0010&\"\u0004\b6\u0010*¨\u0006;"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrAnalyzeResult;", "Ljava/io/Serializable;", "", "isQrCodeResultValid", "isDefaultSsidValid", "Lcom/tplink/tpm5/component/quicksetup/bean/OnboardingDeviceModel;", "getOnboardingDeviceModel", "isOnboardingDeviceModelValid", "", "getDeviceModelAbbr", "isDefaultSupportGateway", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "rawText", "qrText", "deviceModel", "ssid", "password", "type", "deviceMac", "deviceCountry", "deviceHwVer", "copy", "", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getRawText", "()Ljava/lang/String;", "getQrText", "getDeviceModel", "setDeviceModel", "(Ljava/lang/String;)V", "getSsid", "setSsid", "getPassword", "setPassword", "getType", "setType", "getDeviceMac", "setDeviceMac", "getDeviceCountry", "setDeviceCountry", "getDeviceHwVer", "setDeviceHwVer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Companion", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OcrAnalyzeResult implements Serializable {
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrAnalyzeResult$a;", "", "", "OCR_SSID_REGEX", "Ljava/lang/String;", "WIFI_QR_CODE_TEXT_REGEX", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public OcrAnalyzeResult(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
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
    public /* synthetic */ OcrAnalyzeResult(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19, kotlin.jvm.internal.u r20) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ OcrAnalyzeResult copy$default(OcrAnalyzeResult ocrAnalyzeResult, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        OcrAnalyzeResult ocrAnalyzeResult2 = ocrAnalyzeResult;
        int i11 = i10;
        return ocrAnalyzeResult.copy((i11 & 1) != 0 ? ocrAnalyzeResult2.rawText : str, (i11 & 2) != 0 ? ocrAnalyzeResult2.qrText : str2, (i11 & 4) != 0 ? ocrAnalyzeResult2.deviceModel : str3, (i11 & 8) != 0 ? ocrAnalyzeResult2.ssid : str4, (i11 & 16) != 0 ? ocrAnalyzeResult2.password : str5, (i11 & 32) != 0 ? ocrAnalyzeResult2.type : str6, (i11 & 64) != 0 ? ocrAnalyzeResult2.deviceMac : str7, (i11 & 128) != 0 ? ocrAnalyzeResult2.deviceCountry : str8, (i11 & 256) != 0 ? ocrAnalyzeResult2.deviceHwVer : str9);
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
    public final OcrAnalyzeResult copy(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        f0.p(str, "rawText");
        f0.p(str3, "deviceModel");
        return new OcrAnalyzeResult(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OcrAnalyzeResult)) {
            return false;
        }
        OcrAnalyzeResult ocrAnalyzeResult = (OcrAnalyzeResult) obj;
        return f0.g(this.rawText, ocrAnalyzeResult.rawText) && f0.g(this.qrText, ocrAnalyzeResult.qrText) && f0.g(this.deviceModel, ocrAnalyzeResult.deviceModel) && f0.g(this.ssid, ocrAnalyzeResult.ssid) && f0.g(this.password, ocrAnalyzeResult.password) && f0.g(this.type, ocrAnalyzeResult.type) && f0.g(this.deviceMac, ocrAnalyzeResult.deviceMac) && f0.g(this.deviceCountry, ocrAnalyzeResult.deviceCountry) && f0.g(this.deviceHwVer, ocrAnalyzeResult.deviceHwVer);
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

    @NotNull
    public final String getDeviceModelAbbr() {
        OnboardingDeviceModel fromModelForOcr = OnboardingDeviceModel.fromModelForOcr(this.deviceModel);
        String model = fromModelForOcr != null ? fromModelForOcr.getModel() : null;
        if (model != null) {
            return model;
        }
        String str = (String) StringsKt__StringsKt.T4(u.i2(u.i2(this.deviceModel, c.f87493e, "", true), "Deco_", "", true), new String[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR}, false, 0, 6, (Object) null).get(0);
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (str.charAt(i10) == '(') {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            return str;
        }
        String substring = str.substring(0, i10);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @Nullable
    public final OnboardingDeviceModel getOnboardingDeviceModel() {
        return OnboardingDeviceModel.fromModel(getDeviceModelAbbr());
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

    public final boolean isDefaultSupportGateway() {
        OnboardingDeviceModel onboardingDeviceModel = getOnboardingDeviceModel();
        if (onboardingDeviceModel != null) {
            return onboardingDeviceModel.isSupportGatewayDevice();
        }
        return true;
    }

    public final boolean isOnboardingDeviceModelValid() {
        return getOnboardingDeviceModel() != null;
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
