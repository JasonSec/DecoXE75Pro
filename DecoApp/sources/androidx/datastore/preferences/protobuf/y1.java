package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public interface y1 extends z1 {

    public interface a extends z1, Cloneable {
        a L1(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

        a M2(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException;

        boolean N7(InputStream inputStream, o0 o0Var) throws IOException;

        a Q4(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException;

        a U4(InputStream inputStream, o0 o0Var) throws IOException;

        a a5(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException;

        y1 c();

        a clear();

        a clone();

        a d0(InputStream inputStream) throws IOException;

        a g1(byte[] bArr) throws InvalidProtocolBufferException;

        a j2(y1 y1Var);

        a j4(w wVar, o0 o0Var) throws IOException;

        boolean l1(InputStream inputStream) throws IOException;

        a u2(ByteString byteString) throws InvalidProtocolBufferException;

        a w2(w wVar) throws IOException;

        y1 x0();
    }

    a L0();

    a O();

    o2<? extends y1> O1();

    void Q(OutputStream outputStream) throws IOException;

    void R1(CodedOutputStream codedOutputStream) throws IOException;

    ByteString c0();

    void d1(OutputStream outputStream) throws IOException;

    int o0();

    byte[] r();
}
