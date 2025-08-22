package com.amazon.identity.auth.device.authorization;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface a extends IInterface {

    /* renamed from: com.amazon.identity.auth.device.authorization.a$a  reason: collision with other inner class name */
    public static class C0200a implements a {
        public Bundle H(Bundle bundle, String str) throws RemoteException {
            return null;
        }

        public Bundle Q(Bundle bundle, String str, String[] strArr) throws RemoteException {
            return null;
        }

        public Bundle V(Bundle bundle, String str, String str2, String str3) throws RemoteException {
            return null;
        }

        public IBinder asBinder() {
            return null;
        }

        public Bundle j0(Bundle bundle, String str, String[] strArr) throws RemoteException {
            return null;
        }

        public Bundle p() throws RemoteException {
            return null;
        }
    }

    public static abstract class b extends Binder implements a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f17462a = "com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface";

        /* renamed from: b  reason: collision with root package name */
        static final int f17463b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f17464c = 2;

        /* renamed from: d  reason: collision with root package name */
        static final int f17465d = 3;

        /* renamed from: e  reason: collision with root package name */
        static final int f17466e = 4;

        /* renamed from: f  reason: collision with root package name */
        static final int f17467f = 5;

        /* renamed from: com.amazon.identity.auth.device.authorization.a$b$a  reason: collision with other inner class name */
        private static class C0201a implements a {

            /* renamed from: b  reason: collision with root package name */
            public static a f17468b;

            /* renamed from: a  reason: collision with root package name */
            private IBinder f17469a;

            C0201a(IBinder iBinder) {
                this.f17469a = iBinder;
            }

            public Bundle H(Bundle bundle, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17462a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (!this.f17469a.transact(3, obtain, obtain2, 0) && b.e() != null) {
                        return b.e().H(bundle, str);
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle Q(Bundle bundle, String str, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17462a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeStringArray(strArr);
                    if (!this.f17469a.transact(2, obtain, obtain2, 0) && b.e() != null) {
                        return b.e().Q(bundle, str, strArr);
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle V(Bundle bundle, String str, String str2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17462a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (!this.f17469a.transact(4, obtain, obtain2, 0) && b.e() != null) {
                        return b.e().V(bundle, str, str2, str3);
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String a() {
                return b.f17462a;
            }

            public IBinder asBinder() {
                return this.f17469a;
            }

            public Bundle j0(Bundle bundle, String str, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17462a);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeStringArray(strArr);
                    if (!this.f17469a.transact(1, obtain, obtain2, 0) && b.e() != null) {
                        return b.e().j0(bundle, str, strArr);
                    }
                    obtain2.readException();
                    Bundle bundle2 = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public Bundle p() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f17462a);
                    if (!this.f17469a.transact(5, obtain, obtain2, 0) && b.e() != null) {
                        return b.e().p();
                    }
                    obtain2.readException();
                    Bundle bundle = obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                    obtain2.recycle();
                    obtain.recycle();
                    return bundle;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, f17462a);
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f17462a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0201a(iBinder) : (a) queryLocalInterface;
        }

        public static a e() {
            return C0201a.f17468b;
        }

        public static boolean g(a aVar) {
            if (C0201a.f17468b != null || aVar == null) {
                return false;
            }
            C0201a.f17468b = aVar;
            return true;
        }

        public IBinder asBinder() {
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: android.os.Bundle} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.os.Bundle} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: android.os.Bundle} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v20, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: android.os.Bundle} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTransact(int r6, android.os.Parcel r7, android.os.Parcel r8, int r9) throws android.os.RemoteException {
            /*
                r5 = this;
                r0 = 0
                r1 = 0
                r2 = 1
                java.lang.String r3 = "com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface"
                if (r6 == r2) goto L_0x00c2
                r4 = 2
                if (r6 == r4) goto L_0x0094
                r4 = 3
                if (r6 == r4) goto L_0x006a
                r4 = 4
                if (r6 == r4) goto L_0x0038
                r0 = 5
                if (r6 == r0) goto L_0x0021
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r6 == r0) goto L_0x001d
                boolean r6 = super.onTransact(r6, r7, r8, r9)
                return r6
            L_0x001d:
                r8.writeString(r3)
                return r2
            L_0x0021:
                r7.enforceInterface(r3)
                android.os.Bundle r6 = r5.p()
                r8.writeNoException()
                if (r6 == 0) goto L_0x0034
                r8.writeInt(r2)
                r6.writeToParcel(r8, r2)
                goto L_0x0037
            L_0x0034:
                r8.writeInt(r1)
            L_0x0037:
                return r2
            L_0x0038:
                r7.enforceInterface(r3)
                int r6 = r7.readInt()
                if (r6 == 0) goto L_0x004a
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r0 = r6
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x004a:
                java.lang.String r6 = r7.readString()
                java.lang.String r9 = r7.readString()
                java.lang.String r7 = r7.readString()
                android.os.Bundle r6 = r5.V(r0, r6, r9, r7)
                r8.writeNoException()
                if (r6 == 0) goto L_0x0066
                r8.writeInt(r2)
                r6.writeToParcel(r8, r2)
                goto L_0x0069
            L_0x0066:
                r8.writeInt(r1)
            L_0x0069:
                return r2
            L_0x006a:
                r7.enforceInterface(r3)
                int r6 = r7.readInt()
                if (r6 == 0) goto L_0x007c
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r0 = r6
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x007c:
                java.lang.String r6 = r7.readString()
                android.os.Bundle r6 = r5.H(r0, r6)
                r8.writeNoException()
                if (r6 == 0) goto L_0x0090
                r8.writeInt(r2)
                r6.writeToParcel(r8, r2)
                goto L_0x0093
            L_0x0090:
                r8.writeInt(r1)
            L_0x0093:
                return r2
            L_0x0094:
                r7.enforceInterface(r3)
                int r6 = r7.readInt()
                if (r6 == 0) goto L_0x00a6
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r0 = r6
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x00a6:
                java.lang.String r6 = r7.readString()
                java.lang.String[] r7 = r7.createStringArray()
                android.os.Bundle r6 = r5.Q(r0, r6, r7)
                r8.writeNoException()
                if (r6 == 0) goto L_0x00be
                r8.writeInt(r2)
                r6.writeToParcel(r8, r2)
                goto L_0x00c1
            L_0x00be:
                r8.writeInt(r1)
            L_0x00c1:
                return r2
            L_0x00c2:
                r7.enforceInterface(r3)
                int r6 = r7.readInt()
                if (r6 == 0) goto L_0x00d4
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r0 = r6
                android.os.Bundle r0 = (android.os.Bundle) r0
            L_0x00d4:
                java.lang.String r6 = r7.readString()
                java.lang.String[] r7 = r7.createStringArray()
                android.os.Bundle r6 = r5.j0(r0, r6, r7)
                r8.writeNoException()
                if (r6 == 0) goto L_0x00ec
                r8.writeInt(r2)
                r6.writeToParcel(r8, r2)
                goto L_0x00ef
            L_0x00ec:
                r8.writeInt(r1)
            L_0x00ef:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.authorization.a.b.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    Bundle H(Bundle bundle, String str) throws RemoteException;

    Bundle Q(Bundle bundle, String str, String[] strArr) throws RemoteException;

    Bundle V(Bundle bundle, String str, String str2, String str3) throws RemoteException;

    Bundle j0(Bundle bundle, String str, String[] strArr) throws RemoteException;

    Bundle p() throws RemoteException;
}
