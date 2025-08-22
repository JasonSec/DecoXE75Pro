package com.tplink.apps.network.kasa.discovery.udp;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Process;
import androidx.annotation.RequiresApi;
import io.reactivex.subjects.CompletableSubject;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import oa.e;
import org.jetbrains.annotations.NotNull;

public class a {

    /* renamed from: h  reason: collision with root package name */
    private static final int f44237h = 8192;

    /* renamed from: a  reason: collision with root package name */
    private int f44238a;

    /* renamed from: b  reason: collision with root package name */
    private DatagramSocket f44239b;

    /* renamed from: c  reason: collision with root package name */
    private DatagramPacket f44240c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f44241d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f44242e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public ConnectivityManager f44243f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final CompletableSubject f44244g;

    @RequiresApi(api = 21)
    /* renamed from: com.tplink.apps.network.kasa.discovery.udp.a$a  reason: collision with other inner class name */
    static class C0374a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        private final a f44245a;

        C0374a(a aVar) {
            this.f44245a = aVar;
        }

        public void onAvailable(@NotNull Network network) {
            super.onAvailable(network);
            td.a.e("TDP", "TDPNetworkCallback." + network.toString());
            this.f44245a.f44244g.onComplete();
            if (Build.VERSION.SDK_INT >= 29) {
                this.f44245a.f44243f.bindProcessToNetwork(network);
            }
        }

        public void onLosing(@NotNull Network network, int i10) {
            super.onLosing(network, i10);
        }

        public void onLost(@NotNull Network network) {
            super.onLost(network);
        }
    }

    public a(int i10) {
        this.f44238a = -1;
        this.f44241d = new byte[8192];
        this.f44242e = false;
        this.f44244g = CompletableSubject.m1();
        this.f44238a = i10;
        this.f44242e = false;
    }

    public a(Application application) {
        this(application, true, (Network) null);
    }

    public a(Context context, boolean z10, Network network) {
        this.f44238a = -1;
        this.f44241d = new byte[8192];
        this.f44242e = false;
        CompletableSubject m12 = CompletableSubject.m1();
        this.f44244g = m12;
        if ((!z10 || network == null) && z10 && context != null && context.checkPermission("android.permission.CHANGE_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            this.f44243f = connectivityManager;
            if (connectivityManager != null) {
                j(new NetworkRequest.Builder().addCapability(13).addTransportType(1).build(), new C0374a(this));
                return;
            }
        }
        m12.onComplete();
    }

    private e f() {
        return b.c();
    }

    @RequiresApi(api = 21)
    private void j(NetworkRequest networkRequest, C0374a aVar) {
        try {
            this.f44243f.requestNetwork(networkRequest, aVar);
        } catch (SecurityException unused) {
            this.f44244g.onComplete();
        }
    }

    public void c(byte[] bArr, int i10, String str) throws IOException {
        if (this.f44239b == null) {
            throw new IllegalStateException("must invoke open function first to create socket.");
        } else if (bArr != null && bArr.length > 0) {
            this.f44239b.send(new DatagramPacket(bArr, bArr.length, new InetSocketAddress(str, i10)));
        }
    }

    public void d() {
        DatagramSocket datagramSocket = this.f44239b;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f44239b = null;
            this.f44242e = false;
        }
    }

    public String e() {
        DatagramPacket datagramPacket = this.f44240c;
        return datagramPacket != null ? datagramPacket.getAddress().getHostAddress() : "";
    }

    public boolean g() {
        return this.f44242e;
    }

    public void h() throws SocketException {
        e f10 = f();
        d();
        try {
            int i10 = this.f44238a;
            this.f44239b = i10 != -1 ? (DatagramSocket) f10.a(i10) : (DatagramSocket) f10.getSocket();
            this.f44239b.setBroadcast(true);
            this.f44242e = true;
        } catch (Exception e10) {
            this.f44242e = false;
            throw e10;
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0017 */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026 A[Catch:{ Exception | SocketTimeoutException -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] i(int r4) {
        /*
            r3 = this;
            java.net.DatagramSocket r0 = r3.f44239b
            if (r0 == 0) goto L_0x003b
            java.net.DatagramPacket r0 = r3.f44240c
            if (r0 != 0) goto L_0x0012
            java.net.DatagramPacket r0 = new java.net.DatagramPacket
            byte[] r1 = r3.f44241d
            int r2 = r1.length
            r0.<init>(r1, r2)
            r3.f44240c = r0
        L_0x0012:
            java.net.DatagramSocket r0 = r3.f44239b     // Catch:{ SocketException -> 0x0017 }
            r0.setSoTimeout(r4)     // Catch:{ SocketException -> 0x0017 }
        L_0x0017:
            java.net.DatagramSocket r4 = r3.f44239b     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            java.net.DatagramPacket r0 = r3.f44240c     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            r4.receive(r0)     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            java.net.DatagramPacket r4 = r3.f44240c     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            int r4 = r4.getLength()     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            if (r4 <= 0) goto L_0x0039
            byte[] r0 = new byte[r4]     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            r1 = 0
        L_0x0029:
            if (r1 >= r4) goto L_0x0038
            java.net.DatagramPacket r2 = r3.f44240c     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            byte[] r2 = r2.getData()     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            byte r2 = r2[r1]     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            r0[r1] = r2     // Catch:{ Exception | SocketTimeoutException -> 0x0039 }
            int r1 = r1 + 1
            goto L_0x0029
        L_0x0038:
            return r0
        L_0x0039:
            r4 = 0
            return r4
        L_0x003b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "must invoke open function first to create socket."
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.discovery.udp.a.i(int):byte[]");
    }
}
