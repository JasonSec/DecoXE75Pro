package com.google.android.icing.protobuf;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.android.icing.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jcifs.smb.e1;
import org.xbill.DNS.TTL;

final class RopeByteString extends ByteString {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f15627a = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, e1.Z2, 377, v.e.f6222z, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    /* access modifiers changed from: private */
    public final ByteString left;
    private final int leftLength;
    /* access modifiers changed from: private */
    public final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    class a extends ByteString.c {

        /* renamed from: a  reason: collision with root package name */
        final c f15628a;

        /* renamed from: b  reason: collision with root package name */
        ByteString.f f15629b = b();

        a() {
            this.f15628a = new c(RopeByteString.this, (a) null);
        }

        private ByteString.f b() {
            if (this.f15628a.hasNext()) {
                return this.f15628a.next().iterator();
            }
            return null;
        }

        public boolean hasNext() {
            return this.f15629b != null;
        }

        public byte nextByte() {
            ByteString.f fVar = this.f15629b;
            if (fVar != null) {
                byte nextByte = fVar.nextByte();
                if (!this.f15629b.hasNext()) {
                    this.f15629b = b();
                }
                return nextByte;
            }
            throw new NoSuchElementException();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final ArrayDeque<ByteString> f15631a;

        private b() {
            this.f15631a = new ArrayDeque<>();
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        /* access modifiers changed from: private */
        public ByteString b(ByteString byteString, ByteString byteString2) {
            c(byteString);
            c(byteString2);
            ByteString pop = this.f15631a.pop();
            while (!this.f15631a.isEmpty()) {
                pop = new RopeByteString(this.f15631a.pop(), pop, (a) null);
            }
            return pop;
        }

        private void c(ByteString byteString) {
            if (byteString.isBalanced()) {
                e(byteString);
            } else if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                c(ropeByteString.left);
                c(ropeByteString.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        private int d(int i10) {
            int binarySearch = Arrays.binarySearch(RopeByteString.f15627a, i10);
            return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
        }

        private void e(ByteString byteString) {
            int d10 = d(byteString.size());
            int[] iArr = RopeByteString.f15627a;
            int i10 = iArr[d10 + 1];
            if (this.f15631a.isEmpty() || this.f15631a.peek().size() >= i10) {
                this.f15631a.push(byteString);
                return;
            }
            int i11 = iArr[d10];
            ByteString pop = this.f15631a.pop();
            while (!this.f15631a.isEmpty() && this.f15631a.peek().size() < i11) {
                pop = new RopeByteString(this.f15631a.pop(), pop, (a) null);
            }
            RopeByteString ropeByteString = new RopeByteString(pop, byteString, (a) null);
            while (!this.f15631a.isEmpty()) {
                if (this.f15631a.peek().size() >= RopeByteString.f15627a[d(ropeByteString.size()) + 1]) {
                    break;
                }
                ropeByteString = new RopeByteString(this.f15631a.pop(), ropeByteString, (a) null);
            }
            this.f15631a.push(ropeByteString);
        }
    }

    private static final class c implements Iterator<ByteString.LeafByteString> {

        /* renamed from: a  reason: collision with root package name */
        private final ArrayDeque<RopeByteString> f15632a;

        /* renamed from: b  reason: collision with root package name */
        private ByteString.LeafByteString f15633b;

        private c(ByteString byteString) {
            ByteString.LeafByteString leafByteString;
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                ArrayDeque<RopeByteString> arrayDeque = new ArrayDeque<>(ropeByteString.getTreeDepth());
                this.f15632a = arrayDeque;
                arrayDeque.push(ropeByteString);
                leafByteString = a(ropeByteString.left);
            } else {
                this.f15632a = null;
                leafByteString = (ByteString.LeafByteString) byteString;
            }
            this.f15633b = leafByteString;
        }

        /* synthetic */ c(ByteString byteString, a aVar) {
            this(byteString);
        }

        private ByteString.LeafByteString a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f15632a.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (ByteString.LeafByteString) byteString;
        }

        private ByteString.LeafByteString b() {
            ByteString.LeafByteString a10;
            do {
                ArrayDeque<RopeByteString> arrayDeque = this.f15632a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                a10 = a(this.f15632a.pop().right);
            } while (a10.isEmpty());
            return a10;
        }

        /* renamed from: c */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f15633b;
            if (leafByteString != null) {
                this.f15633b = b();
                return leafByteString;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return this.f15633b != null;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private class d extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        private c f15634a;

        /* renamed from: b  reason: collision with root package name */
        private ByteString.LeafByteString f15635b;

        /* renamed from: c  reason: collision with root package name */
        private int f15636c;

        /* renamed from: d  reason: collision with root package name */
        private int f15637d;

        /* renamed from: e  reason: collision with root package name */
        private int f15638e;

        /* renamed from: f  reason: collision with root package name */
        private int f15639f;

        public d() {
            c();
        }

        private void a() {
            int i10;
            if (this.f15635b != null && this.f15637d == (i10 = this.f15636c)) {
                this.f15638e += i10;
                int i11 = 0;
                this.f15637d = 0;
                if (this.f15634a.hasNext()) {
                    ByteString.LeafByteString c10 = this.f15634a.next();
                    this.f15635b = c10;
                    i11 = c10.size();
                } else {
                    this.f15635b = null;
                }
                this.f15636c = i11;
            }
        }

        private void c() {
            c cVar = new c(RopeByteString.this, (a) null);
            this.f15634a = cVar;
            ByteString.LeafByteString c10 = cVar.next();
            this.f15635b = c10;
            this.f15636c = c10.size();
            this.f15637d = 0;
            this.f15638e = 0;
        }

        private int e(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                a();
                if (this.f15635b != null) {
                    int min = Math.min(this.f15636c - this.f15637d, i12);
                    if (bArr != null) {
                        this.f15635b.copyTo(bArr, this.f15637d, i10, min);
                        i10 += min;
                    }
                    this.f15637d += min;
                    i12 -= min;
                } else if (i12 == i11) {
                    return -1;
                }
            }
            return i11 - i12;
        }

        public int available() throws IOException {
            return RopeByteString.this.size() - (this.f15638e + this.f15637d);
        }

        public void mark(int i10) {
            this.f15639f = this.f15638e + this.f15637d;
        }

        public boolean markSupported() {
            return true;
        }

        public int read() throws IOException {
            a();
            ByteString.LeafByteString leafByteString = this.f15635b;
            if (leafByteString == null) {
                return -1;
            }
            int i10 = this.f15637d;
            this.f15637d = i10 + 1;
            return leafByteString.byteAt(i10) & 255;
        }

        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 >= 0 && i11 >= 0 && i11 <= bArr.length - i10) {
                return e(bArr, i10, i11);
            }
            throw new IndexOutOfBoundsException();
        }

        public synchronized void reset() {
            c();
            e((byte[]) null, 0, this.f15639f);
        }

        public long skip(long j10) {
            if (j10 >= 0) {
                if (j10 > TTL.MAX_VALUE) {
                    j10 = 2147483647L;
                }
                return (long) e((byte[]) null, 0, (int) j10);
            }
            throw new IndexOutOfBoundsException();
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, a aVar) {
        this(byteString, byteString2);
    }

    static ByteString d(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return f(byteString, byteString2);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (ropeByteString.right.size() + byteString2.size() < 128) {
                return new RopeByteString(ropeByteString.left, f(ropeByteString.right, byteString2));
            } else if (ropeByteString.left.getTreeDepth() > ropeByteString.right.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new RopeByteString(ropeByteString.left, new RopeByteString(ropeByteString.right, byteString2));
            }
        }
        return size >= f15627a[Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1] ? new RopeByteString(byteString, byteString2) : new b((a) null).b(byteString, byteString2);
    }

