package com.tplink.tpm5.component.more.workingmode.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;

public class WorkingModeItem implements Parcelable {
    public static final Parcelable.Creator<WorkingModeItem> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f71942a;

    /* renamed from: b  reason: collision with root package name */
    private String f71943b;

    /* renamed from: c  reason: collision with root package name */
    private CharSequence f71944c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f71945d;

    /* renamed from: e  reason: collision with root package name */
    private int f71946e;

    /* renamed from: f  reason: collision with root package name */
    private BackupBean f71947f;

    /* renamed from: g  reason: collision with root package name */
    private String f71948g;

    class a implements Parcelable.Creator<WorkingModeItem> {
        a() {
        }

        /* renamed from: a */
        public WorkingModeItem createFromParcel(Parcel parcel) {
            return new WorkingModeItem(parcel);
        }

        /* renamed from: b */
        public WorkingModeItem[] newArray(int i10) {
            return new WorkingModeItem[i10];
        }
    }

    public WorkingModeItem() {
    }

    protected WorkingModeItem(Parcel parcel) {
        this.f71942a = parcel.readString();
        this.f71943b = parcel.readString();
        this.f71944c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f71945d = parcel.readByte() != 0;
        this.f71946e = parcel.readInt();
        this.f71947f = (BackupBean) parcel.readParcelable(BackupBean.class.getClassLoader());
    }

    public WorkingModeItem(WorkingModeItem workingModeItem) {
        this.f71942a = workingModeItem.d();
        this.f71943b = workingModeItem.k();
        this.f71944c = workingModeItem.i();
        this.f71945d = workingModeItem.m();
        this.f71946e = workingModeItem.f();
        this.f71947f = workingModeItem.b();
    }

    public BackupBean b() {
        return this.f71947f;
    }

    public String c() {
        return this.f71948g;
    }

    public String d() {
        return this.f71942a;
    }

    public int describeContents() {
        return 0;
    }

    public int f() {
        return this.f71946e;
    }

    public CharSequence i() {
        return this.f71944c;
    }

    public String k() {
        return this.f71943b;
    }

    public boolean m() {
        return this.f71945d;
    }

    public void n(BackupBean backupBean) {
        this.f71947f = backupBean;
    }

    public void o(String str) {
        this.f71948g = str;
    }

    public void p(String str) {
        this.f71942a = str;
    }

    public void s(int i10) {
        this.f71946e = i10;
    }

    public void t(CharSequence charSequence) {
        this.f71944c = charSequence;
    }

    public void u(String str) {
        this.f71943b = str;
    }

    public void v(boolean z10) {
        this.f71945d = z10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71942a);
        parcel.writeString(this.f71943b);
        TextUtils.writeToParcel(this.f71944c, parcel, i10);
        parcel.writeByte(this.f71945d ? (byte) 1 : 0);
        parcel.writeInt(this.f71946e);
        parcel.writeParcelable(this.f71947f, i10);
    }
}
