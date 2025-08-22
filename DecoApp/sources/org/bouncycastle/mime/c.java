package org.bouncycastle.mime;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.mime.smime.d;

public class c extends FilterOutputStream {

    /* renamed from: c  reason: collision with root package name */
    protected static byte[] f100436c;

    /* renamed from: a  reason: collision with root package name */
    protected int f100437a = -1;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f100438b;

    static {
        byte[] bArr = new byte[2];
        f100436c = bArr;
        bArr[0] = 13;
        bArr[1] = 10;
    }

    public c(d dVar, e eVar, OutputStream outputStream) {
        super(outputStream);
        this.f100438b = eVar.k() != null ? eVar.k() != null && !eVar.k().equals(HttpHeaders.Values.BINARY) : dVar.a().equals("7bit");
    }

    public void a() throws IOException {
        this.out.write(f100436c);
    }

    public void write(int i10) throws IOException {
        if (this.f100438b) {
            if (i10 == 13) {
                this.out.write(f100436c);
            } else if (i10 == 10) {
                if (this.f100437a != 13) {
                    this.out.write(f100436c);
                }
            }
            this.f100437a = i10;
        }
        this.out.write(i10);
        this.f100437a = i10;
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        for (int i12 = i10; i12 != i10 + i11; i12++) {
            write((int) bArr[i12]);
        }
    }
}
