package com.tplink.libtpanalytics.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;

public class b {

    /* renamed from: com.tplink.libtpanalytics.utils.b$b  reason: collision with other inner class name */
    private static final class C0442b implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        boolean f55261a;

        /* renamed from: b  reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f55262b;

        private C0442b() {
            this.f55261a = false;
            this.f55262b = new LinkedBlockingQueue<>(1);
        }

        public IBinder a() throws InterruptedException {
            if (!this.f55261a) {
                this.f55261a = true;
                return this.f55262b.take();
            }
            throw new IllegalStateException();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f55262b.put(iBinder);
            } catch (InterruptedException unused) {
                k.b("AdvertisingIdUtils InterruptedException");
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static final class c implements IInterface {

        /* renamed from: a  reason: collision with root package name */
        private IBinder f55263a;

        public c(IBinder iBinder) {
            this.f55263a = iBinder;
        }

        public String a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f55263a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public IBinder asBinder() {
            return this.f55263a;
        }
    }

    public static String a(Context context) throws Exception {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return "Cannot call in the main thread, You must call in the other thread";
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        C0442b bVar = new C0442b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, bVar, 1)) {
            return "";
        }
        try {
            return new c(bVar.a()).a();
        } finally {
            context.unbindService(bVar);
        }
    }
}
