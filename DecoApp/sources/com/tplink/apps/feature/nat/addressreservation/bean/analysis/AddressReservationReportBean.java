package com.tplink.apps.feature.nat.addressreservation.bean.analysis;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J.\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0015R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/analysis/AddressReservationReportBean;", "", "", "component1", "()Ljava/lang/Integer;", "", "Ls5/c;", "component2", "reservationListCount", "reservationList", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/feature/nat/addressreservation/bean/analysis/AddressReservationReportBean;", "", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "getReservationListCount", "setReservationListCount", "(Ljava/lang/Integer;)V", "Ljava/util/List;", "getReservationList", "()Ljava/util/List;", "setReservationList", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class AddressReservationReportBean {
    @SerializedName("reservation_list")
    @Nullable
    private List<c> reservationList;
    @SerializedName("reservation_list_count")
    @Nullable
    private Integer reservationListCount;

    public AddressReservationReportBean() {
        this((Integer) null, (List) null, 3, (u) null);
    }

    public AddressReservationReportBean(@Nullable Integer num, @Nullable List<c> list) {
        this.reservationListCount = num;
        this.reservationList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AddressReservationReportBean(Integer num, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ AddressReservationReportBean copy$default(AddressReservationReportBean addressReservationReportBean, Integer num, List<c> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = addressReservationReportBean.reservationListCount;
        }
        if ((i10 & 2) != 0) {
            list = addressReservationReportBean.reservationList;
        }
        return addressReservationReportBean.copy(num, list);
    }

    @Nullable
    public final Integer component1() {
        return this.reservationListCount;
    }

    @Nullable
    public final List<c> component2() {
        return this.reservationList;
    }

    @NotNull
    public final AddressReservationReportBean copy(@Nullable Integer num, @Nullable List<c> list) {
        return new AddressReservationReportBean(num, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressReservationReportBean)) {
            return false;
        }
        AddressReservationReportBean addressReservationReportBean = (AddressReservationReportBean) obj;
        return f0.g(this.reservationListCount, addressReservationReportBean.reservationListCount) && f0.g(this.reservationList, addressReservationReportBean.reservationList);
    }

    @Nullable
    public final List<c> getReservationList() {
        return this.reservationList;
    }

    @Nullable
    public final Integer getReservationListCount() {
        return this.reservationListCount;
    }

    public int hashCode() {
        Integer num = this.reservationListCount;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<c> list = this.reservationList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    public final void setReservationList(@Nullable List<c> list) {
        this.reservationList = list;
    }

    public final void setReservationListCount(@Nullable Integer num) {
        this.reservationListCount = num;
    }

    @NotNull
    public String toString() {
        return "AddressReservationReportBean(reservationListCount=" + this.reservationListCount + ", reservationList=" + this.reservationList + ')';
    }
}
