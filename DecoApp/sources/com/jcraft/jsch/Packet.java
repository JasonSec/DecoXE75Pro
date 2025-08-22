package com.jcraft.jsch;

public class Packet {
    private static Random random;
    byte[] ba4 = new byte[4];
    Buffer buffer;

    public Packet(Buffer buffer2) {
        this.buffer = buffer2;
    }

    static void setRandom(Random random2) {
        random = random2;
    }

    /* access modifiers changed from: package-private */
    public Buffer getBuffer() {
        return this.buffer;
    }

    /* access modifiers changed from: package-private */
    public void padding(int i10) {
        Buffer buffer2 = this.buffer;
        int i11 = buffer2.index;
        int i12 = (-i11) & (i10 - 1);
        if (i12 < i10) {
            i12 += i10;
        }
        int i13 = (i11 + i12) - 4;
        byte[] bArr = this.ba4;
        bArr[0] = (byte) (i13 >>> 24);
        bArr[1] = (byte) (i13 >>> 16);
        bArr[2] = (byte) (i13 >>> 8);
        bArr[3] = (byte) i13;
        System.arraycopy(bArr, 0, buffer2.buffer, 0, 4);
        this.buffer.buffer[4] = (byte) i12;
        synchronized (random) {
            Random random2 = random;
            Buffer buffer3 = this.buffer;
            random2.fill(buffer3.buffer, buffer3.index, i12);
        }
        this.buffer.skip(i12);
    }

    public void reset() {
        this.buffer.index = 5;
    }

    /* access modifiers changed from: package-private */
    public int shift(int i10, int i11, int i12) {
        int i13 = i10 + 5 + 9;
        int i14 = (-i13) & (i11 - 1);
        if (i14 < i11) {
            i14 += i11;
        }
        int i15 = i14 + i13 + i12 + 32;
        Buffer buffer2 = this.buffer;
        byte[] bArr = buffer2.buffer;
        int length = bArr.length;
        int i16 = buffer2.index;
        if (length < (((i15 + i16) - 5) - 9) - i10) {
            byte[] bArr2 = new byte[((((i16 + i15) - 5) - 9) - i10)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.buffer.buffer = bArr2;
        }
        Buffer buffer3 = this.buffer;
        byte[] bArr3 = buffer3.buffer;
        System.arraycopy(bArr3, i13, bArr3, i15, ((buffer3.index - 5) - 9) - i10);
        Buffer buffer4 = this.buffer;
        buffer4.index = 10;
        buffer4.putInt(i10);
        this.buffer.index = i13;
        return i15;
    }

    /* access modifiers changed from: package-private */
    public void unshift(byte b10, int i10, int i11, int i12) {
        byte[] bArr = this.buffer.buffer;
        System.arraycopy(bArr, i11, bArr, 14, i12);
        Buffer buffer2 = this.buffer;
        buffer2.buffer[5] = b10;
        buffer2.index = 6;
        buffer2.putInt(i10);
        this.buffer.putInt(i12);
        this.buffer.index = i12 + 5 + 9;
    }
}
