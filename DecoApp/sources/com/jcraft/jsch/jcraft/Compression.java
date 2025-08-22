package com.jcraft.jsch.jcraft;

import com.jcraft.jzlib.ZStream;
import java.io.PrintStream;

public class Compression implements com.jcraft.jsch.Compression {
    private static final int BUF_SIZE = 4096;
    private final int buffer_margin = 52;
    private byte[] inflated_buf;
    private ZStream stream = new ZStream();
    private byte[] tmpbuf = new byte[4096];
    private int type;

    public byte[] compress(byte[] bArr, int i10, int[] iArr) {
        this.stream.next_in = bArr;
        this.stream.next_in_index = i10;
        this.stream.avail_in = iArr[0] - i10;
        do {
            this.stream.next_out = this.tmpbuf;
            this.stream.next_out_index = 0;
            this.stream.avail_out = 4096;
            int deflate = this.stream.deflate(1);
            if (deflate != 0) {
                PrintStream printStream = System.err;
                printStream.println("compress: deflate returnd " + deflate);
            } else {
                int i11 = 4096 - this.stream.avail_out;
                int i12 = i10 + i11;
                int i13 = i12 + 52;
                if (bArr.length < i13) {
                    byte[] bArr2 = new byte[(i13 * 2)];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    bArr = bArr2;
                }
                System.arraycopy(this.tmpbuf, 0, bArr, i10, i11);
                i10 = i12;
            }
        } while (this.stream.avail_out == 0);
        iArr[0] = i10;
        return bArr;
    }

    public void init(int i10, int i11) {
        if (i10 == 1) {
            this.stream.deflateInit(i11);
            this.type = 1;
        } else if (i10 == 0) {
            this.stream.inflateInit();
            this.inflated_buf = new byte[4096];
            this.type = 0;
        }
    }

    public byte[] uncompress(byte[] bArr, int i10, int[] iArr) {
        this.stream.next_in = bArr;
        this.stream.next_in_index = i10;
        this.stream.avail_in = iArr[0];
        int i11 = 0;
        while (true) {
            this.stream.next_out = this.tmpbuf;
            this.stream.next_out_index = 0;
            this.stream.avail_out = 4096;
            int inflate = this.stream.inflate(1);
            if (inflate == -5) {
                if (i11 > bArr.length - i10) {
                    byte[] bArr2 = new byte[(i11 + i10)];
                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                    System.arraycopy(this.inflated_buf, 0, bArr2, i10, i11);
                    bArr = bArr2;
                } else {
                    System.arraycopy(this.inflated_buf, 0, bArr, i10, i11);
                }
                iArr[0] = i11;
                return bArr;
            } else if (inflate != 0) {
                System.err.println("uncompress: inflate returnd " + inflate);
                return null;
            } else {
                int i12 = i11 + 4096;
                if (this.inflated_buf.length < i12 - this.stream.avail_out) {
                    int length = this.inflated_buf.length * 2;
                    if (length < i12 - this.stream.avail_out) {
                        length = i12 - this.stream.avail_out;
                    }
                    byte[] bArr3 = new byte[length];
                    System.arraycopy(this.inflated_buf, 0, bArr3, 0, i11);
                    this.inflated_buf = bArr3;
                }
                System.arraycopy(this.tmpbuf, 0, this.inflated_buf, i11, 4096 - this.stream.avail_out);
                i11 += 4096 - this.stream.avail_out;
                iArr[0] = i11;
            }
        }
    }
}
