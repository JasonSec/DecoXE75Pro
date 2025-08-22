package com.tplink.ssh2;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SocketFactory;
import com.jcraft.jsch.TPSSession;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import pe.h;

class k0 {

    /* renamed from: a  reason: collision with root package name */
    private Session f57553a;

    /* renamed from: b  reason: collision with root package name */
    private int f57554b;

    /* renamed from: c  reason: collision with root package name */
    private String f57555c;

    /* renamed from: d  reason: collision with root package name */
    private int f57556d;

    /* renamed from: e  reason: collision with root package name */
    private String f57557e;

    /* renamed from: f  reason: collision with root package name */
    private String f57558f;

    /* renamed from: g  reason: collision with root package name */
    private final SocketFactory f57559g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f57560h;

    /* renamed from: i  reason: collision with root package name */
    private int f57561i;

    /* renamed from: j  reason: collision with root package name */
    private final String f57562j;

    k0(String str, int i10, String str2, String str3) {
        this(str, i10, str2, str3, (SocketFactory) null);
    }

    k0(String str, int i10, String str2, String str3, int i11, SocketFactory socketFactory) {
        this(str, i10, str2, str3, i11, socketFactory, (String) null);
    }

    k0(String str, int i10, String str2, String str3, int i11, SocketFactory socketFactory, String str4) {
        this.f57560h = false;
        this.f57555c = str;
        this.f57556d = i10;
        this.f57557e = str2;
        this.f57558f = str3;
        this.f57559g = socketFactory;
        this.f57561i = i11;
        this.f57562j = str4;
    }

    k0(String str, int i10, String str2, String str3, SocketFactory socketFactory) {
        this(str, i10, str2, str3, -1, socketFactory);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ o A(Throwable th2) throws Exception {
        return new o(2, th2.toString());
    }

    private z<o> E(Session session, int i10, String str, int i11) {
        return z.fromCallable(new j0(this, session, i10, str, i11)).onErrorReturn(new a0());
    }

    private int l(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != 1 && read != 2) {
            return read;
        }
        do {
        } while (inputStream.read() != 10);
        return read;
    }

    private static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public z<o> n(Session session) {
        return z.just(session).map(new z(this)).retry(1, new b0(this)).onErrorReturn(new c0()).flatMap(new d0(this, session));
    }

