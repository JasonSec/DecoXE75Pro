package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.collection.h;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.d;
import com.airbnb.lottie.animation.keyframe.n;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.f;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.animatable.k;
import com.airbnb.lottie.utils.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class g extends a {
    private final StringBuilder B = new StringBuilder(2);
    private final RectF C = new RectF();
    private final Matrix D = new Matrix();
    private final Paint E = new a(1);
    private final Paint F = new b(1);
    private final Map<com.airbnb.lottie.model.c, List<d>> G = new HashMap();
    private final h<String> H = new h<>();
    private final n I;
    private final LottieDrawable J;
    private final f K;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> L;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> M;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> N;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> O;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> P;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> Q;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> R;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> S;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> T;
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> U;

    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17070a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.airbnb.lottie.model.DocumentData$Justification[] r0 = com.airbnb.lottie.model.DocumentData.Justification.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17070a = r0
                com.airbnb.lottie.model.DocumentData$Justification r1 = com.airbnb.lottie.model.DocumentData.Justification.LEFT_ALIGN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17070a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.model.DocumentData$Justification r1 = com.airbnb.lottie.model.DocumentData.Justification.RIGHT_ALIGN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f17070a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.airbnb.lottie.model.DocumentData$Justification r1 = com.airbnb.lottie.model.DocumentData.Justification.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.g.c.<clinit>():void");
        }
    }

    g(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        com.airbnb.lottie.model.animatable.b bVar;
        com.airbnb.lottie.model.animatable.b bVar2;
        com.airbnb.lottie.model.animatable.a aVar;
        com.airbnb.lottie.model.animatable.a aVar2;
        this.J = lottieDrawable;
        this.K = layer.a();
        n d10 = layer.q().a();
        this.I = d10;
        d10.a(this);
        i(d10);
        k r10 = layer.r();
        if (!(r10 == null || (aVar2 = r10.f16891a) == null)) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> a10 = aVar2.a();
            this.L = a10;
            a10.a(this);
            i(this.L);
        }
        if (!(r10 == null || (aVar = r10.f16892b) == null)) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> a11 = aVar.a();
            this.N = a11;
            a11.a(this);
            i(this.N);
        }
        if (!(r10 == null || (bVar2 = r10.f16893c) == null)) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> a12 = bVar2.a();
            this.P = a12;
            a12.a(this);
            i(this.P);
        }
        if (r10 != null && (bVar = r10.f16894d) != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> a13 = bVar.a();
            this.R = a13;
            a13.a(this);
            i(this.R);
        }
    }

    private void J(DocumentData.Justification justification, Canvas canvas, float f10) {
        float f11;
        int i10 = c.f17070a[justification.ordinal()];
        if (i10 == 2) {
            f11 = -f10;
        } else if (i10 == 3) {
            f11 = (-f10) / 2.0f;
        } else {
            return;
        }
        canvas.translate(f11, 0.0f);
    }

    private String K(String str, int i10) {
        int codePointAt = str.codePointAt(i10);
        int charCount = Character.charCount(codePointAt) + i10;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!W(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j10 = (long) codePointAt;
        if (this.H.e(j10)) {
            return this.H.i(j10);
        }
        this.B.setLength(0);
        while (i10 < charCount) {
            int codePointAt3 = str.codePointAt(i10);
            this.B.appendCodePoint(codePointAt3);
            i10 += Character.charCount(codePointAt3);
        }
        String sb2 = this.B.toString();
        this.H.p(j10, sb2);
        return sb2;
    }

    private void L(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    private void M(com.airbnb.lottie.model.c cVar, Matrix matrix, float f10, DocumentData documentData, Canvas canvas) {
        Paint paint;
        List<d> T2 = T(cVar);
        for (int i10 = 0; i10 < T2.size(); i10++) {
            Path path = T2.get(i10).getPath();
            path.computeBounds(this.C, false);
            this.D.set(matrix);
            this.D.preTranslate(0.0f, (-documentData.f16880g) * j.e());
            this.D.preScale(f10, f10);
            path.transform(this.D);
            if (documentData.f16884k) {
                P(path, this.E, canvas);
                paint = this.F;
            } else {
                P(path, this.F, canvas);
                paint = this.E;
            }
            P(path, paint, canvas);
        }
    }

    private void N(String str, DocumentData documentData, Canvas canvas) {
        Paint paint;
        if (documentData.f16884k) {
            L(str, this.E, canvas);
            paint = this.F;
        } else {
            L(str, this.F, canvas);
            paint = this.E;
        }
        L(str, paint, canvas);
    }

    private void O(String str, DocumentData documentData, Canvas canvas, float f10) {
        int i10 = 0;
        while (i10 < str.length()) {
            String K2 = K(str, i10);
            i10 += K2.length();
            N(K2, documentData, canvas);
            float measureText = this.E.measureText(K2, 0, 1);
            float f11 = ((float) documentData.f16878e) / 10.0f;
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar = this.S;
            if (aVar != null || (aVar = this.R) != null) {
                f11 += aVar.h().floatValue();
            }
            canvas.translate(measureText + (f11 * f10), 0.0f);
        }
    }

    private void P(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    private void Q(String str, DocumentData documentData, Matrix matrix, com.airbnb.lottie.model.b bVar, Canvas canvas, float f10, float f11) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            com.airbnb.lottie.model.c i11 = this.K.c().i(com.airbnb.lottie.model.c.e(str.charAt(i10), bVar.b(), bVar.d()));
            if (i11 != null) {
                M(i11, matrix, f11, documentData, canvas);
                float d10 = ((float) i11.d()) * f11 * j.e() * f10;
                float f12 = ((float) documentData.f16878e) / 10.0f;
                com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar = this.S;
                if (!(aVar == null && (aVar = this.R) == null)) {
                    f12 += aVar.h().floatValue();
                }
                canvas.translate(d10 + (f12 * f10), 0.0f);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0015, code lost:
        r0 = r8.T;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R(com.airbnb.lottie.model.DocumentData r18, android.graphics.Matrix r19, com.airbnb.lottie.model.b r20, android.graphics.Canvas r21) {
        /*
            r17 = this;
            r8 = r17
            r9 = r18
            r10 = r21
            com.airbnb.lottie.animation.keyframe.a<java.lang.Float, java.lang.Float> r0 = r8.U
            if (r0 == 0) goto L_0x0015
        L_0x000a:
            java.lang.Object r0 = r0.h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x001c
        L_0x0015:
            com.airbnb.lottie.animation.keyframe.a<java.lang.Float, java.lang.Float> r0 = r8.T
            if (r0 == 0) goto L_0x001a
            goto L_0x000a
        L_0x001a:
            float r0 = r9.f16876c
        L_0x001c:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r11 = r0 / r1
            float r12 = com.airbnb.lottie.utils.j.g(r19)
            java.lang.String r0 = r9.f16874a
            float r1 = r9.f16879f
            float r2 = com.airbnb.lottie.utils.j.e()
            float r13 = r1 * r2
            java.util.List r14 = r8.V(r0)
            int r15 = r14.size()
            r0 = 0
            r7 = r0
        L_0x0038:
            if (r7 >= r15) goto L_0x0074
            java.lang.Object r0 = r14.get(r7)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            r6 = r20
            float r0 = r8.U(r1, r6, r11, r12)
            r21.save()
            com.airbnb.lottie.model.DocumentData$Justification r2 = r9.f16877d
            r8.J(r2, r10, r0)
            int r0 = r15 + -1
            float r0 = (float) r0
            float r0 = r0 * r13
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            float r2 = (float) r7
            float r2 = r2 * r13
            float r2 = r2 - r0
            r0 = 0
            r10.translate(r0, r2)
            r0 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r12
            r16 = r7
            r7 = r11
            r0.Q(r1, r2, r3, r4, r5, r6, r7)
            r21.restore()
            int r7 = r16 + 1
            goto L_0x0038
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.g.R(com.airbnb.lottie.model.DocumentData, android.graphics.Matrix, com.airbnb.lottie.model.b, android.graphics.Canvas):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        r9 = r7.T;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S(com.airbnb.lottie.model.DocumentData r8, com.airbnb.lottie.model.b r9, android.graphics.Matrix r10, android.graphics.Canvas r11) {
        /*
            r7 = this;
            float r0 = com.airbnb.lottie.utils.j.g(r10)
            com.airbnb.lottie.LottieDrawable r1 = r7.J
            java.lang.String r2 = r9.b()
            java.lang.String r9 = r9.d()
            android.graphics.Typeface r9 = r1.K(r2, r9)
            if (r9 != 0) goto L_0x0015
            return
        L_0x0015:
            java.lang.String r1 = r8.f16874a
            com.airbnb.lottie.LottieDrawable r2 = r7.J
            com.airbnb.lottie.s r2 = r2.J()
            if (r2 == 0) goto L_0x0023
            java.lang.String r1 = r2.b(r1)
        L_0x0023:
            android.graphics.Paint r2 = r7.E
            r2.setTypeface(r9)
            com.airbnb.lottie.animation.keyframe.a<java.lang.Float, java.lang.Float> r9 = r7.U
            if (r9 == 0) goto L_0x0037
        L_0x002c:
            java.lang.Object r9 = r9.h()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            goto L_0x003e
        L_0x0037:
            com.airbnb.lottie.animation.keyframe.a<java.lang.Float, java.lang.Float> r9 = r7.T
            if (r9 == 0) goto L_0x003c
            goto L_0x002c
        L_0x003c:
            float r9 = r8.f16876c
        L_0x003e:
            android.graphics.Paint r2 = r7.E
            float r3 = com.airbnb.lottie.utils.j.e()
            float r9 = r9 * r3
            r2.setTextSize(r9)
            android.graphics.Paint r9 = r7.F
            android.graphics.Paint r2 = r7.E
            android.graphics.Typeface r2 = r2.getTypeface()
            r9.setTypeface(r2)
            android.graphics.Paint r9 = r7.F
            android.graphics.Paint r2 = r7.E
            float r2 = r2.getTextSize()
            r9.setTextSize(r2)
            float r9 = r8.f16879f
            float r2 = com.airbnb.lottie.utils.j.e()
            float r9 = r9 * r2
            java.util.List r1 = r7.V(r1)
            int r2 = r1.size()
            r3 = 0
        L_0x006e:
            if (r3 >= r2) goto L_0x0098
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.Paint r5 = r7.F
            float r5 = r5.measureText(r4)
            com.airbnb.lottie.model.DocumentData$Justification r6 = r8.f16877d
            r7.J(r6, r11, r5)
            int r5 = r2 + -1
            float r5 = (float) r5
            float r5 = r5 * r9
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r6 = (float) r3
            float r6 = r6 * r9
            float r6 = r6 - r5
            r5 = 0
            r11.translate(r5, r6)
            r7.O(r4, r8, r11, r0)
            r11.setMatrix(r10)
            int r3 = r3 + 1
            goto L_0x006e
        L_0x0098:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.g.S(com.airbnb.lottie.model.DocumentData, com.airbnb.lottie.model.b, android.graphics.Matrix, android.graphics.Canvas):void");
    }

    private List<d> T(com.airbnb.lottie.model.c cVar) {
        if (this.G.containsKey(cVar)) {
            return this.G.get(cVar);
        }
        List<com.airbnb.lottie.model.content.j> a10 = cVar.a();
        int size = a10.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new d(this.J, this, a10.get(i10)));
        }
        this.G.put(cVar, arrayList);
        return arrayList;
    }

    private float U(String str, com.airbnb.lottie.model.b bVar, float f10, float f11) {
        float f12 = 0.0f;
        for (int i10 = 0; i10 < str.length(); i10++) {
            com.airbnb.lottie.model.c i11 = this.K.c().i(com.airbnb.lottie.model.c.e(str.charAt(i10), bVar.b(), bVar.d()));
            if (i11 != null) {
                f12 = (float) (((double) f12) + (i11.d() * ((double) f10) * ((double) j.e()) * ((double) f11)));
            }
        }
        return f12;
    }

    private List<String> V(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private boolean W(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 19;
    }

    public <T> void c(T t10, @Nullable com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.a aVar;
        super.c(t10, jVar);
        if (t10 == l.f16835a) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 = this.M;
            if (aVar2 != null) {
                C(aVar2);
            }
            if (jVar == null) {
                this.M = null;
                return;
            }
            p pVar = new p(jVar);
            this.M = pVar;
            pVar.a(this);
            aVar = this.M;
        } else if (t10 == l.f16836b) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar3 = this.O;
            if (aVar3 != null) {
                C(aVar3);
            }
            if (jVar == null) {
                this.O = null;
                return;
            }
            p pVar2 = new p(jVar);
            this.O = pVar2;
            pVar2.a(this);
            aVar = this.O;
        } else if (t10 == l.f16849o) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar4 = this.Q;
            if (aVar4 != null) {
                C(aVar4);
            }
            if (jVar == null) {
                this.Q = null;
                return;
            }
            p pVar3 = new p(jVar);
            this.Q = pVar3;
            pVar3.a(this);
            aVar = this.Q;
        } else if (t10 == l.f16850p) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar5 = this.S;
            if (aVar5 != null) {
                C(aVar5);
            }
            if (jVar == null) {
                this.S = null;
                return;
            }
            p pVar4 = new p(jVar);
            this.S = pVar4;
            pVar4.a(this);
            aVar = this.S;
        } else if (t10 == l.B) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar6 = this.U;
            if (aVar6 != null) {
                C(aVar6);
            }
            if (jVar == null) {
                this.U = null;
                return;
            }
            p pVar5 = new p(jVar);
            this.U = pVar5;
            pVar5.a(this);
            aVar = this.U;
        } else {
            return;
        }
        i(aVar);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, (float) this.K.b().width(), (float) this.K.b().height());
    }

    /* access modifiers changed from: package-private */
    public void t(Canvas canvas, Matrix matrix, int i10) {
        canvas.save();
        if (!this.J.D0()) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentData = (DocumentData) this.I.h();
        com.airbnb.lottie.model.b bVar = this.K.g().get(documentData.f16875b);
        if (bVar == null) {
            canvas.restore();
            return;
        }
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar = this.M;
        if (aVar == null && (aVar = this.L) == null) {
            this.E.setColor(documentData.f16881h);
        } else {
            this.E.setColor(aVar.h().intValue());
        }
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 = this.O;
        if (aVar2 == null && (aVar2 = this.N) == null) {
            this.F.setColor(documentData.f16882i);
        } else {
            this.F.setColor(aVar2.h().intValue());
        }
        int intValue = ((this.f17062v.h() == null ? 100 : this.f17062v.h().h().intValue()) * 255) / 100;
        this.E.setAlpha(intValue);
        this.F.setAlpha(intValue);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar3 = this.Q;
        if (aVar3 == null && (aVar3 = this.P) == null) {
            this.F.setStrokeWidth(documentData.f16883j * j.e() * j.g(matrix));
        } else {
            this.F.setStrokeWidth(aVar3.h().floatValue());
        }
        if (this.J.D0()) {
            R(documentData, matrix, bVar, canvas);
        } else {
            S(documentData, bVar, matrix, canvas);
        }
        canvas.restore();
    }
}
