package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.a;
import com.google.android.icing.protobuf.y1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public abstract class b<MessageType extends y1> implements o2<MessageType> {

    /* renamed from: a  reason: collision with root package name */
    private static final o0 f15677a = o0.d();

    private MessageType A(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw B(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException B(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).M2() : new UninitializedMessageException((y1) messagetype);
    }

    /* renamed from: C */
    public MessageType b(InputStream inputStream) throws InvalidProtocolBufferException {
        return j(inputStream, f15677a);
    }

    /* renamed from: D */
    public MessageType j(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return A(r(inputStream, o0Var));
    }

    /* renamed from: E */
    public MessageType l(ByteString byteString) throws InvalidProtocolBufferException {
        return v(byteString, f15677a);
    }

    /* renamed from: F */
    public MessageType v(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return A(k(byteString, o0Var));
    }

    /* renamed from: G */
    public MessageType s(w wVar) throws InvalidProtocolBufferException {
        return z(wVar, f15677a);
    }

    /* renamed from: H */
    public MessageType z(w wVar, o0 o0Var) throws InvalidProtocolBufferException {
        return A((y1) n(wVar, o0Var));
    }

    /* renamed from: I */
    public MessageType e(InputStream inputStream) throws InvalidProtocolBufferException {
        return p(inputStream, f15677a);
    }

    /* renamed from: J */
    public MessageType p(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return A(o(inputStream, o0Var));
    }

    /* renamed from: K */
    public MessageType i(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return w(byteBuffer, f15677a);
    }

    /* renamed from: L */
    public MessageType w(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        y1 y1Var;
        try {
            w n10 = w.n(byteBuffer);
            y1Var = (y1) n(n10, o0Var);
            n10.a(0);
            return A(y1Var);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(y1Var);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    /* renamed from: M */
    public MessageType a(byte[] bArr) throws InvalidProtocolBufferException {
        return m(bArr, f15677a);
    }

    /* renamed from: N */
    public MessageType g(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return u(bArr, i10, i11, f15677a);
    }

    /* renamed from: O */
    public MessageType u(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
        return A(t(bArr, i10, i11, o0Var));
    }

    /* renamed from: P */
    public MessageType m(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return u(bArr, 0, bArr.length, o0Var);
    }

    /* renamed from: Q */
    public MessageType d(InputStream inputStream) throws InvalidProtocolBufferException {
        return r(inputStream, f15677a);
    }

    /* renamed from: R */
    public MessageType r(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            return o(new a.C0155a.C0156a(inputStream, w.O(read, inputStream)), o0Var);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    /* renamed from: S */
    public MessageType x(ByteString byteString) throws InvalidProtocolBufferException {
        return k(byteString, f15677a);
    }

    /* renamed from: T */
    public MessageType k(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        MessageType messagetype;
        try {
            w newCodedInput = byteString.newCodedInput();
            messagetype = (y1) n(newCodedInput, o0Var);
            newCodedInput.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    /* renamed from: U */
    public MessageType q(w wVar) throws InvalidProtocolBufferException {
        return (y1) n(wVar, f15677a);
    }

    /* renamed from: V */
    public MessageType f(InputStream inputStream) throws InvalidProtocolBufferException {
        return o(inputStream, f15677a);
    }

    /* renamed from: W */
    public MessageType o(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        w j10 = w.j(inputStream);
        MessageType messagetype = (y1) n(j10, o0Var);
        try {
            j10.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        }
    }

    /* renamed from: X */
    public MessageType c(byte[] bArr) throws InvalidProtocolBufferException {
        return t(bArr, 0, bArr.length, f15677a);
    }

    /* renamed from: Y */
    public MessageType h(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return t(bArr, i10, i11, f15677a);
    }

    /* renamed from: Z */
    public MessageType t(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
        MessageType messagetype;
        try {
            w q10 = w.q(bArr, i10, i11);
            messagetype = (y1) n(q10, o0Var);
            q10.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    /* renamed from: a0 */
    public MessageType y(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return t(bArr, 0, bArr.length, o0Var);
    }
}
