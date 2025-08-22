package com.tplink.nbu.bean.notification;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class NotificationInfoResult implements Parcelable {
    public static final Parcelable.Creator<NotificationInfoResult> CREATOR = new Parcelable.Creator<NotificationInfoResult>() {
        public NotificationInfoResult createFromParcel(Parcel parcel) {
            return new NotificationInfoResult(parcel);
        }

        public NotificationInfoResult[] newArray(int i10) {
            return new NotificationInfoResult[i10];
        }
    };
    private Integer alertMethod;
    private List<NotificationClientBean> clientList = new ArrayList();
    private int notificationStatus;
    private int notificationType;

    public NotificationInfoResult() {
    }

    protected NotificationInfoResult(Parcel parcel) {
        this.notificationType = parcel.readInt();
        this.notificationStatus = parcel.readInt();
        this.alertMethod = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.clientList = parcel.createTypedArrayList(NotificationClientBean.CREATOR);
    }

    public int describeContents() {
        return 0;
    }

    public Integer getAlertMethod() {
        return this.alertMethod;
    }

    public List<NotificationClientBean> getClientList() {
        return this.clientList;
    }

    public int getNotificationStatus() {
        return this.notificationStatus;
    }

    public int getNotificationType() {
        return this.notificationType;
    }

    public boolean isAlertMethodEnable(int i10) {
        Integer num = this.alertMethod;
        return num != null && num.intValue() == i10;
    }

    public boolean isNotificationEnable() {
        return this.notificationStatus == 1;
    }

    public void setAlertMethod(Integer num) {
        this.alertMethod = num;
    }

    public void setClientList(List<NotificationClientBean> list) {
        this.clientList = list;
    }

    public void setNotificationStatus(int i10) {
        this.notificationStatus = i10;
    }

    public void setNotificationType(int i10) {
        this.notificationType = i10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.notificationType);
        parcel.writeInt(this.notificationStatus);
        parcel.writeValue(this.alertMethod);
        parcel.writeTypedList(this.clientList);
    }
}
