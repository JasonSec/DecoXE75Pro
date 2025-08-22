package com.tplink.base.lib;

import androidx.webkit.ProxyConfig;
import com.tplink.base.lib.model.FtpMode;
import com.tplink.base.lib.model.SpeedTestError;
import com.tplink.base.lib.model.SpeedTestMode;
import com.tplink.base.lib.model.UploadStorageType;
import fr.bmartel.protocol.http.states.HttpStates;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLSocketFactory;
import org.apache.commons.net.ftp.FTPFile;

public class k {
    private static final AtomicReference<byte[]> A = new AtomicReference<>();
    private static final AtomicReference<byte[]> B = new AtomicReference<>();

    /* renamed from: a  reason: collision with root package name */
    private String f45118a = "";

    /* renamed from: b  reason: collision with root package name */
    private int f45119b;

    /* renamed from: c  reason: collision with root package name */
    private String f45120c;

    /* renamed from: d  reason: collision with root package name */
    private URL f45121d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Socket f45122e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public long f45123f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public long f45124g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public long f45125h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f45126i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f45127j;

    /* renamed from: k  reason: collision with root package name */
    private int f45128k;

    /* renamed from: l  reason: collision with root package name */
    private int f45129l;

    /* renamed from: m  reason: collision with root package name */
    private BigDecimal f45130m;

    /* renamed from: n  reason: collision with root package name */
    private InputStream f45131n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public OutputStream f45132o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f45133p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f45134q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public BigDecimal f45135r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final eb.c f45136s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final a f45137t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final List<eb.b> f45138u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f45139v;

    /* renamed from: w  reason: collision with root package name */
    private ExecutorService f45140w;

    /* renamed from: x  reason: collision with root package name */
    private ExecutorService f45141x;

    /* renamed from: y  reason: collision with root package name */
    private ScheduledExecutorService f45142y;

    /* renamed from: z  reason: collision with root package name */
    private SpeedTestMode f45143z;

    class a implements Callable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f45144a;

        a(byte[] bArr) {
            this.f45144a = bArr;
        }

