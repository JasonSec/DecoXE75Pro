package com.tplink.tpm5.component.appwidget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.widget.RemoteViews;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.cloud.core.repository.b;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import td.a;

public abstract class e {

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicBoolean f60101f = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicInteger f60102g = new AtomicInteger(0);

    /* renamed from: a  reason: collision with root package name */
    protected Context f60103a;

    /* renamed from: b  reason: collision with root package name */
    protected TCAccountRepository f60104b;

    /* renamed from: c  reason: collision with root package name */
    protected MeshNetworkManager f60105c;

    /* renamed from: d  reason: collision with root package name */
    protected c f60106d;

    /* renamed from: e  reason: collision with root package name */
    protected int f60107e = 0;

    protected e(Context context) {
        this.f60103a = context;
        b c10 = com.tplink.apps.network.cloud.c.c(AppCloudNetworkService.o());
        this.f60104b = (TCAccountRepository) c10.a(TCAccountRepository.class);
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        this.f60105c = meshNetworkManager;
        this.f60106d = meshNetworkManager.T2();
    }

    @Deprecated
    private static boolean f(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(a aVar, Throwable th2) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("widget reconnectNetwork error : ");
        AtomicInteger atomicInteger = f60102g;
        sb2.append(atomicInteger.get());
        a.f(sb2.toString());
        if (atomicInteger.incrementAndGet() > 5) {
            aVar.g();
            atomicInteger.set(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(c cVar) throws Exception {
        f60102g.set(0);
        this.f60106d = cVar;
    }

    public abstract void d();

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r0 = r4 instanceof com.tplink.apps.network.manager.exception.NetworkConnectException;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(java.lang.Throwable r4) {
        /*
            r3 = this;
            boolean r0 = com.tplink.libtpnetwork.utils.j.i(r4)
            r1 = 6
            if (r0 != 0) goto L_0x002a
            boolean r0 = com.tplink.tmp.exception.TPGeneralNetworkException.isConnectionFatalException(r4)
            if (r0 != 0) goto L_0x002a
            boolean r0 = r4 instanceof com.tplink.apps.network.manager.exception.NetworkConnectException
            if (r0 == 0) goto L_0x001a
            r2 = r4
            com.tplink.apps.network.manager.exception.NetworkConnectException r2 = (com.tplink.apps.network.manager.exception.NetworkConnectException) r2
            int r2 = r2.getErrCode()
            if (r2 == r1) goto L_0x002a
        L_0x001a:
            if (r0 != 0) goto L_0x0022
            boolean r4 = com.tplink.tmp.exception.TPGeneralNetworkException.isConnectionException(r4)
            if (r4 == 0) goto L_0x0028
        L_0x0022:
            int r4 = r3.f60107e
            r0 = 5
            if (r4 <= r0) goto L_0x0028
            goto L_0x002a
        L_0x0028:
            r4 = 0
            goto L_0x002b
        L_0x002a:
            r4 = 1
        L_0x002b:
            if (r4 == 0) goto L_0x002f
            r3.f60107e = r1
        L_0x002f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.appwidget.e.e(java.lang.Throwable):boolean");
    }

    public abstract void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews);

    public final void k(a<?> aVar) {
        c cVar;
        if (!this.f60104b.M0()) {
            f60102g.set(0);
            aVar.k();
        } else if (!f(this.f60103a) || (cVar = this.f60106d) == null) {
            aVar.i();
            if (!com.tplink.tpm5.base.lifecycle.e.q() && f60101f.compareAndSet(false, true)) {
                this.f60105c.M3(this.f60103a.getApplicationContext(), (String) null, (String) null).doOnError(new b(aVar)).doFinally(new c()).subscribe(new d(this));
            }
        } else if (NetworkManageMode.NONE.equals(cVar.A()) || this.f60107e > 5) {
            aVar.g();
        } else {
            f60102g.set(0);
            aVar.j();
        }
    }
}