    private static ByteString f(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[(size + size2)];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    private boolean i(ByteString byteString) {
        c cVar = new c(this, (a) null);
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) cVar.next();
        c cVar2 = new c(byteString, (a) null);
        ByteString.LeafByteString leafByteString2 = (ByteString.LeafByteString) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = leafByteString.size() - i10;
            int size2 = leafByteString2.size() - i11;
            int min = Math.min(size, size2);
            if (!(i10 == 0 ? leafByteString.b(leafByteString2, i11, min) : leafByteString2.b(leafByteString, i10, min))) {
                return false;
            }
            i12 += min;
            int i13 = this.totalLength;
            if (i12 < i13) {
                if (min == size) {
                    leafByteString = (ByteString.LeafByteString) cVar.next();
                    i10 = 0;
                } else {
                    i10 += min;
                }
                if (min == size2) {
                    leafByteString2 = (ByteString.LeafByteString) cVar2.next();
                    i11 = 0;
                } else {
                    i11 += min;
                }
            } else if (i12 == i13) {
                return true;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    static RopeByteString k(ByteString byteString, ByteString byteString2) {
        return new RopeByteString(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, (a) null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    public byte byteAt(int i10) {
        ByteString.checkIndex(i10, this.totalLength);
        return internalByteAt(i10);
    }

    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    /* access modifiers changed from: protected */
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        ByteString byteString;
        int i13 = i10 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            byteString = this.left;
        } else if (i10 >= i14) {
            byteString = this.right;
            i10 -= i14;
        } else {
            int i15 = i14 - i10;
            this.left.copyToInternal(bArr, i10, i11, i15);
            this.right.copyToInternal(bArr, 0, i11 + i15, i12 - i15);
            return;
        }
        byteString.copyToInternal(bArr, i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int peekCachedHashCode = peekCachedHashCode();
        int peekCachedHashCode2 = byteString.peekCachedHashCode();
        if (peekCachedHashCode == 0 || peekCachedHashCode2 == 0 || peekCachedHashCode == peekCachedHashCode2) {
            return i(byteString);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public int getTreeDepth() {
        return this.treeDepth;
    }

    /* access modifiers changed from: package-private */
    public byte internalByteAt(int i10) {
        int i11 = this.leftLength;
        return i10 < i11 ? this.left.internalByteAt(i10) : this.right.internalByteAt(i10 - i11);
    }

    /* access modifiers changed from: protected */
    public boolean isBalanced() {
        return this.totalLength >= f15627a[this.treeDepth];
    }

    public boolean isValidUtf8() {
        int partialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(partialIsValidUtf8, 0, byteString.size()) == 0;
    }

    public ByteString.f iterator() {
        return new a();
    }

    public w newCodedInput() {
        return w.j(new d());
    }

    public InputStream newInput() {
        return new d();
    }

    /* access modifiers changed from: protected */
    public int partialHash(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialHash(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialHash(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialHash(this.left.partialHash(i10, i11, i15), 0, i12 - i15);
    }

    /* access modifiers changed from: protected */
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialIsValidUtf8(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialIsValidUtf8(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i10, i11, i15), 0, i12 - i15);
    }

    public int size() {
        return this.totalLength;
    }

    public ByteString substring(int i10, int i11) {
        int checkRange = ByteString.checkRange(i10, i11, this.totalLength);
        if (checkRange == 0) {
            return ByteString.EMPTY;
        }
        if (checkRange == this.totalLength) {
            return this;
        }
        int i12 = this.leftLength;
        return i11 <= i12 ? this.left.substring(i10, i11) : i10 >= i12 ? this.right.substring(i10 - i12, i11 - i12) : new RopeByteString(this.left.substring(i10), this.right.substring(0, i11 - this.leftLength));
    }

    /* access modifiers changed from: protected */
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    /* access modifiers changed from: package-private */
    public void writeTo(t tVar) throws IOException {
        this.left.writeTo(tVar);
        this.right.writeTo(tVar);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    /* access modifiers changed from: package-private */
    public void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
        ByteString byteString;
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            byteString = this.left;
        } else if (i10 >= i13) {
            byteString = this.right;
            i10 -= i13;
        } else {
            int i14 = i13 - i10;
            this.left.writeToInternal(outputStream, i10, i14);
            this.right.writeToInternal(outputStream, 0, i11 - i14);
            return;
        }
        byteString.writeToInternal(outputStream, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void writeToReverse(t tVar) throws IOException {
        this.right.writeToReverse(tVar);
        this.left.writeToReverse(tVar);
    }
}
