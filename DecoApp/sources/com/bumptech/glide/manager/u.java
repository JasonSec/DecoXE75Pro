package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.util.h;
import com.bumptech.glide.util.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

final class u {

    /* renamed from: d  reason: collision with root package name */
    private static volatile u f19585d = null;

    /* renamed from: e  reason: collision with root package name */
    private static final String f19586e = "ConnectivityMonitor";

    /* renamed from: a  reason: collision with root package name */
    private final c f19587a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    final Set<c.a> f19588b = new HashSet();
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    private boolean f19589c;

    class a implements h.b<ConnectivityManager> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f19590a;

        a(Context context) {
            this.f19590a = context;
        }

        /* renamed from: a */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f19590a.getSystemService("connectivity");
        }
    }

    class b implements c.a {
        b() {
        }

        public void a(boolean z10) {
            ArrayList<c.a> arrayList;
            n.b();
            synchronized (u.this) {
                arrayList = new ArrayList<>(u.this.f19588b);
            }
            for (c.a a10 : arrayList) {
                a10.a(z10);
            }
        }
    }

    private interface c {
        boolean a();

        void unregister();
    }

    @RequiresApi(24)
    private static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        boolean f19593a;

        /* renamed from: b  reason: collision with root package name */
        final c.a f19594b;

        /* renamed from: c  reason: collision with root package name */
        private final h.b<ConnectivityManager> f19595c;

        /* renamed from: d  reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f19596d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: com.bumptech.glide.manager.u$d$a$a  reason: collision with other inner class name */
            class C0222a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ boolean f19598a;

                C0222a(boolean z10) {
                    this.f19598a = z10;
                }

                public void run() {
                    a.this.a(this.f19598a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                n.x(new C0222a(z10));
            }

            /* access modifiers changed from: package-private */
            public void a(boolean z10) {
                n.b();
                d dVar = d.this;
                boolean z11 = dVar.f19593a;
                dVar.f19593a = z10;
                if (z11 != z10) {
                    dVar.f19594b.a(z10);
                }
            }

            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        d(h.b<ConnectivityManager> bVar, c.a aVar) {
            this.f19595c = bVar;
            this.f19594b = aVar;
        }

        @SuppressLint({"MissingPermission"})
        public boolean a() {
            this.f19593a = this.f19595c.get().getActiveNetwork() != null;
            try {
                this.f19595c.get().registerDefaultNetworkCallback(this.f19596d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable(u.f19586e, 5)) {
                    Log.w(u.f19586e, "Failed to register callback", e10);
                }
                return false;
            }
        }

        public void unregister() {
            this.f19595c.get().unregisterNetworkCallback(this.f19596d);
        }
    }

    private static final class e implements c {

        /* renamed from: g  reason: collision with root package name */
        static final Executor f19600g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a  reason: collision with root package name */
        final Context f19601a;

        /* renamed from: b  reason: collision with root package name */
        final c.a f19602b;

        /* renamed from: c  reason: collision with root package name */
        private final h.b<ConnectivityManager> f19603c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f19604d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f19605e;

        /* renamed from: f  reason: collision with root package name */
        final BroadcastReceiver f19606f = new a();

        class a extends BroadcastReceiver {
            a() {
            }

            public void onReceive(@NonNull Context context, Intent intent) {
                e.this.d();
            }
        }

        class b implements Runnable {
            b() {
            }

            public void run() {
                e eVar = e.this;
                eVar.f19604d = eVar.b();
                try {
                    e eVar2 = e.this;
                    eVar2.f19601a.registerReceiver(eVar2.f19606f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f19605e = true;
                } catch (SecurityException e10) {
                    if (Log.isLoggable(u.f19586e, 5)) {
                        Log.w(u.f19586e, "Failed to register", e10);
                    }
                    e.this.f19605e = false;
                }
            }
        }

        class c implements Runnable {
            c() {
            }

            public void run() {
                if (e.this.f19605e) {
                    e.this.f19605e = false;
                    e eVar = e.this;
                    eVar.f19601a.unregisterReceiver(eVar.f19606f);
                }
            }
        }

        class d implements Runnable {
            d() {
            }

            public void run() {
                boolean z10 = e.this.f19604d;
                e eVar = e.this;
                eVar.f19604d = eVar.b();
                if (z10 != e.this.f19604d) {
                    if (Log.isLoggable(u.f19586e, 3)) {
                        Log.d(u.f19586e, "connectivity changed, isConnected: " + e.this.f19604d);
                    }
                    e eVar2 = e.this;
                    eVar2.c(eVar2.f19604d);
                }
            }
        }

        /* renamed from: com.bumptech.glide.manager.u$e$e  reason: collision with other inner class name */
        class C0223e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ boolean f19611a;

            C0223e(boolean z10) {
                this.f19611a = z10;
            }

            public void run() {
                e.this.f19602b.a(this.f19611a);
            }
        }

        e(Context context, h.b<ConnectivityManager> bVar, c.a aVar) {
            this.f19601a = context.getApplicationContext();
            this.f19603c = bVar;
            this.f19602b = aVar;
        }

        public boolean a() {
            f19600g.execute(new b());
            return true;
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"MissingPermission"})
        public boolean b() {
            try {
                NetworkInfo activeNetworkInfo = this.f19603c.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e10) {
                if (Log.isLoggable(u.f19586e, 5)) {
                    Log.w(u.f19586e, "Failed to determine connectivity status when connectivity changed", e10);
                }
                return true;
            }
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            n.x(new C0223e(z10));
        }

        /* access modifiers changed from: package-private */
        public void d() {
            f19600g.execute(new d());
        }

        public void unregister() {
            f19600g.execute(new c());
        }
    }

    private u(@NonNull Context context) {
        this.f19587a = new d(h.a(new a(context)), new b());
    }

    static u a(@NonNull Context context) {
        if (f19585d == null) {
            synchronized (u.class) {
                if (f19585d == null) {
                    f19585d = new u(context.getApplicationContext());
                }
            }
        }
        return f19585d;
    }

    @GuardedBy("this")
    private void b() {
        if (!this.f19589c && !this.f19588b.isEmpty()) {
            this.f19589c = this.f19587a.a();
        }
    }

    @GuardedBy("this")
    private void c() {
        if (this.f19589c && this.f19588b.isEmpty()) {
            this.f19587a.unregister();
            this.f19589c = false;
        }
    }

    @VisibleForTesting
    static void e() {
        f19585d = null;
    }

    /* access modifiers changed from: package-private */
    public synchronized void d(c.a aVar) {
        this.f19588b.add(aVar);
        b();
    }

    /* access modifiers changed from: package-private */
    public synchronized void f(c.a aVar) {
        this.f19588b.remove(aVar);
        c();
    }
}
