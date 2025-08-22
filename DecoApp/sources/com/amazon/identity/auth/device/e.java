package com.amazon.identity.auth.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface e extends IInterface {

    public static class a implements e {
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class b extends Binder implements e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f17778a = "com.amazon.identity.auth.device.IAuthError";

        private static class a implements e {

            /* renamed from: b  reason: collision with root package name */
            public static e f17779b;

            /* renamed from: a  reason: collision with root package name */
            private IBinder f17780a;

            a(IBinder iBinder) {
                this.f17780a = iBinder;
            }

            public String a() {
                return b.f17778a;
            }

            public IBinder asBinder() {
                return this.f17780a;
            }
        }

        public b() {
            attachInterface(this, f17778a);
        }

        public static e a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f17778a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof e)) ? new a(iBinder) : (e) queryLocalInterface;
        }

        public static e e() {
            return a.f17779b;
        }

        public static boolean g(e eVar) {
            if (a.f17779b != null || eVar == null) {
                return false;
            }
            a.f17779b = eVar;
            return true;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel2.writeString(f17778a);
            return true;
        }
    }
}
