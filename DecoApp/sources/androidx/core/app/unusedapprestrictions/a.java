package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface a extends IInterface {
    public static final String V = "androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback";

    /* renamed from: androidx.core.app.unusedapprestrictions.a$a  reason: collision with other inner class name */
    public static class C0058a implements a {
        public void K(boolean z10, boolean z11) throws RemoteException {
        }

        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class b extends Binder implements a {

        /* renamed from: a  reason: collision with root package name */
        static final int f8596a = 1;

        /* renamed from: androidx.core.app.unusedapprestrictions.a$b$a  reason: collision with other inner class name */
        private static class C0059a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f8597a;

            C0059a(IBinder iBinder) {
                this.f8597a = iBinder;
            }

            public void K(boolean z10, boolean z11) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.V);
                    int i10 = 0;
                    obtain.writeInt(z10 ? 1 : 0);
                    if (z11) {
                        i10 = 1;
                    }
                    obtain.writeInt(i10);
                    this.f8597a.transact(1, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public String a() {
                return a.V;
            }

            public IBinder asBinder() {
                return this.f8597a;
            }
        }

        public b() {
            attachInterface(this, a.V);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.V);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0059a(iBinder) : (a) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(a.V);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(a.V);
                return true;
            } else if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                boolean z10 = false;
                boolean z11 = parcel.readInt() != 0;
                if (parcel.readInt() != 0) {
                    z10 = true;
                }
                K(z11, z10);
                return true;
            }
        }
    }

    void K(boolean z10, boolean z11) throws RemoteException;
}
