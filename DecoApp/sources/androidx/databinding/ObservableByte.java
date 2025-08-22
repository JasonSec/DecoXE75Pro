package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableByte extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableByte> CREATOR = new a();
    static final long serialVersionUID = 1;
    private byte mValue;

    class a implements Parcelable.Creator<ObservableByte> {
        a() {
        }

        /* renamed from: a */
        public ObservableByte createFromParcel(Parcel parcel) {
            return new ObservableByte(parcel.readByte());
        }

        /* renamed from: b */
        public ObservableByte[] newArray(int i10) {
            return new ObservableByte[i10];
        }
    }

    public ObservableByte() {
    }

    public ObservableByte(byte b10) {
        this.mValue = b10;
    }

    public ObservableByte(k... kVarArr) {
        super(kVarArr);
    }

    public int describeContents() {
        return 0;
    }

    public byte get() {
        return this.mValue;
    }

    public void set(byte b10) {
        if (b10 != this.mValue) {
            this.mValue = b10;
            notifyChange();
        }
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.mValue);
    }
}
