package com.tplink.apps.network.kasa.base.client.tcp;

import com.tplink.apps.network.kasa.base.client.h;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel;
import java.net.Socket;
import oa.e;

public class c<S extends Socket> implements h {

    /* renamed from: h  reason: collision with root package name */
    public static final Integer f44156h = 10000;

    /* renamed from: i  reason: collision with root package name */
    public static final Integer f44157i = Integer.valueOf(WirelessExamineViewModel.PING_TEST_TIMEOUT);

    /* renamed from: a  reason: collision with root package name */
    private String f44158a;

    /* renamed from: b  reason: collision with root package name */
    private int f44159b;

    /* renamed from: c  reason: collision with root package name */
    private int f44160c = f44156h.intValue();

    /* renamed from: d  reason: collision with root package name */
    private int f44161d = f44157i.intValue();

    /* renamed from: e  reason: collision with root package name */
    private S f44162e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f44163f;

    /* renamed from: g  reason: collision with root package name */
    private String f44164g;

    public c(String str, String str2, int i10, byte[] bArr, e<S> eVar) {
        this.f44164g = str;
        this.f44158a = str2;
        this.f44159b = i10;
        this.f44163f = bArr;
        this.f44162e = (Socket) eVar.getSocket();
    }

    /* renamed from: a */
    public TCPResponse call() {
        return g();
    }

    public int b() {
        return this.f44160c;
    }

    public String c() {
        return this.f44158a;
    }

    public int d() {
        return this.f44159b;
    }

    public int f() {
        return this.f44161d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0077 A[SYNTHETIC, Splitter:B:33:0x0077] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0081 A[SYNTHETIC, Splitter:B:38:0x0081] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0092 A[SYNTHETIC, Splitter:B:47:0x0092] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x009c A[SYNTHETIC, Splitter:B:52:0x009c] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0053=Splitter:B:17:0x0053, B:42:0x0089=Splitter:B:42:0x0089} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.network.kasa.base.client.tcp.TCPResponse g() {
        /*
            r6 = this;
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress
            java.lang.String r1 = r6.f44158a
            int r2 = r6.f44159b
            r0.<init>(r1, r2)
            r1 = 0
            java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            S r2 = r6.f44162e     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            int r3 = r6.f44160c     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            r2.connect(r0, r3)     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            S r0 = r6.f44162e     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            int r2 = r6.f44161d     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            r0.setSoTimeout(r2)     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            S r0 = r6.f44162e     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            java.io.OutputStream r0 = r0.getOutputStream()     // Catch:{ IOException -> 0x006d, all -> 0x0068 }
            S r2 = r6.f44162e     // Catch:{ IOException -> 0x0065, all -> 0x0060 }
            java.io.InputStream r2 = r2.getInputStream()     // Catch:{ IOException -> 0x0065, all -> 0x0060 }
            com.tplink.apps.network.kasa.base.client.tcp.b r3 = new com.tplink.apps.network.kasa.base.client.tcp.b     // Catch:{ IOException -> 0x005e }
            java.lang.String r4 = r6.f44164g     // Catch:{ IOException -> 0x005e }
            r3.<init>(r4, r2)     // Catch:{ IOException -> 0x005e }
            byte[] r4 = r6.f44163f     // Catch:{ IOException -> 0x005e }
            r3.b(r4, r0)     // Catch:{ IOException -> 0x005e }
            byte[] r3 = r3.a()     // Catch:{ IOException -> 0x005e }
            java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x005e }
            com.tplink.apps.network.kasa.base.client.tcp.TCPResponse r4 = new com.tplink.apps.network.kasa.base.client.tcp.TCPResponse     // Catch:{ IOException -> 0x005e }
            r4.<init>(r1, r3)     // Catch:{ IOException -> 0x005e }
            if (r0 == 0) goto L_0x0049
            r0.close()     // Catch:{ IOException -> 0x0045 }
            goto L_0x0049
        L_0x0045:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0049:
            if (r2 == 0) goto L_0x0053
            r2.close()     // Catch:{ IOException -> 0x004f }
            goto L_0x0053
        L_0x004f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0053:
            S r0 = r6.f44162e     // Catch:{ IOException -> 0x0059 }
            r0.close()     // Catch:{ IOException -> 0x0059 }
            goto L_0x008e
        L_0x0059:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x008e
        L_0x005e:
            r3 = move-exception
            goto L_0x0070
        L_0x0060:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x0090
        L_0x0065:
            r3 = move-exception
            r2 = r1
            goto L_0x0070
        L_0x0068:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L_0x0090
        L_0x006d:
            r3 = move-exception
            r0 = r1
            r2 = r0
        L_0x0070:
            com.tplink.apps.network.kasa.base.client.tcp.TCPResponse r4 = new com.tplink.apps.network.kasa.base.client.tcp.TCPResponse     // Catch:{ all -> 0x008f }
            r4.<init>(r3, r1)     // Catch:{ all -> 0x008f }
            if (r0 == 0) goto L_0x007f
            r0.close()     // Catch:{ IOException -> 0x007b }
            goto L_0x007f
        L_0x007b:
            r0 = move-exception
            r0.printStackTrace()
        L_0x007f:
            if (r2 == 0) goto L_0x0089
            r2.close()     // Catch:{ IOException -> 0x0085 }
            goto L_0x0089
        L_0x0085:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0089:
            S r0 = r6.f44162e     // Catch:{ IOException -> 0x0059 }
            r0.close()     // Catch:{ IOException -> 0x0059 }
        L_0x008e:
            return r4
        L_0x008f:
            r1 = move-exception
        L_0x0090:
            if (r0 == 0) goto L_0x009a
            r0.close()     // Catch:{ IOException -> 0x0096 }
            goto L_0x009a
        L_0x0096:
            r0 = move-exception
            r0.printStackTrace()
        L_0x009a:
            if (r2 == 0) goto L_0x00a4
            r2.close()     // Catch:{ IOException -> 0x00a0 }
            goto L_0x00a4
        L_0x00a0:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00a4:
            S r0 = r6.f44162e     // Catch:{ IOException -> 0x00aa }
            r0.close()     // Catch:{ IOException -> 0x00aa }
            goto L_0x00ae
        L_0x00aa:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00ae:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.client.tcp.c.g():com.tplink.apps.network.kasa.base.client.tcp.TCPResponse");
    }

    public void h(int i10) {
        this.f44160c = i10;
    }

    public void i(String str) {
        this.f44158a = str;
    }

    public void j(int i10) {
        this.f44159b = i10;
    }

    public void k(int i10) {
        this.f44161d = i10;
    }
}
