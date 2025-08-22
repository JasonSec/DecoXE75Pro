package org.apache.commons.net.bsd;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.commons.net.g;
import org.apache.commons.net.io.h;

public class b extends g {

    /* renamed from: w  reason: collision with root package name */
    protected static final char f94745w = '\u0000';

    /* renamed from: x  reason: collision with root package name */
    public static final int f94746x = 512;

    /* renamed from: u  reason: collision with root package name */
    private boolean f94747u;

    /* renamed from: v  reason: collision with root package name */
    protected InputStream f94748v = null;

    public b() {
        N(512);
    }

    /* access modifiers changed from: package-private */
    public InputStream Z() throws IOException {
        ServerSocket createServerSocket = this.f95006k.createServerSocket(0, 1, x());
        this.f95004i.write(Integer.toString(createServerSocket.getLocalPort()).getBytes("UTF-8"));
        this.f95004i.write(0);
        this.f95004i.flush();
        Socket accept = createServerSocket.accept();
        createServerSocket.close();
        if (!this.f94747u || Y(accept)) {
            return new h(accept, accept.getInputStream());
        }
        accept.close();
        throw new IOException("Security violation: unexpected connection attempt by " + accept.getInetAddress().getHostAddress());
    }

    public InputStream a0() {
        return this.f94748v;
    }

    public InputStream b0() {
        return this.f95003h;
    }

    public OutputStream c0() {
        return this.f95004i;
    }

    public final boolean d0() {
        return this.f94747u;
    }

    public void e0(String str, String str2, String str3) throws IOException {
        f0(str, str2, str3, false);
    }

    public void f0(String str, String str2, String str3, boolean z10) throws IOException {
        if (z10) {
            this.f94748v = Z();
        } else {
            this.f95004i.write(0);
        }
        this.f95004i.write(str.getBytes(q()));
        this.f95004i.write(0);
        this.f95004i.write(str2.getBytes(q()));
        this.f95004i.write(0);
        this.f95004i.write(str3.getBytes(q()));
        this.f95004i.write(0);
        this.f95004i.flush();
        int read = this.f95003h.read();
        if (read > 0) {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int read2 = this.f95003h.read();
                if (read2 != -1 && read2 != 10) {
                    sb2.append((char) read2);
                }
            }
            throw new IOException(sb2.toString());
        } else if (read < 0) {
            throw new IOException("Server closed connection.");
        }
    }

    public final void g0(boolean z10) {
        this.f94747u = z10;
    }

    public void n() throws IOException {
        InputStream inputStream = this.f94748v;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f94748v = null;
        super.n();
    }
}
