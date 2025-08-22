package org.apache.commons.net.tftp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class c extends a {

    /* renamed from: v  reason: collision with root package name */
    public static final int f95396v = 5;

    /* renamed from: s  reason: collision with root package name */
    private int f95397s = 5;

    /* renamed from: t  reason: collision with root package name */
    private long f95398t = 0;

    /* renamed from: u  reason: collision with root package name */
    private long f95399u = 0;

    public long A() {
        return this.f95399u;
    }

    public int B(String str, int i10, OutputStream outputStream, String str2) throws UnknownHostException, IOException {
        return E(str, i10, outputStream, InetAddress.getByName(str2), 69);
    }

    public int C(String str, int i10, OutputStream outputStream, String str2, int i11) throws UnknownHostException, IOException {
        return E(str, i10, outputStream, InetAddress.getByName(str2), i11);
    }

    public int D(String str, int i10, OutputStream outputStream, InetAddress inetAddress) throws IOException {
        return E(str, i10, outputStream, inetAddress, 69);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: org.apache.commons.net.tftp.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: org.apache.commons.net.tftp.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: org.apache.commons.net.tftp.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: org.apache.commons.net.tftp.g} */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01b7, code lost:
        r7.j(r13);
        r12 = r12 + r14;
        r22 = r2;
        r1.f95398t += (long) r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x01c5, code lost:
        if (r14 == 512) goto L_0x01ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01c7, code lost:
        r(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01ca, code lost:
        t();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01cd, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0143, code lost:
        if (r13 == r0) goto L_0x0145;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x016c, code lost:
        r17 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0174, code lost:
        r17 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x017c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0197, code lost:
        throw new java.io.IOException("Bad packet: " + r0.getMessage());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01a2 A[Catch:{ SocketException -> 0x0176, InterruptedIOException -> 0x016e, TFTPPacketException -> 0x017c, all -> 0x01e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01d6 A[LOOP:1: B:8:0x0037->B:118:0x01d6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01dd A[SYNTHETIC, Splitter:B:119:0x01dd] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01a3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x01b7 A[EDGE_INSN: B:128:0x01b7->B:112:0x01b7 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x017c A[ExcHandler: TFTPPacketException (r0v11 'e' org.apache.commons.net.tftp.TFTPPacketException A[CUSTOM_DECLARE]), Splitter:B:46:0x00b3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int E(java.lang.String r20, int r21, java.io.OutputStream r22, java.net.InetAddress r23, int r24) throws java.io.IOException {
        /*
            r19 = this;
            r1 = r19
            r0 = r21
            r2 = r23
            r3 = r24
            java.lang.String r4 = "Connection timed out."
            r5 = 0
            r1.f95398t = r5
            if (r0 != 0) goto L_0x0018
            org.apache.commons.net.io.g r5 = new org.apache.commons.net.io.g
            r6 = r22
            r5.<init>(r6)
            goto L_0x001b
        L_0x0018:
            r6 = r22
            r5 = r6
        L_0x001b:
            org.apache.commons.net.tftp.g r6 = new org.apache.commons.net.tftp.g
            r7 = r20
            r6.<init>(r2, r3, r7, r0)
            org.apache.commons.net.tftp.b r7 = new org.apache.commons.net.tftp.b
            r8 = 0
            r7.<init>(r2, r3, r8)
            r19.p()
            r10 = r8
            r12 = r10
            r13 = r12
            r14 = r13
            r0 = 1
            r11 = 1
        L_0x0031:
            r1.r(r6)     // Catch:{ all -> 0x01e3 }
            r16 = r8
            r15 = 1
        L_0x0037:
            org.apache.commons.net.tftp.f r17 = r19.q()     // Catch:{ SocketException -> 0x01a9, InterruptedIOException -> 0x0198, TFTPPacketException -> 0x017c }
            int r8 = r17.c()     // Catch:{ SocketException -> 0x01a9, InterruptedIOException -> 0x0198, TFTPPacketException -> 0x017c }
            java.net.InetAddress r9 = r17.b()     // Catch:{ SocketException -> 0x01a9, InterruptedIOException -> 0x0198, TFTPPacketException -> 0x017c }
            r22 = r10
            r10 = 5
            if (r0 == 0) goto L_0x00ab
            if (r8 == r3) goto L_0x006f
            r7.h(r8)     // Catch:{ SocketException -> 0x006b, InterruptedIOException -> 0x0067, TFTPPacketException -> 0x017c }
            boolean r0 = r2.equals(r9)     // Catch:{ SocketException -> 0x006b, InterruptedIOException -> 0x0067, TFTPPacketException -> 0x017c }
            if (r0 != 0) goto L_0x0062
            r7.g(r9)     // Catch:{ SocketException -> 0x005f, InterruptedIOException -> 0x005c, TFTPPacketException -> 0x017c }
            r6.g(r9)     // Catch:{ SocketException -> 0x005f, InterruptedIOException -> 0x005c, TFTPPacketException -> 0x017c }
            r2 = r8
            r10 = r9
            goto L_0x0064
        L_0x005c:
            r10 = r8
            r2 = r9
            goto L_0x0068
        L_0x005f:
            r10 = r8
            r2 = r9
            goto L_0x006c
        L_0x0062:
            r10 = r2
            r2 = r8
        L_0x0064:
            r22 = 0
            goto L_0x00b3
        L_0x0067:
            r10 = r8
        L_0x0068:
            r0 = 0
            goto L_0x019c
        L_0x006b:
            r10 = r8
        L_0x006c:
            r0 = 0
            goto L_0x01ad
        L_0x006f:
            org.apache.commons.net.tftp.e r0 = new org.apache.commons.net.tftp.e     // Catch:{ SocketException -> 0x00a6, InterruptedIOException -> 0x00a1, TFTPPacketException -> 0x017c }
            r23 = r2
            java.lang.String r2 = "INCORRECT SOURCE PORT"
            r0.<init>(r9, r8, r10, r2)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            r1.r(r0)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            r2.<init>()     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            java.lang.String r9 = "Incorrect source port ("
            r2.append(r9)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            r2.append(r8)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            java.lang.String r8 = ") in request reply."
            r2.append(r8)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            java.lang.String r2 = r2.toString()     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            r0.<init>(r2)     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
            throw r0     // Catch:{ SocketException -> 0x009c, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x017c }
        L_0x0097:
            r10 = r22
            r2 = r23
            goto L_0x0068
        L_0x009c:
            r10 = r22
            r2 = r23
            goto L_0x006c
        L_0x00a1:
            r23 = r2
            r10 = r22
            goto L_0x0068
        L_0x00a6:
            r23 = r2
            r10 = r22
            goto L_0x006c
        L_0x00ab:
            r23 = r2
            r2 = r22
            r10 = r23
            r22 = r0
        L_0x00b3:
            boolean r0 = r10.equals(r9)     // Catch:{ SocketException -> 0x0174, InterruptedIOException -> 0x016c, TFTPPacketException -> 0x017c }
            if (r0 == 0) goto L_0x0159
            if (r8 != r2) goto L_0x0159
            int r0 = r17.d()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8 = 3
            if (r0 == r8) goto L_0x010e
            r9 = 5
            if (r0 == r9) goto L_0x00e5
            java.io.IOException r0 = new java.io.IOException     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8.<init>()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = "Received unexpected packet type ("
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            int r9 = r17.d()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = ")"
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r8 = r8.toString()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r0.<init>(r8)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            throw r0     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
        L_0x00e5:
            org.apache.commons.net.tftp.e r17 = (org.apache.commons.net.tftp.e) r17     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8.<init>()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = "Error code "
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            int r9 = r17.i()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = " received: "
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = r17.j()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r8.append(r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r8 = r8.toString()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r0.<init>(r8)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            throw r0     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
        L_0x010e:
            org.apache.commons.net.tftp.d r17 = (org.apache.commons.net.tftp.d) r17     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            int r14 = r17.k()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            int r13 = r17.i()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r13 != r11) goto L_0x013b
            byte[] r9 = r17.j()     // Catch:{ IOException -> 0x012e, TFTPPacketException -> 0x017c }
            int r8 = r17.l()     // Catch:{ IOException -> 0x012e, TFTPPacketException -> 0x017c }
            r5.write(r9, r8, r14)     // Catch:{ IOException -> 0x012e, TFTPPacketException -> 0x017c }
            int r11 = r11 + 1
            if (r11 <= r0) goto L_0x0145
            r11 = 0
            goto L_0x0145
        L_0x012e:
            r0 = move-exception
            org.apache.commons.net.tftp.e r8 = new org.apache.commons.net.tftp.e     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            java.lang.String r9 = "File write failed."
            r3 = 3
            r8.<init>(r10, r2, r3, r9)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            r1.r(r8)     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            throw r0     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
        L_0x013b:
            r19.s()     // Catch:{ SocketException -> 0x0151, InterruptedIOException -> 0x0149, TFTPPacketException -> 0x017c }
            if (r11 != 0) goto L_0x0141
            goto L_0x0143
        L_0x0141:
            int r0 = r11 + -1
        L_0x0143:
            if (r13 != r0) goto L_0x0146
        L_0x0145:
            r15 = 0
        L_0x0146:
            r17 = r2
            goto L_0x0166
        L_0x0149:
            r0 = r22
            r18 = r10
            r10 = r2
            r2 = r18
            goto L_0x019c
        L_0x0151:
            r0 = r22
            r18 = r10
            r10 = r2
            r2 = r18
            goto L_0x01ad
        L_0x0159:
            org.apache.commons.net.tftp.e r0 = new org.apache.commons.net.tftp.e     // Catch:{ SocketException -> 0x0174, InterruptedIOException -> 0x016c, TFTPPacketException -> 0x017c }
            java.lang.String r3 = "Unexpected host or port."
            r17 = r2
            r2 = 5
            r0.<init>(r9, r8, r2, r3)     // Catch:{ SocketException -> 0x0176, InterruptedIOException -> 0x016e, TFTPPacketException -> 0x017c }
            r1.r(r0)     // Catch:{ SocketException -> 0x0176, InterruptedIOException -> 0x016e, TFTPPacketException -> 0x017c }
        L_0x0166:
            r0 = r22
            r2 = r10
            r10 = r17
            goto L_0x01b5
        L_0x016c:
            r17 = r2
        L_0x016e:
            r0 = r22
            r2 = r10
            r10 = r17
            goto L_0x019c
        L_0x0174:
            r17 = r2
        L_0x0176:
            r0 = r22
            r2 = r10
            r10 = r17
            goto L_0x01ad
        L_0x017c:
            r0 = move-exception
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x01e3 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01e3 }
            r3.<init>()     // Catch:{ all -> 0x01e3 }
            java.lang.String r4 = "Bad packet: "
            r3.append(r4)     // Catch:{ all -> 0x01e3 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x01e3 }
            r3.append(r0)     // Catch:{ all -> 0x01e3 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x01e3 }
            r2.<init>(r0)     // Catch:{ all -> 0x01e3 }
            throw r2     // Catch:{ all -> 0x01e3 }
        L_0x0198:
            r23 = r2
            r22 = r10
        L_0x019c:
            int r3 = r16 + 1
            int r8 = r1.f95397s     // Catch:{ all -> 0x01e3 }
            if (r3 >= r8) goto L_0x01a3
            goto L_0x01b3
        L_0x01a3:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01e3 }
            r0.<init>(r4)     // Catch:{ all -> 0x01e3 }
            throw r0     // Catch:{ all -> 0x01e3 }
        L_0x01a9:
            r23 = r2
            r22 = r10
        L_0x01ad:
            int r3 = r16 + 1
            int r8 = r1.f95397s     // Catch:{ all -> 0x01e3 }
            if (r3 >= r8) goto L_0x01dd
        L_0x01b3:
            r16 = r3
        L_0x01b5:
            if (r15 != 0) goto L_0x01d6
            r7.j(r13)     // Catch:{ all -> 0x01e3 }
            int r12 = r12 + r14
            long r8 = r1.f95398t     // Catch:{ all -> 0x01e3 }
            r22 = r2
            long r2 = (long) r14     // Catch:{ all -> 0x01e3 }
            long r8 = r8 + r2
            r1.f95398t = r8     // Catch:{ all -> 0x01e3 }
            r2 = 512(0x200, float:7.175E-43)
            if (r14 == r2) goto L_0x01ce
            r1.r(r7)     // Catch:{ all -> 0x01e3 }
            r19.t()
            return r12
        L_0x01ce:
            r2 = r22
            r3 = r24
            r6 = r7
            r8 = 0
            goto L_0x0031
        L_0x01d6:
            r22 = r2
            r3 = r24
            r8 = 0
            goto L_0x0037
        L_0x01dd:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01e3 }
            r0.<init>(r4)     // Catch:{ all -> 0x01e3 }
            throw r0     // Catch:{ all -> 0x01e3 }
        L_0x01e3:
            r0 = move-exception
            r19.t()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.tftp.c.E(java.lang.String, int, java.io.OutputStream, java.net.InetAddress, int):int");
    }

    public void F(String str, int i10, InputStream inputStream, String str2) throws UnknownHostException, IOException {
        I(str, i10, inputStream, InetAddress.getByName(str2), 69);
    }

    public void G(String str, int i10, InputStream inputStream, String str2, int i11) throws UnknownHostException, IOException {
        I(str, i10, inputStream, InetAddress.getByName(str2), i11);
    }

    public void H(String str, int i10, InputStream inputStream, InetAddress inetAddress) throws IOException {
        I(str, i10, inputStream, inetAddress, 69);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: org.apache.commons.net.tftp.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: org.apache.commons.net.tftp.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: org.apache.commons.net.tftp.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: org.apache.commons.net.tftp.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: org.apache.commons.net.io.j} */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0133, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x014e, code lost:
        throw new java.io.IOException("Bad packet: " + r0.getMessage());
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0158 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0196 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x016a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0168 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0166 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0133 A[ExcHandler: TFTPPacketException (r0v5 'e' org.apache.commons.net.tftp.TFTPPacketException A[CUSTOM_DECLARE]), Splitter:B:65:0x0101] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0157 A[Catch:{ SocketException -> 0x011a, InterruptedIOException -> 0x0115, TFTPPacketException -> 0x0133, all -> 0x019c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void I(java.lang.String r19, int r20, java.io.InputStream r21, java.net.InetAddress r22, int r23) throws java.io.IOException {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            r9 = r23
            java.lang.String r10 = "Connection timed out."
            r2 = 0
            r1.f95399u = r2
            if (r0 != 0) goto L_0x0017
            org.apache.commons.net.io.j r2 = new org.apache.commons.net.io.j
            r3 = r21
            r2.<init>(r3)
            r11 = r2
            goto L_0x001a
        L_0x0017:
            r3 = r21
            r11 = r3
        L_0x001a:
            org.apache.commons.net.tftp.i r12 = new org.apache.commons.net.tftp.i
            r2 = r19
            r13 = r22
            r12.<init>(r13, r9, r2, r0)
            org.apache.commons.net.tftp.d r0 = new org.apache.commons.net.tftp.d
            r5 = 0
            byte[] r6 = r1.f95394j
            r7 = 4
            r8 = 0
            r2 = r0
            r3 = r22
            r4 = r23
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r18.p()
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 0
        L_0x0039:
            r1.r(r12)     // Catch:{ all -> 0x019c }
            r8 = 1
            r14 = 0
        L_0x003e:
            org.apache.commons.net.tftp.f r16 = r18.q()     // Catch:{ SocketException -> 0x015e, InterruptedIOException -> 0x014f, TFTPPacketException -> 0x0133 }
            java.net.InetAddress r2 = r16.b()     // Catch:{ SocketException -> 0x015e, InterruptedIOException -> 0x014f, TFTPPacketException -> 0x0133 }
            int r3 = r16.c()     // Catch:{ SocketException -> 0x015e, InterruptedIOException -> 0x014f, TFTPPacketException -> 0x0133 }
            r15 = 5
            if (r4 == 0) goto L_0x00a3
            if (r3 == r9) goto L_0x006f
            r0.h(r3)     // Catch:{ SocketException -> 0x006b, InterruptedIOException -> 0x0067, TFTPPacketException -> 0x0133 }
            boolean r4 = r13.equals(r2)     // Catch:{ SocketException -> 0x006b, InterruptedIOException -> 0x0067, TFTPPacketException -> 0x0133 }
            if (r4 != 0) goto L_0x0064
            r0.g(r2)     // Catch:{ SocketException -> 0x0062, InterruptedIOException -> 0x0060, TFTPPacketException -> 0x0133 }
            r12.g(r2)     // Catch:{ SocketException -> 0x0062, InterruptedIOException -> 0x0060, TFTPPacketException -> 0x0133 }
            r13 = r2
            goto L_0x0064
        L_0x0060:
            r13 = r2
            goto L_0x0067
        L_0x0062:
            r13 = r2
            goto L_0x006b
        L_0x0064:
            r5 = r3
            r4 = 0
            goto L_0x00a5
        L_0x0067:
            r5 = r3
        L_0x0068:
            r4 = 0
            goto L_0x0151
        L_0x006b:
            r5 = r3
        L_0x006c:
            r4 = 0
            goto L_0x0160
        L_0x006f:
            org.apache.commons.net.tftp.e r4 = new org.apache.commons.net.tftp.e     // Catch:{ SocketException -> 0x00a0, InterruptedIOException -> 0x009d, TFTPPacketException -> 0x0133 }
            r22 = r5
            java.lang.String r5 = "INCORRECT SOURCE PORT"
            r4.<init>(r2, r3, r15, r5)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            r1.r(r4)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            java.io.IOException r2 = new java.io.IOException     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            r4.<init>()     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            java.lang.String r5 = "Incorrect source port ("
            r4.append(r5)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            r4.append(r3)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            java.lang.String r3 = ") in request reply."
            r4.append(r3)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            java.lang.String r3 = r4.toString()     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            r2.<init>(r3)     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
            throw r2     // Catch:{ SocketException -> 0x009a, InterruptedIOException -> 0x0097, TFTPPacketException -> 0x0133 }
        L_0x0097:
            r5 = r22
            goto L_0x0068
        L_0x009a:
            r5 = r22
            goto L_0x006c
        L_0x009d:
            r22 = r5
            goto L_0x0068
        L_0x00a0:
            r22 = r5
            goto L_0x006c
        L_0x00a3:
            r22 = r5
        L_0x00a5:
            boolean r17 = r13.equals(r2)     // Catch:{ SocketException -> 0x012e, InterruptedIOException -> 0x0129, TFTPPacketException -> 0x0133 }
            if (r17 == 0) goto L_0x0101
            if (r3 != r5) goto L_0x0101
            int r2 = r16.d()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            r3 = 4
            if (r2 == r3) goto L_0x00e7
            if (r2 == r15) goto L_0x00be
            java.io.IOException r2 = new java.io.IOException     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.String r3 = "Received unexpected packet type."
            r2.<init>(r3)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            throw r2     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
        L_0x00be:
            org.apache.commons.net.tftp.e r16 = (org.apache.commons.net.tftp.e) r16     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.io.IOException r2 = new java.io.IOException     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            r3.<init>()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.String r15 = "Error code "
            r3.append(r15)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            int r15 = r16.i()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            r3.append(r15)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.String r15 = " received: "
            r3.append(r15)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.String r15 = r16.j()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            r3.append(r15)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            java.lang.String r3 = r3.toString()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            r2.<init>(r3)     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            throw r2     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
        L_0x00e7:
            org.apache.commons.net.tftp.b r16 = (org.apache.commons.net.tftp.b) r16     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            int r2 = r16.i()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
            if (r2 != r6) goto L_0x00f9
            int r6 = r6 + 1
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r6 <= r2) goto L_0x00f7
            r6 = 0
        L_0x00f7:
            r8 = 0
            goto L_0x00fc
        L_0x00f9:
            r18.s()     // Catch:{ SocketException -> 0x0160, InterruptedIOException -> 0x0151, TFTPPacketException -> 0x0133 }
        L_0x00fc:
            r22 = r4
            r17 = r5
            goto L_0x0110
        L_0x0101:
            org.apache.commons.net.tftp.e r15 = new org.apache.commons.net.tftp.e     // Catch:{ SocketException -> 0x012e, InterruptedIOException -> 0x0129, TFTPPacketException -> 0x0133 }
            r22 = r4
            java.lang.String r4 = "Unexpected host or port."
            r17 = r5
            r5 = 5
            r15.<init>(r2, r3, r5, r4)     // Catch:{ SocketException -> 0x011a, InterruptedIOException -> 0x0115, TFTPPacketException -> 0x0133 }
            r1.r(r15)     // Catch:{ SocketException -> 0x011a, InterruptedIOException -> 0x0115, TFTPPacketException -> 0x0133 }
        L_0x0110:
            r4 = r22
            r5 = r17
            goto L_0x0166
        L_0x0115:
            r4 = r22
            r5 = r17
            goto L_0x0151
        L_0x011a:
            r4 = r22
            r5 = r17
            goto L_0x0160
        L_0x011f:
            r17 = r5
            r4 = r22
            goto L_0x0151
        L_0x0124:
            r17 = r5
            r4 = r22
            goto L_0x0160
        L_0x0129:
            r22 = r4
            r17 = r5
            goto L_0x0151
        L_0x012e:
            r22 = r4
            r17 = r5
            goto L_0x0160
        L_0x0133:
            r0 = move-exception
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x019c }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x019c }
            r3.<init>()     // Catch:{ all -> 0x019c }
            java.lang.String r4 = "Bad packet: "
            r3.append(r4)     // Catch:{ all -> 0x019c }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x019c }
            r3.append(r0)     // Catch:{ all -> 0x019c }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x019c }
            r2.<init>(r0)     // Catch:{ all -> 0x019c }
            throw r2     // Catch:{ all -> 0x019c }
        L_0x014f:
            r22 = r5
        L_0x0151:
            int r14 = r14 + 1
            int r2 = r1.f95397s     // Catch:{ all -> 0x019c }
            if (r14 >= r2) goto L_0x0158
            goto L_0x0166
        L_0x0158:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x019c }
            r0.<init>(r10)     // Catch:{ all -> 0x019c }
            throw r0     // Catch:{ all -> 0x019c }
        L_0x015e:
            r22 = r5
        L_0x0160:
            int r14 = r14 + 1
            int r2 = r1.f95397s     // Catch:{ all -> 0x019c }
            if (r14 >= r2) goto L_0x0196
        L_0x0166:
            if (r8 != 0) goto L_0x003e
            if (r7 == 0) goto L_0x016e
            r18.t()
            return
        L_0x016e:
            r2 = 512(0x200, float:7.175E-43)
            r8 = r2
            r3 = 4
            r12 = 0
        L_0x0173:
            if (r8 <= 0) goto L_0x0181
            byte[] r14 = r1.f95394j     // Catch:{ all -> 0x019c }
            int r14 = r11.read(r14, r3, r8)     // Catch:{ all -> 0x019c }
            if (r14 <= 0) goto L_0x0181
            int r3 = r3 + r14
            int r8 = r8 - r14
            int r12 = r12 + r14
            goto L_0x0173
        L_0x0181:
            if (r12 >= r2) goto L_0x0184
            r7 = 1
        L_0x0184:
            r0.m(r6)     // Catch:{ all -> 0x019c }
            byte[] r2 = r1.f95394j     // Catch:{ all -> 0x019c }
            r3 = 4
            r0.n(r2, r3, r12)     // Catch:{ all -> 0x019c }
            long r2 = r1.f95399u     // Catch:{ all -> 0x019c }
            long r14 = (long) r12     // Catch:{ all -> 0x019c }
            long r2 = r2 + r14
            r1.f95399u = r2     // Catch:{ all -> 0x019c }
            r12 = r0
            goto L_0x0039
        L_0x0196:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x019c }
            r0.<init>(r10)     // Catch:{ all -> 0x019c }
            throw r0     // Catch:{ all -> 0x019c }
        L_0x019c:
            r0 = move-exception
            r18.t()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.tftp.c.I(java.lang.String, int, java.io.InputStream, java.net.InetAddress, int):void");
    }

    public void J(int i10) {
        if (i10 < 1) {
            this.f95397s = 1;
        } else {
            this.f95397s = i10;
        }
    }

    public int y() {
        return this.f95397s;
    }

    public long z() {
        return this.f95398t;
    }
}
