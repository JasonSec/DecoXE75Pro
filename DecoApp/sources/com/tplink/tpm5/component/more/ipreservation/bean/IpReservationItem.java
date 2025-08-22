package com.tplink.tpm5.component.more.ipreservation.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public class IpReservationItem implements Parcelable, Comparable<IpReservationItem> {
    public static final Parcelable.Creator<IpReservationItem> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f63432a;

    /* renamed from: b  reason: collision with root package name */
    private String f63433b;

    /* renamed from: c  reason: collision with root package name */
    private String f63434c;

    /* renamed from: d  reason: collision with root package name */
    private String f63435d;

    /* renamed from: e  reason: collision with root package name */
    private String f63436e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f63437f;

    /* renamed from: g  reason: collision with root package name */
    private ClientSampleModel f63438g;

    class a implements Parcelable.Creator<IpReservationItem> {
        a() {
        }

        /* renamed from: a */
        public IpReservationItem createFromParcel(Parcel parcel) {
            return new IpReservationItem(parcel);
        }

        /* renamed from: b */
        public IpReservationItem[] newArray(int i10) {
            return new IpReservationItem[i10];
        }
    }

    public IpReservationItem() {
    }

    protected IpReservationItem(Parcel parcel) {
        this.f63432a = parcel.readString();
        this.f63433b = parcel.readString();
        this.f63434c = parcel.readString();
        this.f63435d = parcel.readString();
        this.f63436e = parcel.readString();
        this.f63437f = parcel.readByte() != 0;
        this.f63438g = (ClientSampleModel) parcel.readParcelable(ClientSampleModel.class.getClassLoader());
    }

    public IpReservationItem(ReservationBean reservationBean, ClientBean clientBean) {
        boolean z10;
        this.f63432a = reservationBean.getIp();
        String mac = reservationBean.getMac();
        this.f63433b = mac;
        if (clientBean != null) {
            this.f63434c = clientBean.getMac();
            this.f63435d = clientBean.getName();
            this.f63436e = clientBean.getClientType();
            z10 = clientBean.isOnline();
        } else {
            this.f63434c = mac;
            z10 = false;
        }
        this.f63437f = z10;
    }

    public void E(String str) {
        this.f63435d = str;
    }

    public void G(String str) {
        this.f63436e = str;
    }

    public void H(String str) {
        this.f63434c = str;
    }

    public void J(String str) {
        this.f63432a = str;
    }

    public void K(String str) {
        this.f63433b = str;
    }

    public void L(boolean z10) {
        this.f63437f = z10;
    }

    /* renamed from: c */
    public int compareTo(@NonNull IpReservationItem ipReservationItem) {
        if (this.f63435d == null && ipReservationItem.m() == null) {
            return 0;
        }
        if (ipReservationItem.m() == null) {
            return -1;
        }
        String str = this.f63435d;
        if (str != null) {
            return str.compareToIgnoreCase(ipReservationItem.m());
        }
        return 1;
    }

    public int describeContents() {
        return 0;
    }

    public ClientSampleModel k() {
        return this.f63438g;
    }

    public String m() {
        return this.f63435d;
    }

    public String p() {
        return this.f63436e;
    }

    public String s() {
        return this.f63434c;
    }

    public String t() {
        return this.f63432a;
    }

    public String u() {
        return this.f63433b;
    }

    public boolean v() {
        return this.f63437f;
    }

    public void w(ClientSampleModel clientSampleModel) {
        this.f63438g = clientSampleModel;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f63432a);
        parcel.writeString(this.f63433b);
        parcel.writeString(this.f63434c);
        parcel.writeString(this.f63435d);
        parcel.writeString(this.f63436e);
        parcel.writeByte(this.f63437f ? (byte) 1 : 0);
        parcel.writeParcelable(this.f63438g, i10);
    }
}
