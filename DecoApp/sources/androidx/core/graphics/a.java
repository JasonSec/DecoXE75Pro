package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;

public final class a {

    @RequiresApi(17)
    /* renamed from: androidx.core.graphics.a$a  reason: collision with other inner class name */
    static class C0064a {
        private C0064a() {
        }

        @DoNotInline
        static boolean a(Bitmap bitmap) {
            return bitmap.hasMipMap();
        }

        @DoNotInline
        static void b(Bitmap bitmap, boolean z10) {
            bitmap.setHasMipMap(z10);
        }
    }

    @RequiresApi(19)
    static class b {
        private b() {
        }

        @DoNotInline
        static int a(Bitmap bitmap) {
            return bitmap.getAllocationByteCount();
        }
    }

    @RequiresApi(27)
    static class c {
        private c() {
        }

        @DoNotInline
        static Bitmap a(Bitmap bitmap) {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                return bitmap;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (Build.VERSION.SDK_INT >= 31) {
                config = e.a(bitmap);
            }
            return bitmap.copy(config, true);
        }

        @DoNotInline
        static Bitmap b(int i10, int i11, Bitmap bitmap, boolean z10) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace a10 = bitmap.getColorSpace();
            ColorSpace a11 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (z10 && !bitmap.getColorSpace().equals(a11)) {
                config = Bitmap.Config.RGBA_F16;
                a10 = a11;
            } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                config = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    config = e.a(bitmap);
                }
            }
            return Bitmap.createBitmap(i10, i11, config, bitmap.hasAlpha(), a10);
        }

        @DoNotInline
        static boolean c(Bitmap bitmap) {
            return bitmap.getConfig() == Bitmap.Config.RGBA_F16 && bitmap.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB));
        }
    }

    @RequiresApi(29)
    static class d {
        private d() {
        }

        @DoNotInline
        static void a(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }
    }

    @RequiresApi(31)
    static class e {
        private e() {
        }

        @DoNotInline
        static Bitmap.Config a(Bitmap bitmap) {
            return l.a(k.a(bitmap)) == 22 ? Bitmap.Config.RGBA_F16 : Bitmap.Config.ARGB_8888;
        }
    }

    private a() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x019d, code lost:
        if (androidx.core.graphics.a.c.c(r11) == false) goto L_0x01af;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap a(@androidx.annotation.NonNull android.graphics.Bitmap r21, int r22, int r23, @androidx.annotation.Nullable android.graphics.Rect r24, boolean r25) {
        /*
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            if (r1 <= 0) goto L_0x0202
            if (r2 <= 0) goto L_0x0202
            if (r3 == 0) goto L_0x0035
            boolean r4 = r24.isEmpty()
            if (r4 != 0) goto L_0x002d
            int r4 = r3.left
            if (r4 < 0) goto L_0x002d
            int r4 = r3.right
            int r5 = r21.getWidth()
            if (r4 > r5) goto L_0x002d
            int r4 = r3.top
            if (r4 < 0) goto L_0x002d
            int r4 = r3.bottom
            int r5 = r21.getHeight()
            if (r4 > r5) goto L_0x002d
            goto L_0x0035
        L_0x002d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "srcRect must be contained by srcBm!"
            r0.<init>(r1)
            throw r0
        L_0x0035:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 27
            if (r4 < r5) goto L_0x0040
            android.graphics.Bitmap r6 = androidx.core.graphics.a.c.a(r21)
            goto L_0x0041
        L_0x0040:
            r6 = r0
        L_0x0041:
            if (r3 == 0) goto L_0x0048
            int r7 = r24.width()
            goto L_0x004c
        L_0x0048:
            int r7 = r21.getWidth()
        L_0x004c:
            if (r3 == 0) goto L_0x0053
            int r8 = r24.height()
            goto L_0x0057
        L_0x0053:
            int r8 = r21.getHeight()
        L_0x0057:
            float r9 = (float) r1
            float r10 = (float) r7
            float r9 = r9 / r10
            float r10 = (float) r2
            float r11 = (float) r8
            float r10 = r10 / r11
            if (r3 == 0) goto L_0x0062
            int r12 = r3.left
            goto L_0x0063
        L_0x0062:
            r12 = 0
        L_0x0063:
            if (r3 == 0) goto L_0x0068
            int r3 = r3.top
            goto L_0x0069
        L_0x0068:
            r3 = 0
        L_0x0069:
            r13 = 1
            if (r12 != 0) goto L_0x008c
            if (r3 != 0) goto L_0x008c
            int r14 = r21.getWidth()
            if (r1 != r14) goto L_0x008c
            int r14 = r21.getHeight()
            if (r2 != r14) goto L_0x008c
            boolean r1 = r21.isMutable()
            if (r1 == 0) goto L_0x008b
            if (r0 != r6) goto L_0x008b
            android.graphics.Bitmap$Config r1 = r21.getConfig()
            android.graphics.Bitmap r0 = r0.copy(r1, r13)
            return r0
        L_0x008b:
            return r6
        L_0x008c:
            android.graphics.Paint r14 = new android.graphics.Paint
            r14.<init>(r13)
            r14.setFilterBitmap(r13)
            r15 = 29
            if (r4 < r15) goto L_0x009c
            androidx.core.graphics.a.d.a(r14)
            goto L_0x00a6
        L_0x009c:
            android.graphics.PorterDuffXfermode r15 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC
            r15.<init>(r11)
            r14.setXfermode(r15)
        L_0x00a6:
            if (r7 != r1) goto L_0x00bf
            if (r8 != r2) goto L_0x00bf
            android.graphics.Bitmap$Config r0 = r6.getConfig()
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r1, r2, r0)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r0)
            int r2 = -r12
            float r2 = (float) r2
            int r3 = -r3
            float r3 = (float) r3
            r1.drawBitmap(r6, r2, r3, r14)
            return r0
        L_0x00bf:
            r16 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r16 = java.lang.Math.log(r16)
            r11 = 1065353216(0x3f800000, float:1.0)
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r24 = r14
            double r13 = (double) r9
            double r13 = java.lang.Math.log(r13)
            double r13 = r13 / r16
            if (r15 <= 0) goto L_0x00d9
            double r13 = java.lang.Math.ceil(r13)
            goto L_0x00dd
        L_0x00d9:
            double r13 = java.lang.Math.floor(r13)
        L_0x00dd:
            int r9 = (int) r13
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 <= 0) goto L_0x00ee
            double r10 = (double) r10
            double r10 = java.lang.Math.log(r10)
            double r10 = r10 / r16
            double r10 = java.lang.Math.ceil(r10)
            goto L_0x00f9
        L_0x00ee:
            double r10 = (double) r10
            double r10 = java.lang.Math.log(r10)
            double r10 = r10 / r16
            double r10 = java.lang.Math.floor(r10)
        L_0x00f9:
            int r10 = (int) r10
            if (r25 == 0) goto L_0x0130
            if (r4 < r5) goto L_0x0130
            boolean r4 = androidx.core.graphics.a.c.c(r21)
            if (r4 != 0) goto L_0x0130
            r4 = 1
            if (r9 <= 0) goto L_0x010c
            int r11 = e(r7, r1, r4, r9)
            goto L_0x010d
        L_0x010c:
            r11 = r7
        L_0x010d:
            if (r10 <= 0) goto L_0x0114
            int r13 = e(r8, r2, r4, r10)
            goto L_0x0115
        L_0x0114:
            r13 = r8
        L_0x0115:
            android.graphics.Bitmap r11 = androidx.core.graphics.a.c.b(r11, r13, r0, r4)
            android.graphics.Canvas r13 = new android.graphics.Canvas
            r13.<init>(r11)
            int r12 = -r12
            float r12 = (float) r12
            int r3 = -r3
            float r3 = (float) r3
            r14 = r24
            r13.drawBitmap(r6, r12, r3, r14)
            r13 = r4
            r3 = 0
            r12 = 0
            r20 = r11
            r11 = r6
            r6 = r20
            goto L_0x0135
        L_0x0130:
            r14 = r24
            r4 = 1
            r11 = 0
            r13 = 0
        L_0x0135:
            android.graphics.Rect r15 = new android.graphics.Rect
            r15.<init>(r12, r3, r7, r8)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r12 = r9
            r16 = r10
        L_0x0142:
            if (r12 != 0) goto L_0x014f
            if (r16 == 0) goto L_0x0147
            goto L_0x014f
        L_0x0147:
            if (r11 == r0) goto L_0x014e
            if (r11 == 0) goto L_0x014e
            r11.recycle()
        L_0x014e:
            return r6
        L_0x014f:
            if (r12 >= 0) goto L_0x0154
            int r12 = r12 + 1
            goto L_0x0158
        L_0x0154:
            if (r12 <= 0) goto L_0x0158
            int r12 = r12 + -1
        L_0x0158:
            if (r16 >= 0) goto L_0x015d
            int r16 = r16 + 1
            goto L_0x0161
        L_0x015d:
            if (r16 <= 0) goto L_0x0161
            int r16 = r16 + -1
        L_0x0161:
            r4 = r16
            int r5 = e(r7, r1, r12, r9)
            r24 = r14
            int r14 = e(r8, r2, r4, r10)
            r18 = r15
            r15 = 0
            r3.set(r15, r15, r5, r14)
            if (r12 != 0) goto L_0x0179
            if (r4 != 0) goto L_0x0179
            r5 = 1
            goto L_0x017a
        L_0x0179:
            r5 = r15
        L_0x017a:
            if (r11 == 0) goto L_0x018a
            int r14 = r11.getWidth()
            if (r14 != r1) goto L_0x018a
            int r14 = r11.getHeight()
            if (r14 != r2) goto L_0x018a
            r14 = 1
            goto L_0x018b
        L_0x018a:
            r14 = r15
        L_0x018b:
            if (r11 == 0) goto L_0x01ad
            if (r11 == r0) goto L_0x01ad
            if (r25 == 0) goto L_0x01a0
            int r15 = android.os.Build.VERSION.SDK_INT
            r19 = r3
            r3 = 27
            if (r15 < r3) goto L_0x01a2
            boolean r3 = androidx.core.graphics.a.c.c(r11)
            if (r3 == 0) goto L_0x01af
            goto L_0x01a2
        L_0x01a0:
            r19 = r3
        L_0x01a2:
            if (r5 == 0) goto L_0x01a9
            if (r14 == 0) goto L_0x01af
            if (r13 == 0) goto L_0x01a9
            goto L_0x01af
        L_0x01a9:
            r3 = r11
            r15 = 27
            goto L_0x01e2
        L_0x01ad:
            r19 = r3
        L_0x01af:
            if (r11 == r0) goto L_0x01b6
            if (r11 == 0) goto L_0x01b6
            r11.recycle()
        L_0x01b6:
            if (r12 <= 0) goto L_0x01ba
            r3 = r13
            goto L_0x01bb
        L_0x01ba:
            r3 = r12
        L_0x01bb:
            int r3 = e(r7, r1, r3, r9)
            if (r4 <= 0) goto L_0x01c3
            r11 = r13
            goto L_0x01c4
        L_0x01c3:
            r11 = r4
        L_0x01c4:
            int r11 = e(r8, r2, r11, r10)
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 27
            if (r14 < r15) goto L_0x01da
            if (r25 == 0) goto L_0x01d4
            if (r5 != 0) goto L_0x01d4
            r5 = 1
            goto L_0x01d5
        L_0x01d4:
            r5 = 0
        L_0x01d5:
            android.graphics.Bitmap r3 = androidx.core.graphics.a.c.b(r3, r11, r0, r5)
            goto L_0x01e2
        L_0x01da:
            android.graphics.Bitmap$Config r5 = r6.getConfig()
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r11, r5)
        L_0x01e2:
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r3)
            r11 = r24
            r14 = r18
            r15 = r19
            r5.drawBitmap(r6, r14, r15, r11)
            r14.set(r15)
            r16 = r4
            r4 = 1
            r5 = 27
            r20 = r6
            r6 = r3
            r3 = r15
            r15 = r14
            r14 = r11
            r11 = r20
            goto L_0x0142
        L_0x0202:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "dstW and dstH must be > 0!"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.a.a(android.graphics.Bitmap, int, int, android.graphics.Rect, boolean):android.graphics.Bitmap");
    }

    public static int b(@NonNull Bitmap bitmap) {
        return b.a(bitmap);
    }

    public static boolean c(@NonNull Bitmap bitmap) {
        return C0064a.a(bitmap);
    }

    public static void d(@NonNull Bitmap bitmap, boolean z10) {
        C0064a.b(bitmap, z10);
    }

    @VisibleForTesting
    public static int e(int i10, int i11, int i12, int i13) {
        return i12 == 0 ? i11 : i12 > 0 ? i10 * (1 << (i13 - i12)) : i11 << ((-i12) - 1);
    }
}
