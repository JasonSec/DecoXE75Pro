package com.tplink.tpm5.component.more.sms.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.gson.annotations.JsonAdapter;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.Base64TypeAdapter;

public class SmsBean implements Parcelable {
    public static final Parcelable.Creator<SmsBean> CREATOR = new Parcelable.Creator<SmsBean>() {
        public SmsBean createFromParcel(Parcel parcel) {
            return new SmsBean(parcel);
        }

        public SmsBean[] newArray(int i10) {
            return new SmsBean[i10];
        }
    };
    @JsonAdapter(Base64TypeAdapter.class)
    private String content;
    private String from;

    /* renamed from: id  reason: collision with root package name */
    private int f64985id;
    private long time;

    /* renamed from: to  reason: collision with root package name */
    private String f64986to;
    private boolean unread;

    public SmsBean() {
    }

    public SmsBean(int i10, String str, String str2, long j10) {
        this.f64985id = i10;
        this.content = str;
        this.f64986to = str2;
        this.time = j10;
    }

    protected SmsBean(Parcel parcel) {
        this.f64985id = parcel.readInt();
        this.content = parcel.readString();
        this.from = parcel.readString();
        this.f64986to = parcel.readString();
        this.time = parcel.readLong();
        this.unread = parcel.readByte() != 0;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f64985id == ((SmsBean) obj).f64985id;
    }

    public String getContent() {
        return this.content;
    }

    public String getFrom() {
        return this.from;
    }

    public int getId() {
        return this.f64985id;
    }

    public long getTime() {
        return this.time;
    }

    public String getTo() {
        return this.f64986to;
    }

    public boolean getUnread() {
        return this.unread;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setId(int i10) {
        this.f64985id = i10;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTo(String str) {
        this.f64986to = str;
    }

    public void setUnread(boolean z10) {
        this.unread = z10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f64985id);
        parcel.writeString(this.content);
        parcel.writeString(this.from);
        parcel.writeString(this.f64986to);
        parcel.writeLong(this.time);
        parcel.writeByte(this.unread ? (byte) 1 : 0);
    }
}
