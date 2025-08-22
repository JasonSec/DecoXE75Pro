package androidx.camera.core.impl.utils;

import androidx.annotation.RequiresApi;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

@RequiresApi(21)
final class b extends InputStream implements DataInput {

    /* renamed from: e  reason: collision with root package name */
    private static final ByteOrder f4391e = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: f  reason: collision with root package name */
    private static final ByteOrder f4392f = ByteOrder.BIG_ENDIAN;

    /* renamed from: a  reason: collision with root package name */
    private final DataInputStream f4393a;

    /* renamed from: b  reason: collision with root package name */
    private ByteOrder f4394b;

    /* renamed from: c  reason: collision with root package name */
    final int f4395c;

    /* renamed from: d  reason: collision with root package name */
    int f4396d;

    b(InputStream inputStream) throws IOException {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.f4394b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f4393a = dataInputStream;
        int available = dataInputStream.available();
        this.f4395c = available;
        this.f4396d = 0;
        dataInputStream.mark(available);
        this.f4394b = byteOrder;
    }

    b(byte[] bArr) throws IOException {
        this((InputStream) new ByteArrayInputStream(bArr));
    }

    public int a() {
        return this.f4395c;
    }

    public int available() throws IOException {
        return this.f4393a.available();
    }

    public int c() {
        return this.f4396d;
    }

    public long e() throws IOException {
        return ((long) readInt()) & 4294967295L;
    }

    public void g(ByteOrder byteOrder) {
        this.f4394b = byteOrder;
    }

    public void mark(int i10) {
        synchronized (this.f4393a) {
            this.f4393a.mark(i10);
        }
    }

    public int read() throws IOException {
        this.f4396d++;
        return this.f4393a.read();
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int read = this.f4393a.read(bArr, i10, i11);
        this.f4396d += read;
        return read;
    }

    public boolean readBoolean() throws IOException {
        this.f4396d++;
        return this.f4393a.readBoolean();
    }

    public byte readByte() throws IOException {
        int i10 = this.f4396d + 1;
        this.f4396d = i10;
        if (i10 <= this.f4395c) {
            int read = this.f4393a.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public char readChar() throws IOException {
        this.f4396d += 2;
        return this.f4393a.readChar();
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    public void readFully(byte[] bArr) throws IOException {
        int length = this.f4396d + bArr.length;
        this.f4396d = length;
        if (length > this.f4395c) {
            throw new EOFException();
        } else if (this.f4393a.read(bArr, 0, bArr.length) != bArr.length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f4396d + i11;
        this.f4396d = i12;
        if (i12 > this.f4395c) {
            throw new EOFException();
        } else if (this.f4393a.read(bArr, i10, i11) != i11) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    public int readInt() throws IOException {
        int i10 = this.f4396d + 4;
        this.f4396d = i10;
        if (i10 <= this.f4395c) {
            int read = this.f4393a.read();
            int read2 = this.f4393a.read();
            int read3 = this.f4393a.read();
            int read4 = this.f4393a.read();
            if ((read | read2 | read3 | read4) >= 0) {
                ByteOrder byteOrder = this.f4394b;
                if (byteOrder == f4391e) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f4392f) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f4394b);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    public long readLong() throws IOException {
        int i10 = this.f4396d + 8;
        this.f4396d = i10;
        if (i10 <= this.f4395c) {
            int read = this.f4393a.read();
            int read2 = this.f4393a.read();
            int read3 = this.f4393a.read();
            int read4 = this.f4393a.read();
            int read5 = this.f4393a.read();
            int read6 = this.f4393a.read();
            int read7 = this.f4393a.read();
            int read8 = this.f4393a.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                ByteOrder byteOrder = this.f4394b;
                if (byteOrder == f4391e) {
                    return (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8) + ((long) read);
                }
                int i11 = read2;
                if (byteOrder == f4392f) {
                    return (((long) read) << 56) + (((long) i11) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8) + ((long) read8);
                }
                throw new IOException("Invalid byte order: " + this.f4394b);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public short readShort() throws IOException {
        int i10 = this.f4396d + 2;
        this.f4396d = i10;
        if (i10 <= this.f4395c) {
            int read = this.f4393a.read();
            int read2 = this.f4393a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f4394b;
                if (byteOrder == f4391e) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f4392f) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f4394b);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public String readUTF() throws IOException {
        this.f4396d += 2;
        return this.f4393a.readUTF();
    }

    public int readUnsignedByte() throws IOException {
        this.f4396d++;
        return this.f4393a.readUnsignedByte();
    }

    public int readUnsignedShort() throws IOException {
        int i10 = this.f4396d + 2;
        this.f4396d = i10;
        if (i10 <= this.f4395c) {
            int read = this.f4393a.read();
            int read2 = this.f4393a.read();
            if ((read | read2) >= 0) {
                ByteOrder byteOrder = this.f4394b;
                if (byteOrder == f4391e) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f4392f) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f4394b);
            }
            throw new EOFException();
        }
        throw new EOFException();
    }

    public void seek(long j10) throws IOException {
        int i10 = this.f4396d;
        if (((long) i10) > j10) {
            this.f4396d = 0;
            this.f4393a.reset();
            this.f4393a.mark(this.f4395c);
        } else {
            j10 -= (long) i10;
        }
        int i11 = (int) j10;
        if (skipBytes(i11) != i11) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public int skipBytes(int i10) throws IOException {
        int min = Math.min(i10, this.f4395c - this.f4396d);
        int i11 = 0;
        while (i11 < min) {
            i11 += this.f4393a.skipBytes(min - i11);
        }
        this.f4396d += i11;
        return i11;
    }
}
