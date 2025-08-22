package io.netty.buffer;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class ByteBufOutputStream extends OutputStream implements DataOutput {
    private final ByteBuf buffer;
    private boolean closed;
    private final boolean releaseOnClose;
    private final int startIndex;
    private DataOutputStream utf8out;

    public ByteBufOutputStream(ByteBuf byteBuf) {
        this(byteBuf, false);
    }

    public ByteBufOutputStream(ByteBuf byteBuf, boolean z10) {
        this.releaseOnClose = z10;
        this.buffer = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "buffer");
        this.startIndex = byteBuf.writerIndex();
    }

    public ByteBuf buffer() {
        return this.buffer;
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            try {
                super.close();
                DataOutputStream dataOutputStream = this.utf8out;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (this.releaseOnClose) {
                    this.buffer.release();
                }
            } catch (Throwable th2) {
                if (this.utf8out != null) {
                    this.utf8out.close();
                }
                if (this.releaseOnClose) {
                    this.buffer.release();
                }
                throw th2;
            }
        }
    }

    public void write(int i10) throws IOException {
        this.buffer.writeByte(i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.buffer.writeBytes(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 != 0) {
            this.buffer.writeBytes(bArr, i10, i11);
        }
    }

    public void writeBoolean(boolean z10) throws IOException {
        this.buffer.writeBoolean(z10);
    }

    public void writeByte(int i10) throws IOException {
        this.buffer.writeByte(i10);
    }

    public void writeBytes(String str) throws IOException {
        this.buffer.writeCharSequence(str, CharsetUtil.US_ASCII);
    }

    public void writeChar(int i10) throws IOException {
        this.buffer.writeChar(i10);
    }

    public void writeChars(String str) throws IOException {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            this.buffer.writeChar(str.charAt(i10));
        }
    }

    public void writeDouble(double d10) throws IOException {
        this.buffer.writeDouble(d10);
    }

    public void writeFloat(float f10) throws IOException {
        this.buffer.writeFloat(f10);
    }

    public void writeInt(int i10) throws IOException {
        this.buffer.writeInt(i10);
    }

    public void writeLong(long j10) throws IOException {
        this.buffer.writeLong(j10);
    }

    public void writeShort(int i10) throws IOException {
        this.buffer.writeShort((short) i10);
    }

    public void writeUTF(String str) throws IOException {
        DataOutputStream dataOutputStream = this.utf8out;
        if (dataOutputStream == null) {
            if (!this.closed) {
                dataOutputStream = new DataOutputStream(this);
                this.utf8out = dataOutputStream;
            } else {
                throw new IOException("The stream is closed");
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public int writtenBytes() {
        return this.buffer.writerIndex() - this.startIndex;
    }
}
