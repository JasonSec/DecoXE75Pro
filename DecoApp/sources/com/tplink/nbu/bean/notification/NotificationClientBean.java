package com.tplink.nbu.bean.notification;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class NotificationClientBean implements Parcelable {
    public static final Parcelable.Creator<NotificationClientBean> CREATOR = new Parcelable.Creator<NotificationClientBean>() {
        public NotificationClientBean createFromParcel(Parcel parcel) {
            return new NotificationClientBean(parcel);
        }

        public NotificationClientBean[] newArray(int i10) {
            return new NotificationClientBean[i10];
        }
    };
    private Integer alertMethod;
    private String clientId;
    private List<Integer> clientStatusList;

    public NotificationClientBean() {
    }

    protected NotificationClientBean(Parcel parcel) {
        this.clientId = parcel.readString();
        Class<Integer> cls = Integer.class;
        this.alertMethod = (Integer) parcel.readValue(cls.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.clientStatusList = arrayList;
        parcel.readList(arrayList, cls.getClassLoader());
    }

    public NotificationClientBean(String str, Integer num, List<Integer> list) {
        this.clientId = str;
        this.alertMethod = num;
        this.clientStatusList = list;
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
        String str = this.clientId;
        String str2 = ((NotificationClientBean) obj).clientId;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public Integer getAlertMethod() {
        return this.alertMethod;
    }

    public String getClientId() {
        return this.clientId;
    }

    public List<Integer> getClientStatusList() {
        return this.clientStatusList;
    }

    public int hashCode() {
        String str = this.clientId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setAlertMethod(Integer num) {
        this.alertMethod = num;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientStatusList(List<Integer> list) {
        this.clientStatusList = list;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.clientId);
        parcel.writeValue(this.alertMethod);
        parcel.writeList(this.clientStatusList);
    }
}
