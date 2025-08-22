package androidx.camera.core;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.q1;
import java.nio.ByteBuffer;

@RequiresApi(21)
final class ImageProxyDownsampler {

    enum DownsamplingMethod {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    class a implements q1.a {

        /* renamed from: a  reason: collision with root package name */
        final ByteBuffer f3748a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f3749b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f3750c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f3751d;

        a(byte[] bArr, int i10, int i11) {
            this.f3749b = bArr;
            this.f3750c = i10;
            this.f3751d = i11;
            this.f3748a = ByteBuffer.wrap(bArr);
        }

        @NonNull
        public ByteBuffer f() {
            return this.f3748a;
        }

        public int g() {
            return this.f3750c;
        }

        public int h() {
            return this.f3751d;
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3752a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.ImageProxyDownsampler$DownsamplingMethod[] r0 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3752a = r0
                androidx.camera.core.ImageProxyDownsampler$DownsamplingMethod r1 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.NEAREST_NEIGHBOR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3752a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.ImageProxyDownsampler$DownsamplingMethod r1 = androidx.camera.core.ImageProxyDownsampler.DownsamplingMethod.AVERAGING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageProxyDownsampler.b.<clinit>():void");
        }
    }

    private static final class c extends j0 {

        /* renamed from: d  reason: collision with root package name */
        private final q1.a[] f3753d;

        /* renamed from: e  reason: collision with root package name */
        private final int f3754e;

        /* renamed from: f  reason: collision with root package name */
        private final int f3755f;

        c(q1 q1Var, q1.a[] aVarArr, int i10, int i11) {
            super(q1Var);
            this.f3753d = aVarArr;
            this.f3754e = i10;
            this.f3755f = i11;
        }

        @NonNull
        public q1.a[] U1() {
            return this.f3753d;
        }

        public int getHeight() {
            return this.f3755f;
        }

        public int getWidth() {
            return this.f3754e;
        }
    }

    private ImageProxyDownsampler() {
    }

    private static q1.a a(int i10, int i11, byte[] bArr) {
        return new a(bArr, i10, i11);
    }

    static j0 b(q1 q1Var, int i10, int i11, DownsamplingMethod downsamplingMethod) {
        byte[] bArr;
        q1 q1Var2 = q1Var;
        int i12 = i10;
        int i13 = i11;
        if (q1Var.getFormat() != 35) {
            throw new UnsupportedOperationException("Only YUV_420_888 format is currently supported.");
        } else if (q1Var.getWidth() < i12 || q1Var.getHeight() < i13) {
            throw new IllegalArgumentException("Downsampled dimension " + new Size(i12, i13) + " is not <= original dimension " + new Size(q1Var.getWidth(), q1Var.getHeight()) + com.alibaba.android.arouter.utils.b.f17338h);
        } else if (q1Var.getWidth() == i12 && q1Var.getHeight() == i13) {
            return new c(q1Var2, q1Var.U1(), i12, i13);
        } else {
            int[] iArr = {q1Var.getWidth(), q1Var.getWidth() / 2, q1Var.getWidth() / 2};
            int[] iArr2 = {q1Var.getHeight(), q1Var.getHeight() / 2, q1Var.getHeight() / 2};
            int i14 = i12 / 2;
            int[] iArr3 = {i12, i14, i14};
            int i15 = i13 / 2;
            int[] iArr4 = {i13, i15, i15};
            q1.a[] aVarArr = new q1.a[3];
            for (int i16 = 0; i16 < 3; i16++) {
                q1.a aVar = q1Var.U1()[i16];
                ByteBuffer f10 = aVar.f();
                byte[] bArr2 = new byte[(iArr3[i16] * iArr4[i16])];
                int i17 = b.f3752a[downsamplingMethod.ordinal()];
                if (i17 == 1) {
                    bArr = bArr2;
                    d(f10, iArr[i16], aVar.h(), aVar.g(), iArr2[i16], bArr, iArr3[i16], iArr4[i16]);
                } else if (i17 != 2) {
                    bArr = bArr2;
                } else {
                    int i18 = iArr[i16];
                    int h10 = aVar.h();
                    bArr = bArr2;
                    c(f10, i18, h10, aVar.g(), iArr2[i16], bArr, iArr3[i16], iArr4[i16]);
                }
                aVarArr[i16] = a(iArr3[i16], 1, bArr);
            }
            return new c(q1Var2, aVarArr, i12, i13);
        }
    }

    private static void c(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        ByteBuffer byteBuffer2 = byteBuffer;
        int i16 = i12;
        int i17 = i13;
        int i18 = i14;
        int i19 = i15;
        float f10 = ((float) i10) / ((float) i18);
        float f11 = ((float) i17) / ((float) i19);
        byte[] bArr2 = new byte[i16];
        byte[] bArr3 = new byte[i16];
        int[] iArr = new int[i18];
        int i20 = 0;
        for (int i21 = 0; i21 < i18; i21++) {
            iArr[i21] = ((int) (((float) i21) * f10)) * i11;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            int i22 = 0;
            while (i22 < i19) {
                int i23 = (int) (((float) i22) * f11);
                int i24 = i17 - 1;
                int i25 = i22 * i18;
                byteBuffer2.position(Math.min(i23, i24) * i16);
                byteBuffer2.get(bArr2, i20, Math.min(i16, byteBuffer.remaining()));
                byteBuffer2.position(Math.min(i23 + 1, i24) * i16);
                byteBuffer2.get(bArr3, i20, Math.min(i16, byteBuffer.remaining()));
                for (int i26 = i20; i26 < i18; i26++) {
                    int i27 = iArr[i26];
                    bArr[i25 + i26] = (byte) ((((((bArr2[i27] & 255) + (bArr2[i27 + i11] & 255)) + (bArr3[i27] & 255)) + (bArr3[i27 + i11] & 255)) / 4) & 255);
                }
                i22++;
                i20 = 0;
            }
        }
    }

    private static void d(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        float f10 = ((float) i10) / ((float) i14);
        float f11 = ((float) i13) / ((float) i15);
        byte[] bArr2 = new byte[i12];
        int[] iArr = new int[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            iArr[i16] = ((int) (((float) i16) * f10)) * i11;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            for (int i17 = 0; i17 < i15; i17++) {
                int i18 = i17 * i14;
                byteBuffer.position(Math.min((int) (((float) i17) * f11), i13 - 1) * i12);
                byteBuffer.get(bArr2, 0, Math.min(i12, byteBuffer.remaining()));
                for (int i19 = 0; i19 < i14; i19++) {
                    bArr[i18 + i19] = bArr2[iArr[i19]];
                }
            }
        }
    }
}
