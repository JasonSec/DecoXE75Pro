package io.netty.handler.codec.serialization;

import io.netty.util.internal.ObjectUtil;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.StreamCorruptedException;

@Deprecated
public class ObjectDecoderInputStream extends InputStream implements ObjectInput {
    private final ClassResolver classResolver;

    /* renamed from: in  reason: collision with root package name */
    private final DataInputStream f87890in;
    private final int maxObjectSize;

    public ObjectDecoderInputStream(InputStream inputStream) {
        this(inputStream, (ClassLoader) null);
    }

    public ObjectDecoderInputStream(InputStream inputStream, int i10) {
        this(inputStream, (ClassLoader) null, i10);
    }

    public ObjectDecoderInputStream(InputStream inputStream, ClassLoader classLoader) {
        this(inputStream, classLoader, 1048576);
    }

    public ObjectDecoderInputStream(InputStream inputStream, ClassLoader classLoader, int i10) {
        ObjectUtil.checkNotNull(inputStream, "in");
        ObjectUtil.checkPositive(i10, "maxObjectSize");
        if (inputStream instanceof DataInputStream) {
            this.f87890in = (DataInputStream) inputStream;
        } else {
            this.f87890in = new DataInputStream(inputStream);
        }
        this.classResolver = ClassResolvers.weakCachingResolver(classLoader);
        this.maxObjectSize = i10;
    }

    public int available() throws IOException {
        return this.f87890in.available();
    }

    public void close() throws IOException {
        this.f87890in.close();
    }

    public void mark(int i10) {
        this.f87890in.mark(i10);
    }

    public boolean markSupported() {
        return this.f87890in.markSupported();
    }

    public int read() throws IOException {
        return this.f87890in.read();
    }

    public final int read(byte[] bArr) throws IOException {
        return this.f87890in.read(bArr);
    }

    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f87890in.read(bArr, i10, i11);
    }

    public final boolean readBoolean() throws IOException {
        return this.f87890in.readBoolean();
    }

    public final byte readByte() throws IOException {
        return this.f87890in.readByte();
    }

    public final char readChar() throws IOException {
        return this.f87890in.readChar();
    }

    public final double readDouble() throws IOException {
        return this.f87890in.readDouble();
    }

    public final float readFloat() throws IOException {
        return this.f87890in.readFloat();
    }

    public final void readFully(byte[] bArr) throws IOException {
        this.f87890in.readFully(bArr);
    }

    public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f87890in.readFully(bArr, i10, i11);
    }

    public final int readInt() throws IOException {
        return this.f87890in.readInt();
    }

    @Deprecated
    public final String readLine() throws IOException {
        return this.f87890in.readLine();
    }

    public final long readLong() throws IOException {
        return this.f87890in.readLong();
    }

    public Object readObject() throws ClassNotFoundException, IOException {
        int readInt = readInt();
        if (readInt <= 0) {
            throw new StreamCorruptedException("invalid data length: " + readInt);
        } else if (readInt <= this.maxObjectSize) {
            return new CompactObjectInputStream(this.f87890in, this.classResolver).readObject();
        } else {
            throw new StreamCorruptedException("data length too big: " + readInt + " (max: " + this.maxObjectSize + ')');
        }
    }

    public final short readShort() throws IOException {
        return this.f87890in.readShort();
    }

    public final String readUTF() throws IOException {
        return this.f87890in.readUTF();
    }

    public final int readUnsignedByte() throws IOException {
        return this.f87890in.readUnsignedByte();
    }

    public final int readUnsignedShort() throws IOException {
        return this.f87890in.readUnsignedShort();
    }

    public void reset() throws IOException {
        this.f87890in.reset();
    }

    public long skip(long j10) throws IOException {
        return this.f87890in.skip(j10);
    }

    public final int skipBytes(int i10) throws IOException {
        return this.f87890in.skipBytes(i10);
    }
}
