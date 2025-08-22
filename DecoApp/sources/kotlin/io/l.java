package kotlin.io;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u0015\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010,\u001a\u00060(j\u0002`)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lkotlin/io/l;", "", "", "endOfInput", "", "b", "a", "nBytes", "nChars", "c", "Ljava/nio/charset/Charset;", "charset", "Lkotlin/d1;", "g", "e", "f", "Ljava/io/InputStream;", "inputStream", "", "d", "I", "BUFFER_SIZE", "Ljava/nio/charset/CharsetDecoder;", "Ljava/nio/charset/CharsetDecoder;", "decoder", "Z", "directEOL", "", "[B", "bytes", "", "[C", "chars", "Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;", "byteBuf", "Ljava/nio/CharBuffer;", "h", "Ljava/nio/CharBuffer;", "charBuf", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "i", "Ljava/lang/StringBuilder;", "sb", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l f92449a = new l();

    /* renamed from: b  reason: collision with root package name */
    private static final int f92450b = 32;

    /* renamed from: c  reason: collision with root package name */
    private static CharsetDecoder f92451c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f92452d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f92453e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f92454f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final ByteBuffer f92455g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final CharBuffer f92456h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final StringBuilder f92457i = new StringBuilder();

    static {
        byte[] bArr = new byte[32];
        f92453e = bArr;
        char[] cArr = new char[32];
        f92454f = cArr;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        f0.o(wrap, "wrap(bytes)");
        f92455g = wrap;
        CharBuffer wrap2 = CharBuffer.wrap(cArr);
        f0.o(wrap2, "wrap(chars)");
        f92456h = wrap2;
    }

    private l() {
    }

    private final int a() {
        ByteBuffer byteBuffer = f92455g;
        byteBuffer.compact();
        int position = byteBuffer.position();
        byteBuffer.position(0);
        return position;
    }

    private final int b(boolean z10) {
        while (true) {
            CharsetDecoder charsetDecoder = f92451c;
            if (charsetDecoder == null) {
                f0.S("decoder");
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = f92455g;
            CharBuffer charBuffer = f92456h;
            CoderResult decode = charsetDecoder.decode(byteBuffer, charBuffer, z10);
            f0.o(decode, "decoder.decode(byteBuf, charBuf, endOfInput)");
            if (decode.isError()) {
                e();
                decode.throwException();
            }
            int position = charBuffer.position();
            if (!decode.isOverflow()) {
                return position;
            }
            StringBuilder sb2 = f92457i;
            char[] cArr = f92454f;
            int i10 = position - 1;
            sb2.append(cArr, 0, i10);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i10]);
        }
    }

    private final int c(int i10, int i11) {
        ByteBuffer byteBuffer = f92455g;
        byteBuffer.limit(i10);
        f92456h.position(i11);
        int b10 = b(true);
        CharsetDecoder charsetDecoder = f92451c;
        if (charsetDecoder == null) {
            f0.S("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return b10;
    }

    private final void e() {
        CharsetDecoder charsetDecoder = f92451c;
        if (charsetDecoder == null) {
            f0.S("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        f92455g.position(0);
        f92457i.setLength(0);
    }

    private final void f() {
        StringBuilder sb2 = f92457i;
        sb2.setLength(32);
        sb2.trimToSize();
    }

    private final void g(Charset charset) {
        CharsetDecoder newDecoder = charset.newDecoder();
        f0.o(newDecoder, "charset.newDecoder()");
        f92451c = newDecoder;
        ByteBuffer byteBuffer = f92455g;
        byteBuffer.clear();
        CharBuffer charBuffer = f92456h;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = f92451c;
        if (charsetDecoder == null) {
            f0.S("decoder");
            charsetDecoder = null;
        }
        boolean z10 = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == 10) {
            z10 = true;
        }
        f92452d = z10;
        e();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003a, code lost:
        if (f92457i.length() != 0) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003c, code lost:
        r11 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003e, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        if (r11 == false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r0 != 0) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (r2 != 0) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r11 = c(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        if (kotlin.jvm.internal.f0.g(r0.charset(), r12) == false) goto L_0x0022;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String d(@org.jetbrains.annotations.NotNull java.io.InputStream r11, @org.jetbrains.annotations.NotNull java.nio.charset.Charset r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.lang.String r0 = "inputStream"
            kotlin.jvm.internal.f0.p(r11, r0)     // Catch:{ all -> 0x00c9 }
            java.lang.String r0 = "charset"
            kotlin.jvm.internal.f0.p(r12, r0)     // Catch:{ all -> 0x00c9 }
            java.nio.charset.CharsetDecoder r0 = f92451c     // Catch:{ all -> 0x00c9 }
            r1 = 0
            if (r0 == 0) goto L_0x0022
            if (r0 != 0) goto L_0x0018
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.f0.S(r0)     // Catch:{ all -> 0x00c9 }
            r0 = r1
        L_0x0018:
            java.nio.charset.Charset r0 = r0.charset()     // Catch:{ all -> 0x00c9 }
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r12)     // Catch:{ all -> 0x00c9 }
            if (r0 != 0) goto L_0x0025
        L_0x0022:
            r10.g(r12)     // Catch:{ all -> 0x00c9 }
        L_0x0025:
            r12 = 0
            r0 = r12
            r2 = r0
        L_0x0028:
            int r3 = r11.read()     // Catch:{ all -> 0x00c9 }
            r4 = 32
            r5 = 10
            r6 = -1
            r7 = 1
            if (r3 != r6) goto L_0x004c
            java.lang.StringBuilder r11 = f92457i     // Catch:{ all -> 0x00c9 }
            int r11 = r11.length()     // Catch:{ all -> 0x00c9 }
            if (r11 != 0) goto L_0x003e
            r11 = r7
            goto L_0x003f
        L_0x003e:
            r11 = r12
        L_0x003f:
            if (r11 == 0) goto L_0x0047
            if (r0 != 0) goto L_0x0047
            if (r2 != 0) goto L_0x0047
            monitor-exit(r10)
            return r1
        L_0x0047:
            int r11 = r10.c(r0, r2)     // Catch:{ all -> 0x00c9 }
            goto L_0x007a
        L_0x004c:
            byte[] r6 = f92453e     // Catch:{ all -> 0x00c9 }
            int r8 = r0 + 1
            byte r9 = (byte) r3     // Catch:{ all -> 0x00c9 }
            r6[r0] = r9     // Catch:{ all -> 0x00c9 }
            if (r3 == r5) goto L_0x005e
            if (r8 == r4) goto L_0x005e
            boolean r0 = f92452d     // Catch:{ all -> 0x00c9 }
            if (r0 != 0) goto L_0x005c
            goto L_0x005e
        L_0x005c:
            r0 = r8
            goto L_0x0028
        L_0x005e:
            java.nio.ByteBuffer r0 = f92455g     // Catch:{ all -> 0x00c9 }
            r0.limit(r8)     // Catch:{ all -> 0x00c9 }
            java.nio.CharBuffer r3 = f92456h     // Catch:{ all -> 0x00c9 }
            r3.position(r2)     // Catch:{ all -> 0x00c9 }
            int r2 = r10.b(r12)     // Catch:{ all -> 0x00c9 }
            if (r2 <= 0) goto L_0x00c3
            char[] r3 = f92454f     // Catch:{ all -> 0x00c9 }
            int r6 = r2 + -1
            char r3 = r3[r6]     // Catch:{ all -> 0x00c9 }
            if (r3 != r5) goto L_0x00c3
            r0.position(r12)     // Catch:{ all -> 0x00c9 }
            r11 = r2
        L_0x007a:
            if (r11 <= 0) goto L_0x0092
            char[] r0 = f92454f     // Catch:{ all -> 0x00c9 }
            int r1 = r11 + -1
            char r1 = r0[r1]     // Catch:{ all -> 0x00c9 }
            if (r1 != r5) goto L_0x0092
            int r11 = r11 + -1
            if (r11 <= 0) goto L_0x0092
            int r1 = r11 + -1
            char r0 = r0[r1]     // Catch:{ all -> 0x00c9 }
            r1 = 13
            if (r0 != r1) goto L_0x0092
            int r11 = r11 + -1
        L_0x0092:
            java.lang.StringBuilder r0 = f92457i     // Catch:{ all -> 0x00c9 }
            int r1 = r0.length()     // Catch:{ all -> 0x00c9 }
            if (r1 != 0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r7 = r12
        L_0x009c:
            if (r7 == 0) goto L_0x00a7
            java.lang.String r0 = new java.lang.String     // Catch:{ all -> 0x00c9 }
            char[] r1 = f92454f     // Catch:{ all -> 0x00c9 }
            r0.<init>(r1, r12, r11)     // Catch:{ all -> 0x00c9 }
            monitor-exit(r10)
            return r0
        L_0x00a7:
            char[] r1 = f92454f     // Catch:{ all -> 0x00c9 }
            r0.append(r1, r12, r11)     // Catch:{ all -> 0x00c9 }
            java.lang.String r11 = r0.toString()     // Catch:{ all -> 0x00c9 }
            java.lang.String r1 = "sb.toString()"
            kotlin.jvm.internal.f0.o(r11, r1)     // Catch:{ all -> 0x00c9 }
            int r1 = r0.length()     // Catch:{ all -> 0x00c9 }
            if (r1 <= r4) goto L_0x00be
            r10.f()     // Catch:{ all -> 0x00c9 }
        L_0x00be:
            r0.setLength(r12)     // Catch:{ all -> 0x00c9 }
            monitor-exit(r10)
            return r11
        L_0x00c3:
            int r0 = r10.a()     // Catch:{ all -> 0x00c9 }
            goto L_0x0028
        L_0x00c9:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.l.d(java.io.InputStream, java.nio.charset.Charset):java.lang.String");
    }
}
