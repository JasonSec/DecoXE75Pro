package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

public interface a extends IInterface {
    public static final String N = "android.support.customtabs.ICustomTabsCallback";

    /* renamed from: android.support.customtabs.a$a  reason: collision with other inner class name */
    public static class C0001a implements a {
        public void a0(int i10, int i11, Bundle bundle) throws RemoteException {
        }

        public IBinder asBinder() {
            return null;
        }

        public void b(String str, Bundle bundle) throws RemoteException {
        }

        public void g0(int i10, Bundle bundle) throws RemoteException {
        }

        public void k0(Bundle bundle) throws RemoteException {
        }

        public Bundle m(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        public void m0(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException {
        }

        public void w(String str, Bundle bundle) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements a {

        /* renamed from: a  reason: collision with root package name */
        static final int f6a = 2;

        /* renamed from: b  reason: collision with root package name */
        static final int f7b = 3;

        /* renamed from: c  reason: collision with root package name */
        static final int f8c = 4;

        /* renamed from: d  reason: collision with root package name */
        static final int f9d = 5;

        /* renamed from: e  reason: collision with root package name */
        static final int f10e = 6;

        /* renamed from: f  reason: collision with root package name */
        static final int f11f = 7;

        /* renamed from: g  reason: collision with root package name */
        static final int f12g = 8;

        /* renamed from: android.support.customtabs.a$b$a  reason: collision with other inner class name */
        private static class C0002a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f13a;

            C0002a(IBinder iBinder) {
                this.f13a = iBinder;
            }

            public String a() {
                return a.N;
            }

            public void a0(int i10, int i11, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeInt(i10);
                    obtain.writeInt(i11);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(8, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public IBinder asBinder() {
                return this.f13a;
            }

            public void b(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void g0(int i10, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeInt(i10);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(2, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public void k0(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle m(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void m0(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeInt(i10);
                    c.d(obtain, uri, 0);
                    obtain.writeInt(z10 ? 1 : 0);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(6, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public void w(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.N);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f13a.transact(3, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a.N);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.N);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0002a(iBinder) : (a) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(a.N);
            }
            if (i10 != 1598968902) {
                switch (i10) {
                    case 2:
                        g0(parcel.readInt(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 3:
                        w(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 4:
                        k0((Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 5:
                        b(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 6:
                        m0(parcel.readInt(), (Uri) c.c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 7:
                        Bundle m10 = m(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        c.d(parcel2, m10, 1);
                        break;
                    case 8:
                        a0(parcel.readInt(), parcel.readInt(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    default:
                        return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(a.N);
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

    void a0(int i10, int i11, Bundle bundle) throws RemoteException;

    void b(String str, Bundle bundle) throws RemoteException;

    void g0(int i10, Bundle bundle) throws RemoteException;

    void k0(Bundle bundle) throws RemoteException;

    Bundle m(String str, Bundle bundle) throws RemoteException;

    void m0(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException;

    void w(String str, Bundle bundle) throws RemoteException;
}
