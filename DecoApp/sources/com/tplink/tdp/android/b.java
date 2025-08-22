package com.tplink.tdp.android;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import io.reactivex.subjects.CompletableSubject;
import java.io.IOException;
import java.net.DatagramSocket;
import java.util.concurrent.TimeUnit;
import pe.k;

public class b implements k.a {

    /* renamed from: a  reason: collision with root package name */
    protected final Context f57614a;

    /* renamed from: b  reason: collision with root package name */
    protected final CompletableSubject f57615b = CompletableSubject.m1();

    /* renamed from: c  reason: collision with root package name */
    protected a f57616c;

    /* renamed from: d  reason: collision with root package name */
    protected Network f57617d;

    @RequiresApi(api = 21)
    static class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        private final b f57618a;

        /* renamed from: b  reason: collision with root package name */
        private DatagramSocket f57619b;

        a(b bVar, DatagramSocket datagramSocket) {
            this.f57618a = bVar;
            this.f57619b = datagramSocket;
        }

        public void onAvailable(@NonNull Network network) {
            CompletableSubject completableSubject;
            super.onAvailable(network);
            DatagramSocket datagramSocket = this.f57619b;
            if (datagramSocket == null || datagramSocket.isClosed()) {
                completableSubject = this.f57618a.f57615b;
            } else {
                try {
                    network.bindSocket(this.f57619b);
                } catch (IOException | RuntimeException e10) {
                    td.a.h("TDP", e10, "bindSocket", new Object[0]);
                }
                b bVar = this.f57618a;
                bVar.f57617d = network;
                completableSubject = bVar.f57615b;
            }
            completableSubject.onComplete();
        }

        public void onLost(@NonNull Network network) {
            super.onLost(network);
            try {
                DatagramSocket datagramSocket = this.f57619b;
                if (datagramSocket != null) {
                    datagramSocket.close();
                    this.f57619b = null;
                }
            } catch (Exception e10) {
                td.a.h("TDP", e10, "onLost", new Object[0]);
            }
            this.f57618a.a();
        }
    }

    public b(Context context, Network network) {
        this.f57614a = context;
        this.f57617d = network;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(DatagramSocket datagramSocket) throws Exception {
        ConnectivityManager connectivityManager;
        Network network = this.f57617d;
        if (network != null) {
            network.bindSocket(datagramSocket);
            this.f57615b.onComplete();
            return;
        }
        Context context = this.f57614a;
        if (!(context == null || context.checkPermission("android.permission.CHANGE_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0 || (connectivityManager = (ConnectivityManager) this.f57614a.getSystemService("connectivity")) == null)) {
            NetworkRequest build = new NetworkRequest.Builder().addCapability(13).addTransportType(1).build();
            a aVar = new a(this, datagramSocket);
            this.f57616c = aVar;
            try {
                connectivityManager.requestNetwork(build, aVar);
                return;
            } catch (SecurityException unused) {
            }
        }
        this.f57615b.onComplete();
    }

    public void a() {
        ConnectivityManager connectivityManager;
        Context context = this.f57614a;
        if (context != null && this.f57616c != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            connectivityManager.unregisterNetworkCallback(this.f57616c);
            this.f57616c = null;
        }
    }

    public io.reactivex.a b(DatagramSocket datagramSocket) {
        return io.reactivex.a.V(new a(this, datagramSocket)).l(this.f57615b).S0(300, TimeUnit.MILLISECONDS).s0();
    }

    public Network d() {
        return this.f57617d;
    }
}
