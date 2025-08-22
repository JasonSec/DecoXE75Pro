package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.e;
import com.github.mikephil.charting.utils.c;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.ArrayList;
import java.util.List;

public class i extends o {

    /* renamed from: b  reason: collision with root package name */
    protected Paint f20752b;

    /* renamed from: c  reason: collision with root package name */
    protected Paint f20753c;

    /* renamed from: d  reason: collision with root package name */
    protected Legend f20754d;

    /* renamed from: e  reason: collision with root package name */
    protected List<e> f20755e = new ArrayList(16);

    /* renamed from: f  reason: collision with root package name */
    protected Paint.FontMetrics f20756f = new Paint.FontMetrics();

    /* renamed from: g  reason: collision with root package name */
    private Path f20757g = new Path();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20758a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f20759b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f20760c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f20761d;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|19|20|(2:21|22)|23|25|26|27|28|29|30|31|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|19|20|21|22|23|25|26|27|28|29|30|31|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|17|19|20|21|22|23|25|26|27|28|29|30|31|33|34|35|36|37|38|40) */
        /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0075 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x007f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x009a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00a4 */
        static {
            /*
                com.github.mikephil.charting.components.Legend$LegendForm[] r0 = com.github.mikephil.charting.components.Legend.LegendForm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20761d = r0
                r1 = 1
                com.github.mikephil.charting.components.Legend$LegendForm r2 = com.github.mikephil.charting.components.Legend.LegendForm.NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f20761d     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.components.Legend$LegendForm r3 = com.github.mikephil.charting.components.Legend.LegendForm.EMPTY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f20761d     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.github.mikephil.charting.components.Legend$LegendForm r4 = com.github.mikephil.charting.components.Legend.LegendForm.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f20761d     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.github.mikephil.charting.components.Legend$LegendForm r4 = com.github.mikephil.charting.components.Legend.LegendForm.CIRCLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r3 = f20761d     // Catch:{ NoSuchFieldError -> 0x003e }
                com.github.mikephil.charting.components.Legend$LegendForm r4 = com.github.mikephil.charting.components.Legend.LegendForm.SQUARE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5 = 5
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r3 = f20761d     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.github.mikephil.charting.components.Legend$LegendForm r4 = com.github.mikephil.charting.components.Legend.LegendForm.LINE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r5 = 6
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                com.github.mikephil.charting.components.Legend$LegendOrientation[] r3 = com.github.mikephil.charting.components.Legend.LegendOrientation.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f20760c = r3
                com.github.mikephil.charting.components.Legend$LegendOrientation r4 = com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x005a }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                int[] r3 = f20760c     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.github.mikephil.charting.components.Legend$LegendOrientation r4 = com.github.mikephil.charting.components.Legend.LegendOrientation.VERTICAL     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment[] r3 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f20759b = r3
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r4 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.TOP     // Catch:{ NoSuchFieldError -> 0x0075 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0075 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0075 }
            L_0x0075:
                int[] r3 = f20759b     // Catch:{ NoSuchFieldError -> 0x007f }
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r4 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM     // Catch:{ NoSuchFieldError -> 0x007f }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                int[] r3 = f20759b     // Catch:{ NoSuchFieldError -> 0x0089 }
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r4 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.CENTER     // Catch:{ NoSuchFieldError -> 0x0089 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0089 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0089 }
            L_0x0089:
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment[] r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f20758a = r3
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r4 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.LEFT     // Catch:{ NoSuchFieldError -> 0x009a }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x009a }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x009a }
            L_0x009a:
                int[] r1 = f20758a     // Catch:{ NoSuchFieldError -> 0x00a4 }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT     // Catch:{ NoSuchFieldError -> 0x00a4 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a4 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x00a4 }
            L_0x00a4:
                int[] r0 = f20758a     // Catch:{ NoSuchFieldError -> 0x00ae }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r1 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.CENTER     // Catch:{ NoSuchFieldError -> 0x00ae }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ae }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00ae }
            L_0x00ae:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.i.a.<clinit>():void");
        }
    }

    public i(l lVar, Legend legend) {
        super(lVar);
        this.f20754d = legend;
        Paint paint = new Paint(1);
        this.f20752b = paint;
        paint.setTextSize(k.e(9.0f));
        this.f20752b.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = new Paint(1);
        this.f20753c = paint2;
        paint2.setStyle(Paint.Style.FILL);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: com.github.mikephil.charting.data.k<?>} */
    /* JADX WARNING: type inference failed for: r7v2, types: [m2.e] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.github.mikephil.charting.data.k<?> r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            com.github.mikephil.charting.components.Legend r2 = r0.f20754d
            boolean r2 = r2.I()
            if (r2 != 0) goto L_0x01c1
            java.util.List<com.github.mikephil.charting.components.e> r2 = r0.f20755e
            r2.clear()
            r3 = 0
        L_0x0012:
            int r4 = r19.m()
            if (r3 >= r4) goto L_0x01a7
            m2.e r4 = r1.k(r3)
            java.util.List r5 = r4.I()
            int r6 = r4.f1()
            boolean r7 = r4 instanceof m2.a
            if (r7 == 0) goto L_0x0096
            r7 = r4
            m2.a r7 = (m2.a) r7
            boolean r8 = r7.b1()
            if (r8 == 0) goto L_0x0096
            java.lang.String[] r6 = r7.c1()
            r8 = 0
        L_0x0036:
            int r9 = r5.size()
            if (r8 >= r9) goto L_0x0074
            int r9 = r7.J()
            if (r8 >= r9) goto L_0x0074
            java.util.List<com.github.mikephil.charting.components.e> r9 = r0.f20755e
            com.github.mikephil.charting.components.e r15 = new com.github.mikephil.charting.components.e
            int r10 = r6.length
            int r10 = r8 % r10
            r11 = r6[r10]
            com.github.mikephil.charting.components.Legend$LegendForm r12 = r4.m()
            float r13 = r4.x()
            float r14 = r4.A0()
            android.graphics.DashPathEffect r16 = r4.m0()
            java.lang.Object r10 = r5.get(r8)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r17 = r10.intValue()
            r10 = r15
            r2 = r15
            r15 = r16
            r16 = r17
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r9.add(r2)
            int r8 = r8 + 1
            goto L_0x0036
        L_0x0074:
            java.lang.String r2 = r7.o()
            if (r2 == 0) goto L_0x0093
            java.util.List<com.github.mikephil.charting.components.e> r2 = r0.f20755e
            com.github.mikephil.charting.components.e r12 = new com.github.mikephil.charting.components.e
            java.lang.String r6 = r4.o()
            com.github.mikephil.charting.components.Legend$LegendForm r7 = com.github.mikephil.charting.components.Legend.LegendForm.NONE
            r8 = 2143289344(0x7fc00000, float:NaN)
            r9 = 2143289344(0x7fc00000, float:NaN)
            r10 = 0
            r11 = 1122867(0x112233, float:1.573472E-39)
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2.add(r12)
        L_0x0093:
            r2 = r1
            goto L_0x01a2
        L_0x0096:
            boolean r2 = r4 instanceof m2.i
            if (r2 == 0) goto L_0x00fe
            r2 = r4
            m2.i r2 = (m2.i) r2
            r7 = 0
        L_0x009e:
            int r8 = r5.size()
            if (r7 >= r8) goto L_0x00dd
            if (r7 >= r6) goto L_0x00dd
            java.util.List<com.github.mikephil.charting.components.e> r8 = r0.f20755e
            com.github.mikephil.charting.components.e r15 = new com.github.mikephil.charting.components.e
            com.github.mikephil.charting.data.Entry r9 = r2.w(r7)
            com.github.mikephil.charting.data.PieEntry r9 = (com.github.mikephil.charting.data.PieEntry) r9
            java.lang.String r10 = r9.t()
            com.github.mikephil.charting.components.Legend$LegendForm r11 = r4.m()
            float r12 = r4.x()
            float r13 = r4.A0()
            android.graphics.DashPathEffect r14 = r4.m0()
            java.lang.Object r9 = r5.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r16 = r9.intValue()
            r9 = r15
            r1 = r15
            r15 = r16
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r8.add(r1)
            int r7 = r7 + 1
            r1 = r19
            goto L_0x009e
        L_0x00dd:
            java.lang.String r1 = r2.o()
            if (r1 == 0) goto L_0x01a0
            java.util.List<com.github.mikephil.charting.components.e> r1 = r0.f20755e
            com.github.mikephil.charting.components.e r2 = new com.github.mikephil.charting.components.e
            java.lang.String r6 = r4.o()
            com.github.mikephil.charting.components.Legend$LegendForm r7 = com.github.mikephil.charting.components.Legend.LegendForm.NONE
            r8 = 2143289344(0x7fc00000, float:NaN)
            r9 = 2143289344(0x7fc00000, float:NaN)
            r10 = 0
            r11 = 1122867(0x112233, float:1.573472E-39)
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1.add(r2)
            goto L_0x01a0
        L_0x00fe:
            boolean r1 = r4 instanceof m2.d
            if (r1 == 0) goto L_0x0153
            r1 = r4
            m2.d r1 = (m2.d) r1
            int r2 = r1.o1()
            r7 = 1122867(0x112233, float:1.573472E-39)
            if (r2 == r7) goto L_0x0153
            int r14 = r1.o1()
            int r1 = r1.T()
            java.util.List<com.github.mikephil.charting.components.e> r2 = r0.f20755e
            com.github.mikephil.charting.components.e r5 = new com.github.mikephil.charting.components.e
            r9 = 0
            com.github.mikephil.charting.components.Legend$LegendForm r10 = r4.m()
            float r11 = r4.x()
            float r12 = r4.A0()
            android.graphics.DashPathEffect r13 = r4.m0()
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r2.add(r5)
            java.util.List<com.github.mikephil.charting.components.e> r2 = r0.f20755e
            com.github.mikephil.charting.components.e r12 = new com.github.mikephil.charting.components.e
            java.lang.String r6 = r4.o()
            com.github.mikephil.charting.components.Legend$LegendForm r7 = r4.m()
            float r8 = r4.x()
            float r9 = r4.A0()
            android.graphics.DashPathEffect r10 = r4.m0()
            r5 = r12
            r11 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2.add(r12)
            goto L_0x01a0
        L_0x0153:
            r1 = 0
        L_0x0154:
            int r2 = r5.size()
            if (r1 >= r2) goto L_0x01a0
            if (r1 >= r6) goto L_0x01a0
            int r2 = r5.size()
            int r2 = r2 + -1
            if (r1 >= r2) goto L_0x016d
            int r2 = r6 + -1
            if (r1 >= r2) goto L_0x016d
            r2 = 0
            r9 = r2
            r2 = r19
            goto L_0x0178
        L_0x016d:
            r2 = r19
            m2.e r7 = r2.k(r3)
            java.lang.String r7 = r7.o()
            r9 = r7
        L_0x0178:
            java.util.List<com.github.mikephil.charting.components.e> r7 = r0.f20755e
            com.github.mikephil.charting.components.e r15 = new com.github.mikephil.charting.components.e
            com.github.mikephil.charting.components.Legend$LegendForm r10 = r4.m()
            float r11 = r4.x()
            float r12 = r4.A0()
            android.graphics.DashPathEffect r13 = r4.m0()
            java.lang.Object r8 = r5.get(r1)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r14 = r8.intValue()
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r7.add(r15)
            int r1 = r1 + 1
            goto L_0x0154
        L_0x01a0:
            r2 = r19
        L_0x01a2:
            int r3 = r3 + 1
            r1 = r2
            goto L_0x0012
        L_0x01a7:
            com.github.mikephil.charting.components.Legend r1 = r0.f20754d
            com.github.mikephil.charting.components.e[] r1 = r1.s()
            if (r1 == 0) goto L_0x01ba
            java.util.List<com.github.mikephil.charting.components.e> r1 = r0.f20755e
            com.github.mikephil.charting.components.Legend r2 = r0.f20754d
            com.github.mikephil.charting.components.e[] r2 = r2.s()
            java.util.Collections.addAll(r1, r2)
        L_0x01ba:
            com.github.mikephil.charting.components.Legend r1 = r0.f20754d
            java.util.List<com.github.mikephil.charting.components.e> r2 = r0.f20755e
            r1.P(r2)
        L_0x01c1:
            com.github.mikephil.charting.components.Legend r1 = r0.f20754d
            android.graphics.Typeface r1 = r1.c()
            if (r1 == 0) goto L_0x01ce
            android.graphics.Paint r2 = r0.f20752b
            r2.setTypeface(r1)
        L_0x01ce:
            android.graphics.Paint r1 = r0.f20752b
            com.github.mikephil.charting.components.Legend r2 = r0.f20754d
            float r2 = r2.b()
            r1.setTextSize(r2)
            android.graphics.Paint r1 = r0.f20752b
            com.github.mikephil.charting.components.Legend r2 = r0.f20754d
            int r2 = r2.a()
            r1.setColor(r2)
            com.github.mikephil.charting.components.Legend r1 = r0.f20754d
            android.graphics.Paint r2 = r0.f20752b
            com.github.mikephil.charting.utils.l r3 = r0.f20800a
            r1.m(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.i.a(com.github.mikephil.charting.data.k):void");
    }

    /* access modifiers changed from: protected */
    public void b(Canvas canvas, float f10, float f11, e eVar, Legend legend) {
        int i10 = eVar.f20545f;
        if (i10 != 1122868 && i10 != 1122867 && i10 != 0) {
            int save = canvas.save();
            Legend.LegendForm legendForm = eVar.f20541b;
            if (legendForm == Legend.LegendForm.DEFAULT) {
                legendForm = legend.t();
            }
            this.f20753c.setColor(eVar.f20545f);
            float e10 = k.e(Float.isNaN(eVar.f20542c) ? legend.w() : eVar.f20542c);
            float f12 = e10 / 2.0f;
            int i11 = a.f20761d[legendForm.ordinal()];
            if (i11 == 3 || i11 == 4) {
                this.f20753c.setStyle(Paint.Style.FILL);
                canvas.drawCircle(f10 + f12, f11, f12, this.f20753c);
            } else if (i11 == 5) {
                this.f20753c.setStyle(Paint.Style.FILL);
                canvas.drawRect(f10, f11 - f12, f10 + e10, f11 + f12, this.f20753c);
            } else if (i11 == 6) {
                float e11 = k.e(Float.isNaN(eVar.f20543d) ? legend.v() : eVar.f20543d);
                DashPathEffect dashPathEffect = eVar.f20544e;
                if (dashPathEffect == null) {
                    dashPathEffect = legend.u();
                }
                this.f20753c.setStyle(Paint.Style.STROKE);
                this.f20753c.setStrokeWidth(e11);
                this.f20753c.setPathEffect(dashPathEffect);
                this.f20757g.reset();
                this.f20757g.moveTo(f10, f11);
                this.f20757g.lineTo(f10 + e10, f11);
                canvas.drawPath(this.f20757g, this.f20753c);
            }
            canvas.restoreToCount(save);
        }
    }

    /* access modifiers changed from: protected */
    public void c(Canvas canvas, float f10, float f11, String str) {
        canvas.drawText(str, f10, f11, this.f20752b);
    }

    public Paint d() {
        return this.f20753c;
    }

    public Paint e() {
        return this.f20752b;
    }

    public void f(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        List<Boolean> list;
        List<c> list2;
        int i10;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        Legend.LegendDirection legendDirection;
        e eVar;
        Canvas canvas2;
        float f24;
        String str;
        double d10;
        Canvas canvas3 = canvas;
        if (this.f20754d.f()) {
            Typeface c10 = this.f20754d.c();
            if (c10 != null) {
                this.f20752b.setTypeface(c10);
            }
            this.f20752b.setTextSize(this.f20754d.b());
            this.f20752b.setColor(this.f20754d.a());
            float u10 = k.u(this.f20752b, this.f20756f);
            float w10 = k.w(this.f20752b, this.f20756f) + k.e(this.f20754d.G());
            float a10 = u10 - (((float) k.a(this.f20752b, "ABC")) / 2.0f);
            e[] r10 = this.f20754d.r();
            float e10 = k.e(this.f20754d.x());
            float e11 = k.e(this.f20754d.F());
            Legend.LegendOrientation C = this.f20754d.C();
            Legend.LegendHorizontalAlignment y10 = this.f20754d.y();
            Legend.LegendVerticalAlignment E = this.f20754d.E();
            Legend.LegendDirection q10 = this.f20754d.q();
            float e12 = k.e(this.f20754d.w());
            float e13 = k.e(this.f20754d.D());
            float e14 = this.f20754d.e();
            float d11 = this.f20754d.d();
            int i11 = a.f20758a[y10.ordinal()];
            float f25 = e13;
            float f26 = e11;
            if (i11 == 1) {
                f11 = u10;
                f10 = w10;
                if (C != Legend.LegendOrientation.VERTICAL) {
                    d11 += this.f20800a.h();
                }
                f12 = q10 == Legend.LegendDirection.RIGHT_TO_LEFT ? d11 + this.f20754d.f20497x : d11;
            } else if (i11 == 2) {
                f11 = u10;
                f10 = w10;
                f12 = (C == Legend.LegendOrientation.VERTICAL ? this.f20800a.o() : this.f20800a.i()) - d11;
                if (q10 == Legend.LegendDirection.LEFT_TO_RIGHT) {
                    f12 -= this.f20754d.f20497x;
                }
            } else if (i11 != 3) {
                f11 = u10;
                f10 = w10;
                f12 = 0.0f;
            } else {
                Legend.LegendOrientation legendOrientation = Legend.LegendOrientation.VERTICAL;
                float o10 = C == legendOrientation ? this.f20800a.o() / 2.0f : this.f20800a.h() + (this.f20800a.k() / 2.0f);
                Legend.LegendDirection legendDirection2 = Legend.LegendDirection.LEFT_TO_RIGHT;
                f10 = w10;
                f12 = o10 + (q10 == legendDirection2 ? d11 : -d11);
                if (C == legendOrientation) {
                    double d12 = (double) f12;
                    if (q10 == legendDirection2) {
                        f11 = u10;
                        d10 = (((double) (-this.f20754d.f20497x)) / 2.0d) + ((double) d11);
                    } else {
                        f11 = u10;
                        d10 = (((double) this.f20754d.f20497x) / 2.0d) - ((double) d11);
                    }
                    f12 = (float) (d12 + d10);
                } else {
                    f11 = u10;
                }
            }
            int i12 = a.f20760c[C.ordinal()];
            if (i12 == 1) {
                Canvas canvas4 = canvas;
                float f27 = f12;
                float f28 = a10;
                float f29 = f25;
                Legend.LegendDirection legendDirection3 = q10;
                List<c> p10 = this.f20754d.p();
                List<c> o11 = this.f20754d.o();
                List<Boolean> n10 = this.f20754d.n();
                int i13 = a.f20759b[E.ordinal()];
                if (i13 != 1) {
                    e14 = i13 != 2 ? i13 != 3 ? 0.0f : e14 + ((this.f20800a.n() - this.f20754d.f20498y) / 2.0f) : (this.f20800a.n() - e14) - this.f20754d.f20498y;
                }
                int length = r10.length;
                float f30 = f27;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    float f31 = f29;
                    e eVar2 = r10[i14];
                    float f32 = f30;
                    int i16 = length;
                    boolean z10 = eVar2.f20541b != Legend.LegendForm.NONE;
                    float e15 = Float.isNaN(eVar2.f20542c) ? e12 : k.e(eVar2.f20542c);
                    if (i14 >= n10.size() || !n10.get(i14).booleanValue()) {
                        f14 = f32;
                        f13 = e14;
                    } else {
                        f13 = e14 + f11 + f10;
                        f14 = f27;
                    }
                    if (f14 == f27 && y10 == Legend.LegendHorizontalAlignment.CENTER && i15 < p10.size()) {
                        f14 += (legendDirection3 == Legend.LegendDirection.RIGHT_TO_LEFT ? p10.get(i15).f20839c : -p10.get(i15).f20839c) / 2.0f;
                        i15++;
                    }
                    int i17 = i15;
                    boolean z11 = eVar2.f20540a == null;
                    if (z10) {
                        if (legendDirection3 == Legend.LegendDirection.RIGHT_TO_LEFT) {
                            f14 -= e15;
                        }
                        float f33 = f14;
                        list2 = p10;
                        i10 = i14;
                        list = n10;
                        b(canvas, f33, f13 + f28, eVar2, this.f20754d);
                        f14 = legendDirection3 == Legend.LegendDirection.LEFT_TO_RIGHT ? f33 + e15 : f33;
                    } else {
                        list = n10;
                        list2 = p10;
                        i10 = i14;
                    }
                    if (!z11) {
                        if (z10) {
                            f14 += legendDirection3 == Legend.LegendDirection.RIGHT_TO_LEFT ? -e10 : e10;
                        }
                        Legend.LegendDirection legendDirection4 = Legend.LegendDirection.RIGHT_TO_LEFT;
                        if (legendDirection3 == legendDirection4) {
                            f14 -= o11.get(i10).f20839c;
                        }
                        c(canvas4, f14, f13 + f11, eVar2.f20540a);
                        if (legendDirection3 == Legend.LegendDirection.LEFT_TO_RIGHT) {
                            f14 += o11.get(i10).f20839c;
                        }
                        if (legendDirection3 == legendDirection4) {
                            f16 = f26;
                            f18 = -f16;
                        } else {
                            f16 = f26;
                            f18 = f16;
                        }
                        f30 = f14 + f18;
                        f15 = f31;
                    } else {
                        f16 = f26;
                        if (legendDirection3 == Legend.LegendDirection.RIGHT_TO_LEFT) {
                            f15 = f31;
                            f17 = -f15;
                        } else {
                            f15 = f31;
                            f17 = f15;
                        }
                        f30 = f14 + f17;
                    }
                    f26 = f16;
                    f29 = f15;
                    i14 = i10 + 1;
                    e14 = f13;
                    length = i16;
                    i15 = i17;
                    p10 = list2;
                    n10 = list;
                }
            } else if (i12 == 2) {
                int i18 = a.f20759b[E.ordinal()];
                if (i18 == 1) {
                    f19 = (y10 == Legend.LegendHorizontalAlignment.CENTER ? 0.0f : this.f20800a.j()) + e14;
                } else if (i18 == 2) {
                    f19 = (y10 == Legend.LegendHorizontalAlignment.CENTER ? this.f20800a.n() : this.f20800a.f()) - (this.f20754d.f20498y + e14);
                } else if (i18 != 3) {
                    f19 = 0.0f;
                } else {
                    Legend legend = this.f20754d;
                    f19 = ((this.f20800a.n() / 2.0f) - (legend.f20498y / 2.0f)) + legend.e();
                }
                float f34 = f19;
                float f35 = 0.0f;
                boolean z12 = false;
                int i19 = 0;
                while (i19 < r10.length) {
                    e eVar3 = r10[i19];
                    boolean z13 = eVar3.f20541b != Legend.LegendForm.NONE;
                    float e16 = Float.isNaN(eVar3.f20542c) ? e12 : k.e(eVar3.f20542c);
                    if (z13) {
                        Legend.LegendDirection legendDirection5 = Legend.LegendDirection.LEFT_TO_RIGHT;
                        f22 = q10 == legendDirection5 ? f12 + f35 : f12 - (e16 - f35);
                        Legend.LegendDirection legendDirection6 = legendDirection5;
                        float f36 = f34 + a10;
                        f21 = a10;
                        f23 = f25;
                        e eVar4 = eVar3;
                        f20 = f12;
                        legendDirection = q10;
                        b(canvas, f22, f36, eVar3, this.f20754d);
                        if (legendDirection == legendDirection6) {
                            f22 += e16;
                        }
                        eVar = eVar4;
                    } else {
                        f20 = f12;
                        f21 = a10;
                        f23 = f25;
                        legendDirection = q10;
                        eVar = eVar3;
                        f22 = f20;
                    }
                    String str2 = eVar.f20540a;
                    if (str2 != null) {
                        if (z13 && !z12) {
                            f22 += legendDirection == Legend.LegendDirection.LEFT_TO_RIGHT ? e10 : -e10;
                        } else if (z12) {
                            f22 = f20;
                        }
                        if (legendDirection == Legend.LegendDirection.RIGHT_TO_LEFT) {
                            f22 -= (float) k.d(this.f20752b, str2);
                        }
                        float f37 = f22;
                        if (!z12) {
                            f24 = f34 + f11;
                            str = eVar.f20540a;
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                            f34 += f11 + f10;
                            f24 = f34 + f11;
                            str = eVar.f20540a;
                        }
                        c(canvas2, f37, f24, str);
                        f34 += f11 + f10;
                        f35 = 0.0f;
                    } else {
                        Canvas canvas5 = canvas;
                        f35 += e16 + f23;
                        z12 = true;
                    }
                    i19++;
                    q10 = legendDirection;
                    f25 = f23;
                    a10 = f21;
                    f12 = f20;
                }
            }
        }
    }
}
