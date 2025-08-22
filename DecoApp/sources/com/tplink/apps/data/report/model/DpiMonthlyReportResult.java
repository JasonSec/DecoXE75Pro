package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "Ljava/io/Serializable;", "antivirusAnalysis", "Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "profileReportList", "", "Lcom/tplink/apps/data/report/model/DpiProfileReportBean;", "smart", "Lcom/tplink/apps/data/report/model/SmartReportBean;", "(Lcom/tplink/apps/data/report/model/AntivirusReportBean;Ljava/util/List;Lcom/tplink/apps/data/report/model/SmartReportBean;)V", "getAntivirusAnalysis", "()Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "setAntivirusAnalysis", "(Lcom/tplink/apps/data/report/model/AntivirusReportBean;)V", "getProfileReportList", "()Ljava/util/List;", "getSmart", "()Lcom/tplink/apps/data/report/model/SmartReportBean;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DpiMonthlyReportResult implements Serializable {
    @Nullable
    private AntivirusReportBean antivirusAnalysis;
    @Nullable
    private final List<DpiProfileReportBean> profileReportList;
    @Nullable
    private final SmartReportBean smart;

    @JvmOverloads
    public DpiMonthlyReportResult() {
        this((AntivirusReportBean) null, (List) null, (SmartReportBean) null, 7, (u) null);
    }

    @JvmOverloads
    public DpiMonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean) {
        this(antivirusReportBean, (List) null, (SmartReportBean) null, 6, (u) null);
    }

    @JvmOverloads
    public DpiMonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean, @Nullable List<DpiProfileReportBean> list) {
        this(antivirusReportBean, list, (SmartReportBean) null, 4, (u) null);
    }

    @JvmOverloads
    public DpiMonthlyReportResult(@Nullable AntivirusReportBean antivirusReportBean, @Nullable List<DpiProfileReportBean> list, @Nullable SmartReportBean smartReportBean) {
        this.antivirusAnalysis = antivirusReportBean;
        this.profileReportList = list;
        this.smart = smartReportBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiMonthlyReportResult(AntivirusReportBean antivirusReportBean, List list, SmartReportBean smartReportBean, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : antivirusReportBean, (i10 & 2) != 0 ? CollectionsKt__CollectionsKt.F() : list, (i10 & 4) != 0 ? null : smartReportBean);
    }

    public static /* synthetic */ DpiMonthlyReportResult copy$default(DpiMonthlyReportResult dpiMonthlyReportResult, AntivirusReportBean antivirusReportBean, List<DpiProfileReportBean> list, SmartReportBean smartReportBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            antivirusReportBean = dpiMonthlyReportResult.antivirusAnalysis;
        }
        if ((i10 & 2) != 0) {
            list = dpiMonthlyReportResult.profileReportList;
        }
        if ((i10 & 4) != 0) {
            smartReportBean = dpiMonthlyReportResult.smart;
        }
        return dpiMonthlyReportResult.copy(antivirusReportBean, list, smartReportBean);
    }

    @Nullable
    public final AntivirusReportBean component1() {
        return this.antivirusAnalysis;
    }

    @Nullable
    public final List<DpiProfileReportBean> component2() {
        return this.profileReportList;
    }

    @Nullable
    public final SmartReportBean component3() {
        return this.smart;
    }

    @NotNull
    public final DpiMonthlyReportResult copy(@Nullable AntivirusReportBean antivirusReportBean, @Nullable List<DpiProfileReportBean> list, @Nullable SmartReportBean smartReportBean) {
        return new DpiMonthlyReportResult(antivirusReportBean, list, smartReportBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpiMonthlyReportResult)) {
            return false;
        }
        DpiMonthlyReportResult dpiMonthlyReportResult = (DpiMonthlyReportResult) obj;
        return f0.g(this.antivirusAnalysis, dpiMonthlyReportResult.antivirusAnalysis) && f0.g(this.profileReportList, dpiMonthlyReportResult.profileReportList) && f0.g(this.smart, dpiMonthlyReportResult.smart);
    }

    @Nullable
    public final AntivirusReportBean getAntivirusAnalysis() {
        return this.antivirusAnalysis;
    }

    @Nullable
    public final List<DpiProfileReportBean> getProfileReportList() {
        return this.profileReportList;
    }

    @Nullable
    public final SmartReportBean getSmart() {
        return this.smart;
    }

    public int hashCode() {
        AntivirusReportBean antivirusReportBean = this.antivirusAnalysis;
        int i10 = 0;
        int hashCode = (antivirusReportBean == null ? 0 : antivirusReportBean.hashCode()) * 31;
        List<DpiProfileReportBean> list = this.profileReportList;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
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
        return "DpiMonthlyReportResult(antivirusAnalysis=" + this.antivirusAnalysis + ", profileReportList=" + this.profileReportList + ", smart=" + this.smart + ')';
    }
}
