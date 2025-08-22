package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/report/model/AntivirusScanBean;", "Ljava/io/Serializable;", "scanCount", "", "optimizationCount", "(II)V", "getOptimizationCount", "()I", "getScanCount", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusScanBean implements Serializable {
    private final int optimizationCount;
    private final int scanCount;

    public AntivirusScanBean() {
        this(0, 0, 3, (u) null);
    }

    public AntivirusScanBean(int i10, int i11) {
        this.scanCount = i10;
        this.optimizationCount = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusScanBean(int i10, int i11, int i12, u uVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    public static /* synthetic */ AntivirusScanBean copy$default(AntivirusScanBean antivirusScanBean, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = antivirusScanBean.scanCount;
        }
        if ((i12 & 2) != 0) {
            i11 = antivirusScanBean.optimizationCount;
        }
        return antivirusScanBean.copy(i10, i11);
    }

    public final int component1() {
        return this.scanCount;
    }

    public final int component2() {
        return this.optimizationCount;
    }

    @NotNull
    public final AntivirusScanBean copy(int i10, int i11) {
        return new AntivirusScanBean(i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusScanBean)) {
            return false;
        }
        AntivirusScanBean antivirusScanBean = (AntivirusScanBean) obj;
        return this.scanCount == antivirusScanBean.scanCount && this.optimizationCount == antivirusScanBean.optimizationCount;
    }

    public final int getOptimizationCount() {
        return this.optimizationCount;
    }

    public final int getScanCount() {
        return this.scanCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.scanCount) * 31) + Integer.hashCode(this.optimizationCount);
    }

    @NotNull
    public String toString() {
        return "AntivirusScanBean(scanCount=" + this.scanCount + ", optimizationCount=" + this.optimizationCount + ')';
    }
}
