package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

public interface d extends x, WritableByteChannel {
    d D3(ByteString byteString) throws IOException;

    d G1(String str, int i10, int i11, Charset charset) throws IOException;

    d H2(int i10) throws IOException;

    d K1(long j10) throws IOException;

    d M0(String str) throws IOException;

    d T0(String str, int i10, int i11) throws IOException;

    long U0(y yVar) throws IOException;

    d X2(long j10) throws IOException;

    d b3(String str, Charset charset) throws IOException;

    c buffer();

    d c0() throws IOException;

    d f0(int i10) throws IOException;

    void flush() throws IOException;

    d h0(long j10) throws IOException;

    d h3(y yVar, long j10) throws IOException;

    OutputStream outputStream();

    d r2(int i10) throws IOException;

    d write(byte[] bArr) throws IOException;

    d write(byte[] bArr, int i10, int i11) throws IOException;

    d writeByte(int i10) throws IOException;

    d writeInt(int i10) throws IOException;

    d writeLong(long j10) throws IOException;

    d writeShort(int i10) throws IOException;

    d z0() throws IOException;
}
