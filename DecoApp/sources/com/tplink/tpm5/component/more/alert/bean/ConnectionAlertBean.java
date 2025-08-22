package com.tplink.tpm5.component.more.alert.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.tpm5.component.network.client.view.q7;

public class ConnectionAlertBean implements Comparable<ConnectionAlertBean>, Parcelable {
    public static final Parcelable.Creator<ConnectionAlertBean> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f61117a;

    /* renamed from: b  reason: collision with root package name */
    private String f61118b;

    /* renamed from: c  reason: collision with root package name */
    private String f61119c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f61120d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f61121e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f61122f;

    /* renamed from: g  reason: collision with root package name */
    private NotificationClientBean f61123g;

    /* renamed from: h  reason: collision with root package name */
    private String f61124h;

    /* renamed from: i  reason: collision with root package name */
    private ClientSampleModel f61125i;

    class a implements Parcelable.Creator<ConnectionAlertBean> {
        a() {
        }

        /* renamed from: a */
        public ConnectionAlertBean createFromParcel(Parcel parcel) {
            return new ConnectionAlertBean(parcel);
        }

        /* renamed from: b */
        public ConnectionAlertBean[] newArray(int i10) {
            return new ConnectionAlertBean[i10];
        }
    }

    protected ConnectionAlertBean(Parcel parcel) {
        this.f61117a = parcel.readString();
        this.f61118b = parcel.readString();
        boolean z10 = true;
        this.f61121e = parcel.readByte() != 0;
        this.f61122f = parcel.readByte() == 0 ? false : z10;
        this.f61123g = (NotificationClientBean) parcel.readParcelable(NotificationClientBean.class.getClassLoader());
        this.f61124h = parcel.readString();
        this.f61125i = (ClientSampleModel) parcel.readParcelable(ClientSampleModel.class.getClassLoader());
    }

    public ConnectionAlertBean(String str, String str2, String str3, boolean z10, boolean z11, NotificationClientBean notificationClientBean, String str4) {
        this.f61123g = notificationClientBean;
        this.f61117a = str;
        this.f61118b = str2;
        this.f61119c = str3;
        this.f61120d = z10;
        this.f61121e = z11;
        this.f61124h = str4;
    }

    public boolean E() {
        return this.f61121e;
    }

    public void G(boolean z10) {
        this.f61122f = z10;
    }

    public void H(NotificationClientBean notificationClientBean) {
        this.f61123g = notificationClientBean;
    }

    public void J(ClientSampleModel clientSampleModel) {
        this.f61125i = clientSampleModel;
    }

    public void K(boolean z10) {
        this.f61120d = z10;
    }

    public void L(String str) {
        this.f61124h = str;
    }

    public void Q(String str) {
        this.f61118b = str;
    }

    public void S(String str) {
        this.f61117a = str;
    }

    public void T(boolean z10) {
        this.f61121e = z10;
    }

    public void V(String str) {
        this.f61119c = str;
    }

    /* renamed from: c */
    public int compareTo(ConnectionAlertBean connectionAlertBean) {
        String name = getName();
        String name2 = connectionAlertBean.getName();
        return q7.g(name, E(), t(), name2, connectionAlertBean.E(), connectionAlertBean.t());
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ConnectionAlertBean connectionAlertBean = (ConnectionAlertBean) obj;
        String str = this.f61117a;
        if (str == null ? connectionAlertBean.f61117a != null : !str.equals(connectionAlertBean.f61117a)) {
            return false;
        }
        String str2 = this.f61118b;
        if (str2 == null ? connectionAlertBean.f61118b != null : !str2.equals(connectionAlertBean.f61118b)) {
            return false;
        }
        NotificationClientBean notificationClientBean = this.f61123g;
        NotificationClientBean notificationClientBean2 = connectionAlertBean.f61123g;
        return notificationClientBean != null ? notificationClientBean.equals(notificationClientBean2) : notificationClientBean2 == null;
    }

    public String getName() {
        return this.f61117a;
    }

    public int hashCode() {
        String str = this.f61117a;
        int i10 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f61118b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        NotificationClientBean notificationClientBean = this.f61123g;
        if (notificationClientBean != null) {
            i10 = notificationClientBean.hashCode();
        }
        return hashCode2 + i10;
    }

    public NotificationClientBean k() {
        return this.f61123g;
    }

    public ClientSampleModel m() {
        return this.f61125i;
    }

    public String p() {
        if (this.f61118b == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f61118b.length(); i10++) {
            sb2.append(this.f61118b.charAt(i10));
            if ((i10 & 1) == 1 && i10 < this.f61118b.length() - 1) {
                sb2.append("-");
            }
        }
        return sb2.toString();
    }

    public String s() {
        return this.f61124h;
    }

    public String t() {
        return this.f61118b;
    }

    public String u() {
        return this.f61119c;
    }

    public boolean v() {
        return this.f61122f;
    }

    public boolean w() {
        return this.f61120d;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f61117a);
        parcel.writeString(this.f61118b);
        parcel.writeByte(this.f61121e ? (byte) 1 : 0);
        parcel.writeByte(this.f61122f ? (byte) 1 : 0);
        parcel.writeParcelable(this.f61123g, i10);
        parcel.writeString(this.f61124h);
        parcel.writeParcelable(this.f61125i, i10);
    }
}
