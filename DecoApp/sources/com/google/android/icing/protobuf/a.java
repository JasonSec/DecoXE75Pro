package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.ByteString;
import com.google.android.icing.protobuf.a;
import com.google.android.icing.protobuf.a.C0155a;
import com.google.android.icing.protobuf.y1;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0155a<MessageType, BuilderType>> implements y1 {
    protected int memoizedHashCode = 0;

    /* renamed from: com.google.android.icing.protobuf.a$a  reason: collision with other inner class name */
    public static abstract class C0155a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0155a<MessageType, BuilderType>> implements y1.a {

        /* renamed from: com.google.android.icing.protobuf.a$a$a  reason: collision with other inner class name */
        static final class C0156a extends FilterInputStream {

            /* renamed from: a  reason: collision with root package name */
            private int f15670a;

            C0156a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f15670a = i10;
            }

            public int available() throws IOException {
                return Math.min(super.available(), this.f15670a);
            }

            public int read() throws IOException {
                if (this.f15670a <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.f15670a--;
                }
                return read;
            }

            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f15670a;
                if (i12 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i10, Math.min(i11, i12));
                if (read >= 0) {
                    this.f15670a -= read;
                }
                return read;
            }

            public long skip(long j10) throws IOException {
                long skip = super.skip(Math.min(j10, (long) this.f15670a));
                if (skip >= 0) {
                    this.f15670a = (int) (((long) this.f15670a) - skip);
                }
                return skip;
            }
        }

        private static <T> void A8(Iterable<T> iterable, List<? super T> list) {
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

        private String C8(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException P8(y1 y1Var) {
            return new UninitializedMessageException(y1Var);
        }

        @Deprecated
        protected static <T> void y8(Iterable<T> iterable, Collection<? super T> collection) {
            z8(iterable, (List) collection);
        }

        protected static <T> void z8(Iterable<T> iterable, List<? super T> list) {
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
                        m1Var.H1((ByteString) next);
                    } else {
                        m1Var.add((String) next);
                    }
                }
            } else if (iterable instanceof p2) {
                list.addAll((Collection) iterable);
            } else {
                A8(iterable, list);
            }
        }

        /* renamed from: B8 */
        public abstract BuilderType clone();

        /* access modifiers changed from: protected */
        public abstract BuilderType D8(MessageType messagetype);

        /* renamed from: E8 */
        public BuilderType r6(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                w newCodedInput = byteString.newCodedInput();
                w3(newCodedInput);
                newCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C8("ByteString"), e11);
            }
        }

        /* renamed from: F8 */
        public BuilderType X6(ByteString byteString, o0 o0Var) throws InvalidProtocolBufferException {
            try {
                w newCodedInput = byteString.newCodedInput();
                F7(newCodedInput, o0Var);
                newCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C8("ByteString"), e11);
            }
        }

        /* renamed from: G8 */
        public BuilderType w3(w wVar) throws IOException {
            return F7(wVar, o0.d());
        }

        /* renamed from: H8 */
        public abstract BuilderType F7(w wVar, o0 o0Var) throws IOException;

        /* renamed from: I8 */
        public BuilderType P2(y1 y1Var) {
            if (b1().getClass().isInstance(y1Var)) {
                return D8((a) y1Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        /* renamed from: J8 */
        public BuilderType d0(InputStream inputStream) throws IOException {
            w j10 = w.j(inputStream);
            w3(j10);
            j10.a(0);
            return this;
        }

        /* renamed from: K8 */
        public BuilderType X1(InputStream inputStream, o0 o0Var) throws IOException {
            w j10 = w.j(inputStream);
            F7(j10, o0Var);
            j10.a(0);
            return this;
        }

        /* renamed from: L8 */
        public BuilderType g1(byte[] bArr) throws InvalidProtocolBufferException {
            return L1(bArr, 0, bArr.length);
        }

        /* renamed from: M8 */
        public BuilderType L1(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                w q10 = w.q(bArr, i10, i11);
                w3(q10);
                q10.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C8("byte array"), e11);
            }
        }

        /* renamed from: N8 */
        public BuilderType c3(byte[] bArr, int i10, int i11, o0 o0Var) throws InvalidProtocolBufferException {
            try {
                w q10 = w.q(bArr, i10, i11);
                F7(q10, o0Var);
                q10.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(C8("byte array"), e11);
            }
        }

        /* renamed from: O8 */
        public BuilderType o6(byte[] bArr, o0 o0Var) throws InvalidProtocolBufferException {
            return c3(bArr, 0, bArr.length, o0Var);
        }

        public boolean h6(InputStream inputStream, o0 o0Var) throws IOException {
            int read = inputStream.read();
            if (read == -1) {
                return false;
            }
            X1(new C0156a(inputStream, w.O(read, inputStream)), o0Var);
            return true;
        }

        public boolean l1(InputStream inputStream) throws IOException {
            return h6(inputStream, o0.d());
        }
    }

    protected interface b {
        int getNumber();
    }

    protected static <T> void b0(Iterable<T> iterable, List<? super T> list) {
        C0155a.z8(iterable, list);
    }

    @Deprecated
    protected static <T> void m(Iterable<T> iterable, Collection<? super T> collection) {
        C0155a.z8(iterable, (List) collection);
    }

    protected static void v1(ByteString byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String w2(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* access modifiers changed from: package-private */
    public UninitializedMessageException M2() {
        return new UninitializedMessageException((y1) this);
    }

    public void Q(OutputStream outputStream) throws IOException {
        int o02 = o0();
        CodedOutputStream k12 = CodedOutputStream.k1(outputStream, CodedOutputStream.J0(CodedOutputStream.L0(o02) + o02));
        k12.Z1(o02);
        I3(k12);
        k12.e1();
    }

    public ByteString c0() {
        try {
            ByteString.g newCodedBuilder = ByteString.newCodedBuilder(o0());
            I3(newCodedBuilder.b());
            return newCodedBuilder.a();
        } catch (IOException e10) {
            throw new RuntimeException(w2("ByteString"), e10);
        }
    }

    public void d1(OutputStream outputStream) throws IOException {
        CodedOutputStream k12 = CodedOutputStream.k1(outputStream, CodedOutputStream.J0(o0()));
        I3(k12);
        k12.e1();
    }

    /* access modifiers changed from: package-private */
    public int j2() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public void p3(int i10) {
        throw new UnsupportedOperationException();
    }

    public byte[] r() {
        try {
            byte[] bArr = new byte[o0()];
            CodedOutputStream n12 = CodedOutputStream.n1(bArr);
            I3(n12);
            n12.Z();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(w2("byte array"), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public int u2(w2 w2Var) {
        int j22 = j2();
        if (j22 != -1) {
            return j22;
        }
        int d10 = w2Var.d(this);
        p3(d10);
        return d10;
    }
}
