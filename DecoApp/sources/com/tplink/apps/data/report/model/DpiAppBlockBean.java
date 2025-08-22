package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/report/model/DpiAppBlockBean;", "Ljava/io/Serializable;", "categoryId", "", "categoryName", "", "appId", "appName", "(ILjava/lang/String;ILjava/lang/String;)V", "getAppId", "()I", "getAppName", "()Ljava/lang/String;", "getCategoryId", "getCategoryName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DpiAppBlockBean implements Serializable {
    private final int appId;
    @Nullable
    private final String appName;
    private final int categoryId;
    @Nullable
    private final String categoryName;

    @JvmOverloads
    public DpiAppBlockBean() {
        this(0, (String) null, 0, (String) null, 15, (u) null);
    }

    @JvmOverloads
    public DpiAppBlockBean(int i10) {
        this(i10, (String) null, 0, (String) null, 14, (u) null);
    }

    @JvmOverloads
    public DpiAppBlockBean(int i10, @Nullable String str) {
        this(i10, str, 0, (String) null, 12, (u) null);
    }

    @JvmOverloads
    public DpiAppBlockBean(int i10, @Nullable String str, int i11) {
        this(i10, str, i11, (String) null, 8, (u) null);
    }

    @JvmOverloads
    public DpiAppBlockBean(int i10, @Nullable String str, int i11, @Nullable String str2) {
        this.categoryId = i10;
        this.categoryName = str;
        this.appId = i11;
        this.appName = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiAppBlockBean(int i10, String str, int i11, String str2, int i12, u uVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ DpiAppBlockBean copy$default(DpiAppBlockBean dpiAppBlockBean, int i10, String str, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = dpiAppBlockBean.categoryId;
        }
        if ((i12 & 2) != 0) {
            str = dpiAppBlockBean.categoryName;
        }
        if ((i12 & 4) != 0) {
            i11 = dpiAppBlockBean.appId;
        }
        if ((i12 & 8) != 0) {
            str2 = dpiAppBlockBean.appName;
        }
        return dpiAppBlockBean.copy(i10, str, i11, str2);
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

    @NotNull
    public final DpiAppBlockBean copy(int i10, @Nullable String str, int i11, @Nullable String str2) {
        return new DpiAppBlockBean(i10, str, i11, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiAppBlockBean)) {
            return false;
        }
        DpiAppBlockBean dpiAppBlockBean = (DpiAppBlockBean) obj;
        return this.categoryId == dpiAppBlockBean.categoryId && f0.g(this.categoryName, dpiAppBlockBean.categoryName) && this.appId == dpiAppBlockBean.appId && f0.g(this.appName, dpiAppBlockBean.appName);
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

    public int hashCode() {
        int hashCode = Integer.hashCode(this.categoryId) * 31;
        String str = this.categoryName;
        int i10 = 0;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.appId)) * 31;
        String str2 = this.appName;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "DpiAppBlockBean(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", appId=" + this.appId + ", appName=" + this.appName + ')';
    }
}
