package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet6Address;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import org.apache.commons.net.util.a;

public class j extends c {
    private static final byte[] Q0 = {13, 10};
    private final String K0;
    private final int L0;
    private final String M0;
    private final String N0;
    private final a O0;
    private String P0;

    public j(String str, int i10) {
        this(str, i10, (String) null, (String) null);
    }

    public j(String str, int i10, String str2, String str3) {
        this.O0 = new a();
        this.K0 = str;
        this.L0 = i10;
        this.M0 = str2;
        this.N0 = str3;
        this.P0 = null;
    }

    private BufferedReader Y3(String str, int i10, InputStream inputStream, OutputStream outputStream) throws IOException, UnsupportedEncodingException {
        String str2 = "CONNECT " + str + ":" + i10 + " HTTP/1.1";
        this.P0 = str;
        outputStream.write(str2.getBytes("UTF-8"));
        byte[] bArr = Q0;
        outputStream.write(bArr);
        outputStream.write(("Host: " + str + ":" + i10).getBytes("UTF-8"));
        outputStream.write(bArr);
        if (!(this.M0 == null || this.N0 == null)) {
            String str3 = this.M0 + ":" + this.N0;
            outputStream.write(("Proxy-Authorization: Basic " + this.O0.v(str3.getBytes("UTF-8"))).getBytes("UTF-8"));
        }
        outputStream.write(bArr);
        ArrayList<String> arrayList = new ArrayList<>();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, q()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null && readLine.length() > 0) {
                arrayList.add(readLine);
            }
        }
        if (arrayList.size() != 0) {
            String str4 = (String) arrayList.get(0);
            if (!str4.startsWith("HTTP/") || str4.length() < 12) {
                throw new IOException("Invalid response from proxy: " + str4);
            } else if ("200".equals(str4.substring(9, 12))) {
                return bufferedReader;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTPTunnelConnector: connection failed\r\n");
                sb2.append("Response received from the proxy:\r\n");
                for (String append : arrayList) {
                    sb2.append(append);
                    sb2.append("\r\n");
                }
                throw new IOException(sb2.toString());
            }
        } else {
            throw new IOException("No response from proxy");
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Socket B1(int i10, String str) throws IOException {
        return super.B1(i10, str);
    }

    /* access modifiers changed from: protected */
    public Socket C1(String str, String str2) throws IOException {
        String str3;
        if (k2() == 2) {
            boolean z10 = B() instanceof Inet6Address;
            if ((L2() || z10) && r0() == 229) {
                E1(this.f94758v.get(0));
                str3 = this.P0;
            } else if (z10 || Q0() != 227) {
                return null;
            } else {
                F1(this.f94758v.get(0));
                str3 = r2();
            }
            Socket createSocket = this.f95005j.createSocket(this.K0, this.L0);
            Y3(str3, t2(), createSocket.getInputStream(), createSocket.getOutputStream());
            if (w2() > 0 && !n3(w2())) {
                createSocket.close();
                return null;
            } else if (l.e(d1(str, str2))) {
                return createSocket;
            } else {
                createSocket.close();
                return null;
            }
        } else {
            throw new IllegalStateException("Only passive connection mode supported");
        }
    }

    public void h(String str, int i10) throws SocketException, IOException {
        Socket createSocket = this.f95005j.createSocket(this.K0, this.L0);
        this.f95000e = createSocket;
        this.f95003h = createSocket.getInputStream();
        OutputStream outputStream = this.f95000e.getOutputStream();
        this.f95004i = outputStream;
        try {
            super.h0(Y3(str, i10, this.f95003h, outputStream));
        } catch (Exception e10) {
            IOException iOException = new IOException("Could not connect to " + str + " using port " + i10);
            iOException.initCause(e10);
            throw iOException;
        }
    }
}
