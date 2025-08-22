package android.support.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.a;

public interface c extends IInterface {
    public static final String R = "android.support.customtabs.IPostMessageService";

    public static class a implements c {
        public void Z(a aVar, String str, Bundle bundle) throws RemoteException {
        }

        public IBinder asBinder() {
            return null;
        }

        public void s(a aVar, Bundle bundle) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements c {

        /* renamed from: a  reason: collision with root package name */
        static final int f26a = 2;

        /* renamed from: b  reason: collision with root package name */
        static final int f27b = 3;

        private static class a implements c {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f28a;

            a(IBinder iBinder) {
                this.f28a = iBinder;
            }

            public void Z(a aVar, String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(c.R);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeString(str);
                    C0004c.d(obtain, bundle, 0);
                    this.f28a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return c.R;
            }

            public IBinder asBinder() {
                return this.f28a;
            }

            public void s(a aVar, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(c.R);
                    obtain.writeStrongInterface(aVar);
                    C0004c.d(obtain, bundle, 0);
                    this.f28a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, c.R);
        }

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(c.R);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new a(iBinder) : (c) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(c.R);
            }
            if (i10 != 1598968902) {
                if (i10 == 2) {
                    s(a.b.a(parcel.readStrongBinder()), (Bundle) C0004c.c(parcel, Bundle.CREATOR));
                } else if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                } else {
                    Z(a.b.a(parcel.readStrongBinder()), parcel.readString(), (Bundle) C0004c.c(parcel, Bundle.CREATOR));
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(c.R);
            return true;
        }
    }

    /* renamed from: android.support.customtabs.c$c  reason: collision with other inner class name */
    public static class C0004c {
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

    void Z(a aVar, String str, Bundle bundle) throws RemoteException;

    void s(a aVar, Bundle bundle) throws RemoteException;
}
