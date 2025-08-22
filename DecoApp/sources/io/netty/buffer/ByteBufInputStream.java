package io.netty.buffer;

import io.netty.util.internal.ObjectUtil;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.z0;
import org.xbill.DNS.TTL;

public class ByteBufInputStream extends InputStream implements DataInput {
    private final ByteBuf buffer;
    private boolean closed;
    private final int endIndex;
    private StringBuilder lineBuf;
    private final boolean releaseOnClose;
    private final int startIndex;

    public ByteBufInputStream(ByteBuf byteBuf) {
        this(byteBuf, byteBuf.readableBytes());
    }

    public ByteBufInputStream(ByteBuf byteBuf, int i10) {
        this(byteBuf, i10, false);
    }

    public ByteBufInputStream(ByteBuf byteBuf, int i10, boolean z10) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        if (i10 < 0) {
            if (z10) {
                byteBuf.release();
            }
            ObjectUtil.checkPositiveOrZero(i10, "length");
        }
        if (i10 > byteBuf.readableBytes()) {
            if (z10) {
                byteBuf.release();
            }
            throw new IndexOutOfBoundsException("Too many bytes to be read - Needs " + i10 + ", maximum is " + byteBuf.readableBytes());
        }
        this.releaseOnClose = z10;
        this.buffer = byteBuf;
        int readerIndex = byteBuf.readerIndex();
        this.startIndex = readerIndex;
        this.endIndex = readerIndex + i10;
        byteBuf.markReaderIndex();
    }

    public ByteBufInputStream(ByteBuf byteBuf, boolean z10) {
        this(byteBuf, byteBuf.readableBytes(), z10);
    }

    private void checkAvailable(int i10) throws IOException {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("fieldSize cannot be a negative number");
        } else if (i10 > available()) {
            throw new EOFException("fieldSize is too long! Length is " + i10 + ", but maximum is " + available());
        }
    }

    public int available() throws IOException {
        return this.endIndex - this.buffer.readerIndex();
    }

    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.releaseOnClose && !this.closed) {
                this.closed = true;
                this.buffer.release();
            }
        }
    }

    public void mark(int i10) {
        this.buffer.markReaderIndex();
    }

    public boolean markSupported() {
        return true;
    }

    public int read() throws IOException {
        if (available() == 0) {
            return -1;
        }
        return this.buffer.readByte() & 255;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int available = available();
        if (available == 0) {
            return -1;
        }
        int min = Math.min(available, i11);
        this.buffer.readBytes(bArr, i10, min);
        return min;
    }

    public boolean readBoolean() throws IOException {
        checkAvailable(1);
        return read() != 0;
    }

    public byte readByte() throws IOException {
        if (available() != 0) {
            return this.buffer.readByte();
        }
        throw new EOFException();
    }

    public int readBytes() {
        return this.buffer.readerIndex() - this.startIndex;
    }

    public char readChar() throws IOException {
        return (char) readShort();
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    public void readFully(byte[] bArr) throws IOException {
        readFully(bArr, 0, bArr.length);
    }

    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        checkAvailable(i11);
        this.buffer.readBytes(bArr, i10, i11);
    }

    public int readInt() throws IOException {
        checkAvailable(4);
        return this.buffer.readInt();
    }

    public String readLine() throws IOException {
        int available = available();
        if (available == 0) {
            return null;
        }
        StringBuilder sb2 = this.lineBuf;
        if (sb2 != null) {
            sb2.setLength(0);
        }
        while (true) {
            short readUnsignedByte = this.buffer.readUnsignedByte();
            available--;
            if (readUnsignedByte == 10) {
                break;
            } else if (readUnsignedByte != 13) {
                if (this.lineBuf == null) {
                    this.lineBuf = new StringBuilder();
                }
                this.lineBuf.append((char) readUnsignedByte);
                if (available <= 0) {
                    break;
                }
            } else if (available > 0) {
                ByteBuf byteBuf = this.buffer;
                if (((char) byteBuf.getUnsignedByte(byteBuf.readerIndex())) == 10) {
                    this.buffer.skipBytes(1);
                }
            }
        }
        StringBuilder sb3 = this.lineBuf;
        return (sb3 == null || sb3.length() <= 0) ? "" : this.lineBuf.toString();
    }

    public long readLong() throws IOException {
        checkAvailable(8);
        return this.buffer.readLong();
    }

    public short readShort() throws IOException {
        checkAvailable(2);
        return this.buffer.readShort();
    }

    public String readUTF() throws IOException {
        return DataInputStream.readUTF(this);
    }

    public int readUnsignedByte() throws IOException {
        return readByte() & 255;
    }

    public int readUnsignedShort() throws IOException {
        return readShort() & z0.f92958d;
    }

    public void reset() throws IOException {
        this.buffer.resetReaderIndex();
    }

    public long skip(long j10) throws IOException {
        return (long) skipBytes(j10 > TTL.MAX_VALUE ? Integer.MAX_VALUE : (int) j10);
    }

    public int skipBytes(int i10) throws IOException {
        int min = Math.min(available(), i10);
        this.buffer.skipBytes(min);
        return min;
    }
}
