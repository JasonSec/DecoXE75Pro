package com.amazon.identity.auth.device.authorization;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.amazon.identity.auth.device.e;

public interface j extends IInterface {

    public static class a implements j {
        public void J(e eVar) throws RemoteException {
        }

        public IBinder asBinder() {
            return null;
        }

        public void c(Bundle bundle) throws RemoteException {
        }

        public void d(Bundle bundle) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements j {

        /* renamed from: a  reason: collision with root package name */
        private static final String f17533a = "com.amazon.identity.auth.device.authorization.IAuthorizationListener";

        /* renamed from: b  reason: collision with root package name */
        static final int f17534b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f17535c = 2;

        /* renamed from: d  reason: collision with root package name */
        static final int f17536d = 3;

        private static class a implements j {

            /* renamed from: b  reason: collision with root package name */
            public static j f17537b;

            /* renamed from: a  reason: collision with root package name */
            private IBinder f17538a;

            a(IBinder iBinder) {
                this.f17538a = iBinder;
            }

            public void J(e eVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17533a);
                    obtain.writeStrongBinder(eVar != null ? eVar.asBinder() : null);
                    if (this.f17538a.transact(2, obtain, obtain2, 0) || b.e() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    b.e().J(eVar);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return b.f17533a;
            }

            public IBinder asBinder() {
                return this.f17538a;
            }

            public void c(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17533a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.f17538a.transact(1, obtain, obtain2, 0) || b.e() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    b.e().c(bundle);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void d(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17533a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.f17538a.transact(3, obtain, obtain2, 0) || b.e() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    b.e().d(bundle);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, f17533a);
        }

        public static j a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f17533a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof j)) ? new a(iBinder) : (j) queryLocalInterface;
        }

        public static j e() {
            return a.f17537b;
        }

        public static boolean g(j jVar) {
            if (a.f17537b != null || jVar == null) {
                return false;
            }
            a.f17537b = jVar;
            return true;
        }

        public IBinder asBinder() {
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: android.os.Bundle} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.os.Bundle} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTransact(int r5, android.os.Parcel r6, android.os.Parcel r7, int r8) throws android.os.RemoteException {
            /*
                r4 = this;
                r0 = 0
                r1 = 1
                java.lang.String r2 = "com.amazon.identity.auth.device.authorization.IAuthorizationListener"
                if (r5 == r1) goto L_0x0042
                r3 = 2
                if (r5 == r3) goto L_0x0033
                r3 = 3
                if (r5 == r3) goto L_0x001a
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r5 == r0) goto L_0x0016
                boolean r5 = super.onTransact(r5, r6, r7, r8)
                return r5
            L_0x0016:
                r7.writeString(r2)
                return r1
            L_0x001a:
                r6.enforceInterface(r2)
                int r5 = r6.readInt()
                if (r5 == 0) goto L_0x002c
                android.os.Parcelable$Creator r5 = android.os.Bundle.CREATOR
                java.lang.Object r5 = r5.createFromParcel(r6)
                r0 = r5
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x002c:
                r4.d(r0)
            L_0x002f:
                r7.writeNoException()
                return r1
            L_0x0033:
                r6.enforceInterface(r2)
                android.os.IBinder r5 = r6.readStrongBinder()
                com.amazon.identity.auth.device.e r5 = com.amazon.identity.auth.device.e.b.a(r5)
                r4.J(r5)
                goto L_0x002f
            L_0x0042:
                r6.enforceInterface(r2)
                int r5 = r6.readInt()
                if (r5 == 0) goto L_0x0054
                android.os.Parcelable$Creator r5 = android.os.Bundle.CREATOR
                java.lang.Object r5 = r5.createFromParcel(r6)
                r0 = r5
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x0054:
                r4.c(r0)
                goto L_0x002f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.authorization.j.b.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    void J(e eVar) throws RemoteException;

    void c(Bundle bundle) throws RemoteException;

    void d(Bundle bundle) throws RemoteException;
}
