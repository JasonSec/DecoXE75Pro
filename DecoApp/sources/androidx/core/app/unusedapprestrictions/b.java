package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.core.app.unusedapprestrictions.a;

public interface b extends IInterface {

    /* renamed from: a0  reason: collision with root package name */
    public static final String f8598a0 = "androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService";

    public static class a implements b {
        public void X(a aVar) throws RemoteException {
        }

        public IBinder asBinder() {
            return null;
        }
    }

    /* renamed from: androidx.core.app.unusedapprestrictions.b$b  reason: collision with other inner class name */
    public static abstract class C0060b extends Binder implements b {

        /* renamed from: a  reason: collision with root package name */
        static final int f8599a = 1;

        /* renamed from: androidx.core.app.unusedapprestrictions.b$b$a */
        private static class a implements b {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f8600a;

            a(IBinder iBinder) {
                this.f8600a = iBinder;
            }

            public void X(a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f8598a0);
                    obtain.writeStrongInterface(aVar);
                    this.f8600a.transact(1, obtain, (Parcel) null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public String a() {
                return b.f8598a0;
            }

            public IBinder asBinder() {
                return this.f8600a;
            }
        }

        public C0060b() {
            attachInterface(this, b.f8598a0);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.f8598a0);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new a(iBinder) : (b) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(b.f8598a0);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(b.f8598a0);
                return true;
            } else if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            } else {
                X(a.b.a(parcel.readStrongBinder()));
                return true;
            }
        }
    }

    void X(a aVar) throws RemoteException;
}