        /* renamed from: a */
        public Integer call() {
            int i10;
            try {
                k.this.f45122e.getOutputStream().write(this.f45144a);
                k.this.f45122e.getOutputStream().flush();
                i10 = 0;
            } catch (IOException unused) {
                i10 = -1;
            }
            return Integer.valueOf(i10);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ URL f45146a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45147b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f45148c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f45149d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f45150e;

        b(URL url, String str, String str2, int i10, String str3) {
            this.f45146a = url;
            this.f45147b = str;
            this.f45148c = str2;
            this.f45149d = i10;
            this.f45150e = str3;
        }

        /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r14 = this;
                org.apache.commons.net.ftp.c r0 = new org.apache.commons.net.ftp.c
                r0.<init>()
                fb.a r1 = new fb.a
                r1.<init>()
                r2 = 1
                r3 = 0
                r4 = 0
                java.net.URL r5 = r14.f45146a     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r5 = r5.getHost()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.net.URL r6 = r14.f45146a     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r6 = r6.getPort()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r7 = -1
                if (r6 == r7) goto L_0x0023
                java.net.URL r6 = r14.f45146a     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r6 = r6.getPort()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                goto L_0x0025
            L_0x0023:
                r6 = 21
            L_0x0025:
                r0.h(r5, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r5 = r14.f45147b     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r6 = r14.f45148c     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r0.V2(r5, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r5 = r5.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.FtpMode r5 = r5.c()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.FtpMode r6 = com.tplink.base.lib.model.FtpMode.PASSIVE     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r5 != r6) goto L_0x0041
                r0.W1()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                goto L_0x0044
            L_0x0041:
                r0.V1()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x0044:
                r5 = 2
                r0.C3(r5)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                byte[] r5 = new byte[r3]     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r6 = r6.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.UploadStorageType r6 = r6.k()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.UploadStorageType r7 = com.tplink.base.lib.model.UploadStorageType.RAM_STORAGE     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8 = 0
                if (r6 != r7) goto L_0x0061
                int r5 = r14.f45149d     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                byte[] r5 = r1.b(r5)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                goto L_0x006a
            L_0x0061:
                int r6 = r14.f45149d     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.RandomAccessFile r4 = r1.c(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r4.seek(r8)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x006a:
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.net.URL r7 = r14.f45146a     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r7 = r7.getPath()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r7 = r0.S3(r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream unused = r6.f45132o = r7     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r6 = r6.f45132o     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r6 == 0) goto L_0x0267
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int unused = r6.f45126i = r3     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int unused = r6.f45127j = r3     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r6 = r6.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r6 = r6.e()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r7 = r14.f45149d     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r10 = r7 / r6
                int r7 = r7 % r6
                com.tplink.base.lib.k r11 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long r12 = java.lang.System.nanoTime()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long unused = r11.f45123f = r12     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r11 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long r12 = java.lang.System.nanoTime()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long unused = r11.f45124g = r12     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r11 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long unused = r11.f45125h = r8     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r8 = r8.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r8 = r8.n()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r8 == 0) goto L_0x00d5
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r8 = r8.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.s(r3)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r8 = r8.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long r11 = r9.f45123f     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.t(r11)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x00d5:
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r8 = r8.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r8 = r8.q()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r8 == 0) goto L_0x00f0
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r8 = r8.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.math.BigDecimal r9 = r9.f45135r     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.y(r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x00f0:
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r8 = r8.f45134q     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r8 == 0) goto L_0x0130
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r5 = r5.f45132o     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r5.close()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean unused = r5.f45139v = r3     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r5 = r5.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r5 = r5.q()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r5 != 0) goto L_0x0117
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r5.C()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x0117:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r5 = r5.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r6 = r6.f45134q     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r8 = ""
            L_0x012b:
                fb.b.f(r5, r6, r7, r8)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                goto L_0x029f
            L_0x0130:
                r8 = r3
            L_0x0131:
                if (r8 >= r10) goto L_0x01a5
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r9 = r9.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.UploadStorageType r9 = r9.k()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r11 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r11 = r11.f45126i     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                byte[] r9 = fb.b.i(r9, r5, r4, r11, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r11 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r11 = r11.f45132o     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r11.write(r9, r3, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k.s(r9, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k.u(r9, r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r9 = r9.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r9 = r9.q()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r9 == 0) goto L_0x016f
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r9 = r9.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r9.z(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x016f:
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r9 = r9.f45139v     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r9 != 0) goto L_0x01a2
                com.tplink.base.lib.k r9 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.SpeedTestMode r11 = com.tplink.base.lib.model.SpeedTestMode.UPLOAD     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.d r9 = r9.K(r11)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r11 = r3
            L_0x0180:
                com.tplink.base.lib.k r12 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r12 = r12.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r12 = r12.size()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r11 >= r12) goto L_0x01a2
                com.tplink.base.lib.k r12 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r12 = r12.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.Object r12 = r12.get(r11)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.b r12 = (eb.b) r12     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                float r13 = r9.a()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r12.c(r13, r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r11 = r11 + 1
                goto L_0x0180
            L_0x01a2:
                int r8 = r8 + 1
                goto L_0x0131
            L_0x01a5:
                if (r7 == 0) goto L_0x01e3
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r6 = r6.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.UploadStorageType r6 = r6.k()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r8 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r8 = r8.f45126i     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                byte[] r5 = fb.b.i(r6, r5, r4, r8, r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r6 = r6.f45132o     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r6.write(r5, r3, r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k.s(r5, r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k.u(r5, r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r5 = r5.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r5 = r5.q()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r5 == 0) goto L_0x01e3
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r5 = r5.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r5.z(r7)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x01e3:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r5 = r5.f45139v     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r5 != 0) goto L_0x0218
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.SpeedTestMode r6 = com.tplink.base.lib.model.SpeedTestMode.UPLOAD     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.d r5 = r5.K(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r6 = r3
            L_0x01f4:
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r7 = r7.size()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r6 >= r7) goto L_0x0218
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.Object r7 = r7.get(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.b r7 = (eb.b) r7     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.math.BigDecimal r8 = com.tplink.base.lib.c.f45061g     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                float r8 = r8.floatValue()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r7.c(r8, r5)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r6 = r6 + 1
                goto L_0x01f4
            L_0x0218:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long r6 = java.lang.System.nanoTime()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                long unused = r5.f45125h = r6     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.io.OutputStream r5 = r5.f45132o     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r5.close()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean unused = r5.f45139v = r3     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.a r5 = r5.f45137t     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r5 = r5.q()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r5 != 0) goto L_0x0240
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r5.C()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
            L_0x0240:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.model.SpeedTestMode r6 = com.tplink.base.lib.model.SpeedTestMode.UPLOAD     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.d r5 = r5.K(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r6 = r3
            L_0x0249:
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r7 = r7.size()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                if (r6 >= r7) goto L_0x029f
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.Object r7 = r7.get(r6)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.b r7 = (eb.b) r7     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r7.a(r5)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r6 = r6 + 1
                goto L_0x0249
            L_0x0267:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean unused = r5.f45139v = r3     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                eb.c r5 = r5.f45136s     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                boolean r6 = r6.f45134q     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.util.List r7 = r7.f45138u     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.<init>()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r9 = "cant create stream from uri "
                r8.append(r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r9 = r14.f45150e     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.append(r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r9 = " with reply code : "
                r8.append(r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                int r9 = r0.v0()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                r8.append(r9)     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                java.lang.String r8 = r8.toString()     // Catch:{ SocketTimeoutException -> 0x02ec, IOException -> 0x02b6 }
                goto L_0x012b
            L_0x029f:
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                boolean unused = r2.f45133p = r3
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                r2.F(r0)
                if (r4 == 0) goto L_0x0342
            L_0x02ab:
                r4.close()     // Catch:{ IOException -> 0x0342 }
                r1.a()     // Catch:{ IOException -> 0x0342 }
                goto L_0x0342
            L_0x02b3:
                r2 = move-exception
                goto L_0x0343
            L_0x02b6:
                r5 = move-exception
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean unused = r6.f45139v = r3     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean unused = r6.f45133p = r2     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                eb.c r2 = r2.f45136s     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean r6 = r6.f45134q     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                java.util.List r7 = r7.f45138u     // Catch:{ all -> 0x02b3 }
                java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x02b3 }
                fb.b.f(r2, r6, r7, r5)     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                r2.C()     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                boolean unused = r2.f45133p = r3
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                r2.F(r0)
                if (r4 == 0) goto L_0x0342
                goto L_0x02ab
            L_0x02ec:
                r5 = move-exception
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean unused = r6.f45139v = r3     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean unused = r6.f45133p = r2     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean r2 = r2.f45134q     // Catch:{ all -> 0x02b3 }
                if (r2 != 0) goto L_0x0311
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean r2 = r2.f45134q     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                java.util.List r5 = r5.f45138u     // Catch:{ all -> 0x02b3 }
                java.lang.String r6 = "Error occurred while writing to socket"
                fb.b.g(r2, r5, r6)     // Catch:{ all -> 0x02b3 }
                goto L_0x032a
            L_0x0311:
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                eb.c r2 = r2.f45136s     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r6 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                boolean r6 = r6.f45134q     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r7 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                java.util.List r7 = r7.f45138u     // Catch:{ all -> 0x02b3 }
                java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x02b3 }
                fb.b.f(r2, r6, r7, r5)     // Catch:{ all -> 0x02b3 }
            L_0x032a:
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                r2.D()     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this     // Catch:{ all -> 0x02b3 }
                r2.C()     // Catch:{ all -> 0x02b3 }
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                boolean unused = r2.f45133p = r3
                com.tplink.base.lib.k r2 = com.tplink.base.lib.k.this
                r2.F(r0)
                if (r4 == 0) goto L_0x0342
                goto L_0x02ab
            L_0x0342:
                return
            L_0x0343:
                com.tplink.base.lib.k r5 = com.tplink.base.lib.k.this
                boolean unused = r5.f45133p = r3
                com.tplink.base.lib.k r3 = com.tplink.base.lib.k.this
                r3.F(r0)
                if (r4 == 0) goto L_0x0355
                r4.close()     // Catch:{ IOException -> 0x0355 }
                r1.a()     // Catch:{ IOException -> 0x0355 }
            L_0x0355:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.lib.k.b.run():void");
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45152a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f45153b;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        static {
            /*
                com.tplink.base.lib.model.ComputationMethod[] r0 = com.tplink.base.lib.model.ComputationMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f45153b = r0
                r1 = 1
                com.tplink.base.lib.model.ComputationMethod r2 = com.tplink.base.lib.model.ComputationMethod.MEDIAN_ALL_TIME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f45153b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.base.lib.model.ComputationMethod r3 = com.tplink.base.lib.model.ComputationMethod.MEDIAN_INTERVAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.tplink.base.lib.model.SpeedTestMode[] r2 = com.tplink.base.lib.model.SpeedTestMode.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f45152a = r2
                com.tplink.base.lib.model.SpeedTestMode r3 = com.tplink.base.lib.model.SpeedTestMode.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f45152a     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.tplink.base.lib.model.SpeedTestMode r2 = com.tplink.base.lib.model.SpeedTestMode.UPLOAD     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.lib.k.c.<clinit>():void");
        }
    }

    public k(eb.c cVar, List<eb.b> list) {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        this.f45130m = bigDecimal;
        this.f45135r = bigDecimal;
        this.f45143z = SpeedTestMode.NONE;
        this.f45136s = cVar;
        this.f45137t = cVar.u();
        this.f45138u = Collections.synchronizedList(list);
        N();
    }

    private void B(String str) {
        this.f45125h = System.nanoTime();
        D();
        C();
        fb.b.f(this.f45136s, this.f45134q, this.f45138u, str);
    }

    /* access modifiers changed from: private */
    public void C() {
        this.f45140w.shutdownNow();
        this.f45142y.shutdownNow();
        this.f45141x.shutdownNow();
    }

    private void E(Runnable runnable, boolean z10, int i10) {
        if (this.f45122e != null) {
            D();
        }
        try {
            this.f45122e = "https".equals(this.f45120c) ? ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket() : new Socket();
            if (this.f45136s.p() != 0 && z10) {
                this.f45122e.setSoTimeout(this.f45136s.p());
            }
            this.f45122e.setReuseAddress(true);
            this.f45122e.setKeepAlive(true);
            this.f45122e.connect(new InetSocketAddress(this.f45118a, this.f45119b));
            ExecutorService executorService = this.f45140w;
            if (executorService == null || executorService.isShutdown()) {
                this.f45140w = Executors.newSingleThreadExecutor();
            }
            this.f45140w.execute(new g(this, z10, i10));
            ExecutorService executorService2 = this.f45141x;
            if (executorService2 == null || executorService2.isShutdown()) {
                this.f45141x = Executors.newSingleThreadExecutor();
            }
            this.f45141x.execute(new h(runnable));
        } catch (Exception e10) {
            if (!this.f45133p) {
                fb.b.f(this.f45136s, this.f45134q, this.f45138u, e10.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void F(org.apache.commons.net.ftp.c cVar) {
        try {
            if (cVar.J()) {
                cVar.X2();
                cVar.n();
            }
        } catch (IOException unused) {
        }
    }

    private void G() throws IOException {
        int read;
        AtomicReference<byte[]> atomicReference = A;
        byte[] bArr = atomicReference.get();
        if (bArr == null) {
            bArr = new byte[c.f45056b];
            atomicReference.set(bArr);
        }
        do {
            Socket socket = this.f45122e;
            if (socket != null && socket.getInputStream() != null && (read = this.f45122e.getInputStream().read(bArr)) != 0) {
                this.f45128k += read;
                this.f45129l += read;
                if (this.f45137t.p()) {
                    this.f45137t.z(read);
                }
                if (!this.f45139v) {
                    d K = K(SpeedTestMode.DOWNLOAD);
                    for (eb.b bVar : Collections.synchronizedList(new ArrayList(this.f45138u))) {
                        if (bVar != null) {
                            bVar.c(K.a(), K);
                        }
                    }
                }
            } else {
                return;
            }
        } while (((long) this.f45128k) != this.f45130m.longValueExact());
    }

    private void H() {
        D();
        if (!this.f45137t.p()) {
            C();
        }
    }

    private long J(org.apache.commons.net.ftp.c cVar, String str) throws IOException {
        FTPFile[] P2 = cVar.P2(str);
        if (P2.length != 1 || !P2[0].isFile()) {
            return 0;
        }
        return P2[0].getSize();
    }

    private void N() {
        this.f45140w = Executors.newSingleThreadExecutor();
        this.f45142y = Executors.newScheduledThreadPool(1);
        this.f45141x = Executors.newSingleThreadExecutor();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(boolean z10, int i10) {
        if (z10) {
            c0(this.f45120c, this.f45118a);
        } else {
            d0(this.f45118a, i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Q(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(URL url, String str, String str2, String str3) {
        org.apache.commons.net.ftp.c cVar = new org.apache.commons.net.ftp.c();
        try {
            cVar.h(url.getHost(), url.getPort() != -1 ? url.getPort() : 21);
            cVar.V2(str, str2);
            if (this.f45136s.c() == FtpMode.PASSIVE) {
                cVar.W1();
            } else {
                cVar.V1();
            }
            cVar.C3(2);
            this.f45128k = 0;
            this.f45129l = 0;
            this.f45123f = System.nanoTime();
            this.f45124g = System.nanoTime();
            this.f45125h = 0;
            if (this.f45137t.m()) {
                this.f45137t.r(false);
                this.f45137t.t(this.f45123f);
            }
            this.f45130m = new BigDecimal(J(cVar, url.getPath()));
            if (this.f45137t.p()) {
                this.f45137t.y(this.f45130m);
            }
            InputStream p32 = cVar.p3(url.getPath());
            this.f45131n = p32;
            if (p32 != null) {
                byte[] bArr = new byte[c.f45056b];
                do {
                    int read = this.f45131n.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    this.f45128k += read;
                    this.f45129l += read;
                    if (this.f45137t.p()) {
                        this.f45137t.z(read);
                    }
                    if (!this.f45139v) {
                        d K = K(SpeedTestMode.DOWNLOAD);
                        for (int i10 = 0; i10 < this.f45138u.size(); i10++) {
                            this.f45138u.get(i10).c(K.a(), K);
                        }
                    }
                } while (((long) this.f45128k) != this.f45130m.longValueExact());
                this.f45131n.close();
                this.f45125h = System.nanoTime();
                this.f45139v = false;
                d K2 = K(SpeedTestMode.DOWNLOAD);
                for (int i11 = 0; i11 < this.f45138u.size(); i11++) {
                    this.f45138u.get(i11).a(K2);
                }
            } else {
                this.f45139v = false;
                fb.b.f(this.f45136s, this.f45134q, this.f45138u, "cant create stream from uri " + str3 + " with reply code : " + cVar.v0());
            }
            if (!this.f45137t.p()) {
                C();
            }
        } catch (IOException e10) {
            this.f45139v = false;
            B(e10.getMessage());
        } catch (Throwable th2) {
            this.f45133p = false;
            F(cVar);
            throw th2;
        }
        this.f45133p = false;
        F(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(byte[] bArr) {
        Socket socket = this.f45122e;
        if (socket != null && !socket.isClosed()) {
            try {
                Socket socket2 = this.f45122e;
                if (socket2 != null && socket2.getOutputStream() != null) {
                    if (g0(bArr) != 0) {
                        throw new SocketTimeoutException();
                    }
                }
            } catch (SocketTimeoutException unused) {
                fb.b.g(this.f45134q, this.f45138u, c.f45065k);
                D();
                C();
            } catch (IOException e10) {
                fb.b.f(this.f45136s, this.f45134q, this.f45138u, e10.getMessage());
                C();
            } catch (NullPointerException e11) {
                td.a.g("hxw", "speed test null error" + e11.toString());
                e11.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(int i10, String str, URL url) {
        StringBuilder sb2;
        byte[] bArr;
        Socket socket = this.f45122e;
        if (socket != null && !socket.isClosed()) {
            fb.a aVar = new fb.a();
            RandomAccessFile randomAccessFile = null;
            try {
                byte[] bArr2 = new byte[0];
                if (this.f45136s.k() == UploadStorageType.RAM_STORAGE) {
                    AtomicReference<byte[]> atomicReference = B;
                    synchronized (atomicReference) {
                        bArr = atomicReference.get();
                        if (bArr == null || bArr.length != i10) {
                            bArr = aVar.b(i10);
                            atomicReference.set(bArr);
                        }
                    }
                    bArr2 = bArr;
                } else {
                    randomAccessFile = aVar.c(i10);
                    randomAccessFile.seek(0);
                }
                if (this.f45121d != null) {
                    sb2 = new StringBuilder();
                    sb2.append("POST ");
                    sb2.append(str);
                    sb2.append(" HTTP/1.1\r\nHost: ");
                    sb2.append(url.getHost());
                    sb2.append("\r\nAccept: */*\r\nContent-Length: ");
                    sb2.append(i10);
                    sb2.append("\r\nProxy-Connection: Keep-Alive\r\n");
                    sb2.append("Accept: */*\r\nAccept-Encoding: gzip, deflate, br\r\nAccept-Language: zh-CN,zh;q=0.9\nCache-Control: no-cache\r\nConnection: keep-alive\r\nContent-type: application/octet-stream\r\nOrigin: https://www.speedtest.net\r\nPragma: no-cache\r\nReferer: https://www.speedtest.net/\r\nSec-Fetch-Dest: empty\r\nSec-Fetch-Mode: cors\r\nSec-Fetch-Site: cross-site\r\nUser-Agent: Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.116 Safari/537.36");
                    sb2.append(kl.a.f87085b);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("POST ");
                    sb2.append(str);
                    sb2.append(" HTTP/1.1\r\nHost: ");
                    sb2.append(url.getHost());
                    sb2.append("\r\nAccept: */*\r\nContent-Length: ");
                    sb2.append(i10);
                    sb2.append("\r\n");
                    sb2.append("Accept: */*\r\nAccept-Encoding: gzip, deflate, br\r\nAccept-Language: zh-CN,zh;q=0.9\nCache-Control: no-cache\r\nConnection: keep-alive\r\nContent-type: application/octet-stream\r\nOrigin: https://www.speedtest.net\r\nPragma: no-cache\r\nReferer: https://www.speedtest.net/\r\nSec-Fetch-Dest: empty\r\nSec-Fetch-Mode: cors\r\nSec-Fetch-Site: cross-site\r\nUser-Agent: Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.116 Safari/537.36");
                    sb2.append(kl.a.f87085b);
                }
                String sb3 = sb2.toString();
                this.f45126i = 0;
                this.f45127j = 0;
                int e10 = this.f45136s.e();
                int i11 = i10 / e10;
                int i12 = i10 % e10;
                if (this.f45122e.getOutputStream() != null) {
                    if (g0(sb3.getBytes()) == 0) {
                        this.f45123f = System.nanoTime();
                        this.f45124g = System.nanoTime();
                        this.f45125h = 0;
                        if (this.f45137t.n()) {
                            this.f45137t.s(false);
                            this.f45137t.t(this.f45123f);
                        }
                        if (this.f45137t.q()) {
                            this.f45137t.y(this.f45135r);
                        }
                        int i13 = 0;
                        while (i13 < i11) {
                            if (g0(fb.b.i(this.f45136s.k(), bArr2, randomAccessFile, this.f45126i, e10)) == 0) {
                                this.f45126i += e10;
                                this.f45127j += e10;
                                if (this.f45137t.q()) {
                                    this.f45137t.z(e10);
                                }
                                if (!this.f45139v) {
                                    d K = K(SpeedTestMode.UPLOAD);
                                    for (int i14 = 0; i14 < this.f45138u.size(); i14++) {
                                        this.f45138u.get(i14).c(K.a(), K);
                                    }
                                }
                                i13++;
                            } else {
                                throw new SocketTimeoutException();
                            }
                        }
                        byte[] i15 = fb.b.i(this.f45136s.k(), bArr2, randomAccessFile, this.f45126i, i12);
                        if (i12 != 0) {
                            if (g0(i15) != 0) {
                                throw new SocketTimeoutException();
                            }
                        }
                        this.f45126i += i12;
                        this.f45127j += i12;
                        if (this.f45137t.q()) {
                            this.f45137t.z(i12);
                        }
                        if (!this.f45139v) {
                            d K2 = K(SpeedTestMode.UPLOAD);
                            for (int i16 = 0; i16 < this.f45138u.size(); i16++) {
                                this.f45138u.get(i16).c(c.f45061g.floatValue(), K2);
                            }
                        }
                    } else {
                        throw new SocketTimeoutException();
                    }
                }
                if (randomAccessFile == null) {
                    return;
                }
            } catch (SocketTimeoutException e11) {
                this.f45139v = false;
                this.f45133p = true;
                D();
                C();
                boolean z10 = this.f45134q;
                if (!z10) {
                    fb.b.g(z10, this.f45138u, c.f45065k);
                } else {
                    fb.b.f(this.f45136s, z10, this.f45138u, e11.getMessage());
                }
                if (randomAccessFile == null) {
                    return;
                }
            } catch (IOException e12) {
                try {
                    this.f45139v = false;
                    this.f45133p = true;
                    C();
                    fb.b.f(this.f45136s, this.f45134q, this.f45138u, e12.getMessage());
                    if (randomAccessFile == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                            aVar.a();
                        } catch (IOException unused) {
                        }
                    }
                    throw th2;
                }
            }
            try {
                randomAccessFile.close();
                aVar.a();
            } catch (IOException unused2) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001d, code lost:
        if (r6 > r5.f45136s.b()) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0028, code lost:
        if (r6 > r5.f45136s.g()) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean X(long r6) {
        /*
            r5 = this;
            long r0 = r5.f45123f
            long r6 = r6 - r0
            int[] r0 = com.tplink.base.lib.k.c.f45152a
            com.tplink.base.lib.model.SpeedTestMode r1 = r5.f45143z
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0020
            r3 = 2
            if (r0 == r3) goto L_0x0015
            goto L_0x002c
        L_0x0015:
            eb.c r0 = r5.f45136s
            long r3 = r0.b()
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x002b
            goto L_0x002a
        L_0x0020:
            eb.c r0 = r5.f45136s
            long r3 = r0.g()
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            r2 = r1
        L_0x002c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.lib.k.X(long):boolean");
    }

    private void c0(String str, String str2) {
        this.f45128k = 0;
        this.f45129l = 0;
        try {
            jl.b bVar = new jl.b();
            fb.b.b(this.f45134q, this.f45138u, bVar.m(this.f45122e.getInputStream()));
            fb.b.c(this.f45134q, this.f45138u, bVar.p(this.f45122e.getInputStream()));
            if (bVar.c() == 200) {
                if (bVar.e().equalsIgnoreCase("ok")) {
                    fb.b.a(this.f45134q, this.f45138u, bVar);
                    if (bVar.n() < 10485760) {
                        this.f45139v = false;
                        for (int i10 = 0; i10 < this.f45138u.size(); i10++) {
                            this.f45138u.get(i10).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error status code " + bVar.c());
                        }
                        H();
                        return;
                    }
                    this.f45130m = new BigDecimal(bVar.n());
                    if (this.f45137t.p()) {
                        this.f45137t.y(this.f45130m);
                    }
                    this.f45123f = System.nanoTime();
                    this.f45124g = System.nanoTime();
                    this.f45125h = 0;
                    if (this.f45137t.m()) {
                        this.f45137t.r(false);
                        this.f45137t.t(this.f45123f);
                    }
                    G();
                    this.f45125h = System.nanoTime();
                    D();
                    this.f45139v = false;
                    if (!this.f45137t.p()) {
                        C();
                    }
                    d K = K(SpeedTestMode.DOWNLOAD);
                    for (int i11 = 0; i11 < this.f45138u.size(); i11++) {
                        this.f45138u.get(i11).a(K);
                    }
                    this.f45133p = false;
                }
            }
            if ((bVar.c() == 301 || bVar.c() == 302 || bVar.c() == 307) && bVar.a().containsKey("location")) {
                String str3 = bVar.a().get("location");
                if (str3.charAt(0) == '/') {
                    this.f45139v = false;
                    H();
                    Z(str + "://" + str2 + str3);
                } else {
                    this.f45139v = false;
                    H();
                    Z(str3);
                }
                this.f45133p = false;
            }
            this.f45139v = false;
            for (int i12 = 0; i12 < this.f45138u.size(); i12++) {
                this.f45138u.get(i12).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error status code " + bVar.c());
            }
            H();
            this.f45133p = false;
        } catch (SocketTimeoutException e10) {
            this.f45139v = false;
            fb.b.g(this.f45134q, this.f45138u, e10.getMessage());
            this.f45125h = System.nanoTime();
            D();
            C();
        } catch (IOException | InterruptedException | OutOfMemoryError e11) {
            this.f45139v = false;
            B(e11.getMessage());
        }
    }

    private void d0(String str, int i10) {
        try {
            jl.b bVar = new jl.b();
            if (bVar.q(this.f45122e.getInputStream()) != HttpStates.HTTP_FRAME_OK) {
                D();
                if (!this.f45133p && !this.f45134q) {
                    for (int i11 = 0; i11 < this.f45138u.size(); i11++) {
                        this.f45138u.get(i11).b(SpeedTestError.SOCKET_ERROR, "mSocket error");
                    }
                }
                C();
                this.f45133p = false;
            } else if (bVar.c() != 200 || !bVar.e().equalsIgnoreCase("ok")) {
                if ((bVar.c() == 301 || bVar.c() == 302 || bVar.c() == 307) && bVar.a().containsKey("location")) {
                    String str2 = bVar.a().get("location");
                    if (str2.charAt(0) == '/') {
                        this.f45139v = false;
                        H();
                        e0("http://" + str + str2, i10);
                        return;
                    } else if (str2.startsWith("https")) {
                        this.f45139v = false;
                        for (int i12 = 0; i12 < this.f45138u.size(); i12++) {
                            this.f45138u.get(i12).b(SpeedTestError.UNSUPPORTED_PROTOCOL, "unsupported protocol : https");
                        }
                    } else {
                        this.f45139v = false;
                        H();
                        e0(str2, i10);
                        return;
                    }
                } else {
                    this.f45139v = false;
                    for (int i13 = 0; i13 < this.f45138u.size(); i13++) {
                        this.f45138u.get(i13).b(SpeedTestError.INVALID_HTTP_RESPONSE, "Error status code " + bVar.c());
                    }
                }
                H();
            } else {
                this.f45125h = System.nanoTime();
                this.f45139v = false;
                H();
                d K = K(SpeedTestMode.UPLOAD);
                for (int i14 = 0; i14 < this.f45138u.size(); i14++) {
                    this.f45138u.get(i14).a(K);
                }
            }
        } catch (IOException | InterruptedException e10) {
            this.f45139v = false;
            if (!this.f45133p) {
                B(e10.getMessage());
            }
        }
    }

    private void f0(byte[] bArr) {
        E(new j(this, bArr), true, 0);
    }

    private int g0(byte[] bArr) throws IOException {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future submit = newSingleThreadExecutor.submit(new a(bArr));
        int i10 = -1;
        try {
            i10 = ((Integer) submit.get((long) this.f45136s.p(), TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException unused) {
            submit.cancel(true);
        } catch (InterruptedException | ExecutionException unused2) {
        }
        newSingleThreadExecutor.shutdownNow();
        return i10;
    }

    static /* synthetic */ int s(k kVar, int i10) {
        int i11 = kVar.f45126i + i10;
        kVar.f45126i = i11;
        return i11;
    }

    static /* synthetic */ int u(k kVar, int i10) {
        int i11 = kVar.f45127j + i10;
        kVar.f45127j = i11;
        return i11;
    }

    public void D() {
        Socket socket = this.f45122e;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public void I() {
        this.f45134q = true;
        InputStream inputStream = this.f45131n;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        OutputStream outputStream = this.f45132o;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    public d K(SpeedTestMode speedTestMode) {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2 = BigDecimal.ZERO;
        int i10 = c.f45152a[speedTestMode.ordinal()];
        if (i10 == 1) {
            bigDecimal2 = new BigDecimal(this.f45128k);
            bigDecimal = this.f45130m;
        } else if (i10 != 2) {
            bigDecimal = bigDecimal2;
        } else {
            bigDecimal2 = new BigDecimal(this.f45126i);
            bigDecimal = this.f45135r;
        }
        long j10 = this.f45125h;
        if (j10 == 0) {
            j10 = System.nanoTime();
        }
        long j11 = j10;
        BigDecimal bigDecimal3 = BigDecimal.ZERO;
        int l10 = this.f45136s.l();
        RoundingMode i11 = this.f45136s.i();
        int i12 = c.f45153b[this.f45136s.h().ordinal()];
        if (i12 == 1) {
            SpeedTestMode speedTestMode2 = speedTestMode;
            BigDecimal divide = new BigDecimal(j11 - this.f45124g).divide(c.f45062h, l10, i11);
            if (X(j11) && divide.compareTo(BigDecimal.ZERO) != 0) {
                bigDecimal3 = bigDecimal2.divide(divide, l10, i11);
            }
        } else if (i12 != 2) {
            SpeedTestMode speedTestMode3 = speedTestMode;
        } else {
            BigDecimal bigDecimal4 = speedTestMode == SpeedTestMode.DOWNLOAD ? new BigDecimal(this.f45129l) : new BigDecimal(this.f45127j);
            BigDecimal divide2 = new BigDecimal(j11 - this.f45124g).divide(c.f45062h, l10, i11);
            if (X(j11) && divide2.compareTo(BigDecimal.ZERO) != 0) {
                bigDecimal3 = bigDecimal4.divide(divide2, l10, i11);
            }
            this.f45129l = 0;
            this.f45127j = 0;
            this.f45124g = System.nanoTime();
        }
        BigDecimal multiply = bigDecimal3.multiply(c.f45063i);
        BigDecimal bigDecimal5 = BigDecimal.ZERO;
        if (this.f45137t.o()) {
            return this.f45137t.j(l10, i11, speedTestMode, j11, bigDecimal3);
        }
        if (bigDecimal.compareTo(BigDecimal.ZERO) != 0) {
            bigDecimal5 = bigDecimal2.multiply(c.f45061g).divide(bigDecimal, l10, i11);
        }
        return new d(speedTestMode, bigDecimal5.floatValue(), this.f45123f, j11, bigDecimal2.longValueExact(), bigDecimal.longValueExact(), bigDecimal3, multiply, 1);
    }

    public ScheduledExecutorService L() {
        return this.f45142y;
    }

    public SpeedTestMode M() {
        return this.f45143z;
    }

    public boolean O() {
        return this.f45139v;
    }

    public void U() {
        ScheduledExecutorService scheduledExecutorService = this.f45142y;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.f45142y = Executors.newScheduledThreadPool(1);
        }
    }

    public boolean V(String str) {
        URL url;
        if (str != null) {
            try {
                url = new URL(str);
            } catch (MalformedURLException unused) {
                return false;
            }
        } else {
            url = null;
        }
        this.f45121d = url;
        return true;
    }

    public void W(boolean z10) {
        this.f45139v = z10;
    }

    public void Y() {
        C();
        try {
            ExecutorService executorService = this.f45140w;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            executorService.awaitTermination(500, timeUnit);
            this.f45141x.awaitTermination(500, timeUnit);
            this.f45142y.awaitTermination(500, timeUnit);
        } catch (InterruptedException unused) {
        }
        A.set((Object) null);
        B.set((Object) null);
        fb.b.d();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x004c A[ADDED_TO_REGION, Catch:{ MalformedURLException -> 0x0128 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0093 A[SYNTHETIC, Splitter:B:34:0x0093] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d1 A[Catch:{ MalformedURLException -> 0x0128 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Z(java.lang.String r10) {
        /*
            r9 = this;
            com.tplink.base.lib.model.SpeedTestMode r0 = com.tplink.base.lib.model.SpeedTestMode.DOWNLOAD
            r9.f45143z = r0
            r0 = 0
            r9.f45134q = r0
            r9.f45133p = r0
            java.net.URL r1 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0128 }
            r1.<init>(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r2 = r1.getProtocol()     // Catch:{ MalformedURLException -> 0x0128 }
            r9.f45120c = r2     // Catch:{ MalformedURLException -> 0x0128 }
            int r3 = r2.hashCode()     // Catch:{ MalformedURLException -> 0x0128 }
            r4 = 101730(0x18d62, float:1.42554E-40)
            java.lang.String r5 = "http"
            r6 = 2
            r7 = 1
            r8 = -1
            if (r3 == r4) goto L_0x003f
            r4 = 3213448(0x310888, float:4.503E-39)
            if (r3 == r4) goto L_0x0037
            r4 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r3 == r4) goto L_0x002d
            goto L_0x0049
        L_0x002d:
            java.lang.String r3 = "https"
            boolean r2 = r2.equals(r3)     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == 0) goto L_0x0049
            r2 = r7
            goto L_0x004a
        L_0x0037:
            boolean r2 = r2.equals(r5)     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == 0) goto L_0x0049
            r2 = r0
            goto L_0x004a
        L_0x003f:
            java.lang.String r3 = "ftp"
            boolean r2 = r2.equals(r3)     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == 0) goto L_0x0049
            r2 = r6
            goto L_0x004a
        L_0x0049:
            r2 = r8
        L_0x004a:
            if (r2 == 0) goto L_0x0087
            if (r2 == r7) goto L_0x0087
            if (r2 == r6) goto L_0x005f
            eb.c r10 = r9.f45136s     // Catch:{ MalformedURLException -> 0x0128 }
            boolean r0 = r9.f45134q     // Catch:{ MalformedURLException -> 0x0128 }
            java.util.List<eb.b> r1 = r9.f45138u     // Catch:{ MalformedURLException -> 0x0128 }
            com.tplink.base.lib.model.SpeedTestError r2 = com.tplink.base.lib.model.SpeedTestError.UNSUPPORTED_PROTOCOL     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r3 = "unsupported protocol"
            fb.b.e(r10, r0, r1, r2, r3)     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x0138
        L_0x005f:
            java.lang.String r1 = r1.getUserInfo()     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r2 = "anonymous"
            java.lang.String r3 = ""
            if (r1 == 0) goto L_0x0082
            r4 = 58
            int r5 = r1.indexOf(r4)     // Catch:{ MalformedURLException -> 0x0128 }
            if (r5 == r8) goto L_0x0082
            int r2 = r1.indexOf(r4)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r2 = r1.substring(r0, r2)     // Catch:{ MalformedURLException -> 0x0128 }
            int r0 = r1.indexOf(r4)     // Catch:{ MalformedURLException -> 0x0128 }
            int r0 = r0 + r7
            java.lang.String r3 = r1.substring(r0)     // Catch:{ MalformedURLException -> 0x0128 }
        L_0x0082:
            r9.a0(r10, r2, r3)     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x0138
        L_0x0087:
            java.lang.String r0 = "Accept: */*\r\nAccept-Encoding: gzip, deflate, br\r\nAccept-Language: zh-CN,zh;q=0.9\r\nCache-Control: no-cache\r\nConnection: keep-alive\r\nOrigin: https://www.speedtest.net\r\nPragma: no-cache\r\nReferer: https://www.speedtest.net/\r\nSec-Fetch-Dest: empty\r\nSec-Fetch-Mode: cors\r\nSec-Fetch-Site: cross-site\r\nUser-Agent: Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.116 Safari/537.36"
            java.net.URL r2 = r9.f45121d     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r3 = "\r\n\r\n"
            java.lang.String r4 = " HTTP/1.1\r\nHost: "
            java.lang.String r6 = "GET "
            if (r2 == 0) goto L_0x00d1
            java.lang.String r2 = r2.getHost()     // Catch:{ MalformedURLException -> 0x0128 }
            r9.f45118a = r2     // Catch:{ MalformedURLException -> 0x0128 }
            java.net.URL r2 = r9.f45121d     // Catch:{ MalformedURLException -> 0x0128 }
            int r2 = r2.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == r8) goto L_0x00a8
            java.net.URL r2 = r9.f45121d     // Catch:{ MalformedURLException -> 0x0128 }
            int r2 = r2.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x00aa
        L_0x00a8:
            r2 = 8080(0x1f90, float:1.1322E-41)
        L_0x00aa:
            r9.f45119b = r2     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0128 }
            r2.<init>()     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r6)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r4)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r10 = r1.getHost()     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r10 = "\r\nProxy-Connection: Keep-Alive\r\n"
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r0)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r3)     // Catch:{ MalformedURLException -> 0x0128 }
        L_0x00cc:
            java.lang.String r10 = r2.toString()     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x0120
        L_0x00d1:
            java.lang.String r2 = r1.getHost()     // Catch:{ MalformedURLException -> 0x0128 }
            r9.f45118a = r2     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r2 = r1.getProtocol()     // Catch:{ MalformedURLException -> 0x0128 }
            boolean r2 = r2.equals(r5)     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == 0) goto L_0x00f1
            int r2 = r1.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == r8) goto L_0x00ec
            int r2 = r1.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x00ee
        L_0x00ec:
            r2 = 80
        L_0x00ee:
            r9.f45119b = r2     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x00ff
        L_0x00f1:
            int r2 = r1.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            if (r2 == r8) goto L_0x00fc
            int r2 = r1.getPort()     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x00ee
        L_0x00fc:
            r2 = 443(0x1bb, float:6.21E-43)
            goto L_0x00ee
        L_0x00ff:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0128 }
            r2.<init>()     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r6)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r4)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r10 = r1.getHost()     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            java.lang.String r10 = "\r\n"
            r2.append(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r0)     // Catch:{ MalformedURLException -> 0x0128 }
            r2.append(r3)     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x00cc
        L_0x0120:
            byte[] r10 = r10.getBytes()     // Catch:{ MalformedURLException -> 0x0128 }
            r9.f0(r10)     // Catch:{ MalformedURLException -> 0x0128 }
            goto L_0x0138
        L_0x0128:
            r10 = move-exception
            eb.c r0 = r9.f45136s
            boolean r1 = r9.f45134q
            java.util.List<eb.b> r2 = r9.f45138u
            com.tplink.base.lib.model.SpeedTestError r3 = com.tplink.base.lib.model.SpeedTestError.MALFORMED_URI
            java.lang.String r10 = r10.getMessage()
            fb.b.e(r0, r1, r2, r3, r10)
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.lib.k.Z(java.lang.String):void");
    }

    public void a0(String str, String str2, String str3) {
        this.f45143z = SpeedTestMode.DOWNLOAD;
        try {
            URL url = new URL(str);
            this.f45133p = false;
            this.f45134q = false;
            ExecutorService executorService = this.f45140w;
            if (executorService == null || executorService.isShutdown()) {
                this.f45140w = Executors.newSingleThreadExecutor();
            }
            this.f45140w.execute(new i(this, url, str2, str3, str));
        } catch (MalformedURLException e10) {
            fb.b.e(this.f45136s, this.f45134q, this.f45138u, SpeedTestError.MALFORMED_URI, e10.getMessage());
        }
    }

    public void b0(String str, int i10) {
        String str2;
        String str3;
        this.f45143z = SpeedTestMode.UPLOAD;
        this.f45135r = new BigDecimal(i10);
        this.f45134q = false;
        this.f45133p = false;
        try {
            URL url = new URL(str);
            String userInfo = url.getUserInfo();
            if (userInfo == null || userInfo.indexOf(58) == -1) {
                str2 = "";
                str3 = c.f45070p;
            } else {
                str3 = userInfo.substring(0, userInfo.indexOf(58));
                str2 = userInfo.substring(userInfo.indexOf(58) + 1);
            }
            ExecutorService executorService = this.f45141x;
            if (executorService == null || executorService.isShutdown()) {
                this.f45141x = Executors.newSingleThreadExecutor();
            }
            this.f45141x.execute(new b(url, str3, str2, i10, str));
        } catch (MalformedURLException e10) {
            fb.b.e(this.f45136s, this.f45134q, this.f45138u, SpeedTestError.MALFORMED_URI, e10.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048 A[ADDED_TO_REGION, Catch:{ MalformedURLException -> 0x0062 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e0(java.lang.String r7, int r8) {
        /*
            r6 = this;
            com.tplink.base.lib.model.SpeedTestMode r0 = com.tplink.base.lib.model.SpeedTestMode.UPLOAD
            r6.f45143z = r0
            r0 = 0
            r6.f45134q = r0
            r6.f45133p = r0
            java.net.URL r1 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0062 }
            r1.<init>(r7)     // Catch:{ MalformedURLException -> 0x0062 }
            java.lang.String r1 = r1.getProtocol()     // Catch:{ MalformedURLException -> 0x0062 }
            int r2 = r1.hashCode()     // Catch:{ MalformedURLException -> 0x0062 }
            r3 = 101730(0x18d62, float:1.42554E-40)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L_0x003b
            r3 = 3213448(0x310888, float:4.503E-39)
            if (r2 == r3) goto L_0x0032
            r0 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r2 == r0) goto L_0x0028
            goto L_0x0045
        L_0x0028:
            java.lang.String r0 = "https"
            boolean r0 = r1.equals(r0)     // Catch:{ MalformedURLException -> 0x0062 }
            if (r0 == 0) goto L_0x0045
            r0 = r5
            goto L_0x0046
        L_0x0032:
            java.lang.String r2 = "http"
            boolean r1 = r1.equals(r2)     // Catch:{ MalformedURLException -> 0x0062 }
            if (r1 == 0) goto L_0x0045
            goto L_0x0046
        L_0x003b:
            java.lang.String r0 = "ftp"
            boolean r0 = r1.equals(r0)     // Catch:{ MalformedURLException -> 0x0062 }
            if (r0 == 0) goto L_0x0045
            r0 = r4
            goto L_0x0046
        L_0x0045:
            r0 = -1
        L_0x0046:
            if (r0 == 0) goto L_0x005e
            if (r0 == r5) goto L_0x005e
            if (r0 == r4) goto L_0x005a
            eb.c r7 = r6.f45136s     // Catch:{ MalformedURLException -> 0x0062 }
            boolean r8 = r6.f45134q     // Catch:{ MalformedURLException -> 0x0062 }
            java.util.List<eb.b> r0 = r6.f45138u     // Catch:{ MalformedURLException -> 0x0062 }
            com.tplink.base.lib.model.SpeedTestError r1 = com.tplink.base.lib.model.SpeedTestError.UNSUPPORTED_PROTOCOL     // Catch:{ MalformedURLException -> 0x0062 }
            java.lang.String r2 = "unsupported protocol"
            fb.b.e(r7, r8, r0, r1, r2)     // Catch:{ MalformedURLException -> 0x0062 }
            goto L_0x0072
        L_0x005a:
            r6.b0(r7, r8)     // Catch:{ MalformedURLException -> 0x0062 }
            goto L_0x0072
        L_0x005e:
            r6.h0(r7, r8)     // Catch:{ MalformedURLException -> 0x0062 }
            goto L_0x0072
        L_0x0062:
            r7 = move-exception
            eb.c r8 = r6.f45136s
            boolean r0 = r6.f45134q
            java.util.List<eb.b> r1 = r6.f45138u
            com.tplink.base.lib.model.SpeedTestError r2 = com.tplink.base.lib.model.SpeedTestError.MALFORMED_URI
            java.lang.String r7 = r7.getMessage()
            fb.b.e(r8, r0, r1, r2, r7)
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.lib.k.e0(java.lang.String, int):void");
    }

    public void h0(String str, int i10) {
        int port;
        try {
            URL url = new URL(str);
            this.f45120c = url.getProtocol();
            URL url2 = this.f45121d;
            if (url2 != null) {
                this.f45118a = url2.getHost();
                port = this.f45121d.getPort() != -1 ? this.f45121d.getPort() : 8080;
            } else {
                this.f45118a = url.getHost();
                port = ProxyConfig.f15134c.equals(this.f45120c) ? url.getPort() != -1 ? url.getPort() : 80 : url.getPort() != -1 ? url.getPort() : jcifs.https.a.f91020h;
            }
            this.f45119b = port;
            this.f45135r = new BigDecimal(i10);
            this.f45126i = 0;
            this.f45127j = 0;
            this.f45123f = System.nanoTime();
            this.f45124g = System.nanoTime();
            E(new f(this, i10, str, url), false, i10);
        } catch (MalformedURLException e10) {
            fb.b.e(this.f45136s, this.f45134q, this.f45138u, SpeedTestError.MALFORMED_URI, e10.getMessage());
        }
    }
}