    private z<Session> o(JSch jSch) {
        return z.fromCallable(new e0(this, jSch));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o r(Session session) throws Exception {
        this.f57553a = session;
        m0 m0Var = new m0();
        m0Var.a(this.f57558f);
        session.setUserInfo(m0Var);
        int i10 = this.f57561i;
        if (i10 >= 0) {
            session.setServerAliveInterval(i10);
        }
        session.setConfig("MaxAuthTries", "2");
        SocketFactory socketFactory = this.f57559g;
        if (socketFactory != null) {
            if (this.f57560h) {
                socketFactory = null;
            }
            session.setSocketFactory(socketFactory);
        }
        String str = this.f57562j;
        if (str != null && !str.isEmpty()) {
            session.setClientVersion(this.f57562j + "-2.0-JSCH-" + JSch.VERSION);
        }
        session.connect();
        return new o(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean s(Throwable th2) throws Exception {
        boolean z10 = false;
        if (this.f57559g != null && (th2 instanceof JSchException)) {
            if (th2.getMessage() != null && th2.getMessage().contains("Session.connect: java.net.SocketException")) {
                z10 = true;
            }
            this.f57560h = z10;
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ o t(Throwable th2) throws Exception {
        String message = th2.getMessage();
        if (message != null) {
            if (message.contains("Auth fail")) {
                return new o(11, th2.toString());
            }
            if (message.contains("Connection time out") || message.contains(RtspHeaders.Values.TIMEOUT)) {
                return new o(12, th2.toString());
            }
        }
        return new o(1, th2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u(Session session, o oVar) throws Exception {
        return oVar.a() == 0 ? E(session, 0, "127.0.0.1", h.f67816e) : z.just(oVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Session v(JSch jSch) throws Exception {
        return new TPSSession(jSch.getSession(this.f57557e, this.f57555c, this.f57556d));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o w() throws Exception {
        Session session = this.f57553a;
        if (session != null && session.isConnected()) {
            if (this.f57553a.getPortForwardingL() != null) {
                this.f57553a.delPortForwardingL(this.f57554b);
            }
            this.f57553a.disconnect();
        }
        return new o(0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ o x(Throwable th2) throws Exception {
        return new o(3, th2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(o oVar) throws Exception {
        this.f57553a = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o z(Session session, int i10, String str, int i11) throws Exception {
        this.f57554b = session.setPortForwardingL(i10, str, i11);
        return new o(0);
    }

    /* access modifiers changed from: package-private */
    public z<o> B(JSch jSch) {
        return o(jSch).flatMap(new f0(this));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0144  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean C(java.lang.String r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r21
            java.lang.String r3 = "'"
            r4 = 0
            if (r0 == 0) goto L_0x016f
            if (r2 != 0) goto L_0x000f
            goto L_0x016f
        L_0x000f:
            com.jcraft.jsch.Session r5 = r1.f57553a
            if (r5 != 0) goto L_0x0014
            return r4
        L_0x0014:
            r6 = 0
            java.lang.String r7 = "exec"
            com.jcraft.jsch.Channel r5 = r5.openChannel(r7)     // Catch:{ JSchException -> 0x015c, Exception -> 0x0148, all -> 0x0133 }
            if (r5 != 0) goto L_0x002c
            m(r6)
            m(r6)
            m(r6)
            if (r5 == 0) goto L_0x002b
            r5.disconnect()
        L_0x002b:
            return r4
        L_0x002c:
            java.lang.String r7 = "'\"'\"'"
            java.lang.String r0 = r0.replace(r3, r7)     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            r7.<init>()     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            java.lang.String r8 = "scp -pf '"
            r7.append(r8)     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            r7.append(r0)     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            r7.append(r3)     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            java.lang.String r0 = r7.toString()     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            r3 = r5
            com.jcraft.jsch.ChannelExec r3 = (com.jcraft.jsch.ChannelExec) r3     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            r3.setCommand((java.lang.String) r0)     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            java.io.OutputStream r3 = r5.getOutputStream()     // Catch:{ JSchException -> 0x015d, Exception -> 0x0149, all -> 0x0131 }
            java.io.InputStream r7 = r5.getInputStream()     // Catch:{ JSchException -> 0x012f, Exception -> 0x012d, all -> 0x012a }
            r5.connect()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r0]     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r8[r4] = r4     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r9 = 1
            r3.write(r8, r4, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.flush()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
        L_0x0064:
            int r10 = r1.l(r7)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r11 = 84
            if (r10 == r11) goto L_0x006d
            goto L_0x0085
        L_0x006d:
            int r10 = r1.l(r7)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r11 = 10
            if (r10 != r11) goto L_0x011f
            r8[r4] = r4     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.write(r8, r4, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.flush()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            int r10 = r1.l(r7)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r12 = 67
            if (r10 == r12) goto L_0x00a5
        L_0x0085:
            r5.disconnect()     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            m(r3)
            m(r7)
            m(r6)
            r5.disconnect()
            return r9
        L_0x0095:
            r0 = move-exception
            r16 = r6
            r6 = r3
            goto L_0x0139
        L_0x009b:
            r16 = r6
            r6 = r3
            goto L_0x014d
        L_0x00a0:
            r16 = r6
            r6 = r3
            goto L_0x0161
        L_0x00a5:
            r10 = r4
        L_0x00a6:
            r12 = 5
            if (r10 >= r12) goto L_0x00af
            r7.read(r8, r10, r9)     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            int r10 = r10 + 1
            goto L_0x00a6
        L_0x00af:
            r12 = 0
            r14 = r12
        L_0x00b2:
            int r10 = r7.read(r8, r4, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            if (r10 >= 0) goto L_0x00b9
            goto L_0x00bf
        L_0x00b9:
            byte r10 = r8[r4]     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r6 = 32
            if (r10 != r6) goto L_0x0111
        L_0x00bf:
            r6 = r4
        L_0x00c0:
            r7.read(r8, r6, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            byte r10 = r8[r6]     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            if (r10 != r11) goto L_0x010e
            java.lang.String r10 = new java.lang.String     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r10.<init>(r8, r4, r6)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r8[r4] = r4     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.write(r8, r4, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.flush()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r6.<init>(r2)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
        L_0x00d9:
            long r10 = (long) r0
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 >= 0) goto L_0x00e0
            r10 = r0
            goto L_0x00e1
        L_0x00e0:
            int r10 = (int) r14
        L_0x00e1:
            int r10 = r7.read(r8, r4, r10)     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            if (r10 >= 0) goto L_0x00e8
            goto L_0x00f1
        L_0x00e8:
            r6.write(r8, r4, r10)     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            long r10 = (long) r10     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            long r14 = r14 - r10
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r10 != 0) goto L_0x00d9
        L_0x00f1:
            r6.close()     // Catch:{ JSchException -> 0x00a0, Exception -> 0x009b, all -> 0x0095 }
            int r6 = r1.l(r7)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            if (r6 != 0) goto L_0x0108
            r8[r4] = r4     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.write(r8, r4, r9)     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.flush()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r3.close()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r6 = 0
            goto L_0x0064
        L_0x0108:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            r0.<init>()     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
            throw r0     // Catch:{ JSchException -> 0x0128, Exception -> 0x0126, all -> 0x0123 }
        L_0x010e:
            int r6 = r6 + 1
            goto L_0x00c0
        L_0x0111:
            r17 = 10
            long r14 = r14 * r17
            int r10 = r10 + -48
            long r0 = (long) r10
            long r14 = r14 + r0
            r0 = 1024(0x400, float:1.435E-42)
            r1 = r19
            r6 = 0
            goto L_0x00b2
        L_0x011f:
            r1 = r19
            goto L_0x006d
        L_0x0123:
            r0 = move-exception
            r6 = r3
            goto L_0x0137
        L_0x0126:
            r6 = r3
            goto L_0x014b
        L_0x0128:
            r6 = r3
            goto L_0x015f
        L_0x012a:
            r0 = move-exception
            r6 = r3
            goto L_0x0136
        L_0x012d:
            r6 = r3
            goto L_0x014a
        L_0x012f:
            r6 = r3
            goto L_0x015e
        L_0x0131:
            r0 = move-exception
            goto L_0x0135
        L_0x0133:
            r0 = move-exception
            r5 = 0
        L_0x0135:
            r6 = 0
        L_0x0136:
            r7 = 0
        L_0x0137:
            r16 = 0
        L_0x0139:
            m(r6)
            m(r7)
            m(r16)
            if (r5 == 0) goto L_0x0147
            r5.disconnect()
        L_0x0147:
            throw r0
        L_0x0148:
            r5 = 0
        L_0x0149:
            r6 = 0
        L_0x014a:
            r7 = 0
        L_0x014b:
            r16 = 0
        L_0x014d:
            m(r6)
            m(r7)
            m(r16)
            if (r5 == 0) goto L_0x015b
            r5.disconnect()
        L_0x015b:
            return r4
        L_0x015c:
            r5 = 0
        L_0x015d:
            r6 = 0
        L_0x015e:
            r7 = 0
        L_0x015f:
            r16 = 0
        L_0x0161:
            m(r6)
            m(r7)
            m(r16)
            if (r5 == 0) goto L_0x016f
            r5.disconnect()
        L_0x016f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.ssh2.k0.C(java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean D(java.lang.String r17, java.lang.String r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            java.lang.String r2 = " "
            java.lang.String r3 = "'"
            r4 = 0
            r5 = 0
            java.lang.String r6 = "'\"'\"'"
            r7 = r17
            java.lang.String r6 = r7.replace(r3, r6)     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            r7.<init>()     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            java.lang.String r8 = "scp -p -t '"
            r7.append(r8)     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            r7.append(r6)     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            r7.append(r3)     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            java.lang.String r3 = r7.toString()     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            com.jcraft.jsch.Session r6 = r1.f57553a     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            java.lang.String r7 = "exec"
            com.jcraft.jsch.Channel r6 = r6.openChannel(r7)     // Catch:{ Exception -> 0x018f, all -> 0x017c }
            r7 = r6
            com.jcraft.jsch.ChannelExec r7 = (com.jcraft.jsch.ChannelExec) r7     // Catch:{ Exception -> 0x0179, all -> 0x0175 }
            r7.setCommand((java.lang.String) r3)     // Catch:{ Exception -> 0x0179, all -> 0x0175 }
            java.io.OutputStream r3 = r6.getOutputStream()     // Catch:{ Exception -> 0x0179, all -> 0x0175 }
            java.io.InputStream r7 = r6.getInputStream()     // Catch:{ Exception -> 0x0171, all -> 0x016c }
            r6.connect()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r8 = r1.l(r7)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            if (r8 == 0) goto L_0x0052
            m(r3)
            m(r7)
            m(r5)
            r6.disconnect()
            return r4
        L_0x0052:
            java.io.File r8 = new java.io.File     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r8.<init>(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r10 = "T "
            r9.append(r10)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            long r10 = r8.lastModified()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r12 = 1000(0x3e8, double:4.94E-321)
            long r10 = r10 / r12
            r9.append(r10)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r10 = " 0"
            r9.append(r10)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.append(r9)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.append(r2)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            long r14 = r8.lastModified()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            long r14 = r14 / r12
            r10.append(r14)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r9 = " 0\n"
            r10.append(r9)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r9 = r10.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            byte[] r9 = r9.getBytes()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.write(r9)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.flush()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r9 = r1.l(r7)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            if (r9 == 0) goto L_0x00ad
            m(r3)
            m(r7)
            m(r5)
            r6.disconnect()
            return r4
        L_0x00ad:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r10 = "C0644 "
            r9.append(r10)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            long r10 = r8.length()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.append(r10)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.append(r2)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r2 = r9.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9 = 47
            int r10 = r0.lastIndexOf(r9)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r11 = 1
            if (r10 <= 0) goto L_0x00e7
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.append(r2)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r2 = r0.lastIndexOf(r9)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r2 = r2 + r11
            java.lang.String r0 = r0.substring(r2)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r10.append(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r0 = r10.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            goto L_0x00f6
        L_0x00e7:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.append(r2)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r9.append(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r0 = r9.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
        L_0x00f6:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r2.<init>()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r2.append(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r0 = "\n"
            r2.append(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            byte[] r0 = r0.getBytes()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.write(r0)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.flush()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r0 = r1.l(r7)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            if (r0 == 0) goto L_0x0124
            m(r3)
            m(r7)
            m(r5)
            r6.disconnect()
            return r4
        L_0x0124:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r2.<init>(r8)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r0]     // Catch:{ Exception -> 0x0173, all -> 0x0165 }
        L_0x012d:
            int r9 = r2.read(r8, r4, r0)     // Catch:{ Exception -> 0x0173, all -> 0x0165 }
            if (r9 > 0) goto L_0x0161
            r2.close()     // Catch:{ Exception -> 0x0173, all -> 0x0165 }
            r8[r4] = r4     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.write(r8, r4, r11)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            r3.flush()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            int r0 = r1.l(r7)     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            if (r0 == 0) goto L_0x0151
            m(r3)
            m(r7)
            m(r5)
            r6.disconnect()
            return r4
        L_0x0151:
            r3.close()     // Catch:{ Exception -> 0x016a, all -> 0x0167 }
            m(r3)
            m(r7)
            m(r5)
            r6.disconnect()
            return r11
        L_0x0161:
            r3.write(r8, r4, r9)     // Catch:{ Exception -> 0x0173, all -> 0x0165 }
            goto L_0x012d
        L_0x0165:
            r0 = move-exception
            goto L_0x016f
        L_0x0167:
            r0 = move-exception
            r2 = r5
            goto L_0x016f
        L_0x016a:
            r2 = r5
            goto L_0x0173
        L_0x016c:
            r0 = move-exception
            r2 = r5
            r7 = r2
        L_0x016f:
            r5 = r3
            goto L_0x0180
        L_0x0171:
            r2 = r5
            r7 = r2
        L_0x0173:
            r5 = r3
            goto L_0x0192
        L_0x0175:
            r0 = move-exception
            r2 = r5
            r7 = r2
            goto L_0x0180
        L_0x0179:
            r2 = r5
            r7 = r2
            goto L_0x0192
        L_0x017c:
            r0 = move-exception
            r2 = r5
            r6 = r2
            r7 = r6
        L_0x0180:
            m(r5)
            m(r7)
            m(r2)
            if (r6 == 0) goto L_0x018e
            r6.disconnect()
        L_0x018e:
            throw r0
        L_0x018f:
            r2 = r5
            r6 = r2
            r7 = r6
        L_0x0192:
            m(r5)
            m(r7)
            m(r2)
            if (r6 == 0) goto L_0x01a0
            r6.disconnect()
        L_0x01a0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.ssh2.k0.D(java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: package-private */
    public z<o> p() {
        return z.fromCallable(new g0(this)).onErrorReturn(new h0()).doOnNext(new i0(this));
    }

    /* access modifiers changed from: package-private */
    public int q() {
        return this.f57554b;
    }
}
