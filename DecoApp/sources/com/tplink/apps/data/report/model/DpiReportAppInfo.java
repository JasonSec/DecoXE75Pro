package com.tplink.apps.data.report.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/report/model/DpiReportAppInfo;", "Ljava/io/Serializable;", "categoryId", "", "categoryName", "", "appId", "appName", "elapsedTime", "traffic", "(ILjava/lang/String;ILjava/lang/String;II)V", "getAppId", "()I", "getAppName", "()Ljava/lang/String;", "getCategoryId", "getCategoryName", "getElapsedTime", "getTraffic", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class DpiReportAppInfo implements Serializable {
    private final int appId;
    @Nullable
    private final String appName;
    private final int categoryId;
    @Nullable
    private final String categoryName;
    private final int elapsedTime;
    private final int traffic;

    @JvmOverloads
    public DpiReportAppInfo(int i10, int i11) {
        this(i10, (String) null, i11, (String) null, 0, 0, 58, (u) null);
    }

    @JvmOverloads
    public DpiReportAppInfo(int i10, @Nullable String str, int i11) {
        this(i10, str, i11, (String) null, 0, 0, 56, (u) null);
    }

    @JvmOverloads
    public DpiReportAppInfo(int i10, @Nullable String str, int i11, @Nullable String str2) {
        this(i10, str, i11, str2, 0, 0, 48, (u) null);
    }

    @JvmOverloads
    public DpiReportAppInfo(int i10, @Nullable String str, int i11, @Nullable String str2, int i12) {
        this(i10, str, i11, str2, i12, 0, 32, (u) null);
    }

    @JvmOverloads
    public DpiReportAppInfo(int i10, @Nullable String str, int i11, @Nullable String str2, int i12, int i13) {
        this.categoryId = i10;
        this.categoryName = str;
        this.appId = i11;
        this.appName = str2;
        this.elapsedTime = i12;
        this.traffic = i13;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiReportAppInfo(int i10, String str, int i11, String str2, int i12, int i13, int i14, u uVar) {
        this(i10, (i14 & 2) != 0 ? null : str, i11, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? 0 : i13);
    }

    public static /* synthetic */ DpiReportAppInfo copy$default(DpiReportAppInfo dpiReportAppInfo, int i10, String str, int i11, String str2, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = dpiReportAppInfo.categoryId;
        }
        if ((i14 & 2) != 0) {
            str = dpiReportAppInfo.categoryName;
        }
        String str3 = str;
        if ((i14 & 4) != 0) {
            i11 = dpiReportAppInfo.appId;
        }
        int i15 = i11;
        if ((i14 & 8) != 0) {
            str2 = dpiReportAppInfo.appName;
        }
        String str4 = str2;
        if ((i14 & 16) != 0) {
            i12 = dpiReportAppInfo.elapsedTime;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = dpiReportAppInfo.traffic;
        }
        return dpiReportAppInfo.copy(i10, str3, i15, str4, i16, i13);
    }

    public final int component1() {
        return this.categoryId;
    }

    @Nullable
    public final String component2() {
        return this.categoryName;
    }

    public final int component3() {
        return this.appId;
    }

    @Nullable
    public final String component4() {
        return this.appName;
    }

    public final int component5() {
        return this.elapsedTime;
    }

    public final int component6() {
        return this.traffic;
    }

    @NotNull
    public final DpiReportAppInfo copy(int i10, @Nullable String str, int i11, @Nullable String str2, int i12, int i13) {
        return new DpiReportAppInfo(i10, str, i11, str2, i12, i13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiReportAppInfo)) {
            return false;
        }
        DpiReportAppInfo dpiReportAppInfo = (DpiReportAppInfo) obj;
        return this.categoryId == dpiReportAppInfo.categoryId && f0.g(this.categoryName, dpiReportAppInfo.categoryName) && this.appId == dpiReportAppInfo.appId && f0.g(this.appName, dpiReportAppInfo.appName) && this.elapsedTime == dpiReportAppInfo.elapsedTime && this.traffic == dpiReportAppInfo.traffic;
    }

    public final int getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getAppName() {
        return this.appName;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getElapsedTime() {
        return this.elapsedTime;
    }

    public final int getTraffic() {
        return this.traffic;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.categoryId) * 31;
        String str = this.categoryName;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.appId)) * 31;
        String str2 = this.appName;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((((hashCode2 + i10) * 31) + Integer.hashCode(this.elapsedTime)) * 31) + Integer.hashCode(this.traffic);
    }

    @NotNull
    public String toString() {
        return "DpiReportAppInfo(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", appId=" + this.appId + ", appName=" + this.appName + ", elapsedTime=" + this.elapsedTime + ", traffic=" + this.traffic + ')';
    }
}
