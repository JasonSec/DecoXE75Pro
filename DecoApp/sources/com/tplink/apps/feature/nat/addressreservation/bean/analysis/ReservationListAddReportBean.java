package com.tplink.apps.feature.nat.addressreservation.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.c;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\"\u0010#J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0007HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/analysis/ReservationListAddReportBean;", "", "", "Ls5/c;", "component1", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "component2", "", "component3", "reservationList", "result", "failedReason", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "getReservationList", "()Ljava/util/List;", "setReservationList", "(Ljava/util/List;)V", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "Ljava/lang/String;", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "<init>", "(Ljava/util/List;Lcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class ReservationListAddReportBean {
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @SerializedName("reservation_list")
    @Nullable
    private List<c> reservationList;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public ReservationListAddReportBean() {
        this((List) null, (SaveResult) null, (String) null, 7, (u) null);
    }

    public ReservationListAddReportBean(@Nullable List<c> list, @Nullable SaveResult saveResult, @Nullable String str) {
        this.reservationList = list;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ReservationListAddReportBean(List list, SaveResult saveResult, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ ReservationListAddReportBean copy$default(ReservationListAddReportBean reservationListAddReportBean, List<c> list, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = reservationListAddReportBean.reservationList;
        }
        if ((i10 & 2) != 0) {
            saveResult = reservationListAddReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = reservationListAddReportBean.failedReason;
        }
        return reservationListAddReportBean.copy(list, saveResult, str);
    }

    @Nullable
    public final List<c> component1() {
        return this.reservationList;
    }

    @Nullable
    public final SaveResult component2() {
        return this.result;
    }

    @Nullable
    public final String component3() {
        return this.failedReason;
    }

    @NotNull
    public final ReservationListAddReportBean copy(@Nullable List<c> list, @Nullable SaveResult saveResult, @Nullable String str) {
        return new ReservationListAddReportBean(list, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationListAddReportBean)) {
            return false;
        }
        ReservationListAddReportBean reservationListAddReportBean = (ReservationListAddReportBean) obj;
        return f0.g(this.reservationList, reservationListAddReportBean.reservationList) && this.result == reservationListAddReportBean.result && f0.g(this.failedReason, reservationListAddReportBean.failedReason);
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final List<c> getReservationList() {
        return this.reservationList;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    public int hashCode() {
        List<c> list = this.reservationList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        SaveResult saveResult = this.result;
        int hashCode2 = (hashCode + (saveResult == null ? 0 : saveResult.hashCode())) * 31;
        String str = this.failedReason;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setFailedReason(@Nullable String str) {
        this.failedReason = str;
    }

    public final void setReservationList(@Nullable List<c> list) {
        this.reservationList = list;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "ReservationListAddReportBean(reservationList=" + this.reservationList + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}
