package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/report/model/SmartBean;", "Ljava/io/Serializable;", "totalCount", "", "ruleList", "", "Lcom/tplink/apps/data/report/model/SmartInfoBean;", "(ILjava/util/List;)V", "getRuleList", "()Ljava/util/List;", "setRuleList", "(Ljava/util/List;)V", "getTotalCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartBean implements Serializable {
    @Nullable
    private List<SmartInfoBean> ruleList;
    private final int totalCount;

    @JvmOverloads
    public SmartBean(int i10) {
        this(i10, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public SmartBean(int i10, @Nullable List<SmartInfoBean> list) {
        this.totalCount = i10;
        this.ruleList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SmartBean(int i10, List list, int i11, u uVar) {
        this(i10, (i11 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ SmartBean copy$default(SmartBean smartBean, int i10, List<SmartInfoBean> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = smartBean.totalCount;
        }
        if ((i11 & 2) != 0) {
            list = smartBean.ruleList;
        }
        return smartBean.copy(i10, list);
    }

    public final int component1() {
        return this.totalCount;
    }

    @Nullable
    public final List<SmartInfoBean> component2() {
        return this.ruleList;
    }

    @NotNull
    public final SmartBean copy(int i10, @Nullable List<SmartInfoBean> list) {
        return new SmartBean(i10, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartBean)) {
            return false;
        }
        SmartBean smartBean = (SmartBean) obj;
        return this.totalCount == smartBean.totalCount && f0.g(this.ruleList, smartBean.ruleList);
    }

    @Nullable
    public final List<SmartInfoBean> getRuleList() {
        return this.ruleList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.totalCount) * 31;
        List<SmartInfoBean> list = this.ruleList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setRuleList(@Nullable List<SmartInfoBean> list) {
        this.ruleList = list;
    }

    @NotNull
    public String toString() {
        return "SmartBean(totalCount=" + this.totalCount + ", ruleList=" + this.ruleList + ')';
    }
}
