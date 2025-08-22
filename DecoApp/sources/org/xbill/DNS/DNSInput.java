package org.xbill.DNS;

import java.nio.ByteBuffer;
import kotlin.z0;

public class DNSInput {
    private ByteBuffer byteBuffer;
    private int saved_end = -1;
    private int saved_pos = -1;

    public DNSInput(ByteBuffer byteBuffer2) {
        this.byteBuffer = byteBuffer2;
    }

    public DNSInput(byte[] bArr) {
        this.byteBuffer = ByteBuffer.wrap(bArr);
    }

    private void require(int i10) throws WireParseException {
        if (i10 > remaining()) {
            throw new WireParseException("end of input");
        }
    }

    public void clearActive() {
        ByteBuffer byteBuffer2 = this.byteBuffer;
        byteBuffer2.limit(byteBuffer2.capacity());
    }

    public int current() {
        return this.byteBuffer.position();
    }

    public void jump(int i10) {
        if (i10 < this.byteBuffer.capacity()) {
            this.byteBuffer.position(i10);
            ByteBuffer byteBuffer2 = this.byteBuffer;
            byteBuffer2.limit(byteBuffer2.capacity());
            return;
        }
        throw new IllegalArgumentException("cannot jump past end of input");
    }

    public void readByteArray(byte[] bArr, int i10, int i11) throws WireParseException {
        require(i11);
        this.byteBuffer.get(bArr, i10, i11);
    }

    public byte[] readByteArray() {
        int remaining = remaining();
        byte[] bArr = new byte[remaining];
        this.byteBuffer.get(bArr, 0, remaining);
        return bArr;
    }

    public byte[] readByteArray(int i10) throws WireParseException {
        require(i10);
        byte[] bArr = new byte[i10];
        this.byteBuffer.get(bArr, 0, i10);
        return bArr;
    }

    public byte[] readCountedString() throws WireParseException {
        return readByteArray(readU8());
    }

    public int readU16() throws WireParseException {
        require(2);
        return this.byteBuffer.getShort() & z0.f92958d;
    }

    public long readU32() throws WireParseException {
        require(4);
        return ((long) this.byteBuffer.getInt()) & 4294967295L;
    }

    public int readU8() throws WireParseException {
        require(1);
        return this.byteBuffer.get() & 255;
    }

    public int remaining() {
        return this.byteBuffer.remaining();
    }

    public void restore() {
        int i10 = this.saved_pos;
        if (i10 >= 0) {
            this.byteBuffer.position(i10);
            this.byteBuffer.limit(this.saved_end);
            this.saved_pos = -1;
            this.saved_end = -1;
            return;
        }
        throw new IllegalStateException("no previous state");
    }

    public void restoreActive(int i10) {
        if (i10 <= this.byteBuffer.capacity()) {
            ByteBuffer byteBuffer2 = this.byteBuffer;
            byteBuffer2.limit(byteBuffer2.position());
            return;
        }
        throw new IllegalArgumentException("cannot set active region past end of input");
    }

    public void save() {
        this.saved_pos = this.byteBuffer.position();
        this.saved_end = this.byteBuffer.limit();
    }

    public int saveActive() {
        return this.byteBuffer.limit();
    }

    public void setActive(int i10) {
        if (i10 <= this.byteBuffer.capacity() - this.byteBuffer.position()) {
            ByteBuffer byteBuffer2 = this.byteBuffer;
            byteBuffer2.limit(byteBuffer2.position() + i10);
            return;
        }
        throw new IllegalArgumentException("cannot set active region past end of input");
    }
}
