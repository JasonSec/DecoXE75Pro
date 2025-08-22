package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a.C0090a;
import androidx.datastore.preferences.protobuf.y1;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0090a<MessageType, BuilderType>> implements y1 {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a  reason: collision with other inner class name */
    public static abstract class C0090a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0090a<MessageType, BuilderType>> implements y1.a {

        /* renamed from: androidx.datastore.preferences.protobuf.a$a$a  reason: collision with other inner class name */
        static final class C0091a extends FilterInputStream {

            /* renamed from: a  reason: collision with root package name */
            private int f10543a;

            C0091a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f10543a = i10;
            }

            public int available() throws IOException {
                return Math.min(super.available(), this.f10543a);
            }

            public int read() throws IOException {
                if (this.f10543a <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.f10543a--;
                }
                return read;
            }

            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f10543a;
                if (i12 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i10, Math.min(i11, i12));
                if (read >= 0) {
                    this.f10543a -= read;
                }
                return read;
            }

            public long skip(long j10) throws IOException {
                long skip = super.skip(Math.min(j10, (long) this.f10543a));
                if (skip >= 0) {
                    this.f10543a = (int) (((long) this.f10543a) - skip);
                }
                return skip;
            }
        }

        private static <T> void A0(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T next : iterable) {
                if (next == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(next);
            }
        }

        private String C0(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException a1(y1 y1Var) {
            return new UninitializedMessageException(y1Var);
        }

        @Deprecated
        protected static <T> void v0(Iterable<T> iterable, Collection<? super T> collection) {
            w0(iterable, (List) collection);
        }

        protected static <T> void w0(Iterable<T> iterable, List<? super T> list) {
            h1.d(iterable);
            if (iterable instanceof m1) {
                List<?> A = ((m1) iterable).A();
                m1 m1Var = (m1) list;
                int size = list.size();
                for (Object next : A) {
                    if (next == null) {
                        String str = "Element at index " + (m1Var.size() - size) + " is null.";
                        for (int size2 = m1Var.size() - 1; size2 >= size; size2--) {
                            m1Var.remove(size2);
                        }
                        throw new NullPointerException(str);
                    } else if (next instanceof ByteString) {
                        m1Var.z2((ByteString) next);
                    } else {
                        m1Var.add((String) next);
                    }
                }
            } else if (iterable instanceof p2) {
                list.addAll((Collection) iterable);
            } else {
                A0(iterable, list);
            }
        }

        /* renamed from: B0 */
        public abstract BuilderType clone();

        /* access modifiers changed from: protected */
        public abstract BuilderType G0(MessageType messagetype);

        /* renamed from: H0 */
        public BuilderType u2(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                w newCodedInput = byteString.newCodedInput();
                w2(newCodedInput);
                newCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C0("ByteString"), e11);
            }
        }

        /* renamed from: I0 */
        public BuilderType a5(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            try {
                w newCodedInput = byteString.newCodedInput();
                j4(newCodedInput, o0Var);
                newCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C0("ByteString"), e11);
            }
        }

        /* renamed from: M0 */
        public BuilderType w2(w wVar) throws IOException {
            return j4(wVar, o0.d());
        }

        /* renamed from: N0 */
        public abstract BuilderType j4(w wVar, o0 o0Var) throws IOException;

        public boolean N7(InputStream inputStream, o0 o0Var) throws IOException {
            int read = inputStream.read();
            if (read == -1) {
                return false;
            }
            U4(new C0091a(inputStream, w.O(read, inputStream)), o0Var);
            return true;
        }

        /* renamed from: S0 */
        public BuilderType j2(y1 y1Var) {
            if (b1().getClass().isInstance(y1Var)) {
                return G0((a) y1Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        /* renamed from: T0 */
        public BuilderType d0(InputStream inputStream) throws IOException {
            w j10 = w.j(inputStream);
            w2(j10);
            j10.a(0);
            return this;
        }

        /* renamed from: U0 */
        public BuilderType U4(InputStream inputStream, o0 o0Var) throws IOException {
            w j10 = w.j(inputStream);
            j4(j10, o0Var);
            j10.a(0);
            return this;
        }

        /* renamed from: V0 */
        public BuilderType g1(byte[] bArr) throws InvalidProtocolBufferException {
            return L1(bArr, 0, bArr.length);
        }

        /* renamed from: W0 */
        public BuilderType L1(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                w q10 = w.q(bArr, i10, i11);
                w2(q10);
                q10.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C0("byte array"), e11);
            }
        }

        /* renamed from: Y0 */
        public BuilderType M2(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
            try {
                w q10 = w.q(bArr, i10, i11);
                j4(q10, o0Var);
                q10.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C0("byte array"), e11);
            }
        }

        /* renamed from: Z0 */
        public BuilderType Q4(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return M2(bArr, 0, bArr.length, o0Var);
        }

        public boolean l1(InputStream inputStream) throws IOException {
            return N7(inputStream, o0.d());
        }
    }

    protected interface b {
        int getNumber();
    }

    private String B0(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    protected static <T> void b0(Iterable<T> iterable, List<? super T> list) {
        C0090a.w0(iterable, list);
    }

    @Deprecated
    protected static <T> void m(Iterable<T> iterable, Collection<? super T> collection) {
        C0090a.w0(iterable, (List) collection);
    }

    protected static void v0(ByteString byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    /* access modifiers changed from: package-private */
    public int A0(w2 w2Var) {
        int w02 = w0();
        if (w02 != -1) {
            return w02;
        }
        int d10 = w2Var.d(this);
        G0(d10);
        return d10;
    }

    /* access modifiers changed from: package-private */
    public UninitializedMessageException C0() {
        return new UninitializedMessageException((y1) this);
    }

    /* access modifiers changed from: package-private */
    public void G0(int i10) {
        throw new UnsupportedOperationException();
    }

    public void Q(OutputStream outputStream) throws IOException {
        int o02 = o0();
        CodedOutputStream k12 = CodedOutputStream.k1(outputStream, CodedOutputStream.J0(CodedOutputStream.L0(o02) + o02));
        k12.Z1(o02);
        R1(k12);
        k12.e1();
    }

    public ByteString c0() {
        try {
            ByteString.g newCodedBuilder = ByteString.newCodedBuilder(o0());
            R1(newCodedBuilder.b());
            return newCodedBuilder.a();
        } catch (IOException e10) {
            throw new RuntimeException(B0("ByteString"), e10);
        }
    }

    public void d1(OutputStream outputStream) throws IOException {
        CodedOutputStream k12 = CodedOutputStream.k1(outputStream, CodedOutputStream.J0(o0()));
        R1(k12);
        k12.e1();
    }

    public byte[] r() {
        try {
            byte[] bArr = new byte[o0()];
            CodedOutputStream n12 = CodedOutputStream.n1(bArr);
            R1(n12);
            n12.Z();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(B0("byte array"), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public int w0() {
        throw new UnsupportedOperationException();
    }
}
