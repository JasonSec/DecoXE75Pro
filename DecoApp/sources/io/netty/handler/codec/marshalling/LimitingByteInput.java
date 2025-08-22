package io.netty.handler.codec.marshalling;

import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import org.jboss.marshalling.ByteInput;

class LimitingByteInput implements ByteInput {
    private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
    private final ByteInput input;
    private final long limit;
    private long read;

    static final class TooBigObjectException extends IOException {
        private static final long serialVersionUID = 1;

        TooBigObjectException() {
        }
    }

    LimitingByteInput(ByteInput byteInput, long j10) {
        this.input = byteInput;
        this.limit = ObjectUtil.checkPositive(j10, "limit");
    }

    private int readable(int i10) {
        return (int) Math.min((long) i10, this.limit - this.read);
    }

    public int available() throws IOException {
        return readable(this.input.available());
    }

    public void close() throws IOException {
    }

    public int read() throws IOException {
        if (readable(1) > 0) {
            int read2 = this.input.read();
            this.read++;
            return read2;
        }
        throw EXCEPTION;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int readable = readable(i11);
        if (readable > 0) {
            int read2 = this.input.read(bArr, i10, readable);
            this.read += (long) read2;
            return read2;
        }
        throw EXCEPTION;
    }

    public long skip(long j10) throws IOException {
        int readable = readable((int) j10);
        if (readable > 0) {
            long skip = this.input.skip((long) readable);
            this.read += skip;
            return skip;
        }
        throw EXCEPTION;
    }
}
