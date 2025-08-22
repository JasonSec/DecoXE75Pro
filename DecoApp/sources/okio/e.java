package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

public interface e extends y, ReadableByteChannel {
    String B3(long j10, Charset charset) throws IOException;

    long C2() throws IOException;

    String F0(long j10) throws IOException;

    long I1(ByteString byteString, long j10) throws IOException;

    void J1(long j10) throws IOException;

    long K3(x xVar) throws IOException;

    boolean P0(long j10, ByteString byteString) throws IOException;

    long P1(byte b10) throws IOException;

    String R2(Charset charset) throws IOException;

    String T1(long j10) throws IOException;

    long U3() throws IOException;

    InputStream V();

    int V3(p pVar) throws IOException;

    int W2() throws IOException;

    long Z(ByteString byteString, long j10) throws IOException;

    ByteString a2(long j10) throws IOException;

    ByteString a3() throws IOException;

    @Deprecated
    c buffer();

    c f();

    String f1() throws IOException;

    boolean i1(long j10, ByteString byteString, int i10, int i11) throws IOException;

    byte[] m1(long j10) throws IOException;

    long o0(ByteString byteString) throws IOException;

    short o1() throws IOException;

    byte[] p2() throws IOException;

    e peek();

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i10, int i11) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j10) throws IOException;

    int s3() throws IOException;

    void skip(long j10) throws IOException;

    long t0(byte b10, long j10) throws IOException;

    long t1() throws IOException;

    void u0(c cVar, long j10) throws IOException;

    long v0(byte b10, long j10, long j11) throws IOException;

    boolean v2() throws IOException;

    long w0(ByteString byteString) throws IOException;

    String x3() throws IOException;

    @Nullable
    String y0() throws IOException;
}
