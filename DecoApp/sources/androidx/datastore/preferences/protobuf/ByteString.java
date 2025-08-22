package androidx.datastore.preferences.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.slf4j.Marker;

public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = new LiteralByteString(h1.f10608d);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new b();
    private static final e byteArrayCopier = (e.c() ? new i((a) null) : new d((a) null));
    private int hash = 0;

    private static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] bArr, int i10, int i11) {
            super(bArr);
            ByteString.checkRange(i10, i10 + i11, bArr.length);
            this.bytesOffset = i10;
            this.bytesLength = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        public byte byteAt(int i10) {
            ByteString.checkIndex(i10, size());
            return this.bytes[this.bytesOffset + i10];
        }

        /* access modifiers changed from: protected */
        public int c() {
            return this.bytesOffset;
        }

        /* access modifiers changed from: protected */
        public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, c() + i10, bArr, i11, i12);
        }

        /* access modifiers changed from: package-private */
        public byte internalByteAt(int i10) {
            return this.bytes[this.bytesOffset + i10];
        }

        public int size() {
            return this.bytesLength;
        }

        /* access modifiers changed from: package-private */
        public Object writeReplace() {
            return ByteString.wrap(toByteArray());
        }
    }

    static abstract class LeafByteString extends ByteString {
        LeafByteString() {
        }

        /* access modifiers changed from: package-private */
        public abstract boolean b(ByteString byteString, int i10, int i11);

        /* access modifiers changed from: protected */
        public final int getTreeDepth() {
            return 0;
        }

        /* access modifiers changed from: protected */
        public final boolean isBalanced() {
            return true;
        }

        public /* bridge */ /* synthetic */ Iterator iterator() {
            return ByteString.super.iterator();
        }

        /* access modifiers changed from: package-private */
        public void writeToReverse(t tVar) throws IOException {
            writeTo(tVar);
        }
    }

    private static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] bArr) {
            bArr.getClass();
            this.bytes = bArr;
        }

        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, c(), size()).asReadOnlyBuffer();
        }

        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        /* access modifiers changed from: package-private */
        public final boolean b(ByteString byteString, int i10, int i11) {
            if (i11 <= byteString.size()) {
                int i12 = i10 + i11;
                if (i12 > byteString.size()) {
                    throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + byteString.size());
                } else if (!(byteString instanceof LiteralByteString)) {
                    return byteString.substring(i10, i12).equals(substring(0, i11));
                } else {
                    LiteralByteString literalByteString = (LiteralByteString) byteString;
                    byte[] bArr = this.bytes;
                    byte[] bArr2 = literalByteString.bytes;
                    int c10 = c() + i11;
                    int c11 = c();
                    int c12 = literalByteString.c() + i10;
                    while (c11 < c10) {
                        if (bArr[c11] != bArr2[c12]) {
                            return false;
                        }
                        c11++;
                        c12++;
                    }
                    return true;
                }
            } else {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
        }

        public byte byteAt(int i10) {
            return this.bytes[i10];
        }

        /* access modifiers changed from: protected */
        public int c() {
            return 0;
        }

        public final void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.bytes, c(), size());
        }

        /* access modifiers changed from: protected */
        public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.bytes, i10, bArr, i11, i12);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int peekCachedHashCode = peekCachedHashCode();
            int peekCachedHashCode2 = literalByteString.peekCachedHashCode();
            if (peekCachedHashCode == 0 || peekCachedHashCode2 == 0 || peekCachedHashCode == peekCachedHashCode2) {
                return b(literalByteString, 0, size());
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public byte internalByteAt(int i10) {
            return this.bytes[i10];
        }

        public final boolean isValidUtf8() {
            int c10 = c();
            return Utf8.u(this.bytes, c10, size() + c10);
        }

        public final w newCodedInput() {
            return w.r(this.bytes, c(), size(), true);
        }

        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, c(), size());
        }

        /* access modifiers changed from: protected */
        public final int partialHash(int i10, int i11, int i12) {
            return h1.w(i10, this.bytes, c() + i11, i12);
        }

        /* access modifiers changed from: protected */
        public final int partialIsValidUtf8(int i10, int i11, int i12) {
            int c10 = c() + i11;
            return Utf8.w(i10, this.bytes, c10, i12 + c10);
        }

        public int size() {
            return this.bytes.length;
        }

        public final ByteString substring(int i10, int i11) {
            int checkRange = ByteString.checkRange(i10, i11, size());
            return checkRange == 0 ? ByteString.EMPTY : new BoundedByteString(this.bytes, c() + i10, checkRange);
        }

        /* access modifiers changed from: protected */
        public final String toStringInternal(Charset charset) {
            return new String(this.bytes, c(), size(), charset);
        }

        /* access modifiers changed from: package-private */
        public final void writeTo(t tVar) throws IOException {
            tVar.X(this.bytes, c(), size());
        }

        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }

        /* access modifiers changed from: package-private */
        public final void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
            outputStream.write(this.bytes, c() + i10, i11);
        }
    }

    class a extends c {

        /* renamed from: a  reason: collision with root package name */
        private int f10434a = 0;

        /* renamed from: b  reason: collision with root package name */
        private final int f10435b;

        a() {
            this.f10435b = ByteString.this.size();
        }

        public boolean hasNext() {
            return this.f10434a < this.f10435b;
        }

        public byte nextByte() {
            int i10 = this.f10434a;
            if (i10 < this.f10435b) {
                this.f10434a = i10 + 1;
                return ByteString.this.internalByteAt(i10);
            }
            throw new NoSuchElementException();
        }
    }

    static class b implements Comparator<ByteString> {
        b() {
        }

        /* renamed from: a */
        public int compare(ByteString byteString, ByteString byteString2) {
            f it2 = byteString.iterator();
            f it3 = byteString2.iterator();
            while (it2.hasNext() && it3.hasNext()) {
                int compare = Integer.compare(ByteString.toInt(it2.nextByte()), ByteString.toInt(it3.nextByte()));
                if (compare != 0) {
                    return compare;
                }
            }
            return Integer.compare(byteString.size(), byteString2.size());
        }
    }

    static abstract class c implements f {
        c() {
        }

        /* renamed from: a */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d implements e {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    private interface e {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    public interface f extends Iterator<Byte> {
        byte nextByte();
    }

    static final class g {

        /* renamed from: a  reason: collision with root package name */
        private final CodedOutputStream f10437a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f10438b;

        private g(int i10) {
            byte[] bArr = new byte[i10];
            this.f10438b = bArr;
            this.f10437a = CodedOutputStream.n1(bArr);
        }

        /* synthetic */ g(int i10, a aVar) {
            this(i10);
        }

        public ByteString a() {
            this.f10437a.Z();
            return new LiteralByteString(this.f10438b);
        }

        public CodedOutputStream b() {
            return this.f10437a;
        }
    }

    public static final class h extends OutputStream {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f10439f = new byte[0];

        /* renamed from: a  reason: collision with root package name */
        private final int f10440a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<ByteString> f10441b;

        /* renamed from: c  reason: collision with root package name */
        private int f10442c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f10443d;

        /* renamed from: e  reason: collision with root package name */
        private int f10444e;

        h(int i10) {
            if (i10 >= 0) {
                this.f10440a = i10;
                this.f10441b = new ArrayList<>();
                this.f10443d = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private byte[] a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void c(int i10) {
            this.f10441b.add(new LiteralByteString(this.f10443d));
            int length = this.f10442c + this.f10443d.length;
            this.f10442c = length;
            this.f10443d = new byte[Math.max(this.f10440a, Math.max(i10, length >>> 1))];
            this.f10444e = 0;
        }

        private void e() {
            int i10 = this.f10444e;
            byte[] bArr = this.f10443d;
            if (i10 >= bArr.length) {
                this.f10441b.add(new LiteralByteString(this.f10443d));
                this.f10443d = f10439f;
            } else if (i10 > 0) {
                this.f10441b.add(new LiteralByteString(a(bArr, i10)));
            }
            this.f10442c += this.f10444e;
            this.f10444e = 0;
        }

        public synchronized void g() {
            this.f10441b.clear();
            this.f10442c = 0;
            this.f10444e = 0;
        }

        public synchronized int h() {
            return this.f10442c + this.f10444e;
        }

        public synchronized ByteString j() {
            e();
            return ByteString.copyFrom((Iterable<ByteString>) this.f10441b);
        }

        public void l(OutputStream outputStream) throws IOException {
            ByteString[] byteStringArr;
            byte[] bArr;
            int i10;
            synchronized (this) {
                ArrayList<ByteString> arrayList = this.f10441b;
                byteStringArr = (ByteString[]) arrayList.toArray(new ByteString[arrayList.size()]);
                bArr = this.f10443d;
                i10 = this.f10444e;
            }
            for (ByteString writeTo : byteStringArr) {
                writeTo.writeTo(outputStream);
            }
            outputStream.write(a(bArr, i10));
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h())});
        }

        public synchronized void write(int i10) {
            if (this.f10444e == this.f10443d.length) {
                c(1);
            }
            byte[] bArr = this.f10443d;
            int i11 = this.f10444e;
            this.f10444e = i11 + 1;
            bArr[i11] = (byte) i10;
        }

        public synchronized void write(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = this.f10443d;
            int length = bArr2.length;
            int i12 = this.f10444e;
            if (i11 <= length - i12) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f10444e += i11;
            } else {
                int length2 = bArr2.length - i12;
                System.arraycopy(bArr, i10, bArr2, i12, length2);
                int i13 = i11 - length2;
                c(i13);
                System.arraycopy(bArr, i10 + length2, this.f10443d, 0, i13);
                this.f10444e = i13;
            }
        }
    }

    private static final class i implements e {
        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    ByteString() {
    }

    private static ByteString balancedConcat(Iterator<ByteString> it2, int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[]{Integer.valueOf(i10)}));
        } else if (i10 == 1) {
            return it2.next();
        } else {
            int i11 = i10 >>> 1;
            return balancedConcat(it2, i11).concat(balancedConcat(it2, i10 - i11));
        }
    }

    static void checkIndex(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return;
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    static int checkRange(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        } else if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        } else {
            throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
        }
    }

    public static ByteString copyFrom(Iterable<ByteString> iterable) {
        int i10;
        if (!(iterable instanceof Collection)) {
            Iterator<ByteString> it2 = iterable.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                it2.next();
                i10++;
            }
        } else {
            i10 = ((Collection) iterable).size();
        }
        return i10 == 0 ? EMPTY : balancedConcat(iterable.iterator(), i10);
    }

    public static ByteString copyFrom(String str, String str2) throws UnsupportedEncodingException {
        return new LiteralByteString(str.getBytes(str2));
    }

    public static ByteString copyFrom(String str, Charset charset) {
        return new LiteralByteString(str.getBytes(charset));
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer, int i10) {
        checkRange(0, i10, byteBuffer.remaining());
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return new LiteralByteString(bArr);
    }

    public static ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static ByteString copyFrom(byte[] bArr, int i10, int i11) {
        checkRange(i10, i10 + i11, bArr.length);
        return new LiteralByteString(byteArrayCopier.a(bArr, i10, i11));
    }

    public static ByteString copyFromUtf8(String str) {
        return new LiteralByteString(str.getBytes(h1.f10605a));
    }

    static g newCodedBuilder(int i10) {
        return new g(i10, (a) null);
    }

    public static h newOutput() {
        return new h(128);
    }

    public static h newOutput(int i10) {
        return new h(i10);
    }

    private static ByteString readChunk(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int read = inputStream.read(bArr, i11, i10 - i11);
            if (read == -1) {
                break;
            }
            i11 += read;
        }
        if (i11 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i11);
    }

    public static ByteString readFrom(InputStream inputStream) throws IOException {
        return readFrom(inputStream, 256, 8192);
    }

    public static ByteString readFrom(InputStream inputStream, int i10) throws IOException {
        return readFrom(inputStream, i10, i10);
    }

    public static ByteString readFrom(InputStream inputStream, int i10, int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            ByteString readChunk = readChunk(inputStream, i10);
            if (readChunk == null) {
                return copyFrom((Iterable<ByteString>) arrayList);
            }
            arrayList.add(readChunk);
            i10 = Math.min(i10 * 2, i11);
        }
    }

    /* access modifiers changed from: private */
    public static int toInt(byte b10) {
        return b10 & 255;
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    static ByteString wrap(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new NioByteString(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static ByteString wrap(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    static ByteString wrap(byte[] bArr, int i10, int i11) {
        return new BoundedByteString(bArr, i10, i11);
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i10);

    public final ByteString concat(ByteString byteString) {
        if (Integer.MAX_VALUE - size() >= byteString.size()) {
            return RopeByteString.d(this, byteString);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + Marker.ANY_NON_NULL_MARKER + byteString.size());
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i10) {
        copyTo(bArr, 0, i10, size());
    }

    @Deprecated
    public final void copyTo(byte[] bArr, int i10, int i11, int i12) {
        checkRange(i10, i10 + i12, size());
        checkRange(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            copyToInternal(bArr, i10, i11, i12);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void copyToInternal(byte[] bArr, int i10, int i11, int i12);

    public final boolean endsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(size() - byteString.size()).equals(byteString);
    }

    public abstract boolean equals(Object obj);

    /* access modifiers changed from: protected */
    public abstract int getTreeDepth();

    public final int hashCode() {
        int i10 = this.hash;
        if (i10 == 0) {
            int size = size();
            i10 = partialHash(size, 0, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.hash = i10;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public abstract byte internalByteAt(int i10);

    /* access modifiers changed from: protected */
    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public f iterator() {
        return new a();
    }

    public abstract w newCodedInput();

    public abstract InputStream newInput();

    /* access modifiers changed from: protected */
    public abstract int partialHash(int i10, int i11, int i12);

    /* access modifiers changed from: protected */
    public abstract int partialIsValidUtf8(int i10, int i11, int i12);

    /* access modifiers changed from: protected */
    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(0, byteString.size()).equals(byteString);
    }

    public final ByteString substring(int i10) {
        return substring(i10, size());
    }

    public abstract ByteString substring(int i10, int i11);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return h1.f10608d;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
    }

    public final String toString(String str) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    /* access modifiers changed from: protected */
    public abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(h1.f10605a);
    }

    /* access modifiers changed from: package-private */
    public abstract void writeTo(t tVar) throws IOException;

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    /* access modifiers changed from: package-private */
    public final void writeTo(OutputStream outputStream, int i10, int i11) throws IOException {
        checkRange(i10, i10 + i11, size());
        if (i11 > 0) {
            writeToInternal(outputStream, i10, i11);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void writeToReverse(t tVar) throws IOException;
}
