package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.mlkit.vision.common.InputImage;
import java.util.List;

@KeepForSdk
public class c {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0086  */
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.mlkit.vision.common.InputImage a(@androidx.annotation.NonNull com.google.android.odml.image.MlImage r13) {
        /*
            java.util.List r0 = r13.a()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.odml.image.e r0 = (com.google.android.odml.image.e) r0
            int r2 = r0.b()
            r3 = 1
            if (r2 == r3) goto L_0x00b7
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L_0x006a
            r0 = 3
            if (r2 == r0) goto L_0x001b
            goto L_0x00dc
        L_0x001b:
            android.media.Image r2 = com.google.android.odml.image.f.a(r13)
            int r4 = r2.getFormat()
            r5 = 256(0x100, float:3.59E-43)
            if (r4 != r5) goto L_0x0036
            android.media.Image$Plane[] r0 = r2.getPlanes()
            r0 = r0[r1]
            java.nio.ByteBuffer r0 = r0.getBuffer()
            int r0 = r0.limit()
            goto L_0x0047
        L_0x0036:
            android.media.Image$Plane[] r4 = r2.getPlanes()
            r1 = r4[r1]
            java.nio.ByteBuffer r1 = r1.getBuffer()
            int r1 = r1.limit()
            int r1 = r1 * r0
            int r0 = r1 / 2
        L_0x0047:
            r9 = r0
            int r3 = r2.getFormat()
            r4 = 5
            long r5 = android.os.SystemClock.elapsedRealtime()
            int r7 = r13.getHeight()
            int r8 = r13.getWidth()
            int r10 = r13.e()
            h(r3, r4, r5, r7, r8, r9, r10)
            int r13 = r13.e()
            com.google.mlkit.vision.common.InputImage r4 = com.google.mlkit.vision.common.InputImage.e(r2, r13)
            goto L_0x00dc
        L_0x006a:
            java.nio.ByteBuffer r1 = com.google.android.odml.image.c.a(r13)
            int r0 = r0.a()
            r2 = 4
            if (r0 == r2) goto L_0x007e
            r2 = 5
            if (r0 == r2) goto L_0x007a
            r0 = r4
            goto L_0x0084
        L_0x007a:
            r0 = 842094169(0x32315659, float:1.0322389E-8)
            goto L_0x0080
        L_0x007e:
            r0 = 17
        L_0x0080:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x0084:
            if (r0 == 0) goto L_0x00dc
            int r5 = r0.intValue()
            r6 = 3
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r9 = r13.getHeight()
            int r10 = r13.getWidth()
            int r11 = r1.limit()
            int r12 = r13.e()
            h(r5, r6, r7, r9, r10, r11, r12)
            int r2 = r13.getWidth()
            int r3 = r13.getHeight()
            int r13 = r13.e()
            int r0 = r0.intValue()
            com.google.mlkit.vision.common.InputImage r4 = com.google.mlkit.vision.common.InputImage.c(r1, r2, r3, r13, r0)
            goto L_0x00dc
        L_0x00b7:
            android.graphics.Bitmap r0 = com.google.android.odml.image.a.a(r13)
            r1 = -1
            r2 = 1
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r5 = r13.getHeight()
            int r6 = r13.getWidth()
            int r7 = r0.getAllocationByteCount()
            int r8 = r13.e()
            h(r1, r2, r3, r5, r6, r7, r8)
            int r13 = r13.e()
            com.google.mlkit.vision.common.InputImage r4 = com.google.mlkit.vision.common.InputImage.a(r0, r13)
        L_0x00dc:
            if (r4 == 0) goto L_0x00e1
            com.google.android.gms.internal.mlkit_vision_common.zzmw.zza()
        L_0x00e1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.common.internal.c.a(com.google.android.odml.image.MlImage):com.google.mlkit.vision.common.InputImage");
    }

    @KeepForSdk
    public static int b(@InputImage.ImageFormat int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 35;
            if (i10 != 35) {
                i11 = InputImage.f26667j;
                if (i10 != 842094169) {
                    return 0;
                }
            }
        }
        return i11;
    }

    @KeepForSdk
    public static int c(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 90) {
            return 1;
        }
        if (i10 == 180) {
            return 2;
        }
        if (i10 == 270) {
            return 3;
        }
        throw new IllegalArgumentException("Invalid rotation: " + i10);
    }

    @KeepForSdk
    public static void d(@NonNull Point[] pointArr, @NonNull Matrix matrix) {
        int length = pointArr.length;
        float[] fArr = new float[(length + length)];
        for (int i10 = 0; i10 < pointArr.length; i10++) {
            Point point = pointArr[i10];
            int i11 = i10 + i10;
            fArr[i11] = (float) point.x;
            fArr[i11 + 1] = (float) point.y;
        }
        matrix.mapPoints(fArr);
        for (int i12 = 0; i12 < pointArr.length; i12++) {
            int i13 = i12 + i12;
            pointArr[i12].set((int) fArr[i13], (int) fArr[i13 + 1]);
        }
    }

    @KeepForSdk
    public static void e(@NonNull PointF pointF, @NonNull Matrix matrix) {
        float[] fArr = {pointF.x, pointF.y};
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
    }

    @KeepForSdk
    public static void f(@NonNull List<PointF> list, @NonNull Matrix matrix) {
        int size = list.size();
        float[] fArr = new float[(size + size)];
        for (int i10 = 0; i10 < list.size(); i10++) {
            int i11 = i10 + i10;
            fArr[i11] = list.get(i10).x;
            fArr[i11 + 1] = list.get(i10).y;
        }
        matrix.mapPoints(fArr);
        for (int i12 = 0; i12 < list.size(); i12++) {
            int i13 = i12 + i12;
            list.get(i12).set(fArr[i13], fArr[i13 + 1]);
        }
    }

    @KeepForSdk
    public static void g(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    private static void h(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        zzmu.zzb(zzms.zzb("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }
}
