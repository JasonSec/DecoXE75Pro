package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.k;

public interface l extends IInterface {

    /* renamed from: d0  reason: collision with root package name */
    public static final String f13976d0 = "androidx.room.IMultiInstanceInvalidationService";

    public static class a implements l {
        public void L(int i10, String[] strArr) throws RemoteException {
        }

        public int W(k kVar, String str) throws RemoteException {
            return 0;
        }

        public IBinder asBinder() {
            return null;
        }

        public void n0(k kVar, int i10) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements l {

        /* renamed from: a  reason: collision with root package name */
        static final int f13977a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final int f13978b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final int f13979c = 3;

        private static class a implements l {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f13980a;

            a(IBinder iBinder) {
                this.f13980a = iBinder;
            }

            public void L(int i10, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(l.f13976d0);
                    obtain.writeInt(i10);
                    obtain.writeStringArray(strArr);
                    this.f13980a.transact(3, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public int W(k kVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(l.f13976d0);
                    obtain.writeStrongInterface(kVar);
                    obtain.writeString(str);
                    this.f13980a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return l.f13976d0;
            }

            public IBinder asBinder() {
                return this.f13980a;
            }

            public void n0(k kVar, int i10) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(l.f13976d0);
                    obtain.writeStrongInterface(kVar);
                    obtain.writeInt(i10);
                    this.f13980a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, l.f13976d0);
        }

        public static l a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(l.f13976d0);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof l)) ? new a(iBinder) : (l) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(l.f13976d0);
            }
            if (i10 != 1598968902) {
                if (i10 == 1) {
                    int W = W(k.b.a(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(W);
                } else if (i10 == 2) {
                    n0(k.b.a(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                } else if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                } else {
                    L(parcel.readInt(), parcel.createStringArray());
                }
                return true;
            }
            parcel2.writeString(l.f13976d0);
            return true;
        }
    }

    void L(int i10, String[] strArr) throws RemoteException;

    int W(k kVar, String str) throws RemoteException;

    void n0(k kVar, int i10) throws RemoteException;
}
