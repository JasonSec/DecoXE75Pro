package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class ObservableFloat extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = new a();
    static final long serialVersionUID = 1;
    private float mValue;

    class a implements Parcelable.Creator<ObservableFloat> {
        a() {
        }

        /* renamed from: a */
        public ObservableFloat createFromParcel(Parcel parcel) {
            return new ObservableFloat(parcel.readFloat());
        }

        /* renamed from: b */
        public ObservableFloat[] newArray(int i10) {
            return new ObservableFloat[i10];
        }
    }

    public ObservableFloat() {
    }

    public ObservableFloat(float f10) {
        this.mValue = f10;
    }

    public ObservableFloat(k... kVarArr) {
        super(kVarArr);
    }

    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.mValue;
    }

    public void set(float f10) {
        if (f10 != this.mValue) {
            this.mValue = f10;
            notifyChange();
        }
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.mValue);
    }
}
