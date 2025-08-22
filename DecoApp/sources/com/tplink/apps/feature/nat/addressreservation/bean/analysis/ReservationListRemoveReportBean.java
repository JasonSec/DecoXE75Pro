package com.tplink.apps.feature.nat.addressreservation.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0013\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/analysis/ReservationListRemoveReportBean;", "", "reservationList", "", "", "result", "Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "failedReason", "(Ljava/util/List;Lcom/tplink/apps/feature/nat/analysis/SaveResult;Ljava/lang/String;)V", "getFailedReason", "()Ljava/lang/String;", "setFailedReason", "(Ljava/lang/String;)V", "getReservationList", "()Ljava/util/List;", "setReservationList", "(Ljava/util/List;)V", "getResult", "()Lcom/tplink/apps/feature/nat/analysis/SaveResult;", "setResult", "(Lcom/tplink/apps/feature/nat/analysis/SaveResult;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ReservationListRemoveReportBean {
    @SerializedName("failed_reason")
    @Nullable
    private String failedReason;
    @SerializedName("reservation_list")
    @Nullable
    private List<String> reservationList;
    @SerializedName("result")
    @Nullable
    private SaveResult result;

    public ReservationListRemoveReportBean() {
        this((List) null, (SaveResult) null, (String) null, 7, (u) null);
    }

    public ReservationListRemoveReportBean(@Nullable List<String> list, @Nullable SaveResult saveResult, @Nullable String str) {
        this.reservationList = list;
        this.result = saveResult;
        this.failedReason = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ReservationListRemoveReportBean(List list, SaveResult saveResult, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : saveResult, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ ReservationListRemoveReportBean copy$default(ReservationListRemoveReportBean reservationListRemoveReportBean, List<String> list, SaveResult saveResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = reservationListRemoveReportBean.reservationList;
        }
        if ((i10 & 2) != 0) {
            saveResult = reservationListRemoveReportBean.result;
        }
        if ((i10 & 4) != 0) {
            str = reservationListRemoveReportBean.failedReason;
        }
        return reservationListRemoveReportBean.copy(list, saveResult, str);
    }

    @Nullable
    public final List<String> component1() {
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
    public final ReservationListRemoveReportBean copy(@Nullable List<String> list, @Nullable SaveResult saveResult, @Nullable String str) {
        return new ReservationListRemoveReportBean(list, saveResult, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationListRemoveReportBean)) {
            return false;
        }
        ReservationListRemoveReportBean reservationListRemoveReportBean = (ReservationListRemoveReportBean) obj;
        return f0.g(this.reservationList, reservationListRemoveReportBean.reservationList) && this.result == reservationListRemoveReportBean.result && f0.g(this.failedReason, reservationListRemoveReportBean.failedReason);
    }

    @Nullable
    public final String getFailedReason() {
        return this.failedReason;
    }

    @Nullable
    public final List<String> getReservationList() {
        return this.reservationList;
    }

    @Nullable
    public final SaveResult getResult() {
        return this.result;
    }

    public int hashCode() {
        List<String> list = this.reservationList;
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

    public final void setReservationList(@Nullable List<String> list) {
        this.reservationList = list;
    }

    public final void setResult(@Nullable SaveResult saveResult) {
        this.result = saveResult;
    }

    @NotNull
    public String toString() {
        return "ReservationListRemoveReportBean(reservationList=" + this.reservationList + ", result=" + this.result + ", failedReason=" + this.failedReason + ')';
    }
}
