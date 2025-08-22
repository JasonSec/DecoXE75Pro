package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

public interface a extends IInterface {
    public static final String T = "android.support.customtabs.trusted.ITrustedWebActivityCallback";

    /* renamed from: android.support.customtabs.trusted.a$a  reason: collision with other inner class name */
    public static class C0005a implements a {
        public IBinder asBinder() {
            return null;
        }

        public void i0(String str, Bundle bundle) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements a {

        /* renamed from: a  reason: collision with root package name */
        static final int f29a = 2;

        /* renamed from: android.support.customtabs.trusted.a$b$a  reason: collision with other inner class name */
        private static class C0006a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f30a;

            C0006a(IBinder iBinder) {
                this.f30a = iBinder;
            }

            public String a() {
                return a.T;
            }

            public IBinder asBinder() {
                return this.f30a;
            }

            public void i0(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.T);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f30a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a.T);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.T);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0006a(iBinder) : (a) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(a.T);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(a.T);
                return true;
            } else if (i10 != 2) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                i0(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            }
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t10, int i10) {
            if (t10 != null) {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
                return;
            }
            parcel.writeInt(0);
        }
    }

    void i0(String str, Bundle bundle) throws RemoteException;
}
