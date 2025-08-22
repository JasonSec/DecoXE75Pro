package androidx.camera.core.impl.utils;

import androidx.annotation.RequiresApi;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

@RequiresApi(21)
class c extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    final OutputStream f4397a;

    /* renamed from: b  reason: collision with root package name */
    private ByteOrder f4398b;

    c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f4397a = outputStream;
        this.f4398b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.f4398b = byteOrder;
    }

    public void c(int i10) throws IOException {
        this.f4397a.write(i10);
    }

    public void e(int i10) throws IOException {
        OutputStream outputStream;
        int i11;
        ByteOrder byteOrder = this.f4398b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f4397a.write((i10 >>> 0) & 255);
            this.f4397a.write((i10 >>> 8) & 255);
            this.f4397a.write((i10 >>> 16) & 255);
            outputStream = this.f4397a;
            i11 = i10 >>> 24;
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f4397a.write((i10 >>> 24) & 255);
            this.f4397a.write((i10 >>> 16) & 255);
            this.f4397a.write((i10 >>> 8) & 255);
            outputStream = this.f4397a;
            i11 = i10 >>> 0;
        } else {
            return;
        }
        outputStream.write(i11 & 255);
    }

    public void g(short s10) throws IOException {
        OutputStream outputStream;
        int i10;
        ByteOrder byteOrder = this.f4398b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f4397a.write((s10 >>> 0) & 255);
            outputStream = this.f4397a;
            i10 = s10 >>> 8;
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f4397a.write((s10 >>> 8) & 255);
            outputStream = this.f4397a;
            i10 = s10 >>> 0;
        } else {
            return;
        }
        outputStream.write(i10 & 255);
    }

    public void h(long j10) throws IOException {
        e((int) j10);
    }

    public void j(int i10) throws IOException {
        g((short) i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f4397a.write(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f4397a.write(bArr, i10, i11);
    }
}
