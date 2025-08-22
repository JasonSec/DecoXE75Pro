package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ProxySOCKS5 implements Proxy {
    private static int DEFAULTPORT = 1080;

    /* renamed from: in  reason: collision with root package name */
    private InputStream f27604in;
    private OutputStream out;
    private String passwd;
    private String proxy_host;
    private int proxy_port;
    private Socket socket;
    private String user;

    public ProxySOCKS5(String str) {
        int i10 = DEFAULTPORT;
        if (str.indexOf(58) != -1) {
            try {
                String substring = str.substring(0, str.indexOf(58));
                try {
                    i10 = Integer.parseInt(str.substring(str.indexOf(58) + 1));
                } catch (Exception unused) {
                }
                str = substring;
            } catch (Exception unused2) {
            }
        }
        this.proxy_host = str;
        this.proxy_port = i10;
    }

    public ProxySOCKS5(String str, int i10) {
        this.proxy_host = str;
        this.proxy_port = i10;
    }

    private void fill(InputStream inputStream, byte[] bArr, int i10) throws JSchException, IOException {
        int i11 = 0;
        while (i11 < i10) {
            int read = inputStream.read(bArr, i11, i10 - i11);
            if (read > 0) {
                i11 += read;
            } else {
                throw new JSchException("ProxySOCKS5: stream is closed");
            }
        }
    }

    public static int getDefaultPort() {
        return DEFAULTPORT;
    }

    public void close() {
        try {
            InputStream inputStream = this.f27604in;
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream = this.out;
            if (outputStream != null) {
                outputStream.close();
            }
            Socket socket2 = this.socket;
            if (socket2 != null) {
                socket2.close();
            }
        } catch (Exception unused) {
        }
        this.f27604in = null;
        this.out = null;
        this.socket = null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:32|33|34|35|36) */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:37|38|39|40|41) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x011f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x013d */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00c0 A[Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0138 A[SYNTHETIC, Splitter:B:37:0x0138] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:39:0x013d=Splitter:B:39:0x013d, B:34:0x011f=Splitter:B:34:0x011f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void connect(com.jcraft.jsch.SocketFactory r9, java.lang.String r10, int r11, int r12) throws com.jcraft.jsch.JSchException {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x001b
            java.lang.String r9 = r8.proxy_host     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r0 = r8.proxy_port     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.net.Socket r9 = com.jcraft.jsch.Util.createSocket(r9, r0, r12)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.socket = r9     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r9 = r9.getInputStream()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.f27604in = r9     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.net.Socket r9 = r8.socket     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.OutputStream r9 = r9.getOutputStream()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
        L_0x0018:
            r8.out = r9     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            goto L_0x0032
        L_0x001b:
            java.lang.String r0 = r8.proxy_host     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r1 = r8.proxy_port     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.net.Socket r0 = r9.createSocket(r0, r1)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.socket = r0     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r0 = r9.getInputStream(r0)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.f27604in = r0     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.net.Socket r0 = r8.socket     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.OutputStream r9 = r9.getOutputStream(r0)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            goto L_0x0018
        L_0x0032:
            if (r12 <= 0) goto L_0x0039
            java.net.Socket r9 = r8.socket     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9.setSoTimeout(r12)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
        L_0x0039:
            java.net.Socket r9 = r8.socket     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r12 = 1
            r9.setTcpNoDelay(r12)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r9]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r0 = 5
            r1 = 0
            r9[r1] = r0     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r2 = 2
            r9[r12] = r2     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r2] = r1     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r3 = 3
            r9[r3] = r2     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.OutputStream r4 = r8.out     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r5 = 4
            r4.write(r9, r1, r5)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r4 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.fill(r4, r9, r2)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r4 = r9[r12]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            if (r4 == 0) goto L_0x00bd
            if (r4 == r2) goto L_0x0063
            goto L_0x00bb
        L_0x0063:
            java.lang.String r4 = r8.user     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            if (r4 == 0) goto L_0x00bb
            java.lang.String r6 = r8.passwd     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            if (r6 != 0) goto L_0x006c
            goto L_0x00bb
        L_0x006c:
            r9[r1] = r12     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r4 = r4.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r4 = (byte) r4     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r12] = r4     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r4 = r8.user     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r4)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r6 = r8.user     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r6 = r6.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.System.arraycopy(r4, r1, r9, r2, r6)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r4 = r8.user     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r4 = r4.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r4 = r4 + r2
            int r6 = r4 + 1
            java.lang.String r7 = r8.passwd     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r7 = r7.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r7 = (byte) r7     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r4] = r7     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r4 = r8.passwd     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r4)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r7 = r8.passwd     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r7 = r7.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.System.arraycopy(r4, r1, r9, r6, r7)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r4 = r8.passwd     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r4 = r4.length()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r6 = r6 + r4
            java.io.OutputStream r4 = r8.out     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r4.write(r9, r1, r6)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r4 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.fill(r4, r9, r2)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r4 = r9[r12]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            if (r4 != 0) goto L_0x00bb
            goto L_0x00bd
        L_0x00bb:
            r4 = r1
            goto L_0x00be
        L_0x00bd:
            r4 = r12
        L_0x00be:
            if (r4 == 0) goto L_0x0138
            r9[r1] = r0     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r12] = r12     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r2] = r1     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte[] r10 = com.jcraft.jsch.Util.str2byte(r10)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r4 = r10.length     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r3] = r3     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r6 = (byte) r4     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r5] = r6     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.System.arraycopy(r10, r1, r9, r0, r4)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r0 = r0 + r4
            int r10 = r0 + 1
            int r4 = r11 >>> 8
            byte r4 = (byte) r4     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r0] = r4     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            int r0 = r10 + 1
            r11 = r11 & 255(0xff, float:3.57E-43)
            byte r11 = (byte) r11     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r9[r10] = r11     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.OutputStream r10 = r8.out     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r10.write(r9, r1, r0)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r10 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.fill(r10, r9, r5)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r10 = r9[r12]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            if (r10 != 0) goto L_0x011a
            byte r10 = r9[r3]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r10 = r10 & 255(0xff, float:3.57E-43)
            if (r10 == r12) goto L_0x0113
            if (r10 == r3) goto L_0x0103
            if (r10 == r5) goto L_0x00fb
            goto L_0x0119
        L_0x00fb:
            java.io.InputStream r10 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r11 = 18
            r8.fill(r10, r9, r11)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            goto L_0x0119
        L_0x0103:
            java.io.InputStream r10 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r8.fill(r10, r9, r12)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.io.InputStream r10 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r11 = r9[r1]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 + r2
            r8.fill(r10, r9, r11)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            goto L_0x0119
        L_0x0113:
            java.io.InputStream r10 = r8.f27604in     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r11 = 6
            r8.fill(r10, r9, r11)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
        L_0x0119:
            return
        L_0x011a:
            java.net.Socket r10 = r8.socket     // Catch:{ Exception -> 0x011f }
            r10.close()     // Catch:{ Exception -> 0x011f }
        L_0x011f:
            com.jcraft.jsch.JSchException r10 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r11.<init>()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r0 = "ProxySOCKS5: server returns "
            r11.append(r0)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            byte r9 = r9[r12]     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r11.append(r9)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r9 = r11.toString()     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            r10.<init>(r9)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            throw r10     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
        L_0x0138:
            java.net.Socket r9 = r8.socket     // Catch:{ Exception -> 0x013d }
            r9.close()     // Catch:{ Exception -> 0x013d }
        L_0x013d:
            com.jcraft.jsch.JSchException r9 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            java.lang.String r10 = "fail in SOCKS5 proxy"
            r9.<init>(r10)     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
            throw r9     // Catch:{ RuntimeException -> 0x0168, Exception -> 0x0145 }
        L_0x0145:
            r9 = move-exception
            java.net.Socket r10 = r8.socket     // Catch:{ Exception -> 0x014d }
            if (r10 == 0) goto L_0x014d
            r10.close()     // Catch:{ Exception -> 0x014d }
        L_0x014d:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "ProxySOCKS5: "
            r10.append(r11)
            java.lang.String r11 = r9.toString()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.jcraft.jsch.JSchException r11 = new com.jcraft.jsch.JSchException
            r11.<init>(r10, r9)
            throw r11
        L_0x0168:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ProxySOCKS5.connect(com.jcraft.jsch.SocketFactory, java.lang.String, int, int):void");
    }

    public InputStream getInputStream() {
        return this.f27604in;
    }

    public OutputStream getOutputStream() {
        return this.out;
    }

    public Socket getSocket() {
        return this.socket;
    }

    public void setUserPasswd(String str, String str2) {
        this.user = str;
        this.passwd = str2;
    }
}
