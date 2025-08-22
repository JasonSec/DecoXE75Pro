package com.tplink.tpm5.component.more.portforwarding.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;

public class PortService implements Parcelable {
    public static final Parcelable.Creator<PortService> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private EnumTMPPortForwardingServiceType f64223a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f64224b;

    class a implements Parcelable.Creator<PortService> {
        a() {
        }

        /* renamed from: a */
        public PortService createFromParcel(Parcel parcel) {
            return new PortService(parcel);
        }

        /* renamed from: b */
        public PortService[] newArray(int i10) {
            return new PortService[i10];
        }
    }

    protected PortService(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f64223a = readInt == -1 ? null : EnumTMPPortForwardingServiceType.values()[readInt];
        this.f64224b = parcel.readByte() != 0;
    }

    public PortService(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType, EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType2) {
        this.f64223a = enumTMPPortForwardingServiceType;
        this.f64224b = enumTMPPortForwardingServiceType == enumTMPPortForwardingServiceType2;
    }

    public PortService(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType, boolean z10) {
        this.f64223a = enumTMPPortForwardingServiceType;
        this.f64224b = z10;
    }

    public EnumTMPPortForwardingServiceType b() {
        return this.f64223a;
    }

    public boolean c() {
        return this.f64224b;
    }

    public void d(boolean z10) {
        this.f64224b = z10;
    }

    public int describeContents() {
        return 0;
    }

    public void f(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        this.f64223a = enumTMPPortForwardingServiceType;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType = this.f64223a;
        parcel.writeInt(enumTMPPortForwardingServiceType == null ? -1 : enumTMPPortForwardingServiceType.ordinal());
        parcel.writeByte(this.f64224b ? (byte) 1 : 0);
    }
}
