package org.apache.commons.net.pop3;

import com.alibaba.android.arouter.utils.b;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.f;
import org.apache.commons.net.g;

public class a extends g {
    public static final int B = 110;
    public static final int C = -1;
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    static final String G = "+OK";
    static final String H = "+ ";
    static final String I = "-ERR";
    static final String J = "ISO-8859-1";
    protected ProtocolCommandSupport A = new ProtocolCommandSupport(this);

    /* renamed from: u  reason: collision with root package name */
    private int f95189u = -1;

    /* renamed from: v  reason: collision with root package name */
    BufferedWriter f95190v = null;

    /* renamed from: w  reason: collision with root package name */
    BufferedReader f95191w = null;

    /* renamed from: x  reason: collision with root package name */
    int f95192x;

    /* renamed from: y  reason: collision with root package name */
    String f95193y;

    /* renamed from: z  reason: collision with root package name */
    List<String> f95194z = new ArrayList();

    public a() {
        N(110);
    }

    private void Z() throws IOException {
        int i10;
        this.f95194z.clear();
        String readLine = this.f95191w.readLine();
        if (readLine != null) {
            if (readLine.startsWith(G)) {
                i10 = 0;
            } else if (readLine.startsWith(I)) {
                i10 = 1;
            } else if (readLine.startsWith(H)) {
                i10 = 2;
            } else {
                throw new MalformedServerReplyException("Received invalid POP3 protocol response from server." + readLine);
            }
            this.f95192x = i10;
            this.f95194z.add(readLine);
            this.f95193y = readLine;
            p(this.f95192x, b0());
            return;
        }
        throw new EOFException("Connection closed without indication.");
    }

    public void a0() throws IOException {
        String readLine;
        do {
            readLine = this.f95191w.readLine();
            if (readLine != null) {
                this.f95194z.add(readLine);
            } else {
                return;
            }
        } while (!readLine.equals(b.f17338h));
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        super.b();
        this.f95191w = new org.apache.commons.net.io.a(new InputStreamReader(this.f95003h, "ISO-8859-1"));
        this.f95190v = new BufferedWriter(new OutputStreamWriter(this.f95004i, "ISO-8859-1"));
        Z();
        j0(0);
    }

    public String b0() {
        StringBuilder sb2 = new StringBuilder(256);
        for (String append : this.f95194z) {
            sb2.append(append);
            sb2.append("\r\n");
        }
        return sb2.toString();
    }

    public String[] c0() {
        List<String> list = this.f95194z;
        return (String[]) list.toArray(new String[list.size()]);
    }

    public int d0() {
        return this.f95189u;
    }

    public void e0(f fVar) {
        K(fVar);
    }

    public int f0(int i10) throws IOException {
        return i0(c.f95210p[i10], (String) null);
    }

    public int g0(int i10, String str) throws IOException {
        return i0(c.f95210p[i10], str);
    }

    public int h0(String str) throws IOException {
        return i0(str, (String) null);
    }

    public int i0(String str, String str2) throws IOException {
        if (this.f95190v != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (str2 != null) {
                sb2.append(' ');
                sb2.append(str2);
            }
            sb2.append("\r\n");
            String sb3 = sb2.toString();
            this.f95190v.write(sb3);
            this.f95190v.flush();
            o(str, sb3);
            Z();
            return this.f95192x;
        }
        throw new IllegalStateException("Socket is not connected");
    }

    public void j0(int i10) {
        this.f95189u = i10;
    }

    public void n() throws IOException {
        super.n();
        this.f95191w = null;
        this.f95190v = null;
        this.f95193y = null;
        this.f95194z.clear();
        j0(-1);
    }

    /* access modifiers changed from: protected */
    public ProtocolCommandSupport s() {
        return this.A;
    }
}
