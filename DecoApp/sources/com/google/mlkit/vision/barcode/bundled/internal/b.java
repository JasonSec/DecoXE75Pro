package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbk;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbu;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.barhopper.deeplearning.c;
import com.google.barhopper.deeplearning.d;
import com.google.barhopper.deeplearning.f;
import com.google.barhopper.deeplearning.g;
import com.google.barhopper.deeplearning.i;
import com.google.barhopper.deeplearning.j;
import com.google.barhopper.deeplearning.l;
import com.google.barhopper.deeplearning.n;
import com.google.barhopper.deeplearning.o;
import com.google.photos.vision.barhopper.a;
import com.google.photos.vision.barhopper.d0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class b extends zzbk {

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f26518d = {5, 7, 7, 7, 5, 5};

    /* renamed from: e  reason: collision with root package name */
    private static final double[][] f26519e = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    /* renamed from: a  reason: collision with root package name */
    private final Context f26520a;

    /* renamed from: b  reason: collision with root package name */
    private final RecognitionOptions f26521b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private BarhopperV3 f26522c;

    b(Context context, zzbc zzbc) {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        this.f26521b = recognitionOptions;
        this.f26520a = context;
        recognitionOptions.g(zzbc.zza());
        recognitionOptions.k(zzbc.zzb());
    }

    @Nullable
    private static zzap a(@Nullable d0 d0Var, @Nullable String str, String str2) {
        String str3 = null;
        if (d0Var == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        int d10 = d0Var.d();
        int zzd = d0Var.zzd();
        int a10 = d0Var.a();
        int b10 = d0Var.b();
        int zzc = d0Var.zzc();
        int c10 = d0Var.c();
        boolean g10 = d0Var.g();
        if (matcher.find()) {
            str3 = matcher.group(1);
        }
        return new zzap(d10, zzd, a10, b10, zzc, c10, g10, str3);
    }

    private final a e(ByteBuffer byteBuffer, zzbu zzbu) {
        BarhopperV3 barhopperV3 = (BarhopperV3) Preconditions.checkNotNull(this.f26522c);
        if (((ByteBuffer) Preconditions.checkNotNull(byteBuffer)).isDirect()) {
            return barhopperV3.h(zzbu.zzd(), zzbu.zza(), byteBuffer, this.f26521b);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.j(zzbu.zzd(), zzbu.zza(), byteBuffer.array(), this.f26521b);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.j(zzbu.zzd(), zzbu.zza(), bArr, this.f26521b);
    }

    /* JADX WARNING: type inference failed for: r4v54, types: [com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List zzb(com.google.android.gms.dynamic.IObjectWrapper r55, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbu r56) {
        /*
            r54 = this;
            r0 = r54
            r1 = r56
            int r2 = r56.zzb()
            r3 = -1
            r4 = 0
            if (r2 == r3) goto L_0x0057
            r5 = 17
            if (r2 == r5) goto L_0x004c
            r5 = 35
            if (r2 == r5) goto L_0x0035
            r5 = 842094169(0x32315659, float:1.0322389E-8)
            if (r2 != r5) goto L_0x001a
            goto L_0x004c
        L_0x001a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            int r1 = r56.zzb()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unsupported image format: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x0035:
            java.lang.Object r2 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r55)
            android.media.Image r2 = (android.media.Image) r2
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            android.media.Image r2 = (android.media.Image) r2
            android.media.Image$Plane[] r2 = r2.getPlanes()
            r2 = r2[r4]
            java.nio.ByteBuffer r2 = r2.getBuffer()
            goto L_0x0052
        L_0x004c:
            java.lang.Object r2 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r55)
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
        L_0x0052:
            com.google.photos.vision.barhopper.a r2 = r0.e(r2, r1)
            goto L_0x006b
        L_0x0057:
            com.google.android.libraries.barhopper.BarhopperV3 r2 = r0.f26522c
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            com.google.android.libraries.barhopper.BarhopperV3 r2 = (com.google.android.libraries.barhopper.BarhopperV3) r2
            java.lang.Object r5 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r55)
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            com.google.android.libraries.barhopper.RecognitionOptions r6 = r0.f26521b
            com.google.photos.vision.barhopper.a r2 = r2.l(r5, r6)
        L_0x006b:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.google.mlkit.vision.common.internal.e r6 = com.google.mlkit.vision.common.internal.e.b()
            int r7 = r56.zzd()
            int r8 = r56.zza()
            int r9 = r56.zzc()
            android.graphics.Matrix r6 = r6.e(r7, r8, r9)
            java.util.List r2 = r2.c()
            java.util.Iterator r2 = r2.iterator()
        L_0x008c:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x046e
            java.lang.Object r7 = r2.next()
            com.google.photos.vision.barhopper.s r7 = (com.google.photos.vision.barhopper.s) r7
            int r8 = r7.b()
            r9 = 8
            r10 = 1
            if (r8 <= 0) goto L_0x010c
            if (r6 == 0) goto L_0x010c
            float[] r8 = new float[r9]
            java.util.List r11 = r7.n()
            int r12 = r7.b()
            r13 = r4
        L_0x00ae:
            if (r13 >= r12) goto L_0x00d0
            java.lang.Object r14 = r11.get(r13)
            com.google.photos.vision.barhopper.g r14 = (com.google.photos.vision.barhopper.g) r14
            int r14 = r14.a()
            float r14 = (float) r14
            int r15 = r13 + r13
            r8[r15] = r14
            int r15 = r15 + r10
            java.lang.Object r14 = r11.get(r13)
            com.google.photos.vision.barhopper.g r14 = (com.google.photos.vision.barhopper.g) r14
            int r14 = r14.b()
            float r14 = (float) r14
            r8[r15] = r14
            int r13 = r13 + 1
            goto L_0x00ae
        L_0x00d0:
            r6.mapPoints(r8)
            int r11 = r56.zzc()
            r13 = r4
        L_0x00d8:
            if (r13 >= r12) goto L_0x010c
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdx r7 = r7.zzG()
            com.google.photos.vision.barhopper.r r7 = (com.google.photos.vision.barhopper.r) r7
            int r14 = r13 + r11
            int r14 = r14 % r12
            int r15 = r13 + r13
            com.google.photos.vision.barhopper.f r9 = com.google.photos.vision.barhopper.g.c()
            r4 = r8[r15]
            int r4 = (int) r4
            r9.a(r4)
            int r15 = r15 + r10
            r4 = r8[r15]
            int r4 = (int) r4
            r9.b(r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed r4 = r9.zzj()
            com.google.photos.vision.barhopper.g r4 = (com.google.photos.vision.barhopper.g) r4
            r7.a(r14, r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzed r4 = r7.zzj()
            r7 = r4
            com.google.photos.vision.barhopper.s r7 = (com.google.photos.vision.barhopper.s) r7
            int r13 = r13 + 1
            r4 = 0
            r9 = 8
            goto L_0x00d8
        L_0x010c:
            boolean r4 = r7.s()
            if (r4 == 0) goto L_0x012f
            com.google.photos.vision.barhopper.o0 r4 = r7.g()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat
            int r11 = r4.c()
            int r11 = r11 + r3
            java.lang.String r12 = r4.zzc()
            java.lang.String r13 = r4.zze()
            java.lang.String r4 = r4.zzd()
            r9.<init>(r11, r12, r13, r4)
            r24 = r9
            goto L_0x0131
        L_0x012f:
            r24 = 0
        L_0x0131:
            boolean r4 = r7.u()
            if (r4 == 0) goto L_0x014c
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci r4 = r7.zzb()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw
            int r11 = r4.zzd()
            int r11 = r11 + r3
            java.lang.String r4 = r4.zzc()
            r9.<init>(r11, r4)
            r25 = r9
            goto L_0x014e
        L_0x014c:
            r25 = 0
        L_0x014e:
            boolean r4 = r7.v()
            if (r4 == 0) goto L_0x0168
            com.google.photos.vision.barhopper.i r4 = r7.i()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax
            java.lang.String r11 = r4.zzc()
            java.lang.String r4 = r4.zzd()
            r9.<init>(r11, r4)
            r26 = r9
            goto L_0x016a
        L_0x0168:
            r26 = 0
        L_0x016a:
            boolean r4 = r7.x()
            if (r4 == 0) goto L_0x0189
            com.google.photos.vision.barhopper.q r4 = r7.k()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaz r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaz
            java.lang.String r11 = r4.zzd()
            java.lang.String r12 = r4.zzc()
            int r4 = r4.c()
            int r4 = r4 + r3
            r9.<init>(r11, r12, r4)
            r27 = r9
            goto L_0x018b
        L_0x0189:
            r27 = 0
        L_0x018b:
            boolean r4 = r7.w()
            if (r4 == 0) goto L_0x01a5
            com.google.photos.vision.barhopper.l r4 = r7.j()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay
            java.lang.String r11 = r4.zzc()
            java.lang.String r4 = r4.zzd()
            r9.<init>(r11, r4)
            r28 = r9
            goto L_0x01a7
        L_0x01a5:
            r28 = 0
        L_0x01a7:
            boolean r4 = r7.t()
            if (r4 == 0) goto L_0x01c1
            com.google.photos.vision.barhopper.e r4 = r7.h()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau
            double r11 = r4.a()
            double r13 = r4.b()
            r9.<init>(r11, r13)
            r29 = r9
            goto L_0x01c3
        L_0x01c1:
            r29 = 0
        L_0x01c3:
            boolean r4 = r7.p()
            if (r4 == 0) goto L_0x0225
            com.google.photos.vision.barhopper.f0 r4 = r7.d()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq
            java.lang.String r31 = r4.zzj()
            java.lang.String r32 = r4.zze()
            java.lang.String r33 = r4.zzf()
            java.lang.String r34 = r4.zzh()
            java.lang.String r35 = r4.zzi()
            com.google.photos.vision.barhopper.d0 r11 = r4.b()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r12 = r7.l()
            boolean r12 = r12.zzn()
            if (r12 == 0) goto L_0x01fa
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r12 = r7.l()
            java.lang.String r12 = r12.zzu()
            goto L_0x01fb
        L_0x01fa:
            r12 = 0
        L_0x01fb:
            java.lang.String r13 = "DTSTART:([0-9TZ]*)"
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap r36 = a(r11, r12, r13)
            com.google.photos.vision.barhopper.d0 r4 = r4.a()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = r7.l()
            boolean r11 = r11.zzn()
            if (r11 == 0) goto L_0x0218
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = r7.l()
            java.lang.String r11 = r11.zzu()
            goto L_0x0219
        L_0x0218:
            r11 = 0
        L_0x0219:
            java.lang.String r12 = "DTEND:([0-9TZ]*)"
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap r37 = a(r4, r11, r12)
            r30 = r9
            r30.<init>(r31, r32, r33, r34, r35, r36, r37)
            goto L_0x0227
        L_0x0225:
            r30 = 0
        L_0x0227:
            boolean r4 = r7.q()
            if (r4 == 0) goto L_0x0351
            com.google.photos.vision.barhopper.h0 r4 = r7.e()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar r9 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcd r11 = r4.zza()
            if (r11 == 0) goto L_0x025f
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav r12 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav
            java.lang.String r32 = r11.zzd()
            java.lang.String r33 = r11.zzi()
            java.lang.String r34 = r11.zzh()
            java.lang.String r35 = r11.zzc()
            java.lang.String r36 = r11.zzf()
            java.lang.String r37 = r11.zze()
            java.lang.String r38 = r11.zzj()
            r31 = r12
            r31.<init>(r32, r33, r34, r35, r36, r37, r38)
            r32 = r12
            goto L_0x0261
        L_0x025f:
            r32 = 0
        L_0x0261:
            java.lang.String r33 = r4.zzd()
            java.lang.String r34 = r4.zze()
            java.util.List r11 = r4.e()
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L_0x0276
            r35 = 0
            goto L_0x02a4
        L_0x0276:
            int r12 = r11.size()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw[] r12 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw[r12]
            r13 = 0
        L_0x027d:
            int r14 = r11.size()
            if (r13 >= r14) goto L_0x02a2
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw r14 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw
            java.lang.Object r15 = r11.get(r13)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci r15 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci) r15
            int r15 = r15.zzd()
            int r15 = r15 + r3
            java.lang.Object r17 = r11.get(r13)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci r17 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci) r17
            java.lang.String r8 = r17.zzc()
            r14.<init>(r15, r8)
            r12[r13] = r14
            int r13 = r13 + 1
            goto L_0x027d
        L_0x02a2:
            r35 = r12
        L_0x02a4:
            java.util.List r8 = r4.d()
            boolean r11 = r8.isEmpty()
            if (r11 == 0) goto L_0x02b1
            r36 = 0
            goto L_0x02f5
        L_0x02b1:
            int r11 = r8.size()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat[] r11 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat[r11]
            r12 = 0
        L_0x02b8:
            int r13 = r8.size()
            if (r12 >= r13) goto L_0x02f3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat r13 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat
            java.lang.Object r14 = r8.get(r12)
            com.google.photos.vision.barhopper.o0 r14 = (com.google.photos.vision.barhopper.o0) r14
            int r14 = r14.c()
            int r14 = r14 + r3
            java.lang.Object r15 = r8.get(r12)
            com.google.photos.vision.barhopper.o0 r15 = (com.google.photos.vision.barhopper.o0) r15
            java.lang.String r15 = r15.zzc()
            java.lang.Object r17 = r8.get(r12)
            com.google.photos.vision.barhopper.o0 r17 = (com.google.photos.vision.barhopper.o0) r17
            java.lang.String r10 = r17.zze()
            java.lang.Object r17 = r8.get(r12)
            com.google.photos.vision.barhopper.o0 r17 = (com.google.photos.vision.barhopper.o0) r17
            java.lang.String r3 = r17.zzd()
            r13.<init>(r14, r15, r10, r3)
            r11[r12] = r13
            int r12 = r12 + 1
            r3 = -1
            r10 = 1
            goto L_0x02b8
        L_0x02f3:
            r36 = r11
        L_0x02f5:
            java.util.List r3 = r4.f()
            r8 = 0
            java.lang.String[] r10 = new java.lang.String[r8]
            java.lang.Object[] r3 = r3.toArray(r10)
            r37 = r3
            java.lang.String[] r37 = (java.lang.String[]) r37
            java.util.List r3 = r4.c()
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0312
            r13 = 0
            r38 = 0
            goto L_0x034b
        L_0x0312:
            int r4 = r3.size()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao[] r4 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao[r4]
            r8 = 0
        L_0x0319:
            int r10 = r3.size()
            if (r8 >= r10) goto L_0x0348
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao r10 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao
            java.lang.Object r11 = r3.get(r8)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcb r11 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcb) r11
            int r11 = r11.zzc()
            r12 = -1
            int r11 = r11 + r12
            java.lang.Object r12 = r3.get(r8)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcb r12 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcb) r12
            java.util.List r12 = r12.zzb()
            r13 = 0
            java.lang.String[] r14 = new java.lang.String[r13]
            java.lang.Object[] r12 = r12.toArray(r14)
            java.lang.String[] r12 = (java.lang.String[]) r12
            r10.<init>(r11, r12)
            r4[r8] = r10
            int r8 = r8 + 1
            goto L_0x0319
        L_0x0348:
            r13 = 0
            r38 = r4
        L_0x034b:
            r31 = r9
            r31.<init>(r32, r33, r34, r35, r36, r37, r38)
            goto L_0x0354
        L_0x0351:
            r13 = 0
            r31 = 0
        L_0x0354:
            boolean r3 = r7.r()
            if (r3 == 0) goto L_0x03a0
            com.google.photos.vision.barhopper.j0 r3 = r7.f()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas r4 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas
            java.lang.String r40 = r3.zzi()
            java.lang.String r41 = r3.c()
            java.lang.String r42 = r3.i()
            java.lang.String r43 = r3.g()
            java.lang.String r44 = r3.d()
            java.lang.String r45 = r3.zze()
            java.lang.String r46 = r3.zzc()
            java.lang.String r47 = r3.zzd()
            java.lang.String r48 = r3.zzf()
            java.lang.String r49 = r3.h()
            java.lang.String r50 = r3.e()
            java.lang.String r51 = r3.zzj()
            java.lang.String r52 = r3.zzh()
            java.lang.String r53 = r3.f()
            r39 = r4
            r39.<init>(r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53)
            r32 = r4
            goto L_0x03a2
        L_0x03a0:
            r32 = 0
        L_0x03a2:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba r3 = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba
            int r4 = r7.y()
            r8 = -1
            int r4 = r4 + r8
            switch(r4) {
                case 0: goto L_0x03d3;
                case 1: goto L_0x03d1;
                case 2: goto L_0x03cf;
                case 3: goto L_0x03cd;
                case 4: goto L_0x03ca;
                case 5: goto L_0x03c7;
                case 6: goto L_0x03c4;
                case 7: goto L_0x03c1;
                case 8: goto L_0x03be;
                case 9: goto L_0x03bb;
                case 10: goto L_0x03b8;
                case 11: goto L_0x03b5;
                case 12: goto L_0x03b2;
                case 13: goto L_0x03af;
                default: goto L_0x03ad;
            }
        L_0x03ad:
            r4 = -1
            goto L_0x03d4
        L_0x03af:
            r4 = 4096(0x1000, float:5.74E-42)
            goto L_0x03d4
        L_0x03b2:
            r4 = 2048(0x800, float:2.87E-42)
            goto L_0x03d4
        L_0x03b5:
            r4 = 1024(0x400, float:1.435E-42)
            goto L_0x03d4
        L_0x03b8:
            r4 = 512(0x200, float:7.175E-43)
            goto L_0x03d4
        L_0x03bb:
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x03d4
        L_0x03be:
            r4 = 128(0x80, float:1.794E-43)
            goto L_0x03d4
        L_0x03c1:
            r4 = 64
            goto L_0x03d4
        L_0x03c4:
            r4 = 32
            goto L_0x03d4
        L_0x03c7:
            r4 = 16
            goto L_0x03d4
        L_0x03ca:
            r4 = 8
            goto L_0x03d4
        L_0x03cd:
            r4 = 4
            goto L_0x03d4
        L_0x03cf:
            r4 = 2
            goto L_0x03d4
        L_0x03d1:
            r4 = 1
            goto L_0x03d4
        L_0x03d3:
            r4 = r13
        L_0x03d4:
            java.lang.String r10 = r7.m()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = r7.l()
            boolean r11 = r11.zzn()
            if (r11 == 0) goto L_0x03ed
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = r7.l()
            java.lang.String r11 = r11.zzu()
            r20 = r11
            goto L_0x03ef
        L_0x03ed:
            r20 = 0
        L_0x03ef:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r11 = r7.l()
            byte[] r21 = r11.zzx()
            java.util.List r11 = r7.n()
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L_0x0404
            r22 = 0
            goto L_0x0431
        L_0x0404:
            int r12 = r11.size()
            android.graphics.Point[] r12 = new android.graphics.Point[r12]
            r14 = r13
        L_0x040b:
            int r15 = r11.size()
            if (r14 >= r15) goto L_0x042f
            android.graphics.Point r15 = new android.graphics.Point
            java.lang.Object r16 = r11.get(r14)
            com.google.photos.vision.barhopper.g r16 = (com.google.photos.vision.barhopper.g) r16
            int r8 = r16.a()
            java.lang.Object r16 = r11.get(r14)
            com.google.photos.vision.barhopper.g r16 = (com.google.photos.vision.barhopper.g) r16
            int r9 = r16.b()
            r15.<init>(r8, r9)
            r12[r14] = r15
            int r14 = r14 + 1
            goto L_0x040b
        L_0x042f:
            r22 = r12
        L_0x0431:
            int r7 = r7.a()
            r8 = -1
            int r7 = r7 + r8
            switch(r7) {
                case 1: goto L_0x045c;
                case 2: goto L_0x0459;
                case 3: goto L_0x0455;
                case 4: goto L_0x0452;
                case 5: goto L_0x0450;
                case 6: goto L_0x044e;
                case 7: goto L_0x044c;
                case 8: goto L_0x0449;
                case 9: goto L_0x0446;
                case 10: goto L_0x0443;
                case 11: goto L_0x0440;
                case 12: goto L_0x043d;
                default: goto L_0x043a;
            }
        L_0x043a:
            r23 = r13
            goto L_0x045e
        L_0x043d:
            r9 = 12
            goto L_0x0456
        L_0x0440:
            r9 = 11
            goto L_0x0456
        L_0x0443:
            r9 = 10
            goto L_0x0456
        L_0x0446:
            r9 = 9
            goto L_0x0456
        L_0x0449:
            r23 = 8
            goto L_0x045e
        L_0x044c:
            r9 = 7
            goto L_0x0456
        L_0x044e:
            r9 = 6
            goto L_0x0456
        L_0x0450:
            r9 = 5
            goto L_0x0456
        L_0x0452:
            r23 = 4
            goto L_0x045e
        L_0x0455:
            r9 = 3
        L_0x0456:
            r23 = r9
            goto L_0x045e
        L_0x0459:
            r23 = 2
            goto L_0x045e
        L_0x045c:
            r23 = 1
        L_0x045e:
            r17 = r3
            r18 = r4
            r19 = r10
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r5.add(r3)
            r3 = r8
            r4 = r13
            goto L_0x008c
        L_0x046e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.barcode.bundled.internal.b.zzb(com.google.android.gms.dynamic.IObjectWrapper, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbu):java.util.List");
    }

    public final void zzc() {
        InputStream open;
        if (this.f26522c == null) {
            this.f26522c = new BarhopperV3();
            i a10 = j.a();
            f a11 = g.a();
            int i10 = 16;
            int i11 = 0;
            for (int i12 = 0; i12 < 6; i12++) {
                c a12 = d.a();
                a12.d(i10);
                a12.e(i10);
                for (int i13 = 0; i13 < f26518d[i12]; i13++) {
                    double[] dArr = f26519e[i11];
                    float sqrt = (float) Math.sqrt(dArr[1]);
                    float f10 = (float) (dArr[0] * 320.0d);
                    a12.a(f10 / sqrt);
                    a12.b(f10 * sqrt);
                    i11++;
                }
                i10 += i10;
                a11.a(a12);
            }
            a10.a(a11);
            try {
                InputStream open2 = this.f26520a.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
                try {
                    InputStream open3 = this.f26520a.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                    try {
                        open = this.f26520a.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                        l a13 = com.google.barhopper.deeplearning.a.a();
                        a10.b(zzdb.zzs(open2));
                        a13.a(a10);
                        n a14 = o.a();
                        a14.a(zzdb.zzs(open3));
                        a14.b(zzdb.zzs(open));
                        a13.b(a14);
                        ((BarhopperV3) Preconditions.checkNotNull(this.f26522c)).c((com.google.barhopper.deeplearning.a) a13.zzj());
                        if (open != null) {
                            open.close();
                        }
                        if (open3 != null) {
                            open3.close();
                        }
                        if (open2 != null) {
                            open2.close();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        if (open3 != null) {
                            open3.close();
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    if (open2 != null) {
                        open2.close();
                    }
                    throw th3;
                }
            } catch (IOException e10) {
                throw new IllegalStateException("Failed to open Barcode models", e10);
            } catch (Throwable th4) {
                a.a(th3, th4);
            }
        } else {
            return;
        }
        throw th;
    }

    public final void zzd() {
        BarhopperV3 barhopperV3 = this.f26522c;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.f26522c = null;
        }
    }
}
