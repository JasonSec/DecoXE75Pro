package androidx.core.os;

import android.os.Parcel;

@Deprecated
public interface w<T> {
    T createFromParcel(Parcel parcel, ClassLoader classLoader);

    T[] newArray(int i10);
}
