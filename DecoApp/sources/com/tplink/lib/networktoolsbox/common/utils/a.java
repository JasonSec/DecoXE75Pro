package com.tplink.lib.networktoolsbox.common.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.os.Environment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/a;", "", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/d1;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0435a f54046a = new C0435a((u) null);

    /* renamed from: b  reason: collision with root package name */
    public static final int f54047b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f54048c = 2;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0007R\u0014\u0010\u000f\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/a$a;", "", "", "data", "", "width", "height", "Landroid/graphics/Bitmap;", "a", "Landroid/media/Image;", "image", "", "c", "colorFormat", "b", "COLOR_FormatI420", "I", "COLOR_FormatNV21", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.lib.networktoolsbox.common.utils.a$a  reason: collision with other inner class name */
    public static final class C0435a {
        private C0435a() {
        }

        public /* synthetic */ C0435a(u uVar) {
            this();
        }

        private final Bitmap a(byte[] bArr, int i10, int i11) {
            YuvImage yuvImage = new YuvImage(bArr, 17, i10, i11, (int[]) null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, i10, i11), 80, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
            f0.o(decodeByteArray, "decodeByteArray(jdata, 0…ze, bitmapFactoryOptions)");
            return decodeByteArray;
        }

        private final boolean c(Image image) {
            int format = image.getFormat();
            return format == 17 || format == 35 || format == 842094169;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x009c  */
        @androidx.annotation.RequiresApi(21)
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final byte[] b(@org.jetbrains.annotations.NotNull android.media.Image r21, int r22) {
            /*
                r20 = this;
                r0 = r22
                java.lang.String r1 = "image"
                r2 = r21
                kotlin.jvm.internal.f0.p(r2, r1)
                r1 = 2
                r3 = 0
                r4 = 1
                if (r0 == r4) goto L_0x0013
                if (r0 != r1) goto L_0x0011
                goto L_0x0013
            L_0x0011:
                r5 = r3
                goto L_0x0014
            L_0x0013:
                r5 = r4
            L_0x0014:
                if (r5 == 0) goto L_0x00fd
                boolean r5 = r20.c(r21)
                if (r5 == 0) goto L_0x00e2
                android.graphics.Rect r5 = r21.getCropRect()
                int r6 = r21.getFormat()
                int r7 = r5.width()
                int r8 = r5.height()
                android.media.Image$Plane[] r2 = r21.getPlanes()
                int r9 = r7 * r8
                int r6 = android.graphics.ImageFormat.getBitsPerPixel(r6)
                int r6 = r6 * r9
                int r6 = r6 / 8
                byte[] r6 = new byte[r6]
                r10 = r2[r3]
                int r10 = r10.getRowStride()
                byte[] r10 = new byte[r10]
                int r11 = r2.length
                r12 = r3
                r13 = r12
                r14 = r4
            L_0x0047:
                if (r12 >= r11) goto L_0x00e1
                if (r12 == 0) goto L_0x0069
                if (r12 == r4) goto L_0x005d
                if (r12 == r1) goto L_0x0050
                goto L_0x006b
            L_0x0050:
                if (r0 == r4) goto L_0x0057
                if (r0 == r1) goto L_0x0055
                goto L_0x006b
            L_0x0055:
                r14 = r1
                goto L_0x0067
            L_0x0057:
                double r13 = (double) r9
                r15 = 4608308318706860032(0x3ff4000000000000, double:1.25)
                double r13 = r13 * r15
                int r13 = (int) r13
                goto L_0x006a
            L_0x005d:
                if (r0 == r4) goto L_0x0066
                if (r0 == r1) goto L_0x0062
                goto L_0x006b
            L_0x0062:
                int r13 = r9 + 1
                r14 = r1
                goto L_0x006b
            L_0x0066:
                r14 = r4
            L_0x0067:
                r13 = r9
                goto L_0x006b
            L_0x0069:
                r13 = r3
            L_0x006a:
                r14 = r4
            L_0x006b:
                r15 = r2[r12]
                java.nio.ByteBuffer r15 = r15.getBuffer()
                r16 = r2[r12]
                int r16 = r16.getRowStride()
                r17 = r2[r12]
                int r1 = r17.getPixelStride()
                if (r12 != 0) goto L_0x0082
                r17 = r3
                goto L_0x0084
            L_0x0082:
                r17 = r4
            L_0x0084:
                int r3 = r7 >> r17
                int r4 = r8 >> r17
                int r0 = r5.top
                int r0 = r0 >> r17
                int r0 = r0 * r16
                r21 = r2
                int r2 = r5.left
                int r2 = r2 >> r17
                int r2 = r2 * r1
                int r0 = r0 + r2
                r15.position(r0)
                r0 = 0
            L_0x009a:
                if (r0 >= r4) goto L_0x00d4
                r2 = 1
                if (r1 != r2) goto L_0x00a9
                if (r14 != r2) goto L_0x00a9
                r15.get(r6, r13, r3)
                int r13 = r13 + r3
                r18 = r5
                r5 = r3
                goto L_0x00c1
            L_0x00a9:
                int r17 = r3 + -1
                int r17 = r17 * r1
                r18 = r5
                int r5 = r17 + 1
                r2 = 0
                r15.get(r10, r2, r5)
            L_0x00b5:
                if (r2 >= r3) goto L_0x00c1
                int r19 = r2 * r1
                byte r19 = r10[r19]
                r6[r13] = r19
                int r13 = r13 + r14
                int r2 = r2 + 1
                goto L_0x00b5
            L_0x00c1:
                int r2 = r4 + -1
                if (r0 >= r2) goto L_0x00cf
                int r2 = r15.position()
                int r2 = r2 + r16
                int r2 = r2 - r5
                r15.position(r2)
            L_0x00cf:
                int r0 = r0 + 1
                r5 = r18
                goto L_0x009a
            L_0x00d4:
                r18 = r5
                int r12 = r12 + 1
                r2 = r21
                r0 = r22
                r1 = 2
                r3 = 0
                r4 = 1
                goto L_0x0047
            L_0x00e1:
                return r6
            L_0x00e2:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r3 = "can't convert Image to byte array, format "
                r1.append(r3)
                int r2 = r21.getFormat()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x00fd:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "only support COLOR_FormatI420 and COLOR_FormatNV21"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.a.C0435a.b(android.media.Image, int):byte[]");
        }
    }

    private final void a(Bitmap bitmap) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(Environment.getExternalStorageDirectory(), "test.jpg"));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException | IOException e10) {
            e10.printStackTrace();
        }
    }
}
