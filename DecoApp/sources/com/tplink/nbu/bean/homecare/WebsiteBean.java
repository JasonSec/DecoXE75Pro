package com.tplink.nbu.bean.homecare;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class WebsiteBean implements Parcelable, Comparable<WebsiteBean>, Serializable {
    public static final Parcelable.Creator<WebsiteBean> CREATOR = new Parcelable.Creator<WebsiteBean>() {
        public WebsiteBean createFromParcel(Parcel parcel) {
            return new WebsiteBean(parcel);
        }

        public WebsiteBean[] newArray(int i10) {
            return new WebsiteBean[i10];
        }
    };
    private int count;
    private int flow;
    private int spendTime;
    private String url;

    public WebsiteBean() {
    }

    private WebsiteBean(Parcel parcel) {
        this.url = parcel.readString();
        this.count = parcel.readInt();
        this.spendTime = parcel.readInt();
        this.flow = parcel.readInt();
    }

    public WebsiteBean(String str, int i10, int i11) {
        this.url = str;
        this.count = i10;
        this.spendTime = i11;
    }

    public WebsiteBean(String str, int i10, int i11, int i12) {
        this.url = str;
        this.count = i10;
        this.spendTime = i11;
        this.flow = i12;
    }

    public int compareTo(WebsiteBean websiteBean) {
        if (getCount() > websiteBean.getCount()) {
            return -1;
        }
        if (getCount() < websiteBean.getCount()) {
            return 1;
        }
        if (getSpendTime() > websiteBean.getSpendTime()) {
            return -1;
        }
        if (getSpendTime() < websiteBean.getSpendTime()) {
            return 1;
        }
        return Integer.compare(websiteBean.getFlow(), getFlow());
    }

    public int describeContents() {
        return 0;
    }

    public int getCount() {
        return this.count;
    }

    public int getFlow() {
        return this.flow;
    }

    public int getSpendTime() {
        return this.spendTime;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setFlow(int i10) {
        this.flow = i10;
    }

    public void setSpendTime(int i10) {
        this.spendTime = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.url);
        parcel.writeInt(this.count);
        parcel.writeInt(this.spendTime);
        parcel.writeInt(this.flow);
    }
}
