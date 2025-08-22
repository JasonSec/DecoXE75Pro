package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;", "Ljava/io/Serializable;", "spendTimeList", "", "Lcom/tplink/apps/data/report/model/SpentTimeBean;", "flowList", "Lcom/tplink/apps/data/report/model/FlowBean;", "(Ljava/util/List;Ljava/util/List;)V", "getFlowList", "()Ljava/util/List;", "setFlowList", "(Ljava/util/List;)V", "getSpendTimeList", "setSpendTimeList", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FamilyCareRankingBean implements Serializable {
    @Nullable
    private List<FlowBean> flowList;
    @Nullable
    private List<SpentTimeBean> spendTimeList;

    @JvmOverloads
    public FamilyCareRankingBean() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public FamilyCareRankingBean(@Nullable List<SpentTimeBean> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public FamilyCareRankingBean(@Nullable List<SpentTimeBean> list, @Nullable List<FlowBean> list2) {
        this.spendTimeList = list;
        this.flowList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FamilyCareRankingBean(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ FamilyCareRankingBean copy$default(FamilyCareRankingBean familyCareRankingBean, List<SpentTimeBean> list, List<FlowBean> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = familyCareRankingBean.spendTimeList;
        }
        if ((i10 & 2) != 0) {
            list2 = familyCareRankingBean.flowList;
        }
        return familyCareRankingBean.copy(list, list2);
    }

    @Nullable
    public final List<SpentTimeBean> component1() {
        return this.spendTimeList;
    }

    @Nullable
    public final List<FlowBean> component2() {
        return this.flowList;
    }

    @NotNull
    public final FamilyCareRankingBean copy(@Nullable List<SpentTimeBean> list, @Nullable List<FlowBean> list2) {
        return new FamilyCareRankingBean(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamilyCareRankingBean)) {
            return false;
        }
        FamilyCareRankingBean familyCareRankingBean = (FamilyCareRankingBean) obj;
        return f0.g(this.spendTimeList, familyCareRankingBean.spendTimeList) && f0.g(this.flowList, familyCareRankingBean.flowList);
    }

    @Nullable
    public final List<FlowBean> getFlowList() {
        return this.flowList;
    }

    @Nullable
    public final List<SpentTimeBean> getSpendTimeList() {
        return this.spendTimeList;
    }

    public int hashCode() {
        List<SpentTimeBean> list = this.spendTimeList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<FlowBean> list2 = this.flowList;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setFlowList(@Nullable List<FlowBean> list) {
        this.flowList = list;
    }

    public final void setSpendTimeList(@Nullable List<SpentTimeBean> list) {
        this.spendTimeList = list;
    }

    @NotNull
    public String toString() {
        return "FamilyCareRankingBean(spendTimeList=" + this.spendTimeList + ", flowList=" + this.flowList + ')';
    }
}
