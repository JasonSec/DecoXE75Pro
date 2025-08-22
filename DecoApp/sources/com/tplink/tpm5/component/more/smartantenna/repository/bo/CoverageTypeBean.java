package com.tplink.tpm5.component.more.smartantenna.repository.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/more/smartantenna/repository/bo/CoverageTypeBean;", "", "coverageType", "", "(Ljava/lang/String;)V", "getCoverageType", "()Ljava/lang/String;", "setCoverageType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CoverageTypeBean {
    @SerializedName("coverage_type")
    @NotNull
    private String coverageType;

    public CoverageTypeBean(@NotNull String str) {
        f0.p(str, "coverageType");
        this.coverageType = str;
    }

    public static /* synthetic */ CoverageTypeBean copy$default(CoverageTypeBean coverageTypeBean, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coverageTypeBean.coverageType;
        }
        return coverageTypeBean.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.coverageType;
    }

    @NotNull
    public final CoverageTypeBean copy(@NotNull String str) {
        f0.p(str, "coverageType");
        return new CoverageTypeBean(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoverageTypeBean) && f0.g(this.coverageType, ((CoverageTypeBean) obj).coverageType);
    }

    @NotNull
    public final String getCoverageType() {
        return this.coverageType;
    }

    public int hashCode() {
        return this.coverageType.hashCode();
    }

    public final void setCoverageType(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.coverageType = str;
    }

    @NotNull
    public String toString() {
        return "CoverageTypeBean(coverageType=" + this.coverageType + ')';
    }
}
