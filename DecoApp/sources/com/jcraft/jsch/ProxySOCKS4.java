package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ProxySOCKS4 implements Proxy {
    private static int DEFAULTPORT = 1080;

    /* renamed from: in  reason: collision with root package name */
    private InputStream f27603in;
    private OutputStream out;
    private String passwd;
    private String proxy_host;
    private int proxy_port;
    private Socket socket;
    private String user;

    public ProxySOCKS4(String str) {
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

    public ProxySOCKS4(String str, int i10) {
        this.proxy_host = str;
        this.proxy_port = i10;
    }

    public static int getDefaultPort() {
        return DEFAULTPORT;
    }

    public void close() {
        try {
            InputStream inputStream = this.f27603in;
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
        this.f27603in = null;
        this.out = null;
        this.socket = null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:33|34|35|36|37) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00b7 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void connect(com.jcraft.jsch.SocketFactory r6, java.lang.String r7, int r8, int r9) throws com.jcraft.jsch.JSchException {
        /*
            r5 = this;
            java.lang.String r0 = "ProxySOCKS4: "
            if (r6 != 0) goto L_0x001d
            java.lang.String r6 = r5.proxy_host     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r1 = r5.proxy_port     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.net.Socket r6 = com.jcraft.jsch.Util.createSocket(r6, r1, r9)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r5.socket = r6     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.io.InputStream r6 = r6.getInputStream()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r5.f27603in = r6     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.net.Socket r6 = r5.socket     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.io.OutputStream r6 = r6.getOutputStream()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x001a:
            r5.out = r6     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            goto L_0x0034
        L_0x001d:
            java.lang.String r1 = r5.proxy_host     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r2 = r5.proxy_port     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.net.Socket r1 = r6.createSocket(r1, r2)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r5.socket = r1     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.io.InputStream r1 = r6.getInputStream(r1)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r5.f27603in = r1     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.net.Socket r1 = r5.socket     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.io.OutputStream r6 = r6.getOutputStream(r1)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            goto L_0x001a
        L_0x0034:
            if (r9 <= 0) goto L_0x003b
            java.net.Socket r6 = r5.socket     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r6.setSoTimeout(r9)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x003b:
            java.net.Socket r6 = r5.socket     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r9 = 1
            r6.setTcpNoDelay(r9)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r1 = 4
            r2 = 0
            r6[r2] = r1     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r6[r9] = r9     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r3 = r8 >>> 8
            byte r3 = (byte) r3     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r4 = 2
            r6[r4] = r3     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r3 = 3
            r6[r3] = r8     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.net.InetAddress r7 = java.net.InetAddress.getByName(r7)     // Catch:{ UnknownHostException -> 0x00e9 }
            byte[] r7 = r7.getAddress()     // Catch:{ UnknownHostException -> 0x00e9 }
            r8 = r2
        L_0x0060:
            int r3 = r7.length     // Catch:{ UnknownHostException -> 0x00e9 }
            if (r8 >= r3) goto L_0x006d
            int r3 = r1 + 1
            byte r4 = r7[r8]     // Catch:{ UnknownHostException -> 0x00e9 }
            r6[r1] = r4     // Catch:{ UnknownHostException -> 0x00e9 }
            int r8 = r8 + 1
            r1 = r3
            goto L_0x0060
        L_0x006d:
            java.lang.String r7 = r5.user     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            if (r7 == 0) goto L_0x0085
            byte[] r7 = com.jcraft.jsch.Util.str2byte(r7)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r8 = r5.user     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r8 = r8.length()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.System.arraycopy(r7, r2, r6, r1, r8)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r7 = r5.user     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r7 = r7.length()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r1 = r1 + r7
        L_0x0085:
            int r7 = r1 + 1
            r6[r1] = r2     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.io.OutputStream r8 = r5.out     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.write(r6, r2, r7)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7 = r2
        L_0x008f:
            r8 = 8
            if (r7 >= r8) goto L_0x00a7
            java.io.InputStream r8 = r5.f27603in     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            int r1 = 8 - r7
            int r8 = r8.read(r6, r7, r1)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            if (r8 <= 0) goto L_0x009f
            int r7 = r7 + r8
            goto L_0x008f
        L_0x009f:
            com.jcraft.jsch.JSchException r6 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r7 = "ProxySOCKS4: stream is closed"
            r6.<init>(r7)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            throw r6     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x00a7:
            byte r7 = r6[r2]     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            if (r7 != 0) goto L_0x00d0
            byte r7 = r6[r9]     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8 = 90
            if (r7 != r8) goto L_0x00b2
            return
        L_0x00b2:
            java.net.Socket r7 = r5.socket     // Catch:{ Exception -> 0x00b7 }
            r7.close()     // Catch:{ Exception -> 0x00b7 }
        L_0x00b7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7.<init>()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r8 = "ProxySOCKS4: server returns CD "
            r7.append(r8)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            byte r6 = r6[r9]     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7.append(r6)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r6 = r7.toString()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            com.jcraft.jsch.JSchException r7 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7.<init>(r6)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            throw r7     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x00d0:
            com.jcraft.jsch.JSchException r7 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.<init>()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r9 = "ProxySOCKS4: server returns VN "
            r8.append(r9)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            byte r6 = r6[r2]     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.append(r6)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r6 = r8.toString()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7.<init>(r6)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            throw r7     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x00e9:
            r6 = move-exception
            com.jcraft.jsch.JSchException r7 = new com.jcraft.jsch.JSchException     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.<init>()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.append(r0)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r9 = r6.toString()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r8.append(r9)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            java.lang.String r8 = r8.toString()     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            r7.<init>(r8, r6)     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
            throw r7     // Catch:{ RuntimeException -> 0x0124, Exception -> 0x0103 }
        L_0x0103:
            r6 = move-exception
            java.net.Socket r7 = r5.socket     // Catch:{ Exception -> 0x010b }
            if (r7 == 0) goto L_0x010b
            r7.close()     // Catch:{ Exception -> 0x010b }
        L_0x010b:
            com.jcraft.jsch.JSchException r7 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r0)
            java.lang.String r6 = r6.toString()
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r7.<init>(r6)
            throw r7
        L_0x0124:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ProxySOCKS4.connect(com.jcraft.jsch.SocketFactory, java.lang.String, int, int):void");
    }

    public InputStream getInputStream() {
        return this.f27603in;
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
