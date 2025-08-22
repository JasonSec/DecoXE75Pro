package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Vector;

class PortWatcher implements Runnable {
    private static InetAddress anyLocalAddress;
    private static Vector pool = new Vector();
    InetAddress boundaddress;
    int connectTimeout = 0;
    String host;
    int lport;
    int rport;
    Session session;
    ServerSocket ss;
    Runnable thread;

    static {
        anyLocalAddress = null;
        try {
            anyLocalAddress = InetAddress.getByName("0.0.0.0");
        } catch (UnknownHostException unused) {
        }
    }

    PortWatcher(Session session2, String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory) throws JSchException {
        int localPort;
        this.session = session2;
        this.lport = i10;
        this.host = str2;
        this.rport = i11;
        try {
            InetAddress byName = InetAddress.getByName(str);
            this.boundaddress = byName;
            ServerSocket serverSocket = serverSocketFactory == null ? new ServerSocket(i10, 0, this.boundaddress) : serverSocketFactory.createServerSocket(i10, 0, byName);
            this.ss = serverSocket;
            if (i10 == 0 && (localPort = serverSocket.getLocalPort()) != -1) {
                this.lport = localPort;
            }
        } catch (Exception e10) {
            throw new JSchException("PortForwardingL: local port " + str + ":" + i10 + " cannot be bound.", e10);
        }
    }

    static PortWatcher addPort(Session session2, String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory) throws JSchException {
        String normalize = normalize(str);
        if (getPort(session2, normalize, i10) == null) {
            PortWatcher portWatcher = new PortWatcher(session2, normalize, i10, str2, i11, serverSocketFactory);
            pool.addElement(portWatcher);
            return portWatcher;
        }
        throw new JSchException("PortForwardingL: local port " + normalize + ":" + i10 + " is already registered.");
    }

    static void delPort(Session session2) {
        synchronized (pool) {
            PortWatcher[] portWatcherArr = new PortWatcher[pool.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < pool.size(); i11++) {
                PortWatcher portWatcher = (PortWatcher) pool.elementAt(i11);
                if (portWatcher.session == session2) {
                    portWatcher.delete();
                    portWatcherArr[i10] = portWatcher;
                    i10++;
                }
            }
            for (int i12 = 0; i12 < i10; i12++) {
                pool.removeElement(portWatcherArr[i12]);
            }
        }
    }

    static void delPort(Session session2, String str, int i10) throws JSchException {
        String normalize = normalize(str);
        PortWatcher port = getPort(session2, normalize, i10);
        if (port != null) {
            port.delete();
            pool.removeElement(port);
            return;
        }
        throw new JSchException("PortForwardingL: local port " + normalize + ":" + i10 + " is not registered.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.jcraft.jsch.PortWatcher getPort(com.jcraft.jsch.Session r5, java.lang.String r6, int r7) throws com.jcraft.jsch.JSchException {
        /*
            java.net.InetAddress r6 = java.net.InetAddress.getByName(r6)     // Catch:{ UnknownHostException -> 0x003f }
            java.util.Vector r0 = pool
            monitor-enter(r0)
            r1 = 0
        L_0x0008:
            java.util.Vector r2 = pool     // Catch:{ all -> 0x003c }
            int r2 = r2.size()     // Catch:{ all -> 0x003c }
            if (r1 >= r2) goto L_0x0039
            java.util.Vector r2 = pool     // Catch:{ all -> 0x003c }
            java.lang.Object r2 = r2.elementAt(r1)     // Catch:{ all -> 0x003c }
            com.jcraft.jsch.PortWatcher r2 = (com.jcraft.jsch.PortWatcher) r2     // Catch:{ all -> 0x003c }
            com.jcraft.jsch.Session r3 = r2.session     // Catch:{ all -> 0x003c }
            if (r3 != r5) goto L_0x0036
            int r3 = r2.lport     // Catch:{ all -> 0x003c }
            if (r3 != r7) goto L_0x0036
            java.net.InetAddress r3 = anyLocalAddress     // Catch:{ all -> 0x003c }
            if (r3 == 0) goto L_0x002c
            java.net.InetAddress r4 = r2.boundaddress     // Catch:{ all -> 0x003c }
            boolean r3 = r4.equals(r3)     // Catch:{ all -> 0x003c }
            if (r3 != 0) goto L_0x0034
        L_0x002c:
            java.net.InetAddress r3 = r2.boundaddress     // Catch:{ all -> 0x003c }
            boolean r3 = r3.equals(r6)     // Catch:{ all -> 0x003c }
            if (r3 == 0) goto L_0x0036
        L_0x0034:
            monitor-exit(r0)     // Catch:{ all -> 0x003c }
            return r2
        L_0x0036:
            int r1 = r1 + 1
            goto L_0x0008
        L_0x0039:
            monitor-exit(r0)     // Catch:{ all -> 0x003c }
            r5 = 0
            return r5
        L_0x003c:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x003c }
            throw r5
        L_0x003f:
            r5 = move-exception
            com.jcraft.jsch.JSchException r7 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PortForwardingL: invalid address "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = " specified."
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.PortWatcher.getPort(com.jcraft.jsch.Session, java.lang.String, int):com.jcraft.jsch.PortWatcher");
    }

    static String[] getPortForwarding(Session session2) {
        int i10;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i11 = 0; i11 < pool.size(); i11++) {
                PortWatcher portWatcher = (PortWatcher) pool.elementAt(i11);
                if (portWatcher.session == session2) {
                    vector.addElement(portWatcher.lport + ":" + portWatcher.host + ":" + portWatcher.rport);
                }
            }
        }
        String[] strArr = new String[vector.size()];
        for (i10 = 0; i10 < vector.size(); i10++) {
            strArr[i10] = (String) vector.elementAt(i10);
        }
        return strArr;
    }

    private static String normalize(String str) {
        return str != null ? (str.length() == 0 || str.equals("*")) ? "0.0.0.0" : str.equals("localhost") ? "127.0.0.1" : str : str;
    }

    /* access modifiers changed from: package-private */
    public void delete() {
        this.thread = null;
        try {
            ServerSocket serverSocket = this.ss;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.ss = null;
        } catch (Exception unused) {
        }
    }

    public void run() {
        this.thread = this;
        while (this.thread != null) {
            try {
                Socket accept = this.ss.accept();
                accept.setTcpNoDelay(true);
                InputStream inputStream = accept.getInputStream();
                OutputStream outputStream = accept.getOutputStream();
                ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
                channelDirectTCPIP.init();
                channelDirectTCPIP.setInputStream(inputStream);
                channelDirectTCPIP.setOutputStream(outputStream);
                this.session.addChannel(channelDirectTCPIP);
                channelDirectTCPIP.setHost(this.host);
                channelDirectTCPIP.setPort(this.rport);
                channelDirectTCPIP.setOrgIPAddress(accept.getInetAddress().getHostAddress());
                channelDirectTCPIP.setOrgPort(accept.getPort());
                channelDirectTCPIP.connect(this.connectTimeout);
            } catch (Exception unused) {
            }
        }
        delete();
    }

    /* access modifiers changed from: package-private */
    public void setConnectTimeout(int i10) {
        this.connectTimeout = i10;
    }
}
