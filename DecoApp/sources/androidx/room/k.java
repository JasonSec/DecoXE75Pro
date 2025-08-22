package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface k extends IInterface {

    /* renamed from: c0  reason: collision with root package name */
    public static final String f13972c0 = "androidx.room.IMultiInstanceInvalidationCallback";

    public static class a implements k {
        public IBinder asBinder() {
            return null;
        }

        public void i(String[] strArr) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements k {

        /* renamed from: a  reason: collision with root package name */
        static final int f13973a = 1;

        private static class a implements k {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f13974a;

            a(IBinder iBinder) {
                this.f13974a = iBinder;
            }

            public String a() {
                return k.f13972c0;
            }

            public IBinder asBinder() {
                return this.f13974a;
            }

            public void i(String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(k.f13972c0);
                    obtain.writeStringArray(strArr);
                    this.f13974a.transact(1, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, k.f13972c0);
        }

        public static k a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(k.f13972c0);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof k)) ? new a(iBinder) : (k) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(k.f13972c0);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(k.f13972c0);
                return true;
            } else if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                i(parcel.createStringArray());
                return true;
            }
        }
    }

    void i(String[] strArr) throws RemoteException;
}
