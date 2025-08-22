package org.apache.commons.net.smtp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.f;
import org.apache.commons.net.g;
import org.apache.commons.net.io.a;

public class b extends g {
    public static final int C = 25;
    private static final String D = "ISO-8859-1";
    private boolean A;
    private String B;

    /* renamed from: u  reason: collision with root package name */
    protected final String f95219u;

    /* renamed from: v  reason: collision with root package name */
    protected ProtocolCommandSupport f95220v;

    /* renamed from: w  reason: collision with root package name */
    BufferedReader f95221w;

    /* renamed from: x  reason: collision with root package name */
    BufferedWriter f95222x;

    /* renamed from: y  reason: collision with root package name */
    private int f95223y;

    /* renamed from: z  reason: collision with root package name */
    private final ArrayList<String> f95224z;

    public b() {
        this("ISO-8859-1");
    }

    public b(String str) {
        N(25);
        this.f95224z = new ArrayList<>();
        this.A = false;
        this.B = null;
        this.f95220v = new ProtocolCommandSupport(this);
        this.f95219u = str;
    }

    private void Z() throws IOException {
        this.A = true;
        this.f95224z.clear();
        String readLine = this.f95221w.readLine();
        if (readLine != null) {
            int length = readLine.length();
            if (length >= 3) {
                try {
                    this.f95223y = Integer.parseInt(readLine.substring(0, 3));
                    this.f95224z.add(readLine);
                    if (length > 3 && readLine.charAt(3) == '-') {
                        while (true) {
                            String readLine2 = this.f95221w.readLine();
                            if (readLine2 != null) {
                                this.f95224z.add(readLine2);
                                if (readLine2.length() >= 4 && readLine2.charAt(3) != '-' && Character.isDigit(readLine2.charAt(0))) {
                                    break;
                                }
                            } else {
                                throw new SMTPConnectionClosedException("Connection closed without indication.");
                            }
                        }
                    }
                    p(this.f95223y, g0());
                    if (this.f95223y == 421) {
                        throw new SMTPConnectionClosedException("SMTP response 421 received.  Server closed connection.");
                    }
                } catch (NumberFormatException unused) {
                    throw new MalformedServerReplyException("Could not parse response code.\nServer Reply: " + readLine);
                }
            } else {
                throw new MalformedServerReplyException("Truncated server reply: " + readLine);
            }
        } else {
            throw new SMTPConnectionClosedException("Connection closed without indication.");
        }
    }

    private int a0(int i10, String str, boolean z10) throws IOException {
        return b0(d.a(i10), str, z10);
    }

    private int b0(String str, String str2, boolean z10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (str2 != null) {
            if (z10) {
                sb2.append(' ');
            }
            sb2.append(str2);
        }
        sb2.append("\r\n");
        BufferedWriter bufferedWriter = this.f95222x;
        String sb3 = sb2.toString();
        bufferedWriter.write(sb3);
        this.f95222x.flush();
        o(str, sb3);
        Z();
        return this.f95223y;
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        super.b();
        this.f95221w = new a(new InputStreamReader(this.f95003h, this.f95219u));
        this.f95222x = new BufferedWriter(new OutputStreamWriter(this.f95004i, this.f95219u));
        Z();
    }

    public int c0() throws IOException {
        return t0(3);
    }

    public int d0(String str) throws IOException {
        return u0(9, str);
    }

    public int e0() throws IOException {
        Z();
        return this.f95223y;
    }

    public int f0() {
        return this.f95223y;
    }

    public String g0() {
        if (!this.A) {
            return this.B;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.f95224z.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            sb2.append("\r\n");
        }
        this.A = false;
        String sb3 = sb2.toString();
        this.B = sb3;
        return sb3;
    }

    public String[] h0() {
        ArrayList<String> arrayList = this.f95224z;
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public int i0(String str) throws IOException {
        return u0(0, str);
    }

    public int j0() throws IOException {
        return t0(10);
    }

    public int k0(String str) throws IOException {
        return u0(10, str);
    }

    public int l0(String str) throws IOException {
        return a0(1, str, false);
    }

    public int m0() throws IOException {
        return t0(11);
    }

    public void n() throws IOException {
        super.n();
        this.f95221w = null;
        this.f95222x = null;
        this.B = null;
        this.f95224z.clear();
        this.A = false;
    }

    public int n0() throws IOException {
        return t0(13);
    }

    public int o0(String str) throws IOException {
        return a0(2, str, false);
    }

    public void p0(f fVar) {
        K(fVar);
    }

    public int q0() throws IOException {
        return t0(7);
    }

    public int r0(String str) throws IOException {
        return u0(6, str);
    }

    /* access modifiers changed from: protected */
    public ProtocolCommandSupport s() {
        return this.f95220v;
    }

    public int s0(String str) throws IOException {
        return u0(4, str);
    }

    public int t0(int i10) throws IOException {
        return u0(i10, (String) null);
    }

    public int u0(int i10, String str) throws IOException {
        return w0(d.a(i10), str);
    }

    public int v0(String str) throws IOException {
        return w0(str, (String) null);
    }

    public int w0(String str, String str2) throws IOException {
        return b0(str, str2, true);
    }

    public int x0(String str) throws IOException {
        return u0(5, str);
    }

    public int y0() throws IOException {
        return t0(12);
    }

    public int z0(String str) throws IOException {
        return u0(8, str);
    }
}
