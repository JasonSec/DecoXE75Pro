package com.tplink.apps.data.report.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R$\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;", "Ljava/io/Serializable;", "weekdayList", "", "", "weekendList", "(Ljava/util/List;Ljava/util/List;)V", "getWeekdayList", "()Ljava/util/List;", "setWeekdayList", "(Ljava/util/List;)V", "getWeekendList", "setWeekendList", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpentTimeSlotBean implements Serializable {
    @Nullable
    private List<Integer> weekdayList;
    @Nullable
    private List<Integer> weekendList;

    @JvmOverloads
    public SpentTimeSlotBean() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public SpentTimeSlotBean(@Nullable List<Integer> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public SpentTimeSlotBean(@Nullable List<Integer> list, @Nullable List<Integer> list2) {
        this.weekdayList = list;
        this.weekendList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SpentTimeSlotBean(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ SpentTimeSlotBean copy$default(SpentTimeSlotBean spentTimeSlotBean, List<Integer> list, List<Integer> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = spentTimeSlotBean.weekdayList;
        }
        if ((i10 & 2) != 0) {
            list2 = spentTimeSlotBean.weekendList;
        }
        return spentTimeSlotBean.copy(list, list2);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.weekdayList;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.weekendList;
    }

    @NotNull
    public final SpentTimeSlotBean copy(@Nullable List<Integer> list, @Nullable List<Integer> list2) {
        return new SpentTimeSlotBean(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpentTimeSlotBean)) {
            return false;
        }
        SpentTimeSlotBean spentTimeSlotBean = (SpentTimeSlotBean) obj;
        return f0.g(this.weekdayList, spentTimeSlotBean.weekdayList) && f0.g(this.weekendList, spentTimeSlotBean.weekendList);
    }

    @Nullable
    public final List<Integer> getWeekdayList() {
        return this.weekdayList;
    }

    @Nullable
    public final List<Integer> getWeekendList() {
        return this.weekendList;
    }

    public int hashCode() {
        List<Integer> list = this.weekdayList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.weekendList;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setWeekdayList(@Nullable List<Integer> list) {
        this.weekdayList = list;
    }

    public final void setWeekendList(@Nullable List<Integer> list) {
        this.weekendList = list;
    }

    @NotNull
    public String toString() {
        return "SpentTimeSlotBean(weekdayList=" + this.weekdayList + ", weekendList=" + this.weekendList + ')';
    }
}
