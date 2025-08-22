package com.tplink.apps.data.tss.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\nHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u0010¨\u0006)"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssResourceBean;", "Ljava/io/Serializable;", "brandType", "", "deviceType", "deviceModel", "deviceHwVer", "countryCode", "shellColor", "defaultImageRes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBrandType", "()Ljava/lang/String;", "getCountryCode", "setCountryCode", "(Ljava/lang/String;)V", "getDefaultImageRes", "()I", "setDefaultImageRes", "(I)V", "getDeviceHwVer", "setDeviceHwVer", "getDeviceModel", "getDeviceType", "getShellColor", "setShellColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TssResourceBean implements Serializable {
    @NotNull
    private final String brandType;
    @NotNull
    private String countryCode;
    private int defaultImageRes;
    @NotNull
    private String deviceHwVer;
    @NotNull
    private final String deviceModel;
    @NotNull
    private final String deviceType;
    @NotNull
    private String shellColor;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssResourceBean(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, 0, 120, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssResourceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, 0, 112, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        f0.p(str4, "deviceHwVer");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TssResourceBean(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15, @org.jetbrains.annotations.NotNull java.lang.String r16) {
        /*
            r11 = this;
            java.lang.String r0 = "brandType"
            r2 = r12
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "deviceType"
            r3 = r13
            kotlin.jvm.internal.f0.p(r13, r0)
            java.lang.String r0 = "deviceModel"
            r4 = r14
            kotlin.jvm.internal.f0.p(r14, r0)
            java.lang.String r0 = "deviceHwVer"
            r5 = r15
            kotlin.jvm.internal.f0.p(r15, r0)
            java.lang.String r0 = "countryCode"
            r6 = r16
            kotlin.jvm.internal.f0.p(r6, r0)
            r7 = 0
            r8 = 0
            r9 = 96
            r10 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssResourceBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TssResourceBean(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15, @org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17) {
        /*
            r11 = this;
            java.lang.String r0 = "brandType"
            r2 = r12
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "deviceType"
            r3 = r13
            kotlin.jvm.internal.f0.p(r13, r0)
            java.lang.String r0 = "deviceModel"
            r4 = r14
            kotlin.jvm.internal.f0.p(r14, r0)
            java.lang.String r0 = "deviceHwVer"
            r5 = r15
            kotlin.jvm.internal.f0.p(r15, r0)
            java.lang.String r0 = "countryCode"
            r6 = r16
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "shellColor"
            r7 = r17
            kotlin.jvm.internal.f0.p(r7, r0)
            r8 = 0
            r9 = 64
            r10 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssResourceBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmOverloads
    public TssResourceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10) {
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        f0.p(str4, "deviceHwVer");
        f0.p(str5, "countryCode");
        f0.p(str6, "shellColor");
        this.brandType = str;
        this.deviceType = str2;
        this.deviceModel = str3;
        this.deviceHwVer = str4;
        this.countryCode = str5;
        this.shellColor = str6;
        this.defaultImageRes = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TssResourceBean(String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, u uVar) {
        this(str, str2, str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? 0 : i10);
    }

    public static /* synthetic */ TssResourceBean copy$default(TssResourceBean tssResourceBean, String str, String str2, String str3, String str4, String str5, String str6, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tssResourceBean.brandType;
        }
        if ((i11 & 2) != 0) {
            str2 = tssResourceBean.deviceType;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = tssResourceBean.deviceModel;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = tssResourceBean.deviceHwVer;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = tssResourceBean.countryCode;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            str6 = tssResourceBean.shellColor;
        }
        String str11 = str6;
        if ((i11 & 64) != 0) {
            i10 = tssResourceBean.defaultImageRes;
        }
        return tssResourceBean.copy(str, str7, str8, str9, str10, str11, i10);
    }

    @NotNull
    public final String component1() {
        return this.brandType;
    }

    @NotNull
    public final String component2() {
        return this.deviceType;
    }

    @NotNull
    public final String component3() {
        return this.deviceModel;
    }

    @NotNull
    public final String component4() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String component5() {
        return this.countryCode;
    }

    @NotNull
    public final String component6() {
        return this.shellColor;
    }

    public final int component7() {
        return this.defaultImageRes;
    }

    @NotNull
    public final TssResourceBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10) {
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        f0.p(str4, "deviceHwVer");
        f0.p(str5, "countryCode");
        f0.p(str6, "shellColor");
        return new TssResourceBean(str, str2, str3, str4, str5, str6, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssResourceBean)) {
            return false;
        }
        TssResourceBean tssResourceBean = (TssResourceBean) obj;
        return f0.g(this.brandType, tssResourceBean.brandType) && f0.g(this.deviceType, tssResourceBean.deviceType) && f0.g(this.deviceModel, tssResourceBean.deviceModel) && f0.g(this.deviceHwVer, tssResourceBean.deviceHwVer) && f0.g(this.countryCode, tssResourceBean.countryCode) && f0.g(this.shellColor, tssResourceBean.shellColor) && this.defaultImageRes == tssResourceBean.defaultImageRes;
    }

    @NotNull
    public final String getBrandType() {
        return this.brandType;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final int getDefaultImageRes() {
        return this.defaultImageRes;
    }

    @NotNull
    public final String getDeviceHwVer() {
        return this.deviceHwVer;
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
    public final String getShellColor() {
        return this.shellColor;
    }

    public int hashCode() {
        return (((((((((((this.brandType.hashCode() * 31) + this.deviceType.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.deviceHwVer.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.shellColor.hashCode()) * 31) + Integer.hashCode(this.defaultImageRes);
    }

    public final void setCountryCode(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setDefaultImageRes(int i10) {
        this.defaultImageRes = i10;
    }

    public final void setDeviceHwVer(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceHwVer = str;
    }

    public final void setShellColor(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.shellColor = str;
    }

    @NotNull
    public String toString() {
        return "TssResourceBean(brandType=" + this.brandType + ", deviceType=" + this.deviceType + ", deviceModel=" + this.deviceModel + ", deviceHwVer=" + this.deviceHwVer + ", countryCode=" + this.countryCode + ", shellColor=" + this.shellColor + ", defaultImageRes=" + this.defaultImageRes + ')';
    }
}
