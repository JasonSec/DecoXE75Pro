package com.tplink.lib.networktoolsbox.ui.settings.model;

import com.google.gson.k;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0013\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\b\u0010*\u001a\u00020\u0003H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0004R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0004R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\u0004R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0004R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u0004R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u0004R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/model/FaqsParamBean;", "", "appType", "", "(Ljava/lang/String;)V", "appLogFileName", "getAppLogFileName", "()Ljava/lang/String;", "setAppLogFileName", "getAppType", "setAppType", "appVersion", "getAppVersion", "setAppVersion", "area", "getArea", "setArea", "country", "getCountry", "setCountry", "mobileOsVersion", "getMobileOsVersion", "setMobileOsVersion", "mobileType", "getMobileType", "setMobileType", "timeStamp", "getTimeStamp", "setTimeStamp", "uploadLogSupport", "", "getUploadLogSupport", "()Ljava/lang/Boolean;", "setUploadLogSupport", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FaqsParamBean {
    @Nullable
    private String appLogFileName;
    @NotNull
    private String appType;
    @Nullable
    private String appVersion;
    @Nullable
    private String area;
    @Nullable
    private String country;
    @Nullable
    private String mobileOsVersion;
    @Nullable
    private String mobileType;
    @Nullable
    private String timeStamp;
    @Nullable
    private Boolean uploadLogSupport;

    public FaqsParamBean(@NotNull String str) {
        f0.p(str, "appType");
        this.appType = str;
    }

    public static /* synthetic */ FaqsParamBean copy$default(FaqsParamBean faqsParamBean, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = faqsParamBean.appType;
        }
        return faqsParamBean.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.appType;
    }

    @NotNull
    public final FaqsParamBean copy(@NotNull String str) {
        f0.p(str, "appType");
        return new FaqsParamBean(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FaqsParamBean) && f0.g(this.appType, ((FaqsParamBean) obj).appType);
    }

    @Nullable
    public final String getAppLogFileName() {
        return this.appLogFileName;
    }

    @NotNull
    public final String getAppType() {
        return this.appType;
    }

    @Nullable
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    public final String getArea() {
        return this.area;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getMobileOsVersion() {
        return this.mobileOsVersion;
    }

    @Nullable
    public final String getMobileType() {
        return this.mobileType;
    }

    @Nullable
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    @Nullable
    public final Boolean getUploadLogSupport() {
        return this.uploadLogSupport;
    }

    public int hashCode() {
        return this.appType.hashCode();
    }

    public final void setAppLogFileName(@Nullable String str) {
        this.appLogFileName = str;
    }

    public final void setAppType(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.appType = str;
    }

    public final void setAppVersion(@Nullable String str) {
        this.appVersion = str;
    }

    public final void setArea(@Nullable String str) {
        this.area = str;
    }

    public final void setCountry(@Nullable String str) {
        this.country = str;
    }

    public final void setMobileOsVersion(@Nullable String str) {
        this.mobileOsVersion = str;
    }

    public final void setMobileType(@Nullable String str) {
        this.mobileType = str;
    }

    public final void setTimeStamp(@Nullable String str) {
        this.timeStamp = str;
    }

    public final void setUploadLogSupport(@Nullable Boolean bool) {
        this.uploadLogSupport = bool;
    }

    @NotNull
    public String toString() {
        k kVar = new k();
        kVar.W("appLogFileName", this.appLogFileName);
        kVar.W("appType", this.appType);
        kVar.W("appVersion", this.appVersion);
        kVar.W("area", this.area);
        kVar.W("country", this.country);
        kVar.W("mobileOsVersion", this.mobileOsVersion);
        kVar.W("mobileType", this.mobileType);
        kVar.W("timeStamp", this.timeStamp);
        kVar.S("uploadLogSupport", this.uploadLogSupport);
        String iVar = kVar.toString();
        f0.o(iVar, "jsonObject.toString()");
        return iVar;
    }
}
