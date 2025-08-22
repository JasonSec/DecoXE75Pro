package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "Ljava/io/Serializable;", "antivirusAnalysis", "Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "familyCareAnalysis", "Lcom/tplink/apps/data/report/model/ParentControlReportBean;", "smart", "Lcom/tplink/apps/data/report/model/SmartReportBean;", "(Lcom/tplink/apps/data/report/model/AntivirusReportBean;Lcom/tplink/apps/data/report/model/ParentControlReportBean;Lcom/tplink/apps/data/report/model/SmartReportBean;)V", "getAntivirusAnalysis", "()Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "setAntivirusAnalysis", "(Lcom/tplink/apps/data/report/model/AntivirusReportBean;)V", "getFamilyCareAnalysis", "()Lcom/tplink/apps/data/report/model/ParentControlReportBean;", "getSmart", "()Lcom/tplink/apps/data/report/model/SmartReportBean;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MonthlyReportResult implements Serializable {
    @Nullable
    private AntivirusReportBean antivirusAnalysis;
    @Nullable
    private final ParentControlReportBean familyCareAnalysis;
    @Nullable
    private final SmartReportBean smart;

    @JvmOverloads
    public MonthlyReportResult() {
        this((AntivirusReportBean) null, (ParentControlReportBean) null, (SmartReportBean) null, 7, (u) null);
    }

    @JvmOverloads
    public MonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean) {
        this(antivirusReportBean, (ParentControlReportBean) null, (SmartReportBean) null, 6, (u) null);
    }

    @JvmOverloads
    public MonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean, @Nullable ParentControlReportBean parentControlReportBean) {
        this(antivirusReportBean, parentControlReportBean, (SmartReportBean) null, 4, (u) null);
    }

    @JvmOverloads
    public MonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean, @Nullable ParentControlReportBean parentControlReportBean, @Nullable SmartReportBean smartReportBean) {
        this.antivirusAnalysis = antivirusReportBean;
        this.familyCareAnalysis = parentControlReportBean;
        this.smart = smartReportBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MonthlyReportResult(AntivirusReportBean antivirusReportBean, ParentControlReportBean parentControlReportBean, SmartReportBean smartReportBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : antivirusReportBean, (i10 & 2) != 0 ? null : parentControlReportBean, (i10 & 4) != 0 ? null : smartReportBean);
    }

    public static /* synthetic */ MonthlyReportResult copy$default(MonthlyReportResult monthlyReportResult, AntivirusReportBean antivirusReportBean, ParentControlReportBean parentControlReportBean, SmartReportBean smartReportBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            antivirusReportBean = monthlyReportResult.antivirusAnalysis;
        }
        if ((i10 & 2) != 0) {
            parentControlReportBean = monthlyReportResult.familyCareAnalysis;
        }
        if ((i10 & 4) != 0) {
            smartReportBean = monthlyReportResult.smart;
        }
        return monthlyReportResult.copy(antivirusReportBean, parentControlReportBean, smartReportBean);
    }

    @Nullable
    public final AntivirusReportBean component1() {
        return this.antivirusAnalysis;
    }

    @Nullable
    public final ParentControlReportBean component2() {
        return this.familyCareAnalysis;
    }

    @Nullable
    public final SmartReportBean component3() {
        return this.smart;
    }

    @NotNull
    public final MonthlyReportResult copy(@Nullable AntivirusReportBean antivirusReportBean, @Nullable ParentControlReportBean parentControlReportBean, @Nullable SmartReportBean smartReportBean) {
        return new MonthlyReportResult(antivirusReportBean, parentControlReportBean, smartReportBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MonthlyReportResult)) {
            return false;
        }
        MonthlyReportResult monthlyReportResult = (MonthlyReportResult) obj;
        return f0.g(this.antivirusAnalysis, monthlyReportResult.antivirusAnalysis) && f0.g(this.familyCareAnalysis, monthlyReportResult.familyCareAnalysis) && f0.g(this.smart, monthlyReportResult.smart);
    }

    @Nullable
    public final AntivirusReportBean getAntivirusAnalysis() {
        return this.antivirusAnalysis;
    }

    @Nullable
    public final ParentControlReportBean getFamilyCareAnalysis() {
        return this.familyCareAnalysis;
    }

    @Nullable
    public final SmartReportBean getSmart() {
        return this.smart;
    }

    public int hashCode() {
        AntivirusReportBean antivirusReportBean = this.antivirusAnalysis;
        int i10 = 0;
        int hashCode = (antivirusReportBean == null ? 0 : antivirusReportBean.hashCode()) * 31;
        ParentControlReportBean parentControlReportBean = this.familyCareAnalysis;
        int hashCode2 = (hashCode + (parentControlReportBean == null ? 0 : parentControlReportBean.hashCode())) * 31;
        SmartReportBean smartReportBean = this.smart;
        if (smartReportBean != null) {
            i10 = smartReportBean.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setAntivirusAnalysis(@Nullable AntivirusReportBean antivirusReportBean) {
        this.antivirusAnalysis = antivirusReportBean;
    }

    @NotNull
    public String toString() {
        return "MonthlyReportResult(antivirusAnalysis=" + this.antivirusAnalysis + ", familyCareAnalysis=" + this.familyCareAnalysis + ", smart=" + this.smart + ')';
    }
}
