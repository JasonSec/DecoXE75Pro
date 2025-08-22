package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
public final class v {

    static class a<T> implements Parcelable.ClassLoaderCreator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final w<T> f9191a;

        a(w<T> wVar) {
            this.f9191a = wVar;
        }

        public T createFromParcel(Parcel parcel) {
            return this.f9191a.createFromParcel(parcel, (ClassLoader) null);
        }

        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.f9191a.createFromParcel(parcel, classLoader);
        }

        public T[] newArray(int i10) {
            return this.f9191a.newArray(i10);
        }
    }

    private v() {
    }

    @Deprecated
    public static <T> Parcelable.Creator<T> a(w<T> wVar) {
        return new a(wVar);
    }
}
