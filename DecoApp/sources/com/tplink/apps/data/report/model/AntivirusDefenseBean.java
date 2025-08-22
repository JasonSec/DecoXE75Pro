package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;", "Ljava/io/Serializable;", "totalCount", "", "lastTotalCount", "dailyCountList", "", "(IILjava/util/List;)V", "getDailyCountList", "()Ljava/util/List;", "setDailyCountList", "(Ljava/util/List;)V", "getLastTotalCount", "()I", "setLastTotalCount", "(I)V", "getTotalCount", "setTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AntivirusDefenseBean implements Serializable {
    @Nullable
    private List<Integer> dailyCountList;
    private int lastTotalCount;
    private int totalCount;

    @JvmOverloads
    public AntivirusDefenseBean() {
        this(0, 0, (List) null, 7, (u) null);
    }

    @JvmOverloads
    public AntivirusDefenseBean(int i10) {
        this(i10, 0, (List) null, 6, (u) null);
    }

    @JvmOverloads
    public AntivirusDefenseBean(int i10, int i11) {
        this(i10, i11, (List) null, 4, (u) null);
    }

    @JvmOverloads
    public AntivirusDefenseBean(int i10, int i11, @Nullable List<Integer> list) {
        this.totalCount = i10;
        this.lastTotalCount = i11;
        this.dailyCountList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusDefenseBean(int i10, int i11, List list, int i12, u uVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : list);
    }

    public static /* synthetic */ AntivirusDefenseBean copy$default(AntivirusDefenseBean antivirusDefenseBean, int i10, int i11, List<Integer> list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = antivirusDefenseBean.totalCount;
        }
        if ((i12 & 2) != 0) {
            i11 = antivirusDefenseBean.lastTotalCount;
        }
        if ((i12 & 4) != 0) {
            list = antivirusDefenseBean.dailyCountList;
        }
        return antivirusDefenseBean.copy(i10, i11, list);
    }

    public final int component1() {
        return this.totalCount;
    }

    public final int component2() {
        return this.lastTotalCount;
    }

    @Nullable
    public final List<Integer> component3() {
        return this.dailyCountList;
    }

    @NotNull
    public final AntivirusDefenseBean copy(int i10, int i11, @Nullable List<Integer> list) {
        return new AntivirusDefenseBean(i10, i11, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntivirusDefenseBean)) {
            return false;
        }
        AntivirusDefenseBean antivirusDefenseBean = (AntivirusDefenseBean) obj;
        return this.totalCount == antivirusDefenseBean.totalCount && this.lastTotalCount == antivirusDefenseBean.lastTotalCount && f0.g(this.dailyCountList, antivirusDefenseBean.dailyCountList);
    }

    @Nullable
    public final List<Integer> getDailyCountList() {
        return this.dailyCountList;
    }

    public final int getLastTotalCount() {
        return this.lastTotalCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.totalCount) * 31) + Integer.hashCode(this.lastTotalCount)) * 31;
        List<Integer> list = this.dailyCountList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setDailyCountList(@Nullable List<Integer> list) {
        this.dailyCountList = list;
    }

    public final void setLastTotalCount(int i10) {
        this.lastTotalCount = i10;
    }

    public final void setTotalCount(int i10) {
        this.totalCount = i10;
    }

    @NotNull
    public String toString() {
        return "AntivirusDefenseBean(totalCount=" + this.totalCount + ", lastTotalCount=" + this.lastTotalCount + ", dailyCountList=" + this.dailyCountList + ')';
    }
}
