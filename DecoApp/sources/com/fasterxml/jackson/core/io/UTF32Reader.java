package com.fasterxml.jackson.core.io;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.base.GeneratorBase;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class UTF32Reader extends Reader {
    protected static final int LAST_VALID_UNICODE_CHAR = 1114111;
    protected static final char NC = 0;
    protected final boolean _bigEndian;
    protected byte[] _buffer;
    protected int _byteCount;
    protected int _charCount;
    protected final IOContext _context;
    protected InputStream _in;
    protected int _length;
    protected final boolean _managedBuffers;
    protected int _ptr;
    protected char _surrogate = 0;
    protected char[] _tmpBuf;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i10, int i11, boolean z10) {
        boolean z11 = false;
        this._context = iOContext;
        this._in = inputStream;
        this._buffer = bArr;
        this._ptr = i10;
        this._length = i11;
        this._bigEndian = z10;
        this._managedBuffers = inputStream != null ? true : z11;
    }

    private void freeBuffers() {
        byte[] bArr = this._buffer;
        if (bArr != null) {
            this._buffer = null;
            this._context.releaseReadIOBuffer(bArr);
        }
    }

    private boolean loadMore(int i10) throws IOException {
        int i11;
        this._byteCount += this._length - i10;
        if (i10 > 0) {
            int i12 = this._ptr;
            if (i12 > 0) {
                byte[] bArr = this._buffer;
                System.arraycopy(bArr, i12, bArr, 0, i10);
                this._ptr = 0;
            }
        } else {
            this._ptr = 0;
            InputStream inputStream = this._in;
            i10 = inputStream == null ? -1 : inputStream.read(this._buffer);
            if (i10 < 1) {
                this._length = 0;
                if (i10 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
        }
        this._length = i10;
        while (true) {
            int i13 = this._length;
            if (i13 >= 4) {
                return true;
            }
            InputStream inputStream2 = this._in;
            if (inputStream2 == null) {
                i11 = -1;
            } else {
                byte[] bArr2 = this._buffer;
                i11 = inputStream2.read(bArr2, i13, bArr2.length - i13);
            }
            if (i11 < 1) {
                if (i11 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i11;
        }
    }

    private void reportBounds(char[] cArr, int i10, int i11) throws IOException {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i10 + AppInfo.f17638o + i11 + "), cbuf[" + cArr.length + "]");
    }

    private void reportInvalid(int i10, int i11, String str) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Invalid UTF-32 character 0x");
        sb2.append(Integer.toHexString(i10));
        sb2.append(str);
        sb2.append(" at char #");
        sb2.append(this._charCount + i11);
        sb2.append(", byte #");
        sb2.append((this._byteCount + this._ptr) - 1);
        sb2.append(")");
        throw new CharConversionException(sb2.toString());
    }

    private void reportStrangeStream() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void reportUnexpectedEOF(int i10, int i11) throws IOException {
        int i12 = this._charCount;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i10 + ", needed " + i11 + ", at char #" + i12 + ", byte #" + (this._byteCount + i10) + ")");
    }

    public void close() throws IOException {
        InputStream inputStream = this._in;
        if (inputStream != null) {
            this._in = null;
            freeBuffers();
            inputStream.close();
        }
    }

    public int read() throws IOException {
        if (this._tmpBuf == null) {
            this._tmpBuf = new char[1];
        }
        if (read(this._tmpBuf, 0, 1) < 1) {
            return -1;
        }
        return this._tmpBuf[0];
    }

    public int read(char[] cArr, int i10, int i11) throws IOException {
        int i12;
        byte b10;
        int i13;
        int i14;
        if (this._buffer == null) {
            return -1;
        }
        if (i11 < 1) {
            return i11;
        }
        if (i10 < 0 || i10 + i11 > cArr.length) {
            reportBounds(cArr, i10, i11);
        }
        int i15 = i11 + i10;
        char c10 = this._surrogate;
        if (c10 != 0) {
            i12 = i10 + 1;
            cArr[i10] = c10;
            this._surrogate = 0;
        } else {
            int i16 = this._length - this._ptr;
            if (i16 < 4 && !loadMore(i16)) {
                return -1;
            }
            i12 = i10;
        }
        while (true) {
            if (i12 >= i15) {
                break;
            }
            int i17 = this._ptr;
            if (this._bigEndian) {
                byte[] bArr = this._buffer;
                b10 = (bArr[i17] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i17 + 1] & 255) << 16) | ((bArr[i17 + 2] & 255) << 8);
                i13 = bArr[i17 + 3] & 255;
            } else {
                byte[] bArr2 = this._buffer;
                b10 = (bArr2[i17] & 255) | ((bArr2[i17 + 1] & 255) << 8) | ((bArr2[i17 + 2] & 255) << 16);
                i13 = bArr2[i17 + 3] << BinaryMemcacheOpcodes.FLUSHQ;
            }
            byte b11 = i13 | b10;
            this._ptr = i17 + 4;
            if (b11 > 65535) {
                if (b11 > LAST_VALID_UNICODE_CHAR) {
                    reportInvalid(b11, i12 - i10, "(above " + Integer.toHexString(LAST_VALID_UNICODE_CHAR) + ") ");
                }
                int i18 = b11 - 65536;
                i14 = i12 + 1;
                cArr[i12] = (char) ((i18 >> 10) + GeneratorBase.SURR1_FIRST);
                b11 = 56320 | (i18 & 1023);
                if (i14 >= i15) {
                    this._surrogate = (char) b11;
                    break;
                }
                i12 = i14;
            }
            i14 = i12 + 1;
            cArr[i12] = (char) b11;
            if (this._ptr >= this._length) {
                break;
            }
            i12 = i14;
        }
        i12 = i14;
        int i19 = i12 - i10;
        this._charCount += i19;
        return i19;
    }
}
