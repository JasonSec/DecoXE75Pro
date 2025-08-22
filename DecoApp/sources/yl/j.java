package yl;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import jcifs.pac.PACDecodingException;

public class j {

    /* renamed from: c  reason: collision with root package name */
    public static final int f98577c = -138;

    /* renamed from: d  reason: collision with root package name */
    public static final int f98578d = 15;

    /* renamed from: e  reason: collision with root package name */
    public static final int f98579e = 16;

    /* renamed from: f  reason: collision with root package name */
    public static final int f98580f = 23;

    /* renamed from: g  reason: collision with root package name */
    public static final int f98581g = 17;

    /* renamed from: h  reason: collision with root package name */
    public static final int f98582h = 18;

    /* renamed from: a  reason: collision with root package name */
    private int f98583a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f98584b;

    public j(byte[] bArr) throws PACDecodingException {
        try {
            e eVar = new e(new DataInputStream(new ByteArrayInputStream(bArr)));
            int i10 = eVar.i();
            this.f98583a = i10;
            if (i10 == -138) {
                this.f98584b = new byte[16];
            } else if (i10 == 15 || i10 == 16) {
                this.f98584b = new byte[12];
            } else {
                this.f98584b = new byte[eVar.b()];
            }
            eVar.f(this.f98584b);
        } catch (IOException e10) {
            throw new PACDecodingException("Malformed PAC signature", e10);
        }
    }

    public byte[] a() {
        return this.f98584b;
    }

    public int b() {
        return this.f98583a;
    }
}
