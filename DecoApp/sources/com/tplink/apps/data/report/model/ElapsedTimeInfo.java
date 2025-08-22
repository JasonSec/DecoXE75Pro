package com.tplink.apps.data.report.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J7\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/report/model/ElapsedTimeInfo;", "Ljava/io/Serializable;", "totalElapsedTime", "", "weekDayList", "", "weekEndList", "(ILjava/util/List;Ljava/util/List;)V", "getTotalElapsedTime", "()I", "getWeekDayList", "()Ljava/util/List;", "getWeekEndList", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class ElapsedTimeInfo implements Serializable {
    private final int totalElapsedTime;
    @NotNull
    private final List<Integer> weekDayList;
    @NotNull
    private final List<Integer> weekEndList;

    public ElapsedTimeInfo(int i10, @NotNull List<Integer> list, @NotNull List<Integer> list2) {
        f0.p(list, "weekDayList");
        f0.p(list2, "weekEndList");
        this.totalElapsedTime = i10;
        this.weekDayList = list;
        this.weekEndList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ElapsedTimeInfo(int i10, List list, List list2, int i11, u uVar) {
        this(i10, (i11 & 2) != 0 ? CollectionsKt__CollectionsKt.F() : list, (i11 & 4) != 0 ? CollectionsKt__CollectionsKt.F() : list2);
    }

    public static /* synthetic */ ElapsedTimeInfo copy$default(ElapsedTimeInfo elapsedTimeInfo, int i10, List<Integer> list, List<Integer> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = elapsedTimeInfo.totalElapsedTime;
        }
        if ((i11 & 2) != 0) {
            list = elapsedTimeInfo.weekDayList;
        }
        if ((i11 & 4) != 0) {
            list2 = elapsedTimeInfo.weekEndList;
        }
        return elapsedTimeInfo.copy(i10, list, list2);
    }

    public final int component1() {
        return this.totalElapsedTime;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.weekDayList;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.weekEndList;
    }

    @NotNull
    public final ElapsedTimeInfo copy(int i10, @NotNull List<Integer> list, @NotNull List<Integer> list2) {
        f0.p(list, "weekDayList");
        f0.p(list2, "weekEndList");
        return new ElapsedTimeInfo(i10, list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ElapsedTimeInfo)) {
            return false;
        }
        ElapsedTimeInfo elapsedTimeInfo = (ElapsedTimeInfo) obj;
        return this.totalElapsedTime == elapsedTimeInfo.totalElapsedTime && f0.g(this.weekDayList, elapsedTimeInfo.weekDayList) && f0.g(this.weekEndList, elapsedTimeInfo.weekEndList);
    }

    public final int getTotalElapsedTime() {
        return this.totalElapsedTime;
    }

    @NotNull
    public final List<Integer> getWeekDayList() {
        return this.weekDayList;
    }

    @NotNull
    public final List<Integer> getWeekEndList() {
        return this.weekEndList;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.totalElapsedTime) * 31) + this.weekDayList.hashCode()) * 31) + this.weekEndList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ElapsedTimeInfo(totalElapsedTime=" + this.totalElapsedTime + ", weekDayList=" + this.weekDayList + ", weekEndList=" + this.weekEndList + ')';
    }
}
