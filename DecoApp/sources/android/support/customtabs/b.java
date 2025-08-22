package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.a;
import java.util.List;

public interface b extends IInterface {
    public static final String O = "android.support.customtabs.ICustomTabsService";

    public static class a implements b {
        public boolean G(a aVar, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean S(a aVar, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
            return false;
        }

        public boolean Y(long j10) throws RemoteException {
            return false;
        }

        public IBinder asBinder() {
            return null;
        }

        public int d0(a aVar, String str, Bundle bundle) throws RemoteException {
            return 0;
        }

        public boolean e0(a aVar) throws RemoteException {
            return false;
        }

        public boolean f(a aVar, int i10, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean h0(a aVar, Uri uri) throws RemoteException {
            return false;
        }

        public boolean k(a aVar, Uri uri, int i10, Bundle bundle) throws RemoteException {
            return false;
        }

        public Bundle n(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        public boolean u(a aVar, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        public boolean v(a aVar, Bundle bundle) throws RemoteException {
            return false;
        }
    }

    /* renamed from: android.support.customtabs.b$b  reason: collision with other inner class name */
    public static abstract class C0003b extends Binder implements b {

        /* renamed from: a  reason: collision with root package name */
        static final int f14a = 2;

        /* renamed from: b  reason: collision with root package name */
        static final int f15b = 3;

        /* renamed from: c  reason: collision with root package name */
        static final int f16c = 10;

        /* renamed from: d  reason: collision with root package name */
        static final int f17d = 4;

        /* renamed from: e  reason: collision with root package name */
        static final int f18e = 5;

        /* renamed from: f  reason: collision with root package name */
        static final int f19f = 6;

        /* renamed from: g  reason: collision with root package name */
        static final int f20g = 7;

        /* renamed from: h  reason: collision with root package name */
        static final int f21h = 11;

        /* renamed from: i  reason: collision with root package name */
        static final int f22i = 8;

        /* renamed from: j  reason: collision with root package name */
        static final int f23j = 9;

        /* renamed from: k  reason: collision with root package name */
        static final int f24k = 12;

        /* renamed from: android.support.customtabs.b$b$a */
        private static class a implements b {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f25a;

            a(IBinder iBinder) {
                this.f25a = iBinder;
            }

            public boolean G(a aVar, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean S(a aVar, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, uri, 0);
                    c.d(obtain, bundle, 0);
                    obtain.writeTypedList(list);
                    this.f25a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean Y(long j10) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeLong(j10);
                    boolean z10 = false;
                    this.f25a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return b.O;
            }

            public IBinder asBinder() {
                return this.f25a;
            }

            public int d0(a aVar, String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean e0(a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    this.f25a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean f(a aVar, int i10, Uri uri, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeInt(i10);
                    boolean z10 = false;
                    c.d(obtain, uri, 0);
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean h0(a aVar, Uri uri) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, uri, 0);
                    this.f25a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean k(a aVar, Uri uri, int i10, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, uri, 0);
                    obtain.writeInt(i10);
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle n(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeString(str);
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) c.c(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean u(a aVar, Uri uri, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, uri, 0);
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean v(a aVar, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.O);
                    obtain.writeStrongInterface(aVar);
                    boolean z10 = false;
                    c.d(obtain, bundle, 0);
                    this.f25a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public C0003b() {
            attachInterface(this, b.O);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.O);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new a(iBinder) : (b) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            int Y;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(b.O);
            }
            if (i10 != 1598968902) {
                switch (i10) {
                    case 2:
                        Y = Y(parcel.readLong());
                        break;
                    case 3:
                        Y = e0(a.b.a(parcel.readStrongBinder()));
                        break;
                    case 4:
                        Parcelable.Creator creator = Bundle.CREATOR;
                        Y = S(a.b.a(parcel.readStrongBinder()), (Uri) c.c(parcel, Uri.CREATOR), (Bundle) c.c(parcel, creator), parcel.createTypedArrayList(creator));
                        break;
                    case 5:
                        Bundle n10 = n(parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        c.d(parcel2, n10, 1);
                        break;
                    case 6:
                        Y = G(a.b.a(parcel.readStrongBinder()), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 7:
                        Y = h0(a.b.a(parcel.readStrongBinder()), (Uri) c.c(parcel, Uri.CREATOR));
                        break;
                    case 8:
                        Y = d0(a.b.a(parcel.readStrongBinder()), parcel.readString(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 9:
                        Y = f(a.b.a(parcel.readStrongBinder()), parcel.readInt(), (Uri) c.c(parcel, Uri.CREATOR), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 10:
                        Y = v(a.b.a(parcel.readStrongBinder()), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 11:
                        Y = u(a.b.a(parcel.readStrongBinder()), (Uri) c.c(parcel, Uri.CREATOR), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    case 12:
                        Y = k(a.b.a(parcel.readStrongBinder()), (Uri) c.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) c.c(parcel, Bundle.CREATOR));
                        break;
                    default:
                        return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeNoException();
                parcel2.writeInt(Y);
                return true;
            }
            parcel2.writeString(b.O);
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

    boolean G(a aVar, Bundle bundle) throws RemoteException;

    boolean S(a aVar, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException;

    boolean Y(long j10) throws RemoteException;

    int d0(a aVar, String str, Bundle bundle) throws RemoteException;

    boolean e0(a aVar) throws RemoteException;

    boolean f(a aVar, int i10, Uri uri, Bundle bundle) throws RemoteException;

    boolean h0(a aVar, Uri uri) throws RemoteException;

    boolean k(a aVar, Uri uri, int i10, Bundle bundle) throws RemoteException;

    Bundle n(String str, Bundle bundle) throws RemoteException;

    boolean u(a aVar, Uri uri, Bundle bundle) throws RemoteException;

    boolean v(a aVar, Bundle bundle) throws RemoteException;
}
