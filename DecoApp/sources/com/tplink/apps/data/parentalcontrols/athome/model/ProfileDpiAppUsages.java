package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J/\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "Ljava/io/Serializable;", "elapsedTimeList", "", "", "totalElapsedTime", "totalTraffic", "", "(Ljava/util/List;IJ)V", "getElapsedTimeList", "()Ljava/util/List;", "setElapsedTimeList", "(Ljava/util/List;)V", "getTotalElapsedTime", "()I", "setTotalElapsedTime", "(I)V", "getTotalTraffic", "()J", "setTotalTraffic", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileDpiAppUsages implements Serializable {
    @Nullable
    private List<Integer> elapsedTimeList;
    private int totalElapsedTime;
    private long totalTraffic;

    @JvmOverloads
    public ProfileDpiAppUsages() {
        this((List) null, 0, 0, 7, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppUsages(@Nullable List<Integer> list) {
        this(list, 0, 0, 6, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppUsages(@Nullable List<Integer> list, int i10) {
        this(list, i10, 0, 4, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppUsages(@Nullable List<Integer> list, int i10, long j10) {
        this.elapsedTimeList = list;
        this.totalElapsedTime = i10;
        this.totalTraffic = j10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileDpiAppUsages(List list, int i10, long j10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? 0 : j10);
    }

    public static /* synthetic */ ProfileDpiAppUsages copy$default(ProfileDpiAppUsages profileDpiAppUsages, List<Integer> list, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = profileDpiAppUsages.elapsedTimeList;
        }
        if ((i11 & 2) != 0) {
            i10 = profileDpiAppUsages.totalElapsedTime;
        }
        if ((i11 & 4) != 0) {
            j10 = profileDpiAppUsages.totalTraffic;
        }
        return profileDpiAppUsages.copy(list, i10, j10);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.elapsedTimeList;
    }

    public final int component2() {
        return this.totalElapsedTime;
    }

    public final long component3() {
        return this.totalTraffic;
    }

    @NotNull
    public final ProfileDpiAppUsages copy(@Nullable List<Integer> list, int i10, long j10) {
        return new ProfileDpiAppUsages(list, i10, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileDpiAppUsages)) {
            return false;
        }
        ProfileDpiAppUsages profileDpiAppUsages = (ProfileDpiAppUsages) obj;
        return f0.g(this.elapsedTimeList, profileDpiAppUsages.elapsedTimeList) && this.totalElapsedTime == profileDpiAppUsages.totalElapsedTime && this.totalTraffic == profileDpiAppUsages.totalTraffic;
    }

    @Nullable
    public final List<Integer> getElapsedTimeList() {
        return this.elapsedTimeList;
    }

    public final int getTotalElapsedTime() {
        return this.totalElapsedTime;
    }

    public final long getTotalTraffic() {
        return this.totalTraffic;
    }

    public int hashCode() {
        List<Integer> list = this.elapsedTimeList;
        return ((((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.totalElapsedTime)) * 31) + Long.hashCode(this.totalTraffic);
    }

    public final void setElapsedTimeList(@Nullable List<Integer> list) {
        this.elapsedTimeList = list;
    }

    public final void setTotalElapsedTime(int i10) {
        this.totalElapsedTime = i10;
    }

    public final void setTotalTraffic(long j10) {
        this.totalTraffic = j10;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiAppUsages(elapsedTimeList=" + this.elapsedTimeList + ", totalElapsedTime=" + this.totalElapsedTime + ", totalTraffic=" + this.totalTraffic + ')';
    }
}
