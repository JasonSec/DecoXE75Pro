package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.y1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public abstract class b<MessageType extends y1> implements o2<MessageType> {

    /* renamed from: a  reason: collision with root package name */
    private static final o0 f10550a = o0.d();

    private MessageType A(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw B(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException B(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).C0() : new UninitializedMessageException((y1) messagetype);
    }

    /* renamed from: C */
    public MessageType b(InputStream inputStream) throws InvalidProtocolBufferException {
        return k(inputStream, f10550a);
    }

    /* renamed from: D */
    public MessageType k(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return A(w(inputStream, o0Var));
    }

    /* renamed from: E */
    public MessageType u(ByteString byteString) throws InvalidProtocolBufferException {
        return q(byteString, f10550a);
    }

    /* renamed from: F */
    public MessageType q(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        return A(s(byteString, o0Var));
    }

    /* renamed from: G */
    public MessageType y(w wVar) throws InvalidProtocolBufferException {
        return o(wVar, f10550a);
    }

    /* renamed from: H */
    public MessageType o(w wVar, o0 o0Var) throws InvalidProtocolBufferException {
        return A((y1) z(wVar, o0Var));
    }

    /* renamed from: I */
    public MessageType e(InputStream inputStream) throws InvalidProtocolBufferException {
        return m(inputStream, f10550a);
    }

    /* renamed from: J */
    public MessageType m(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        return A(t(inputStream, o0Var));
    }

    /* renamed from: K */
    public MessageType i(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return x(byteBuffer, f10550a);
    }

    /* renamed from: L */
    public MessageType x(ByteBuffer byteBuffer, o0 o0Var) throws InvalidProtocolBufferException {
        y1 y1Var;
        try {
            w n10 = w.n(byteBuffer);
            y1Var = (y1) z(n10, o0Var);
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
        return j(bArr, f10550a);
    }

    /* renamed from: N */
    public MessageType g(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return r(bArr, i10, i11, f10550a);
    }

    /* renamed from: O */
    public MessageType r(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
        return A(p(bArr, i10, i11, o0Var));
    }

    /* renamed from: P */
    public MessageType j(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return r(bArr, 0, bArr.length, o0Var);
    }

    /* renamed from: Q */
    public MessageType d(InputStream inputStream) throws InvalidProtocolBufferException {
        return w(inputStream, f10550a);
    }

    /* renamed from: R */
    public MessageType w(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            return t(new a.C0090a.C0091a(inputStream, w.O(read, inputStream)), o0Var);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    /* renamed from: S */
    public MessageType v(ByteString byteString) throws InvalidProtocolBufferException {
        return s(byteString, f10550a);
    }

    /* renamed from: T */
    public MessageType s(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
        MessageType messagetype;
        try {
            w newCodedInput = byteString.newCodedInput();
            messagetype = (y1) z(newCodedInput, o0Var);
            newCodedInput.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    /* renamed from: U */
    public MessageType n(w wVar) throws InvalidProtocolBufferException {
        return (y1) z(wVar, f10550a);
    }

    /* renamed from: V */
    public MessageType f(InputStream inputStream) throws InvalidProtocolBufferException {
        return t(inputStream, f10550a);
    }

    /* renamed from: W */
    public MessageType t(InputStream inputStream, o0 o0Var) throws InvalidProtocolBufferException {
        w j10 = w.j(inputStream);
        MessageType messagetype = (y1) z(j10, o0Var);
        try {
            j10.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        }
    }

    /* renamed from: X */
    public MessageType c(byte[] bArr) throws InvalidProtocolBufferException {
        return p(bArr, 0, bArr.length, f10550a);
    }

    /* renamed from: Y */
    public MessageType h(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return p(bArr, i10, i11, f10550a);
    }

    /* renamed from: Z */
    public MessageType p(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
        MessageType messagetype;
        try {
            w q10 = w.q(bArr, i10, i11);
            messagetype = (y1) z(q10, o0Var);
            q10.a(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(messagetype);
        } catch (InvalidProtocolBufferException e11) {
            throw e11;
        }
    }

    /* renamed from: a0 */
    public MessageType l(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
        return p(bArr, 0, bArr.length, o0Var);
    }
}
