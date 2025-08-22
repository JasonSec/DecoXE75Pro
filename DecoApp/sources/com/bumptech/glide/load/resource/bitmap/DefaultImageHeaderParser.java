package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public final class DefaultImageHeaderParser implements ImageHeaderParser {
    private static final int A = 1635150182;
    private static final int B = 1635150195;

    /* renamed from: b  reason: collision with root package name */
    private static final String f19252b = "DfltImageHeaderParser";

    /* renamed from: c  reason: collision with root package name */
    private static final int f19253c = 4671814;

    /* renamed from: d  reason: collision with root package name */
    private static final int f19254d = -1991225785;

    /* renamed from: e  reason: collision with root package name */
    static final int f19255e = 65496;

    /* renamed from: f  reason: collision with root package name */
    private static final int f19256f = 19789;

    /* renamed from: g  reason: collision with root package name */
    private static final int f19257g = 18761;

    /* renamed from: h  reason: collision with root package name */
    private static final String f19258h = "Exif\u0000\u0000";

    /* renamed from: i  reason: collision with root package name */
    static final byte[] f19259i = f19258h.getBytes(Charset.forName("UTF-8"));

    /* renamed from: j  reason: collision with root package name */
    private static final int f19260j = 218;

    /* renamed from: k  reason: collision with root package name */
    private static final int f19261k = 217;

    /* renamed from: l  reason: collision with root package name */
    static final int f19262l = 255;

    /* renamed from: m  reason: collision with root package name */
    static final int f19263m = 225;

    /* renamed from: n  reason: collision with root package name */
    private static final int f19264n = 274;

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f19265o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: p  reason: collision with root package name */
    private static final int f19266p = 1380533830;

    /* renamed from: q  reason: collision with root package name */
    private static final int f19267q = 1464156752;

    /* renamed from: r  reason: collision with root package name */
    private static final int f19268r = 1448097792;

    /* renamed from: s  reason: collision with root package name */
    private static final int f19269s = -256;

    /* renamed from: t  reason: collision with root package name */
    private static final int f19270t = 255;

    /* renamed from: u  reason: collision with root package name */
    private static final int f19271u = 88;

    /* renamed from: v  reason: collision with root package name */
    private static final int f19272v = 76;

    /* renamed from: w  reason: collision with root package name */
    private static final int f19273w = 2;

    /* renamed from: x  reason: collision with root package name */
    private static final int f19274x = 16;

    /* renamed from: y  reason: collision with root package name */
    private static final int f19275y = 8;

    /* renamed from: z  reason: collision with root package name */
    private static final int f19276z = 1718909296;

    private interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int b(byte[] bArr, int i10) throws IOException;

        short c() throws IOException;

        long skip(long j10) throws IOException;
    }

    private static final class a implements Reader {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f19277a;

        a(ByteBuffer byteBuffer) {
            this.f19277a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() throws Reader.EndOfFileException {
            return (c() << 8) | c();
        }

        public int b(byte[] bArr, int i10) {
            int min = Math.min(i10, this.f19277a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f19277a.get(bArr, 0, min);
            return min;
        }

        public short c() throws Reader.EndOfFileException {
            if (this.f19277a.remaining() >= 1) {
                return (short) (this.f19277a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        public long skip(long j10) {
            int min = (int) Math.min((long) this.f19277a.remaining(), j10);
            ByteBuffer byteBuffer = this.f19277a;
            byteBuffer.position(byteBuffer.position() + min);
            return (long) min;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f19278a;

        b(byte[] bArr, int i10) {
            this.f19278a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        private boolean c(int i10, int i11) {
            return this.f19278a.remaining() - i10 >= i11;
        }

        /* access modifiers changed from: package-private */
        public short a(int i10) {
            if (c(i10, 2)) {
                return this.f19278a.getShort(i10);
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int b(int i10) {
            if (c(i10, 4)) {
                return this.f19278a.getInt(i10);
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int d() {
            return this.f19278a.remaining();
        }

        /* access modifiers changed from: package-private */
        public void e(ByteOrder byteOrder) {
            this.f19278a.order(byteOrder);
        }
    }

    private static final class c implements Reader {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f19279a;

        c(InputStream inputStream) {
            this.f19279a = inputStream;
        }

        public int a() throws IOException {
            return (c() << 8) | c();
        }

        public int b(byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f19279a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 != 0 || i12 != -1) {
                return i11;
            }
            throw new Reader.EndOfFileException();
        }

        public short c() throws IOException {
            int read = this.f19279a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0;
            }
            long j11 = j10;
            while (j11 > 0) {
                long skip = this.f19279a.skip(j11);
                if (skip <= 0) {
                    if (this.f19279a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j11 -= skip;
            }
            return j10 - j11;
        }
    }

    private static int e(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    private int f(Reader reader, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        byte[] bArr;
        try {
            int a10 = reader.a();
            if (!h(a10)) {
                if (Log.isLoggable(f19252b, 3)) {
                    Log.d(f19252b, "Parser doesn't handle magic number: " + a10);
                }
                return -1;
            }
            int j10 = j(reader);
            if (j10 == -1) {
                if (Log.isLoggable(f19252b, 3)) {
                    Log.d(f19252b, "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            bArr = (byte[]) bVar.c(j10, byte[].class);
            int l10 = l(reader, bArr, j10);
            bVar.e(bArr);
            return l10;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        } catch (Throwable th2) {
            bVar.e(bArr);
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        return com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0039 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.bumptech.glide.load.ImageHeaderParser.ImageType g(com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader r6) throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r6.a()     // Catch:{ EndOfFileException -> 0x00a9 }
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto L_0x000c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.JPEG     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x000c:
            int r0 = r0 << 8
            short r1 = r6.c()     // Catch:{ EndOfFileException -> 0x00a9 }
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L_0x001b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.GIF     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x001b:
            int r0 = r0 << 8
            short r1 = r6.c()     // Catch:{ EndOfFileException -> 0x00a9 }
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L_0x003c
            r0 = 21
            r6.skip(r0)     // Catch:{ EndOfFileException -> 0x00a9 }
            short r6 = r6.c()     // Catch:{ EndOfFileException -> 0x0039 }
            r0 = 3
            if (r6 < r0) goto L_0x0036
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG_A     // Catch:{ EndOfFileException -> 0x0039 }
            goto L_0x0038
        L_0x0036:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG     // Catch:{ EndOfFileException -> 0x0039 }
        L_0x0038:
            return r6
        L_0x0039:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x003c:
            r1 = 1380533830(0x52494646, float:2.16116855E11)
            if (r0 == r1) goto L_0x0046
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = r5.m(r6, r0)     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x0046:
            r0 = 4
            r6.skip(r0)     // Catch:{ EndOfFileException -> 0x00a9 }
            int r2 = r6.a()     // Catch:{ EndOfFileException -> 0x00a9 }
            int r2 = r2 << 16
            int r3 = r6.a()     // Catch:{ EndOfFileException -> 0x00a9 }
            r2 = r2 | r3
            r3 = 1464156752(0x57454250, float:2.16888601E14)
            if (r2 == r3) goto L_0x005e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x005e:
            int r2 = r6.a()     // Catch:{ EndOfFileException -> 0x00a9 }
            int r2 = r2 << 16
            int r3 = r6.a()     // Catch:{ EndOfFileException -> 0x00a9 }
            r2 = r2 | r3
            r3 = r2 & -256(0xffffffffffffff00, float:NaN)
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r3 == r4) goto L_0x0073
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x0073:
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 88
            if (r2 != r3) goto L_0x0091
            r6.skip(r0)     // Catch:{ EndOfFileException -> 0x00a9 }
            short r6 = r6.c()     // Catch:{ EndOfFileException -> 0x00a9 }
            r0 = r6 & 2
            if (r0 == 0) goto L_0x0087
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_WEBP     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x0087:
            r6 = r6 & 16
            if (r6 == 0) goto L_0x008e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP_A     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x008e:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x0091:
            r3 = 76
            if (r2 != r3) goto L_0x00a6
            r6.skip(r0)     // Catch:{ EndOfFileException -> 0x00a9 }
            short r6 = r6.c()     // Catch:{ EndOfFileException -> 0x00a9 }
            r6 = r6 & 8
            if (r6 == 0) goto L_0x00a3
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP_A     // Catch:{ EndOfFileException -> 0x00a9 }
            goto L_0x00a5
        L_0x00a3:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch:{ EndOfFileException -> 0x00a9 }
        L_0x00a5:
            return r6
        L_0x00a6:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch:{ EndOfFileException -> 0x00a9 }
            return r6
        L_0x00a9:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.g(com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    private static boolean h(int i10) {
        return (i10 & f19255e) == f19255e || i10 == f19256f || i10 == f19257g;
    }

    private boolean i(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > f19259i.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f19259i;
                if (i11 >= bArr2.length) {
                    break;
                } else if (bArr[i11] != bArr2[i11]) {
                    return false;
                } else {
                    i11++;
                }
            }
        }
        return z10;
    }

    private int j(Reader reader) throws IOException {
        short c10;
        int a10;
        long j10;
        long skip;
        do {
            short c11 = reader.c();
            if (c11 != 255) {
                if (Log.isLoggable(f19252b, 3)) {
                    Log.d(f19252b, "Unknown segmentId=" + c11);
                }
                return -1;
            }
            c10 = reader.c();
            if (c10 == f19260j) {
                return -1;
            }
            if (c10 == f19261k) {
                if (Log.isLoggable(f19252b, 3)) {
                    Log.d(f19252b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a10 = reader.a() - 2;
            if (c10 == 225) {
                return a10;
            }
            j10 = (long) a10;
            skip = reader.skip(j10);
        } while (skip == j10);
        if (Log.isLoggable(f19252b, 3)) {
            Log.d(f19252b, "Unable to skip enough data, type: " + c10 + ", wanted to skip: " + a10 + ", but actually skipped: " + skip);
        }
        return -1;
    }

    private static int k(b bVar) {
        ByteOrder byteOrder;
        String str;
        StringBuilder sb2;
        String str2;
        short a10 = bVar.a(6);
        if (a10 != f19257g) {
            if (a10 != f19256f && Log.isLoggable(f19252b, 3)) {
                Log.d(f19252b, "Unknown endianness = " + a10);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.e(byteOrder);
        int b10 = bVar.b(10) + 6;
        short a11 = bVar.a(b10);
        for (int i10 = 0; i10 < a11; i10++) {
            int e10 = e(b10, i10);
            short a12 = bVar.a(e10);
            if (a12 == f19264n) {
                short a13 = bVar.a(e10 + 2);
                if (a13 >= 1 && a13 <= 12) {
                    int b11 = bVar.b(e10 + 4);
                    if (b11 >= 0) {
                        if (Log.isLoggable(f19252b, 3)) {
                            Log.d(f19252b, "Got tagIndex=" + i10 + " tagType=" + a12 + " formatCode=" + a13 + " componentCount=" + b11);
                        }
                        int i11 = b11 + f19265o[a13];
                        if (i11 <= 4) {
                            int i12 = e10 + 8;
                            if (i12 < 0 || i12 > bVar.d()) {
                                if (Log.isLoggable(f19252b, 3)) {
                                    str = "Illegal tagValueOffset=" + i12 + " tagType=" + a12;
                                    Log.d(f19252b, str);
                                }
                            } else if (i11 >= 0 && i11 + i12 <= bVar.d()) {
                                return bVar.a(i12);
                            } else {
                                if (Log.isLoggable(f19252b, 3)) {
                                    sb2 = new StringBuilder();
                                    sb2.append("Illegal number of bytes for TI tag data tagType=");
                                    sb2.append(a12);
                                    str = sb2.toString();
                                    Log.d(f19252b, str);
                                }
                            }
                        } else if (Log.isLoggable(f19252b, 3)) {
                            sb2 = new StringBuilder();
                            str2 = "Got byte count > 4, not orientation, continuing, formatCode=";
                        }
                    } else if (Log.isLoggable(f19252b, 3)) {
                        str = "Negative tiff component count";
                        Log.d(f19252b, str);
                    }
                } else if (Log.isLoggable(f19252b, 3)) {
                    sb2 = new StringBuilder();
                    str2 = "Got invalid format code = ";
                }
                sb2.append(str2);
                sb2.append(a13);
                str = sb2.toString();
                Log.d(f19252b, str);
            }
        }
        return -1;
    }

    private int l(Reader reader, byte[] bArr, int i10) throws IOException {
        int b10 = reader.b(bArr, i10);
        if (b10 != i10) {
            if (Log.isLoggable(f19252b, 3)) {
                Log.d(f19252b, "Unable to read exif segment data, length: " + i10 + ", actually read: " + b10);
            }
            return -1;
        } else if (i(bArr, i10)) {
            return k(new b(bArr, i10));
        } else {
            if (Log.isLoggable(f19252b, 3)) {
                Log.d(f19252b, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    private ImageHeaderParser.ImageType m(Reader reader, int i10) throws IOException {
        if (((reader.a() << 16) | reader.a()) != f19276z) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int a10 = (reader.a() << 16) | reader.a();
        if (a10 == B) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i11 = 0;
        boolean z10 = a10 == A;
        reader.skip(4);
        int i12 = i10 - 16;
        if (i12 % 4 == 0) {
            while (i11 < 5 && i12 > 0) {
                int a11 = (reader.a() << 16) | reader.a();
                if (a11 == B) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (a11 == A) {
                    z10 = true;
                }
                i11++;
                i12 -= 4;
            }
        }
        return z10 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }

    @NonNull
    public ImageHeaderParser.ImageType a(@NonNull ByteBuffer byteBuffer) throws IOException {
        return g(new a((ByteBuffer) m.d(byteBuffer)));
    }

    public int b(@NonNull ByteBuffer byteBuffer, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        return f(new a((ByteBuffer) m.d(byteBuffer)), (com.bumptech.glide.load.engine.bitmap_recycle.b) m.d(bVar));
    }

    @NonNull
    public ImageHeaderParser.ImageType c(@NonNull InputStream inputStream) throws IOException {
        return g(new c((InputStream) m.d(inputStream)));
    }

    public int d(@NonNull InputStream inputStream, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        return f(new c((InputStream) m.d(inputStream)), (com.bumptech.glide.load.engine.bitmap_recycle.b) m.d(bVar));
    }
}
