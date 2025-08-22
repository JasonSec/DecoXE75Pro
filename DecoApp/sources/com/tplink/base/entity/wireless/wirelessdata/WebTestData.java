package com.tplink.base.entity.wireless.wirelessdata;

import android.os.Parcel;
import android.os.Parcelable;

public class WebTestData implements Parcelable {
    public static final Parcelable.Creator<WebTestData> CREATOR = new Parcelable.Creator<WebTestData>() {
        public WebTestData createFromParcel(Parcel parcel) {
            return new WebTestData(parcel);
        }

        public WebTestData[] newArray(int i10) {
            return new WebTestData[i10];
        }
    };
    public long accessTime;
    public long responseTime;

    public WebTestData() {
    }

    public WebTestData(long j10, long j11) {
        this.responseTime = j10;
        this.accessTime = j11;
    }

    protected WebTestData(Parcel parcel) {
        this.responseTime = parcel.readLong();
        this.accessTime = parcel.readLong();
    }

    public int describeContents() {
        return 0;
    }

    public long getAccessTime() {
        return this.accessTime;
    }

    public long getResponseTime() {
        return this.responseTime;
    }

    public void setAccessTime(long j10) {
        this.accessTime = j10;
    }

    public void setResponseTime(long j10) {
        this.responseTime = j10;
    }

    public String toString() {
        return "responseTime is:" + this.responseTime + ",accessTime is:" + this.accessTime;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.responseTime);
        parcel.writeLong(this.accessTime);
    }
}
