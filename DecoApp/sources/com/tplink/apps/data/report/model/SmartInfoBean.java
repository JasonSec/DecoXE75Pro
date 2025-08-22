package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/report/model/SmartInfoBean;", "Ljava/io/Serializable;", "smartId", "", "smartName", "count", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getCount", "()I", "getSmartId", "()Ljava/lang/String;", "getSmartName", "setSmartName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartInfoBean implements Serializable {
    private final int count;
    @NotNull
    private final String smartId;
    @NotNull
    private String smartName;

    public SmartInfoBean(@NotNull String str, @NotNull String str2, int i10) {
        f0.p(str, "smartId");
        f0.p(str2, "smartName");
        this.smartId = str;
        this.smartName = str2;
        this.count = i10;
    }

    public static /* synthetic */ SmartInfoBean copy$default(SmartInfoBean smartInfoBean, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = smartInfoBean.smartId;
        }
        if ((i11 & 2) != 0) {
            str2 = smartInfoBean.smartName;
        }
        if ((i11 & 4) != 0) {
            i10 = smartInfoBean.count;
        }
        return smartInfoBean.copy(str, str2, i10);
    }

    @NotNull
    public final String component1() {
        return this.smartId;
    }

    @NotNull
    public final String component2() {
        return this.smartName;
    }

    public final int component3() {
        return this.count;
    }

    @NotNull
    public final SmartInfoBean copy(@NotNull String str, @NotNull String str2, int i10) {
        f0.p(str, "smartId");
        f0.p(str2, "smartName");
        return new SmartInfoBean(str, str2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartInfoBean)) {
            return false;
        }
        SmartInfoBean smartInfoBean = (SmartInfoBean) obj;
        return f0.g(this.smartId, smartInfoBean.smartId) && f0.g(this.smartName, smartInfoBean.smartName) && this.count == smartInfoBean.count;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getSmartId() {
        return this.smartId;
    }

    @NotNull
    public final String getSmartName() {
        return this.smartName;
    }

    public int hashCode() {
        return (((this.smartId.hashCode() * 31) + this.smartName.hashCode()) * 31) + Integer.hashCode(this.count);
    }

    public final void setSmartName(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.smartName = str;
    }

    @NotNull
    public String toString() {
        return "SmartInfoBean(smartId=" + this.smartId + ", smartName=" + this.smartName + ", count=" + this.count + ')';
    }
}
