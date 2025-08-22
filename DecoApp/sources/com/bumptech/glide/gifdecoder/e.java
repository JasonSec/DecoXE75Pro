package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

public class e implements GifDecoder {
    private static final String A = "e";
    private static final int B = 4096;
    private static final int C = -1;
    private static final int D = -1;
    private static final int E = 4;
    private static final int F = 255;
    @ColorInt
    private static final int G = 0;
    @ColorInt

    /* renamed from: f  reason: collision with root package name */
    private int[] f18563f;
    @ColorInt

    /* renamed from: g  reason: collision with root package name */
    private final int[] f18564g;

    /* renamed from: h  reason: collision with root package name */
    private final GifDecoder.a f18565h;

    /* renamed from: i  reason: collision with root package name */
    private ByteBuffer f18566i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f18567j;

    /* renamed from: k  reason: collision with root package name */
    private c f18568k;

    /* renamed from: l  reason: collision with root package name */
    private short[] f18569l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f18570m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f18571n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f18572o;
    @ColorInt

    /* renamed from: p  reason: collision with root package name */
    private int[] f18573p;

    /* renamed from: q  reason: collision with root package name */
    private int f18574q;

    /* renamed from: r  reason: collision with root package name */
    private b f18575r;

    /* renamed from: s  reason: collision with root package name */
    private Bitmap f18576s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f18577t;

    /* renamed from: u  reason: collision with root package name */
    private int f18578u;

    /* renamed from: v  reason: collision with root package name */
    private int f18579v;

    /* renamed from: w  reason: collision with root package name */
    private int f18580w;

    /* renamed from: x  reason: collision with root package name */
    private int f18581x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private Boolean f18582y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    private Bitmap.Config f18583z;

    public e(@NonNull GifDecoder.a aVar) {
        this.f18564g = new int[256];
        this.f18583z = Bitmap.Config.ARGB_8888;
        this.f18565h = aVar;
        this.f18575r = new b();
    }

    public e(@NonNull GifDecoder.a aVar, b bVar, ByteBuffer byteBuffer) {
        this(aVar, bVar, byteBuffer, 1);
    }

    public e(@NonNull GifDecoder.a aVar, b bVar, ByteBuffer byteBuffer, int i10) {
        this(aVar);
        m(bVar, byteBuffer, i10);
    }

