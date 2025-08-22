package org.apache.commons.net.telnet;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class e extends d {
    private InputStream V = null;
    private OutputStream W = null;
    protected boolean X = true;
    private g Y;

    public e() {
        super("VT100");
    }

    public e(String str) {
        super(str);
    }

    public void N0(k kVar) throws InvalidTelnetOptionException, IOException {
        super.N0(kVar);
    }

    public void O0(int i10) throws InvalidTelnetOptionException, IOException {
        super.O0(i10);
    }

    public void P0(i iVar) {
        super.P0(iVar);
    }

    public void Q0() {
        super.Q0();
    }

    /* access modifiers changed from: package-private */
    public void R0() throws IOException {
        try {
            this.f95004i.close();
        } finally {
            this.f95004i = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void S0() throws IOException {
        this.f95004i.flush();
    }

    public InputStream T0() {
        return this.V;
    }

    public boolean U0(int i10) {
        return K0(i10) && n0(i10);
    }

    public OutputStream V0() {
        return this.W;
    }

    public boolean W0() {
        return this.X;
    }

    public boolean X0(int i10) {
        return I0(i10) && l0(i10);
    }

    /* access modifiers changed from: package-private */
    public void Y0() {
        g gVar;
        synchronized (this) {
            gVar = this.Y;
        }
        if (gVar != null) {
            gVar.a();
        }
    }

    public synchronized void Z0(g gVar) {
        this.Y = gVar;
    }

    public void a1(OutputStream outputStream) {
        super.g0(outputStream);
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        super.b();
        h hVar = new h(this.f95003h, this, this.X);
        if (this.X) {
            hVar.e();
        }
        this.V = new BufferedInputStream(hVar);
        this.W = new l(this);
    }

    public boolean b1(long j10) throws IOException, IllegalArgumentException, InterruptedException {
        return p0(j10);
    }

    public void c1(byte b10) throws IOException, IllegalArgumentException {
        r0(b10);
    }

    public void d1(int[] iArr) throws IOException, IllegalArgumentException {
        if (iArr.length >= 1) {
            u0(iArr);
            return;
        }
        throw new IllegalArgumentException("zero length message");
    }

    public void e1(boolean z10) {
        this.X = z10;
    }

    public void f1() {
        super.M0();
    }

    public synchronized void g1() {
        this.Y = null;
    }

    public void n() throws IOException {
        try {
            InputStream inputStream = this.V;
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream = this.W;
            if (outputStream != null) {
                outputStream.close();
            }
        } finally {
            this.W = null;
            this.V = null;
            super.n();
        }
    }
}
