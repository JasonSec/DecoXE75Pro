package org.apache.commons.net.imap;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.g;

public class IMAP extends g {
    public static final int B = 143;
    protected static final String C = "ISO-8859-1";
    public static final b D = new a();
    private final char[] A = {'A', 'A', 'A', 'A'};

    /* renamed from: u  reason: collision with root package name */
    private IMAPState f95013u;

    /* renamed from: v  reason: collision with root package name */
    protected BufferedWriter f95014v;

    /* renamed from: w  reason: collision with root package name */
    protected BufferedReader f95015w;

    /* renamed from: x  reason: collision with root package name */
    private int f95016x;

    /* renamed from: y  reason: collision with root package name */
    private final List<String> f95017y;

    /* renamed from: z  reason: collision with root package name */
    private volatile b f95018z;

    public enum IMAPState {
        DISCONNECTED_STATE,
        NOT_AUTH_STATE,
        AUTH_STATE,
        LOGOUT_STATE
    }

    static class a implements b {
        a() {
        }

        public boolean a(IMAP imap) {
            return true;
        }
    }

    public interface b {
        boolean a(IMAP imap);
    }

    public IMAP() {
        N(143);
        this.f95013u = IMAPState.DISCONNECTED_STATE;
        this.f95015w = null;
        this.f95014v = null;
        this.f95017y = new ArrayList();
        m();
    }

    private void Z() throws IOException {
        a0(true);
    }

    private void a0(boolean z10) throws IOException {
        int i10;
        b bVar;
        this.f95017y.clear();
        String readLine = this.f95015w.readLine();
        if (readLine != null) {
            this.f95017y.add(readLine);
            if (z10) {
                while (a.g(readLine)) {
                    int h10 = a.h(readLine);
                    boolean z11 = h10 >= 0;
                    while (h10 >= 0) {
                        String readLine2 = this.f95015w.readLine();
                        if (readLine2 != null) {
                            this.f95017y.add(readLine2);
                            h10 -= readLine2.length() + 2;
                        } else {
                            throw new EOFException("Connection closed without indication.");
                        }
                    }
                    if (z11 && (bVar = this.f95018z) != null && bVar.a(this)) {
                        p(3, e0());
                        this.f95017y.clear();
                    }
                    readLine = this.f95015w.readLine();
                    if (readLine != null) {
                        this.f95017y.add(readLine);
                    } else {
                        throw new EOFException("Connection closed without indication.");
                    }
                }
                i10 = a.a(readLine);
            } else {
                i10 = a.c(readLine);
            }
            this.f95016x = i10;
            p(this.f95016x, e0());
            return;
        }
        throw new EOFException("Connection closed without indication.");
    }

    private int l0(String str, String str2, String str3) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(str2);
        if (str3 != null) {
            sb2.append(' ');
            sb2.append(str3);
        }
        sb2.append("\r\n");
        String sb3 = sb2.toString();
        this.f95014v.write(sb3);
        this.f95014v.flush();
        o(str2, sb3);
        Z();
        return this.f95016x;
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        super.b();
        this.f95015w = new org.apache.commons.net.io.a(new InputStreamReader(this.f95003h, "ISO-8859-1"));
        this.f95014v = new BufferedWriter(new OutputStreamWriter(this.f95004i, "ISO-8859-1"));
        int G = G();
        if (G <= 0) {
            V(this.f95007l);
        }
        a0(false);
        if (G <= 0) {
            V(G);
        }
        o0(IMAPState.NOT_AUTH_STATE);
    }

    public boolean b0(IMAPCommand iMAPCommand) throws IOException {
        return a.f(j0(iMAPCommand));
    }

    public boolean c0(IMAPCommand iMAPCommand, String str) throws IOException {
        return a.f(k0(iMAPCommand, str));
    }

    /* access modifiers changed from: protected */
    public String d0() {
        String str = new String(this.A);
        boolean z10 = true;
        int length = this.A.length - 1;
        while (z10 && length >= 0) {
            char[] cArr = this.A;
            char c10 = cArr[length];
            if (c10 == 'Z') {
                cArr[length] = 'A';
            } else {
                cArr[length] = (char) (c10 + 1);
                z10 = false;
            }
            length--;
        }
        return str;
    }

    public String e0() {
        StringBuilder sb2 = new StringBuilder(256);
        for (String append : this.f95017y) {
            sb2.append(append);
            sb2.append("\r\n");
        }
        return sb2.toString();
    }

    public String[] f0() {
        List<String> list = this.f95017y;
        return (String[]) list.toArray(new String[list.size()]);
    }

    public IMAPState g0() {
        return this.f95013u;
    }

    public int h0(String str) throws IOException {
        return i0(str, (String) null);
    }

    public int i0(String str, String str2) throws IOException {
        return l0(d0(), str, str2);
    }

    public int j0(IMAPCommand iMAPCommand) throws IOException {
        return k0(iMAPCommand, (String) null);
    }

    public int k0(IMAPCommand iMAPCommand, String str) throws IOException {
        return i0(iMAPCommand.getIMAPCommand(), str);
    }

    public int m0(String str) throws IOException {
        return l0((String) null, str, (String) null);
    }

    public void n() throws IOException {
        super.n();
        this.f95015w = null;
        this.f95014v = null;
        this.f95017y.clear();
        o0(IMAPState.DISCONNECTED_STATE);
    }

    public void n0(b bVar) {
        this.f95018z = bVar;
    }

    /* access modifiers changed from: protected */
    public void o0(IMAPState iMAPState) {
        this.f95013u = iMAPState;
    }

    /* access modifiers changed from: protected */
    public void p(int i10, String str) {
        if (s().getListenerCount() > 0) {
            s().fireReplyReceived(i10, e0());
        }
    }
}
