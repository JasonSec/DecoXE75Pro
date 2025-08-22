package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

public interface b extends IInterface {
    public static final String U = "android.support.customtabs.trusted.ITrustedWebActivityService";

    public static class a implements b {
        public Bundle E(Bundle bundle) throws RemoteException {
            return null;
        }

        public Bundle T() throws RemoteException {
            return null;
        }

        public IBinder asBinder() {
            return null;
        }

        public int b0() throws RemoteException {
            return 0;
        }

        public Bundle c0(Bundle bundle) throws RemoteException {
            return null;
        }

        public void f0(Bundle bundle) throws RemoteException {
        }

        public Bundle o(String str, Bundle bundle, IBinder iBinder) throws RemoteException {
            return null;
        }

        public Bundle t() throws RemoteException {
            return null;
        }
    }

    /* renamed from: android.support.customtabs.trusted.b$b  reason: collision with other inner class name */
    public static abstract class C0007b extends Binder implements b {

        /* renamed from: a  reason: collision with root package name */
        static final int f31a = 6;

        /* renamed from: b  reason: collision with root package name */
        static final int f32b = 2;

        /* renamed from: c  reason: collision with root package name */
        static final int f33c = 3;

        /* renamed from: d  reason: collision with root package name */
        static final int f34d = 5;

        /* renamed from: e  reason: collision with root package name */
        static final int f35e = 4;

        /* renamed from: f  reason: collision with root package name */
        static final int f36f = 7;

        /* renamed from: g  reason: collision with root package name */
        static final int f37g = 9;

        /* renamed from: android.support.customtabs.trusted.b$b$a */
        private static class a implements b {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f38a;

            a(IBinder iBinder) {
                this.f38a = iBinder;
            }

            public Bundle E(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    c.d(obtain, bundle, 0);
                    this.f38a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle T() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    this.f38a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return b.U;
            }

            public IBinder asBinder() {
                return this.f38a;
            }

            public int b0() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    this.f38a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle c0(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    c.d(obtain, bundle, 0);
                    this.f38a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void f0(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    c.d(obtain, bundle, 0);
                    this.f38a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle o(String str, Bundle bundle, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    obtain.writeStrongBinder(iBinder);
                    this.f38a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle t() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.U);
                    this.f38a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public C0007b() {
            attachInterface(this, b.U);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.U);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new a(iBinder) : (b) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            Bundle bundle;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(b.U);
            }
            if (i10 != 1598968902) {
                switch (i10) {
                    case 2:
                        bundle = E((Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 3:
                        f0((Bundle) c.c(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int b02 = b0();
                        parcel2.writeNoException();
                        parcel2.writeInt(b02);
                        break;
                    case 5:
                        bundle = T();
                        break;
                    case 6:
                        bundle = c0((Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 7:
                        bundle = t();
                        break;
                    case 9:
                        bundle = o(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                        break;
                    default:
                        return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeNoException();
                c.d(parcel2, bundle, 1);
                return true;
            }
            parcel2.writeString(b.U);
            return true;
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

    Bundle E(Bundle bundle) throws RemoteException;

    Bundle T() throws RemoteException;

    int b0() throws RemoteException;

    Bundle c0(Bundle bundle) throws RemoteException;

    void f0(Bundle bundle) throws RemoteException;

    Bundle o(String str, Bundle bundle, IBinder iBinder) throws RemoteException;

    Bundle t() throws RemoteException;
}
