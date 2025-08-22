package com.tplink.tpm5.component.more.ipreservation.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ReservationListBean implements Serializable {
    @SerializedName("reservation_list_max_count")
    private Integer maxCount;
    @SerializedName("reservation_list")
    private List<ReservationBean> reservationList;

    public ReservationListBean() {
        this.reservationList = new ArrayList();
        this.maxCount = 16;
    }

    public ReservationListBean(List<ReservationBean> list) {
        this.reservationList = new ArrayList();
        this.reservationList = list;
        this.maxCount = null;
    }

    public void addReservationList(List<ReservationBean> list) {
        this.reservationList.addAll(list);
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public List<ReservationBean> getReservationList() {
        return this.reservationList;
    }

    public void modifyReservation(String str, String str2) {
        for (ReservationBean next : this.reservationList) {
            if (next.getMac().equals(str2)) {
                next.setIp(str);
                return;
            }
        }
    }

    public void modifyReservation(String str, String str2, String str3) {
        for (ReservationBean next : this.reservationList) {
            if (next.getMac().equals(str)) {
                next.setIp(str2);
                next.setMac(str3);
                return;
            }
        }
    }

    public void removeReservationList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            Iterator<ReservationBean> it2 = this.reservationList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ReservationBean next2 = it2.next();
                if (next2.getMac().equals(next)) {
                    arrayList.add(next2);
                    break;
                }
            }
        }
        this.reservationList.removeAll(arrayList);
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public void setReservationList(List<ReservationBean> list) {
        this.reservationList = list;
    }
}