    @ColorInt
    private int p(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f18579v + i10; i18++) {
            byte[] bArr = this.f18572o;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f18563f[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f18579v + i20; i21++) {
            byte[] bArr2 = this.f18572o;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f18563f[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void q(a aVar) {
        Boolean bool;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        a aVar2 = aVar;
        int[] iArr = this.f18573p;
        int i15 = aVar2.f18516d;
        int i16 = this.f18579v;
        int i17 = i15 / i16;
        int i18 = aVar2.f18514b / i16;
        int i19 = aVar2.f18515c / i16;
        int i20 = aVar2.f18513a / i16;
        boolean z10 = this.f18574q == 0;
        int i21 = this.f18581x;
        int i22 = this.f18580w;
        byte[] bArr = this.f18572o;
        int[] iArr2 = this.f18563f;
        Boolean bool2 = this.f18582y;
        int i23 = 8;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1;
        while (true) {
            bool = bool2;
            if (i25 >= i17) {
                break;
            }
            if (aVar2.f18517e) {
                if (i24 >= i17) {
                    int i27 = i26 + 1;
                    i10 = i17;
                    if (i27 == 2) {
                        i24 = 4;
                        i26 = i27;
                    } else if (i27 != 3) {
                        i26 = i27;
                        if (i27 == 4) {
                            i24 = 1;
                            i23 = 2;
                        }
                    } else {
                        i23 = 4;
                        i26 = i27;
                        i24 = 2;
                    }
                } else {
                    i10 = i17;
                }
                i11 = i24 + i23;
            } else {
                i10 = i17;
                i11 = i24;
                i24 = i25;
            }
            int i28 = i24 + i18;
            boolean z11 = i16 == 1;
            if (i28 < i22) {
                int i29 = i28 * i21;
                int i30 = i29 + i20;
                int i31 = i30 + i19;
                int i32 = i29 + i21;
                if (i32 < i31) {
                    i31 = i32;
                }
                i12 = i11;
                int i33 = i25 * i16 * aVar2.f18515c;
                if (z11) {
                    int i34 = i30;
                    while (true) {
                        i14 = i18;
                        if (i34 >= i31) {
                            break;
                        }
                        int i35 = iArr2[bArr[i33] & 255];
                        if (i35 != 0) {
                            iArr[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i33 += i16;
                        i34++;
                        i18 = i14;
                    }
                } else {
                    i14 = i18;
                    int i36 = ((i31 - i30) * i16) + i33;
                    int i37 = i30;
                    while (true) {
                        i13 = i19;
                        if (i37 >= i31) {
                            break;
                        }
                        int p10 = p(i33, i36, aVar2.f18515c);
                        if (p10 != 0) {
                            iArr[i37] = p10;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i33 += i16;
                        i37++;
                        i19 = i13;
                    }
                    bool2 = bool;
                    i25++;
                    i18 = i14;
                    i17 = i10;
                    i19 = i13;
                    i24 = i12;
                }
            } else {
                i12 = i11;
                i14 = i18;
            }
            i13 = i19;
            bool2 = bool;
            i25++;
            i18 = i14;
            i17 = i10;
            i19 = i13;
            i24 = i12;
        }
        if (this.f18582y == null) {
            this.f18582y = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void r(a aVar) {
        a aVar2 = aVar;
        int[] iArr = this.f18573p;
        int i10 = aVar2.f18516d;
        int i11 = aVar2.f18514b;
        int i12 = aVar2.f18515c;
        int i13 = aVar2.f18513a;
        boolean z10 = this.f18574q == 0;
        int i14 = this.f18581x;
        byte[] bArr = this.f18572o;
        int[] iArr2 = this.f18563f;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = aVar2.f18515c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int i22 = i10;
                byte b12 = b11 & 255;
                if (b12 != b10) {
                    int i23 = iArr2[b12];
                    if (i23 != 0) {
                        iArr[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                a aVar3 = aVar;
                i10 = i22;
            }
            int i24 = i10;
            i15++;
            aVar2 = aVar;
        }
        Boolean bool = this.f18582y;
        this.f18582y = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f18582y == null && z10 && b10 != -1));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v14, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r7v13, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void s(com.bumptech.glide.gifdecoder.a r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            if (r1 == 0) goto L_0x000d
            java.nio.ByteBuffer r2 = r0.f18566i
            int r3 = r1.f18522j
            r2.position(r3)
        L_0x000d:
            if (r1 != 0) goto L_0x0016
            com.bumptech.glide.gifdecoder.b r1 = r0.f18575r
            int r2 = r1.f18531f
            int r1 = r1.f18532g
            goto L_0x001a
        L_0x0016:
            int r2 = r1.f18515c
            int r1 = r1.f18516d
        L_0x001a:
            int r2 = r2 * r1
            byte[] r1 = r0.f18572o
            if (r1 == 0) goto L_0x0022
            int r1 = r1.length
            if (r1 >= r2) goto L_0x002a
        L_0x0022:
            com.bumptech.glide.gifdecoder.GifDecoder$a r1 = r0.f18565h
            byte[] r1 = r1.b(r2)
            r0.f18572o = r1
        L_0x002a:
            byte[] r1 = r0.f18572o
            short[] r3 = r0.f18569l
            r4 = 4096(0x1000, float:5.74E-42)
            if (r3 != 0) goto L_0x0036
            short[] r3 = new short[r4]
            r0.f18569l = r3
        L_0x0036:
            short[] r3 = r0.f18569l
            byte[] r5 = r0.f18570m
            if (r5 != 0) goto L_0x0040
            byte[] r5 = new byte[r4]
            r0.f18570m = r5
        L_0x0040:
            byte[] r5 = r0.f18570m
            byte[] r6 = r0.f18571n
            if (r6 != 0) goto L_0x004c
            r6 = 4097(0x1001, float:5.741E-42)
            byte[] r6 = new byte[r6]
            r0.f18571n = r6
        L_0x004c:
            byte[] r6 = r0.f18571n
            int r7 = r28.w()
            r8 = 1
            int r9 = r8 << r7
            int r10 = r9 + 1
            int r11 = r9 + 2
            int r7 = r7 + r8
            int r12 = r8 << r7
            int r12 = r12 - r8
            r13 = 0
            r14 = r13
        L_0x005f:
            if (r14 >= r9) goto L_0x0069
            r3[r14] = r13
            byte r15 = (byte) r14
            r5[r14] = r15
            int r14 = r14 + 1
            goto L_0x005f
        L_0x0069:
            byte[] r14 = r0.f18567j
            r15 = -1
            r23 = r7
            r21 = r11
            r22 = r12
            r16 = r13
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r25 = r20
            r26 = r25
            r24 = r15
        L_0x0082:
            if (r13 >= r2) goto L_0x014b
            if (r16 != 0) goto L_0x0093
            int r16 = r28.v()
            if (r16 > 0) goto L_0x0091
            r3 = 3
            r0.f18578u = r3
            goto L_0x014b
        L_0x0091:
            r17 = 0
        L_0x0093:
            byte r4 = r14[r17]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r18
            int r19 = r19 + r4
            int r18 = r18 + 8
            int r17 = r17 + 1
            int r16 = r16 + -1
            r4 = r18
            r8 = r21
            r15 = r23
            r0 = r24
            r23 = r7
            r7 = r25
        L_0x00ad:
            if (r4 < r15) goto L_0x0135
            r24 = r11
            r11 = r19 & r22
            int r19 = r19 >> r15
            int r4 = r4 - r15
            if (r11 != r9) goto L_0x00c1
            r22 = r12
            r15 = r23
            r8 = r24
            r11 = r8
            r0 = -1
            goto L_0x00ad
        L_0x00c1:
            if (r11 != r10) goto L_0x00d8
            r18 = r4
            r25 = r7
            r21 = r8
            r7 = r23
            r11 = r24
            r4 = 4096(0x1000, float:5.74E-42)
            r8 = 1
            r24 = r0
            r23 = r15
            r15 = -1
            r0 = r28
            goto L_0x0082
        L_0x00d8:
            r25 = r4
            r4 = -1
            if (r0 != r4) goto L_0x00ec
            byte r0 = r5[r11]
            r1[r20] = r0
            int r20 = r20 + 1
            int r13 = r13 + 1
            r0 = r11
            r7 = r0
            r11 = r24
            r4 = r25
            goto L_0x00ad
        L_0x00ec:
            if (r11 < r8) goto L_0x00f5
            byte r7 = (byte) r7
            r6[r26] = r7
            int r26 = r26 + 1
            r7 = r0
            goto L_0x00f6
        L_0x00f5:
            r7 = r11
        L_0x00f6:
            if (r7 < r9) goto L_0x0101
            byte r21 = r5[r7]
            r6[r26] = r21
            int r26 = r26 + 1
            short r7 = r3[r7]
            goto L_0x00f6
        L_0x0101:
            byte r7 = r5[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r7
            r1[r20] = r4
        L_0x0108:
            int r20 = r20 + 1
            int r13 = r13 + 1
            if (r26 <= 0) goto L_0x0115
            int r26 = r26 + -1
            byte r27 = r6[r26]
            r1[r20] = r27
            goto L_0x0108
        L_0x0115:
            r27 = r6
            r6 = 4096(0x1000, float:5.74E-42)
            if (r8 >= r6) goto L_0x012c
            short r0 = (short) r0
            r3[r8] = r0
            r5[r8] = r4
            int r8 = r8 + 1
            r0 = r8 & r22
            if (r0 != 0) goto L_0x012c
            if (r8 >= r6) goto L_0x012c
            int r15 = r15 + 1
            int r22 = r22 + r8
        L_0x012c:
            r0 = r11
            r11 = r24
            r4 = r25
            r6 = r27
            goto L_0x00ad
        L_0x0135:
            r25 = r4
            r24 = r0
            r21 = r8
            r18 = r25
            r4 = 4096(0x1000, float:5.74E-42)
            r8 = 1
            r0 = r28
            r25 = r7
            r7 = r23
            r23 = r15
            r15 = -1
            goto L_0x0082
        L_0x014b:
            r13 = r20
            r0 = 0
            java.util.Arrays.fill(r1, r13, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.e.s(com.bumptech.glide.gifdecoder.a):void");
    }

    @NonNull
    private c t() {
        if (this.f18568k == null) {
            this.f18568k = new c();
        }
        return this.f18568k;
    }

    private Bitmap u() {
        Boolean bool = this.f18582y;
        Bitmap c10 = this.f18565h.c(this.f18581x, this.f18580w, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f18583z);
        c10.setHasAlpha(true);
        return c10;
    }

    private int v() {
        int w10 = w();
        if (w10 <= 0) {
            return w10;
        }
        ByteBuffer byteBuffer = this.f18566i;
        byteBuffer.get(this.f18567j, 0, Math.min(w10, byteBuffer.remaining()));
        return w10;
    }

    private int w() {
        return this.f18566i.get() & 255;
    }

    private Bitmap x(a aVar, a aVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f18573p;
        int i12 = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f18576s;
            if (bitmap2 != null) {
                this.f18565h.a(bitmap2);
            }
            this.f18576s = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f18519g == 3 && this.f18576s == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && (i11 = aVar2.f18519g) > 0) {
            if (i11 == 2) {
                if (!aVar.f18518f) {
                    b bVar = this.f18575r;
                    int i13 = bVar.f18537l;
                    if (aVar.f18523k == null || bVar.f18535j != aVar.f18520h) {
                        i12 = i13;
                    }
                }
                int i14 = aVar2.f18516d;
                int i15 = this.f18579v;
                int i16 = i14 / i15;
                int i17 = aVar2.f18514b / i15;
                int i18 = aVar2.f18515c / i15;
                int i19 = aVar2.f18513a / i15;
                int i20 = this.f18581x;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f18581x;
                }
            } else if (i11 == 3 && (bitmap = this.f18576s) != null) {
                int i25 = this.f18581x;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f18580w);
            }
        }
        s(aVar);
        if (aVar.f18517e || this.f18579v != 1) {
            q(aVar);
        } else {
            r(aVar);
        }
        if (this.f18577t && ((i10 = aVar.f18519g) == 0 || i10 == 1)) {
            if (this.f18576s == null) {
                this.f18576s = u();
            }
            Bitmap bitmap3 = this.f18576s;
            int i26 = this.f18581x;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f18580w);
        }
        Bitmap u10 = u();
        int i27 = this.f18581x;
        u10.setPixels(iArr, 0, i27, 0, 0, i27, this.f18580w);
        return u10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e3, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized android.graphics.Bitmap a() {
        /*
            r8 = this;
            monitor-enter(r8)
            com.bumptech.glide.gifdecoder.b r0 = r8.f18575r     // Catch:{ all -> 0x00e4 }
            int r0 = r0.f18528c     // Catch:{ all -> 0x00e4 }
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L_0x000d
            int r0 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            if (r0 >= 0) goto L_0x0039
        L_0x000d:
            java.lang.String r0 = A     // Catch:{ all -> 0x00e4 }
            boolean r3 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r3 == 0) goto L_0x0037
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r3.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = "Unable to decode frame, frameCount="
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            com.bumptech.glide.gifdecoder.b r4 = r8.f18575r     // Catch:{ all -> 0x00e4 }
            int r4 = r4.f18528c     // Catch:{ all -> 0x00e4 }
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = ", framePointer="
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            int r4 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r3)     // Catch:{ all -> 0x00e4 }
        L_0x0037:
            r8.f18578u = r2     // Catch:{ all -> 0x00e4 }
        L_0x0039:
            int r0 = r8.f18578u     // Catch:{ all -> 0x00e4 }
            r3 = 0
            if (r0 == r2) goto L_0x00c4
            r4 = 2
            if (r0 != r4) goto L_0x0043
            goto L_0x00c4
        L_0x0043:
            r0 = 0
            r8.f18578u = r0     // Catch:{ all -> 0x00e4 }
            byte[] r5 = r8.f18567j     // Catch:{ all -> 0x00e4 }
            if (r5 != 0) goto L_0x0054
            com.bumptech.glide.gifdecoder.GifDecoder$a r5 = r8.f18565h     // Catch:{ all -> 0x00e4 }
            r6 = 255(0xff, float:3.57E-43)
            byte[] r5 = r5.b(r6)     // Catch:{ all -> 0x00e4 }
            r8.f18567j = r5     // Catch:{ all -> 0x00e4 }
        L_0x0054:
            com.bumptech.glide.gifdecoder.b r5 = r8.f18575r     // Catch:{ all -> 0x00e4 }
            java.util.List<com.bumptech.glide.gifdecoder.a> r5 = r5.f18530e     // Catch:{ all -> 0x00e4 }
            int r6 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            java.lang.Object r5 = r5.get(r6)     // Catch:{ all -> 0x00e4 }
            com.bumptech.glide.gifdecoder.a r5 = (com.bumptech.glide.gifdecoder.a) r5     // Catch:{ all -> 0x00e4 }
            int r6 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            int r6 = r6 - r2
            if (r6 < 0) goto L_0x0070
            com.bumptech.glide.gifdecoder.b r7 = r8.f18575r     // Catch:{ all -> 0x00e4 }
            java.util.List<com.bumptech.glide.gifdecoder.a> r7 = r7.f18530e     // Catch:{ all -> 0x00e4 }
            java.lang.Object r6 = r7.get(r6)     // Catch:{ all -> 0x00e4 }
            com.bumptech.glide.gifdecoder.a r6 = (com.bumptech.glide.gifdecoder.a) r6     // Catch:{ all -> 0x00e4 }
            goto L_0x0071
        L_0x0070:
            r6 = r3
        L_0x0071:
            int[] r7 = r5.f18523k     // Catch:{ all -> 0x00e4 }
            if (r7 == 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            com.bumptech.glide.gifdecoder.b r7 = r8.f18575r     // Catch:{ all -> 0x00e4 }
            int[] r7 = r7.f18526a     // Catch:{ all -> 0x00e4 }
        L_0x007a:
            r8.f18563f = r7     // Catch:{ all -> 0x00e4 }
            if (r7 != 0) goto L_0x00a0
            java.lang.String r0 = A     // Catch:{ all -> 0x00e4 }
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x009c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r1.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = "No valid color table found for frame #"
            r1.append(r4)     // Catch:{ all -> 0x00e4 }
            int r4 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            r1.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00e4 }
        L_0x009c:
            r8.f18578u = r2     // Catch:{ all -> 0x00e4 }
            monitor-exit(r8)
            return r3
        L_0x00a0:
            boolean r1 = r5.f18518f     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x00be
            int[] r1 = r8.f18564g     // Catch:{ all -> 0x00e4 }
            int r2 = r7.length     // Catch:{ all -> 0x00e4 }
            java.lang.System.arraycopy(r7, r0, r1, r0, r2)     // Catch:{ all -> 0x00e4 }
            int[] r1 = r8.f18564g     // Catch:{ all -> 0x00e4 }
            r8.f18563f = r1     // Catch:{ all -> 0x00e4 }
            int r2 = r5.f18520h     // Catch:{ all -> 0x00e4 }
            r1[r2] = r0     // Catch:{ all -> 0x00e4 }
            int r0 = r5.f18519g     // Catch:{ all -> 0x00e4 }
            if (r0 != r4) goto L_0x00be
            int r0 = r8.f18574q     // Catch:{ all -> 0x00e4 }
            if (r0 != 0) goto L_0x00be
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00e4 }
            r8.f18582y = r0     // Catch:{ all -> 0x00e4 }
        L_0x00be:
            android.graphics.Bitmap r0 = r8.x(r5, r6)     // Catch:{ all -> 0x00e4 }
            monitor-exit(r8)
            return r0
        L_0x00c4:
            java.lang.String r0 = A     // Catch:{ all -> 0x00e4 }
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x00e2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r1.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r2 = "Unable to decode frame, status="
            r1.append(r2)     // Catch:{ all -> 0x00e4 }
            int r2 = r8.f18578u     // Catch:{ all -> 0x00e4 }
            r1.append(r2)     // Catch:{ all -> 0x00e4 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00e4 }
        L_0x00e2:
            monitor-exit(r8)
            return r3
        L_0x00e4:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.e.a():android.graphics.Bitmap");
    }

    public void b() {
        this.f18574q = (this.f18574q + 1) % this.f18575r.f18528c;
    }

    public int c() {
        return this.f18575r.f18528c;
    }

    public void clear() {
        this.f18575r = null;
        byte[] bArr = this.f18572o;
        if (bArr != null) {
            this.f18565h.e(bArr);
        }
        int[] iArr = this.f18573p;
        if (iArr != null) {
            this.f18565h.f(iArr);
        }
        Bitmap bitmap = this.f18576s;
        if (bitmap != null) {
            this.f18565h.a(bitmap);
        }
        this.f18576s = null;
        this.f18566i = null;
        this.f18582y = null;
        byte[] bArr2 = this.f18567j;
        if (bArr2 != null) {
            this.f18565h.e(bArr2);
        }
    }

    public void d(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f18583z = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    public int e(int i10) {
        if (i10 >= 0) {
            b bVar = this.f18575r;
            if (i10 < bVar.f18528c) {
                return bVar.f18530e.get(i10).f18521i;
            }
        }
        return -1;
    }

    public int f() {
        int i10 = this.f18575r.f18538m;
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Deprecated
    public int g() {
        int i10 = this.f18575r.f18538m;
        if (i10 == -1) {
            return 1;
        }
        return i10;
    }

    @NonNull
    public ByteBuffer getData() {
        return this.f18566i;
    }

    public int getHeight() {
        return this.f18575r.f18532g;
    }

    public int getStatus() {
        return this.f18578u;
    }

    public int getWidth() {
        return this.f18575r.f18531f;
    }

    public synchronized void h(@NonNull b bVar, @NonNull byte[] bArr) {
        k(bVar, ByteBuffer.wrap(bArr));
    }

    public int i() {
        int i10;
        if (this.f18575r.f18528c <= 0 || (i10 = this.f18574q) < 0) {
            return 0;
        }
        return e(i10);
    }

    public void j() {
        this.f18574q = -1;
    }

    public synchronized void k(@NonNull b bVar, @NonNull ByteBuffer byteBuffer) {
        m(bVar, byteBuffer, 1);
    }

    public int l() {
        return this.f18574q;
    }

    public synchronized void m(@NonNull b bVar, @NonNull ByteBuffer byteBuffer, int i10) {
        if (i10 > 0) {
            int highestOneBit = Integer.highestOneBit(i10);
            this.f18578u = 0;
            this.f18575r = bVar;
            this.f18574q = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f18566i = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.f18566i.order(ByteOrder.LITTLE_ENDIAN);
            this.f18577t = false;
            Iterator<a> it2 = bVar.f18530e.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().f18519g == 3) {
                        this.f18577t = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f18579v = highestOneBit;
            int i11 = bVar.f18531f;
            this.f18581x = i11 / highestOneBit;
            int i12 = bVar.f18532g;
            this.f18580w = i12 / highestOneBit;
            this.f18572o = this.f18565h.b(i11 * i12);
            this.f18573p = this.f18565h.d(this.f18581x * this.f18580w);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
        }
    }

    public int n() {
        return this.f18575r.f18538m;
    }

    public int o() {
        return this.f18566i.limit() + this.f18572o.length + (this.f18573p.length * 4);
    }

    public int read(@Nullable InputStream inputStream, int i10) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10 > 0 ? i10 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr, 0, 16384);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e10) {
                Log.w(A, "Error reading data from stream", e10);
            }
        } else {
            this.f18578u = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                Log.w(A, "Error closing stream", e11);
            }
        }
        return this.f18578u;
    }

    public synchronized int read(@Nullable byte[] bArr) {
        b d10 = t().r(bArr).d();
        this.f18575r = d10;
        if (bArr != null) {
            h(d10, bArr);
        }
        return this.f18578u;
    }
}
