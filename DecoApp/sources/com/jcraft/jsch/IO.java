package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;

public class IO {

    /* renamed from: in  reason: collision with root package name */
    InputStream f27601in;
    private boolean in_dontclose = false;
    OutputStream out;
    private boolean out_dontclose = false;
    OutputStream out_ext;
    private boolean out_ext_dontclose = false;

    public void close() {
        try {
            InputStream inputStream = this.f27601in;
            if (inputStream != null && !this.in_dontclose) {
                inputStream.close();
            }
            this.f27601in = null;
        } catch (Exception unused) {
        }
        out_close();
        try {
            OutputStream outputStream = this.out_ext;
            if (outputStream != null && !this.out_ext_dontclose) {
                outputStream.close();
            }
            this.out_ext = null;
        } catch (Exception unused2) {
        }
    }

    /* access modifiers changed from: package-private */
    public int getByte() throws IOException {
        return this.f27601in.read();
    }

    /* access modifiers changed from: package-private */
    public void getByte(byte[] bArr) throws IOException {
        getByte(bArr, 0, bArr.length);
    }

    /* access modifiers changed from: package-private */
    public void getByte(byte[] bArr, int i10, int i11) throws IOException {
        do {
            int read = this.f27601in.read(bArr, i10, i11);
            if (read >= 0) {
                i10 += read;
                i11 -= read;
            } else {
                throw new IOException("End of IO Stream Read");
            }
        } while (i11 > 0);
    }

    /* access modifiers changed from: package-private */
    public void out_close() {
        try {
            OutputStream outputStream = this.out;
            if (outputStream != null && !this.out_dontclose) {
                outputStream.close();
            }
            this.out = null;
        } catch (Exception unused) {
        }
    }

    public void put(Packet packet) throws IOException, SocketException {
        OutputStream outputStream = this.out;
        Buffer buffer = packet.buffer;
        outputStream.write(buffer.buffer, 0, buffer.index);
        this.out.flush();
    }

    /* access modifiers changed from: package-private */
    public void put(byte[] bArr, int i10, int i11) throws IOException {
        this.out.write(bArr, i10, i11);
        this.out.flush();
    }

    /* access modifiers changed from: package-private */
    public void put_ext(byte[] bArr, int i10, int i11) throws IOException {
        this.out_ext.write(bArr, i10, i11);
        this.out_ext.flush();
    }

    /* access modifiers changed from: package-private */
    public void setExtOutputStream(OutputStream outputStream) {
        this.out_ext = outputStream;
    }

    /* access modifiers changed from: package-private */
    public void setExtOutputStream(OutputStream outputStream, boolean z10) {
        this.out_ext_dontclose = z10;
        setExtOutputStream(outputStream);
    }

    /* access modifiers changed from: package-private */
    public void setInputStream(InputStream inputStream) {
        this.f27601in = inputStream;
    }

    /* access modifiers changed from: package-private */
    public void setInputStream(InputStream inputStream, boolean z10) {
        this.in_dontclose = z10;
        setInputStream(inputStream);
    }

    /* access modifiers changed from: package-private */
    public void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    /* access modifiers changed from: package-private */
    public void setOutputStream(OutputStream outputStream, boolean z10) {
        this.out_dontclose = z10;
        setOutputStream(outputStream);
    }
}
