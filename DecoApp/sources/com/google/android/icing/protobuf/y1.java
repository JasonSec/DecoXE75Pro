package com.google.android.icing.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public interface y1 extends z1 {

    public interface a extends z1, Cloneable {
        a F7(w wVar, o0 o0Var) throws IOException;

        a L1(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

        a P2(y1 y1Var);

        a X1(InputStream inputStream, o0 o0Var) throws IOException;

        a X6(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException;

        y1 c();

        a c3(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException;

        a clear();

        a clone();

        a d0(InputStream inputStream) throws IOException;

        a g1(byte[] bArr) throws InvalidProtocolBufferException;

        boolean h6(InputStream inputStream, o0 o0Var) throws IOException;

        boolean l1(InputStream inputStream) throws IOException;

        a o6(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException;

        a r6(ByteString byteString) throws InvalidProtocolBufferException;

        a w3(w wVar) throws IOException;

        y1 x0();
    }

    void I3(CodedOutputStream codedOutputStream) throws IOException;

    a L0();

    a O();

    o2<? extends y1> O1();

    void Q(OutputStream outputStream) throws IOException;

    ByteString c0();

    void d1(OutputStream outputStream) throws IOException;

    int o0();

    byte[] r();
}
