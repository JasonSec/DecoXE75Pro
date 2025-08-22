package com.caverock.androidsvg;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.Log;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.SVG;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

class h {

    /* renamed from: i  reason: collision with root package name */
    private static final String f20186i = "SVGAndroidRenderer";

    /* renamed from: j  reason: collision with root package name */
    private static final float f20187j = 0.5522848f;

    /* renamed from: k  reason: collision with root package name */
    public static final float f20188k = 0.2127f;

    /* renamed from: l  reason: collision with root package name */
    public static final float f20189l = 0.7151f;

    /* renamed from: m  reason: collision with root package name */
    public static final float f20190m = 0.0722f;

    /* renamed from: n  reason: collision with root package name */
    private static final String f20191n = "serif";

    /* renamed from: o  reason: collision with root package name */
    private static HashSet<String> f20192o;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Canvas f20193a;

    /* renamed from: b  reason: collision with root package name */
    private float f20194b;

    /* renamed from: c  reason: collision with root package name */
    private SVG f20195c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public C0229h f20196d;

    /* renamed from: e  reason: collision with root package name */
    private Stack<C0229h> f20197e;

    /* renamed from: f  reason: collision with root package name */
    private Stack<SVG.h0> f20198f;

    /* renamed from: g  reason: collision with root package name */
    private Stack<Matrix> f20199g;

    /* renamed from: h  reason: collision with root package name */
    private CSSParser.m f20200h = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20201a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f20202b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f20203c;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
        /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0068 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0072 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0088 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0093 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x009e */
        static {
            /*
                com.caverock.androidsvg.SVG$Style$LineJoin[] r0 = com.caverock.androidsvg.SVG.Style.LineJoin.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20203c = r0
                r1 = 1
                com.caverock.androidsvg.SVG$Style$LineJoin r2 = com.caverock.androidsvg.SVG.Style.LineJoin.Miter     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f20203c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.caverock.androidsvg.SVG$Style$LineJoin r3 = com.caverock.androidsvg.SVG.Style.LineJoin.Round     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f20203c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.caverock.androidsvg.SVG$Style$LineJoin r4 = com.caverock.androidsvg.SVG.Style.LineJoin.Bevel     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.caverock.androidsvg.SVG$Style$LineCap[] r3 = com.caverock.androidsvg.SVG.Style.LineCap.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f20202b = r3
                com.caverock.androidsvg.SVG$Style$LineCap r4 = com.caverock.androidsvg.SVG.Style.LineCap.Butt     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r3 = f20202b     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.caverock.androidsvg.SVG$Style$LineCap r4 = com.caverock.androidsvg.SVG.Style.LineCap.Round     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = f20202b     // Catch:{ NoSuchFieldError -> 0x004d }
                com.caverock.androidsvg.SVG$Style$LineCap r4 = com.caverock.androidsvg.SVG.Style.LineCap.Square     // Catch:{ NoSuchFieldError -> 0x004d }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.caverock.androidsvg.PreserveAspectRatio$Alignment[] r3 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f20201a = r3
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r4 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMidYMin     // Catch:{ NoSuchFieldError -> 0x005e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r1 = f20201a     // Catch:{ NoSuchFieldError -> 0x0068 }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r3 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMidYMid     // Catch:{ NoSuchFieldError -> 0x0068 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0068 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0068 }
            L_0x0068:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x0072 }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMidYMax     // Catch:{ NoSuchFieldError -> 0x0072 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0072 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0072 }
            L_0x0072:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x007d }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMaxYMin     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x0088 }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMaxYMid     // Catch:{ NoSuchFieldError -> 0x0088 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0088 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0088 }
            L_0x0088:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x0093 }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMaxYMax     // Catch:{ NoSuchFieldError -> 0x0093 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0093 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0093 }
            L_0x0093:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x009e }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMinYMid     // Catch:{ NoSuchFieldError -> 0x009e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009e }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009e }
            L_0x009e:
                int[] r0 = f20201a     // Catch:{ NoSuchFieldError -> 0x00aa }
                com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = com.caverock.androidsvg.PreserveAspectRatio.Alignment.xMinYMax     // Catch:{ NoSuchFieldError -> 0x00aa }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00aa }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00aa }
            L_0x00aa:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.a.<clinit>():void");
        }
    }

    private class b implements SVG.w {

        /* renamed from: a  reason: collision with root package name */
        private List<c> f20204a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private float f20205b;

        /* renamed from: c  reason: collision with root package name */
        private float f20206c;

        /* renamed from: d  reason: collision with root package name */
        private c f20207d = null;

        /* renamed from: e  reason: collision with root package name */
        private boolean f20208e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f20209f = true;

        /* renamed from: g  reason: collision with root package name */
        private int f20210g = -1;

        /* renamed from: h  reason: collision with root package name */
        private boolean f20211h;

        b(SVG.v vVar) {
            if (vVar != null) {
                vVar.h(this);
                if (this.f20211h) {
                    this.f20207d.b(this.f20204a.get(this.f20210g));
                    this.f20204a.set(this.f20210g, this.f20207d);
                    this.f20211h = false;
                }
                c cVar = this.f20207d;
                if (cVar != null) {
                    this.f20204a.add(cVar);
                }
            }
        }

        public void a(float f10, float f11, float f12, float f13) {
            this.f20207d.a(f10, f11);
            this.f20204a.add(this.f20207d);
            this.f20207d = new c(f12, f13, f12 - f10, f13 - f11);
            this.f20211h = false;
        }

        public void b(float f10, float f11) {
            if (this.f20211h) {
                this.f20207d.b(this.f20204a.get(this.f20210g));
                this.f20204a.set(this.f20210g, this.f20207d);
                this.f20211h = false;
            }
            c cVar = this.f20207d;
            if (cVar != null) {
                this.f20204a.add(cVar);
            }
            this.f20205b = f10;
            this.f20206c = f11;
            this.f20207d = new c(f10, f11, 0.0f, 0.0f);
            this.f20210g = this.f20204a.size();
        }

        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f20209f || this.f20208e) {
                this.f20207d.a(f10, f11);
                this.f20204a.add(this.f20207d);
                this.f20208e = false;
            }
            this.f20207d = new c(f14, f15, f14 - f12, f15 - f13);
            this.f20211h = false;
        }

        public void close() {
            this.f20204a.add(this.f20207d);
            e(this.f20205b, this.f20206c);
            this.f20211h = true;
        }

        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f20208e = true;
            this.f20209f = false;
            c cVar = this.f20207d;
            h.m(cVar.f20213a, cVar.f20214b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f20209f = true;
            this.f20211h = false;
        }

        public void e(float f10, float f11) {
            this.f20207d.a(f10, f11);
            this.f20204a.add(this.f20207d);
            h hVar = h.this;
            c cVar = this.f20207d;
            this.f20207d = new c(f10, f11, f10 - cVar.f20213a, f11 - cVar.f20214b);
            this.f20211h = false;
        }

        /* access modifiers changed from: package-private */
        public List<c> f() {
            return this.f20204a;
        }
    }

    private class c {

        /* renamed from: a  reason: collision with root package name */
        float f20213a;

        /* renamed from: b  reason: collision with root package name */
        float f20214b;

        /* renamed from: c  reason: collision with root package name */
        float f20215c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        float f20216d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        boolean f20217e = false;

        c(float f10, float f11, float f12, float f13) {
            this.f20213a = f10;
            this.f20214b = f11;
            double sqrt = Math.sqrt((double) ((f12 * f12) + (f13 * f13)));
            if (sqrt != 0.0d) {
                this.f20215c = (float) (((double) f12) / sqrt);
                this.f20216d = (float) (((double) f13) / sqrt);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(float f10, float f11) {
            float f12 = f10 - this.f20213a;
            float f13 = f11 - this.f20214b;
            double sqrt = Math.sqrt((double) ((f12 * f12) + (f13 * f13)));
            if (sqrt != 0.0d) {
                f12 = (float) (((double) f12) / sqrt);
                f13 = (float) (((double) f13) / sqrt);
            }
            float f14 = this.f20215c;
            if (f12 == (-f14) && f13 == (-this.f20216d)) {
                this.f20217e = true;
                this.f20215c = -f13;
            } else {
                this.f20215c = f14 + f12;
                f12 = this.f20216d + f13;
            }
            this.f20216d = f12;
        }

        /* access modifiers changed from: package-private */
        public void b(c cVar) {
            float f10 = cVar.f20215c;
            float f11 = this.f20215c;
            if (f10 == (-f11)) {
                float f12 = cVar.f20216d;
                if (f12 == (-this.f20216d)) {
                    this.f20217e = true;
                    this.f20215c = -f12;
                    this.f20216d = cVar.f20215c;
                    return;
                }
            }
            this.f20215c = f11 + f10;
            this.f20216d += cVar.f20216d;
        }

        public String toString() {
            return "(" + this.f20213a + AppInfo.f17638o + this.f20214b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f20215c + AppInfo.f17638o + this.f20216d + ")";
        }
    }

    private class d implements SVG.w {

        /* renamed from: a  reason: collision with root package name */
        Path f20219a = new Path();

        /* renamed from: b  reason: collision with root package name */
        float f20220b;

        /* renamed from: c  reason: collision with root package name */
        float f20221c;

        d(SVG.v vVar) {
            if (vVar != null) {
                vVar.h(this);
            }
        }

        public void a(float f10, float f11, float f12, float f13) {
            this.f20219a.quadTo(f10, f11, f12, f13);
            this.f20220b = f12;
            this.f20221c = f13;
        }

        public void b(float f10, float f11) {
            this.f20219a.moveTo(f10, f11);
            this.f20220b = f10;
            this.f20221c = f11;
        }

        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f20219a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f20220b = f14;
            this.f20221c = f15;
        }

        public void close() {
            this.f20219a.close();
        }

        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            h.m(this.f20220b, this.f20221c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f20220b = f13;
            this.f20221c = f14;
        }

        public void e(float f10, float f11) {
            this.f20219a.lineTo(f10, f11);
            this.f20220b = f10;
            this.f20221c = f11;
        }

        /* access modifiers changed from: package-private */
        public Path f() {
            return this.f20219a;
        }
    }

    private class e extends f {

        /* renamed from: e  reason: collision with root package name */
        private Path f20223e;

        e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f20223e = path;
        }

        public void b(String str) {
            if (h.this.g1()) {
                if (h.this.f20196d.f20233b) {
                    h.this.f20193a.drawTextOnPath(str, this.f20223e, this.f20225b, this.f20226c, h.this.f20196d.f20235d);
                }
                if (h.this.f20196d.f20234c) {
                    h.this.f20193a.drawTextOnPath(str, this.f20223e, this.f20225b, this.f20226c, h.this.f20196d.f20236e);
                }
            }
            this.f20225b += h.this.f20196d.f20235d.measureText(str);
        }
    }

    private class f extends j {

        /* renamed from: b  reason: collision with root package name */
        float f20225b;

        /* renamed from: c  reason: collision with root package name */
        float f20226c;

        f(float f10, float f11) {
            super(h.this, (a) null);
            this.f20225b = f10;
            this.f20226c = f11;
        }

        public void b(String str) {
            h.G("TextSequence render", new Object[0]);
            if (h.this.g1()) {
                if (h.this.f20196d.f20233b) {
                    h.this.f20193a.drawText(str, this.f20225b, this.f20226c, h.this.f20196d.f20235d);
                }
                if (h.this.f20196d.f20234c) {
                    h.this.f20193a.drawText(str, this.f20225b, this.f20226c, h.this.f20196d.f20236e);
                }
            }
            this.f20225b += h.this.f20196d.f20235d.measureText(str);
        }
    }

    private class g extends j {

        /* renamed from: b  reason: collision with root package name */
        float f20228b;

        /* renamed from: c  reason: collision with root package name */
        float f20229c;

        /* renamed from: d  reason: collision with root package name */
        Path f20230d;

        g(float f10, float f11, Path path) {
            super(h.this, (a) null);
            this.f20228b = f10;
            this.f20229c = f11;
            this.f20230d = path;
        }

        public boolean a(SVG.w0 w0Var) {
            if (!(w0Var instanceof SVG.x0)) {
                return true;
            }
            h.h1("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        public void b(String str) {
            if (h.this.g1()) {
                Path path = new Path();
                h.this.f20196d.f20235d.getTextPath(str, 0, str.length(), this.f20228b, this.f20229c, path);
                this.f20230d.addPath(path);
            }
            this.f20228b += h.this.f20196d.f20235d.measureText(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.h$h  reason: collision with other inner class name */
    private class C0229h {

        /* renamed from: a  reason: collision with root package name */
        SVG.Style f20232a;

        /* renamed from: b  reason: collision with root package name */
        boolean f20233b;

        /* renamed from: c  reason: collision with root package name */
        boolean f20234c;

        /* renamed from: d  reason: collision with root package name */
        Paint f20235d;

        /* renamed from: e  reason: collision with root package name */
        Paint f20236e;

        /* renamed from: f  reason: collision with root package name */
        SVG.b f20237f;

        /* renamed from: g  reason: collision with root package name */
        SVG.b f20238g;

        /* renamed from: h  reason: collision with root package name */
        boolean f20239h;

        C0229h() {
            Paint paint = new Paint();
            this.f20235d = paint;
            paint.setFlags(193);
            this.f20235d.setHinting(0);
            this.f20235d.setStyle(Paint.Style.FILL);
            this.f20235d.setTypeface(Typeface.DEFAULT);
            Paint paint2 = new Paint();
            this.f20236e = paint2;
            paint2.setFlags(193);
            this.f20236e.setHinting(0);
            this.f20236e.setStyle(Paint.Style.STROKE);
            this.f20236e.setTypeface(Typeface.DEFAULT);
            this.f20232a = SVG.Style.a();
        }

        C0229h(C0229h hVar) {
            this.f20233b = hVar.f20233b;
            this.f20234c = hVar.f20234c;
            this.f20235d = new Paint(hVar.f20235d);
            this.f20236e = new Paint(hVar.f20236e);
            SVG.b bVar = hVar.f20237f;
            if (bVar != null) {
                this.f20237f = new SVG.b(bVar);
            }
            SVG.b bVar2 = hVar.f20238g;
            if (bVar2 != null) {
                this.f20238g = new SVG.b(bVar2);
            }
            this.f20239h = hVar.f20239h;
            try {
                this.f20232a = (SVG.Style) hVar.f20232a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e(h.f20186i, "Unexpected clone error", e10);
                this.f20232a = SVG.Style.a();
            }
        }
    }

    private class i extends j {

        /* renamed from: b  reason: collision with root package name */
        float f20241b;

        /* renamed from: c  reason: collision with root package name */
        float f20242c;

        /* renamed from: d  reason: collision with root package name */
        RectF f20243d = new RectF();

        i(float f10, float f11) {
            super(h.this, (a) null);
            this.f20241b = f10;
            this.f20242c = f11;
        }

        public boolean a(SVG.w0 w0Var) {
            if (!(w0Var instanceof SVG.x0)) {
                return true;
            }
            SVG.x0 x0Var = (SVG.x0) w0Var;
            SVG.l0 P = w0Var.f20042a.P(x0Var.f20101o);
            if (P == null) {
                h.N("TextPath path reference '%s' not found", x0Var.f20101o);
                return false;
            }
            SVG.u uVar = (SVG.u) P;
            Path f10 = new d(uVar.f20080o).f();
            Matrix matrix = uVar.f20036n;
            if (matrix != null) {
                f10.transform(matrix);
            }
            RectF rectF = new RectF();
            f10.computeBounds(rectF, true);
            this.f20243d.union(rectF);
            return false;
        }

        public void b(String str) {
            if (h.this.g1()) {
                Rect rect = new Rect();
                h.this.f20196d.f20235d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f20241b, this.f20242c);
                this.f20243d.union(rectF);
            }
            this.f20241b += h.this.f20196d.f20235d.measureText(str);
        }
    }

    private abstract class j {
        private j() {
        }

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }

        public boolean a(SVG.w0 w0Var) {
            return true;
        }

        public abstract void b(String str);
    }

    private class k extends j {

        /* renamed from: b  reason: collision with root package name */
        float f20246b;

        private k() {
            super(h.this, (a) null);
            this.f20246b = 0.0f;
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }

        public void b(String str) {
            this.f20246b += h.this.f20196d.f20235d.measureText(str);
        }
    }

    h(Canvas canvas, float f10) {
        this.f20193a = canvas;
        this.f20194b = f10;
    }

    private void A(SVG.l0 l0Var) {
        Boolean bool;
        if ((l0Var instanceof SVG.j0) && (bool = ((SVG.j0) l0Var).f20032d) != null) {
            this.f20196d.f20239h = bool.booleanValue();
        }
    }

    private void A0(SVG.p pVar) {
        G("Line render", new Object[0]);
        e1(this.f20196d, pVar);
        if (I() && g1() && this.f20196d.f20234c) {
            Matrix matrix = pVar.f20036n;
            if (matrix != null) {
                this.f20193a.concat(matrix);
            }
            Path i02 = i0(pVar);
            c1(pVar);
            x(pVar);
            u(pVar);
            boolean u02 = u0();
            K(i02);
            Q0(pVar);
            if (u02) {
                r0(pVar);
            }
        }
    }

    private static double B(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    private void B0(SVG.u uVar) {
        G("Path render", new Object[0]);
        if (uVar.f20080o != null) {
            e1(this.f20196d, uVar);
            if (I() && g1()) {
                C0229h hVar = this.f20196d;
                if (hVar.f20234c || hVar.f20233b) {
                    Matrix matrix = uVar.f20036n;
                    if (matrix != null) {
                        this.f20193a.concat(matrix);
                    }
                    Path f10 = new d(uVar.f20080o).f();
                    if (uVar.f20025h == null) {
                        uVar.f20025h = r(f10);
                    }
                    c1(uVar);
                    x(uVar);
                    u(uVar);
                    boolean u02 = u0();
                    if (this.f20196d.f20233b) {
                        f10.setFillType(c0());
                        J(uVar, f10);
                    }
                    if (this.f20196d.f20234c) {
                        K(f10);
                    }
                    Q0(uVar);
                    if (u02) {
                        r0(uVar);
                    }
                }
            }
        }
    }

    private static int C(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        if (i10 > 255) {
            return 255;
        }
        return i10;
    }

    private void C0(SVG.y yVar) {
        G("PolyLine render", new Object[0]);
        e1(this.f20196d, yVar);
        if (I() && g1()) {
            C0229h hVar = this.f20196d;
            if (hVar.f20234c || hVar.f20233b) {
                Matrix matrix = yVar.f20036n;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                if (yVar.f20104o.length >= 2) {
                    Path j02 = j0(yVar);
                    c1(yVar);
                    j02.setFillType(c0());
                    x(yVar);
                    u(yVar);
                    boolean u02 = u0();
                    if (this.f20196d.f20233b) {
                        J(yVar, j02);
                    }
                    if (this.f20196d.f20234c) {
                        K(j02);
                    }
                    Q0(yVar);
                    if (u02) {
                        r0(yVar);
                    }
                }
            }
        }
    }

    private void D() {
        this.f20193a.restore();
        this.f20196d = this.f20197e.pop();
    }

    private void D0(SVG.z zVar) {
        G("Polygon render", new Object[0]);
        e1(this.f20196d, zVar);
        if (I() && g1()) {
            C0229h hVar = this.f20196d;
            if (hVar.f20234c || hVar.f20233b) {
                Matrix matrix = zVar.f20036n;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                if (zVar.f20104o.length >= 2) {
                    Path j02 = j0(zVar);
                    c1(zVar);
                    x(zVar);
                    u(zVar);
                    boolean u02 = u0();
                    if (this.f20196d.f20233b) {
                        J(zVar, j02);
                    }
                    if (this.f20196d.f20234c) {
                        K(j02);
                    }
                    Q0(zVar);
                    if (u02) {
                        r0(zVar);
                    }
                }
            }
        }
    }

    private void E() {
        b.a(this.f20193a, b.f20172a);
        this.f20197e.push(this.f20196d);
        this.f20196d = new C0229h(this.f20196d);
    }

    private void E0(SVG.a0 a0Var) {
        G("Rect render", new Object[0]);
        SVG.o oVar = a0Var.f19976q;
        if (oVar != null && a0Var.f19977r != null && !oVar.i() && !a0Var.f19977r.i()) {
            e1(this.f20196d, a0Var);
            if (I() && g1()) {
                Matrix matrix = a0Var.f20036n;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                Path k02 = k0(a0Var);
                c1(a0Var);
                x(a0Var);
                u(a0Var);
                boolean u02 = u0();
                if (this.f20196d.f20233b) {
                    J(a0Var, k02);
                }
                if (this.f20196d.f20234c) {
                    K(k02);
                }
                if (u02) {
                    r0(a0Var);
                }
            }
        }
    }

    private static int F(int i10, float f10) {
        int i11 = 255;
        int round = Math.round(((float) ((i10 >> 24) & 255)) * f10);
        if (round < 0) {
            i11 = 0;
        } else if (round <= 255) {
            i11 = round;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    private void F0(SVG.d0 d0Var) {
        H0(d0Var, n0(d0Var.f20000q, d0Var.f20001r, d0Var.f20002s, d0Var.f20003t), d0Var.f20062p, d0Var.f20050o);
    }

    /* access modifiers changed from: private */
    public static void G(String str, Object... objArr) {
    }

    private void G0(SVG.d0 d0Var, SVG.b bVar) {
        H0(d0Var, bVar, d0Var.f20062p, d0Var.f20050o);
    }

    private void H(boolean z10, SVG.b bVar, SVG.t tVar) {
        SVG.l0 P = this.f20195c.P(tVar.f20077a);
        if (P == null) {
            Object[] objArr = new Object[2];
            objArr[0] = z10 ? "Fill" : "Stroke";
            objArr[1] = tVar.f20077a;
            N("%s reference '%s' not found", objArr);
            SVG.m0 m0Var = tVar.f20078b;
            if (m0Var != null) {
                X0(this.f20196d, z10, m0Var);
            } else if (z10) {
                this.f20196d.f20233b = false;
            } else {
                this.f20196d.f20234c = false;
            }
        } else if (P instanceof SVG.k0) {
            f0(z10, bVar, (SVG.k0) P);
        } else if (P instanceof SVG.o0) {
            m0(z10, bVar, (SVG.o0) P);
        } else if (P instanceof SVG.b0) {
            Y0(z10, (SVG.b0) P);
        }
    }

    private void H0(SVG.d0 d0Var, SVG.b bVar, SVG.b bVar2, PreserveAspectRatio preserveAspectRatio) {
        G("Svg render", new Object[0]);
        if (bVar.f19984c != 0.0f && bVar.f19985d != 0.0f) {
            if (preserveAspectRatio == null && (preserveAspectRatio = d0Var.f20050o) == null) {
                preserveAspectRatio = PreserveAspectRatio.f19907e;
            }
            e1(this.f20196d, d0Var);
            if (I()) {
                C0229h hVar = this.f20196d;
                hVar.f20237f = bVar;
                if (!hVar.f20232a.f19963v.booleanValue()) {
                    SVG.b bVar3 = this.f20196d.f20237f;
                    W0(bVar3.f19982a, bVar3.f19983b, bVar3.f19984c, bVar3.f19985d);
                }
                v(d0Var, this.f20196d.f20237f);
                Canvas canvas = this.f20193a;
                if (bVar2 != null) {
                    canvas.concat(t(this.f20196d.f20237f, bVar2, preserveAspectRatio));
                    this.f20196d.f20238g = d0Var.f20062p;
                } else {
                    SVG.b bVar4 = this.f20196d.f20237f;
                    canvas.translate(bVar4.f19982a, bVar4.f19983b);
                }
                boolean u02 = u0();
                f1();
                N0(d0Var, true);
                if (u02) {
                    r0(d0Var);
                }
                c1(d0Var);
            }
        }
    }

    private boolean I() {
        Boolean bool = this.f20196d.f20232a.A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void I0(SVG.l0 l0Var) {
        if (!(l0Var instanceof SVG.s)) {
            a1();
            A(l0Var);
            if (l0Var instanceof SVG.d0) {
                F0((SVG.d0) l0Var);
            } else if (l0Var instanceof SVG.b1) {
                M0((SVG.b1) l0Var);
            } else if (l0Var instanceof SVG.q0) {
                J0((SVG.q0) l0Var);
            } else if (l0Var instanceof SVG.l) {
                y0((SVG.l) l0Var);
            } else if (l0Var instanceof SVG.n) {
                z0((SVG.n) l0Var);
            } else if (l0Var instanceof SVG.u) {
                B0((SVG.u) l0Var);
            } else if (l0Var instanceof SVG.a0) {
                E0((SVG.a0) l0Var);
            } else if (l0Var instanceof SVG.d) {
                w0((SVG.d) l0Var);
            } else if (l0Var instanceof SVG.i) {
                x0((SVG.i) l0Var);
            } else if (l0Var instanceof SVG.p) {
                A0((SVG.p) l0Var);
            } else if (l0Var instanceof SVG.z) {
                D0((SVG.z) l0Var);
            } else if (l0Var instanceof SVG.y) {
                C0((SVG.y) l0Var);
            } else if (l0Var instanceof SVG.u0) {
                L0((SVG.u0) l0Var);
            }
            Z0();
        }
    }

    private void J(SVG.i0 i0Var, Path path) {
        SVG.m0 m0Var = this.f20196d.f20232a.f19943b;
        if (m0Var instanceof SVG.t) {
            SVG.l0 P = this.f20195c.P(((SVG.t) m0Var).f20077a);
            if (P instanceof SVG.x) {
                T(i0Var, path, (SVG.x) P);
                return;
            }
        }
        this.f20193a.drawPath(path, this.f20196d.f20235d);
    }

    private void J0(SVG.q0 q0Var) {
        G("Switch render", new Object[0]);
        e1(this.f20196d, q0Var);
        if (I()) {
            Matrix matrix = q0Var.f20041o;
            if (matrix != null) {
                this.f20193a.concat(matrix);
            }
            u(q0Var);
            boolean u02 = u0();
            S0(q0Var);
            if (u02) {
                r0(q0Var);
            }
            c1(q0Var);
        }
    }

    private void K(Path path) {
        C0229h hVar = this.f20196d;
        if (hVar.f20232a.L == SVG.Style.VectorEffect.NonScalingStroke) {
            Matrix matrix = this.f20193a.getMatrix();
            Path path2 = new Path();
            path.transform(matrix, path2);
            this.f20193a.setMatrix(new Matrix());
            Shader shader = this.f20196d.f20236e.getShader();
            Matrix matrix2 = new Matrix();
            if (shader != null) {
                shader.getLocalMatrix(matrix2);
                Matrix matrix3 = new Matrix(matrix2);
                matrix3.postConcat(matrix);
                shader.setLocalMatrix(matrix3);
            }
            this.f20193a.drawPath(path2, this.f20196d.f20236e);
            this.f20193a.setMatrix(matrix);
            if (shader != null) {
                shader.setLocalMatrix(matrix2);
                return;
            }
            return;
        }
        this.f20193a.drawPath(path, hVar.f20236e);
    }

    private void K0(SVG.r0 r0Var, SVG.b bVar) {
        G("Symbol render", new Object[0]);
        if (bVar.f19984c != 0.0f && bVar.f19985d != 0.0f) {
            PreserveAspectRatio preserveAspectRatio = r0Var.f20050o;
            if (preserveAspectRatio == null) {
                preserveAspectRatio = PreserveAspectRatio.f19907e;
            }
            e1(this.f20196d, r0Var);
            C0229h hVar = this.f20196d;
            hVar.f20237f = bVar;
            if (!hVar.f20232a.f19963v.booleanValue()) {
                SVG.b bVar2 = this.f20196d.f20237f;
                W0(bVar2.f19982a, bVar2.f19983b, bVar2.f19984c, bVar2.f19985d);
            }
            SVG.b bVar3 = r0Var.f20062p;
            if (bVar3 != null) {
                this.f20193a.concat(t(this.f20196d.f20237f, bVar3, preserveAspectRatio));
                this.f20196d.f20238g = r0Var.f20062p;
            } else {
                Canvas canvas = this.f20193a;
                SVG.b bVar4 = this.f20196d.f20237f;
                canvas.translate(bVar4.f19982a, bVar4.f19983b);
            }
            boolean u02 = u0();
            N0(r0Var, true);
            if (u02) {
                r0(r0Var);
            }
            c1(r0Var);
        }
    }

    private float L(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    private void L0(SVG.u0 u0Var) {
        G("Text render", new Object[0]);
        e1(this.f20196d, u0Var);
        if (I()) {
            Matrix matrix = u0Var.f20082s;
            if (matrix != null) {
                this.f20193a.concat(matrix);
            }
            List<SVG.o> list = u0Var.f20105o;
            float f10 = 0.0f;
            float f11 = (list == null || list.size() == 0) ? 0.0f : u0Var.f20105o.get(0).f(this);
            List<SVG.o> list2 = u0Var.f20106p;
            float g10 = (list2 == null || list2.size() == 0) ? 0.0f : u0Var.f20106p.get(0).g(this);
            List<SVG.o> list3 = u0Var.f20107q;
            float f12 = (list3 == null || list3.size() == 0) ? 0.0f : u0Var.f20107q.get(0).f(this);
            List<SVG.o> list4 = u0Var.f20108r;
            if (!(list4 == null || list4.size() == 0)) {
                f10 = u0Var.f20108r.get(0).g(this);
            }
            SVG.Style.TextAnchor W = W();
            if (W != SVG.Style.TextAnchor.Start) {
                float s10 = s(u0Var);
                if (W == SVG.Style.TextAnchor.Middle) {
                    s10 /= 2.0f;
                }
                f11 -= s10;
            }
            if (u0Var.f20025h == null) {
                i iVar = new i(f11, g10);
                M(u0Var, iVar);
                RectF rectF = iVar.f20243d;
                u0Var.f20025h = new SVG.b(rectF.left, rectF.top, rectF.width(), iVar.f20243d.height());
            }
            c1(u0Var);
            x(u0Var);
            u(u0Var);
            boolean u02 = u0();
            M(u0Var, new f(f11 + f12, g10 + f10));
            if (u02) {
                r0(u0Var);
            }
        }
    }

    private void M(SVG.w0 w0Var, j jVar) {
        if (I()) {
            Iterator<SVG.l0> it2 = w0Var.f20009i.iterator();
            boolean z10 = true;
            while (it2.hasNext()) {
                SVG.l0 next = it2.next();
                if (next instanceof SVG.a1) {
                    jVar.b(b1(((SVG.a1) next).f19980c, z10, !it2.hasNext()));
                } else {
                    t0(next, jVar);
                }
                z10 = false;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void M0(com.caverock.androidsvg.SVG.b1 r8) {
        /*
            r7 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "Use render"
            G(r2, r1)
            com.caverock.androidsvg.SVG$o r1 = r8.f19989s
            if (r1 == 0) goto L_0x0012
            boolean r1 = r1.i()
            if (r1 != 0) goto L_0x001c
        L_0x0012:
            com.caverock.androidsvg.SVG$o r1 = r8.f19990t
            if (r1 == 0) goto L_0x001d
            boolean r1 = r1.i()
            if (r1 == 0) goto L_0x001d
        L_0x001c:
            return
        L_0x001d:
            com.caverock.androidsvg.h$h r1 = r7.f20196d
            r7.e1(r1, r8)
            boolean r1 = r7.I()
            if (r1 != 0) goto L_0x0029
            return
        L_0x0029:
            com.caverock.androidsvg.SVG r1 = r8.f20042a
            java.lang.String r2 = r8.f19986p
            com.caverock.androidsvg.SVG$l0 r1 = r1.P(r2)
            if (r1 != 0) goto L_0x0040
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r8 = r8.f19986p
            r1[r0] = r8
            java.lang.String r8 = "Use reference '%s' not found"
            N(r8, r1)
            return
        L_0x0040:
            android.graphics.Matrix r0 = r8.f20041o
            if (r0 == 0) goto L_0x0049
            android.graphics.Canvas r2 = r7.f20193a
            r2.concat(r0)
        L_0x0049:
            com.caverock.androidsvg.SVG$o r0 = r8.f19987q
            r2 = 0
            if (r0 == 0) goto L_0x0053
            float r0 = r0.f(r7)
            goto L_0x0054
        L_0x0053:
            r0 = r2
        L_0x0054:
            com.caverock.androidsvg.SVG$o r3 = r8.f19988r
            if (r3 == 0) goto L_0x005c
            float r2 = r3.g(r7)
        L_0x005c:
            android.graphics.Canvas r3 = r7.f20193a
            r3.translate(r0, r2)
            r7.u(r8)
            boolean r0 = r7.u0()
            r7.q0(r8)
            boolean r2 = r1 instanceof com.caverock.androidsvg.SVG.d0
            r3 = 0
            if (r2 == 0) goto L_0x0084
            com.caverock.androidsvg.SVG$d0 r1 = (com.caverock.androidsvg.SVG.d0) r1
            com.caverock.androidsvg.SVG$o r2 = r8.f19989s
            com.caverock.androidsvg.SVG$o r4 = r8.f19990t
            com.caverock.androidsvg.SVG$b r2 = r7.n0(r3, r3, r2, r4)
            r7.a1()
            r7.G0(r1, r2)
        L_0x0080:
            r7.Z0()
            goto L_0x00b2
        L_0x0084:
            boolean r2 = r1 instanceof com.caverock.androidsvg.SVG.r0
            if (r2 == 0) goto L_0x00af
            com.caverock.androidsvg.SVG$o r2 = r8.f19989s
            r4 = 1120403456(0x42c80000, float:100.0)
            if (r2 == 0) goto L_0x008f
            goto L_0x0096
        L_0x008f:
            com.caverock.androidsvg.SVG$o r2 = new com.caverock.androidsvg.SVG$o
            com.caverock.androidsvg.SVG$Unit r5 = com.caverock.androidsvg.SVG.Unit.percent
            r2.<init>(r4, r5)
        L_0x0096:
            com.caverock.androidsvg.SVG$o r5 = r8.f19990t
            if (r5 == 0) goto L_0x009b
            goto L_0x00a2
        L_0x009b:
            com.caverock.androidsvg.SVG$o r5 = new com.caverock.androidsvg.SVG$o
            com.caverock.androidsvg.SVG$Unit r6 = com.caverock.androidsvg.SVG.Unit.percent
            r5.<init>(r4, r6)
        L_0x00a2:
            com.caverock.androidsvg.SVG$b r2 = r7.n0(r3, r3, r2, r5)
            r7.a1()
            com.caverock.androidsvg.SVG$r0 r1 = (com.caverock.androidsvg.SVG.r0) r1
            r7.K0(r1, r2)
            goto L_0x0080
        L_0x00af:
            r7.I0(r1)
        L_0x00b2:
            r7.p0()
            if (r0 == 0) goto L_0x00ba
            r7.r0(r8)
        L_0x00ba:
            r7.c1(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.M0(com.caverock.androidsvg.SVG$b1):void");
    }

    /* access modifiers changed from: private */
    public static void N(String str, Object... objArr) {
        Log.e(f20186i, String.format(str, objArr));
    }

    private void N0(SVG.h0 h0Var, boolean z10) {
        if (z10) {
            q0(h0Var);
        }
        for (SVG.l0 I0 : h0Var.getChildren()) {
            I0(I0);
        }
        if (z10) {
            p0();
        }
    }

    private void O(SVG.w0 w0Var, StringBuilder sb2) {
        Iterator<SVG.l0> it2 = w0Var.f20009i.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            SVG.l0 next = it2.next();
            if (next instanceof SVG.w0) {
                O((SVG.w0) next, sb2);
            } else if (next instanceof SVG.a1) {
                sb2.append(b1(((SVG.a1) next).f19980c, z10, !it2.hasNext()));
            }
            z10 = false;
        }
    }

    private void P(SVG.j jVar, String str) {
        SVG.l0 P = jVar.f20042a.P(str);
        if (P == null) {
            h1("Gradient reference '%s' not found", str);
        } else if (!(P instanceof SVG.j)) {
            N("Gradient href attributes must point to other gradient elements", new Object[0]);
        } else if (P == jVar) {
            N("Circular reference in gradient href attribute '%s'", str);
        } else {
            SVG.j jVar2 = (SVG.j) P;
            if (jVar.f20027i == null) {
                jVar.f20027i = jVar2.f20027i;
            }
            if (jVar.f20028j == null) {
                jVar.f20028j = jVar2.f20028j;
            }
            if (jVar.f20029k == null) {
                jVar.f20029k = jVar2.f20029k;
            }
            if (jVar.f20026h.isEmpty()) {
                jVar.f20026h = jVar2.f20026h;
            }
            try {
                if (jVar instanceof SVG.k0) {
                    Q((SVG.k0) jVar, (SVG.k0) P);
                } else {
                    R((SVG.o0) jVar, (SVG.o0) P);
                }
            } catch (ClassCastException unused) {
            }
            String str2 = jVar2.f20030l;
            if (str2 != null) {
                P(jVar, str2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e2, code lost:
        r0 = 0.0f - r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e4, code lost:
        r7 = r8[r7.a().ordinal()];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ef, code lost:
        if (r7 == 2) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00f2, code lost:
        if (r7 == 3) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f5, code lost:
        if (r7 == 5) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f8, code lost:
        if (r7 == 6) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00fb, code lost:
        if (r7 == 7) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00ff, code lost:
        if (r7 == 8) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0102, code lost:
        r13 = r4 - r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0105, code lost:
        r13 = (r4 - r13) / 2.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0108, code lost:
        r1 = 0.0f - r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0113, code lost:
        if (r11.f20196d.f20232a.f19963v.booleanValue() != false) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0115, code lost:
        W0(r0, r1, r2, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0118, code lost:
        r3.reset();
        r3.preScale(r6, r5);
        r11.f20193a.concat(r3);
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0147  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P0(com.caverock.androidsvg.SVG.q r12, com.caverock.androidsvg.h.c r13) {
        /*
            r11 = this;
            r11.a1()
            java.lang.Float r0 = r12.f20068v
            r1 = 0
            if (r0 == 0) goto L_0x0033
            float r0 = r0.floatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x002c
            float r0 = r13.f20215c
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L_0x001e
            float r2 = r13.f20216d
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 == 0) goto L_0x0033
        L_0x001e:
            float r2 = r13.f20216d
            double r2 = (double) r2
            double r4 = (double) r0
            double r2 = java.lang.Math.atan2(r2, r4)
            double r2 = java.lang.Math.toDegrees(r2)
            float r0 = (float) r2
            goto L_0x0034
        L_0x002c:
            java.lang.Float r0 = r12.f20068v
            float r0 = r0.floatValue()
            goto L_0x0034
        L_0x0033:
            r0 = r1
        L_0x0034:
            boolean r2 = r12.f20063q
            if (r2 == 0) goto L_0x003b
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0047
        L_0x003b:
            com.caverock.androidsvg.h$h r2 = r11.f20196d
            com.caverock.androidsvg.SVG$Style r2 = r2.f20232a
            com.caverock.androidsvg.SVG$o r2 = r2.f19948g
            float r3 = r11.f20194b
            float r2 = r2.b(r3)
        L_0x0047:
            com.caverock.androidsvg.h$h r3 = r11.U(r12)
            r11.f20196d = r3
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            float r4 = r13.f20213a
            float r13 = r13.f20214b
            r3.preTranslate(r4, r13)
            r3.preRotate(r0)
            r3.preScale(r2, r2)
            com.caverock.androidsvg.SVG$o r13 = r12.f20064r
            if (r13 == 0) goto L_0x0068
            float r13 = r13.f(r11)
            goto L_0x0069
        L_0x0068:
            r13 = r1
        L_0x0069:
            com.caverock.androidsvg.SVG$o r0 = r12.f20065s
            if (r0 == 0) goto L_0x0072
            float r0 = r0.g(r11)
            goto L_0x0073
        L_0x0072:
            r0 = r1
        L_0x0073:
            com.caverock.androidsvg.SVG$o r2 = r12.f20066t
            r4 = 1077936128(0x40400000, float:3.0)
            if (r2 == 0) goto L_0x007e
            float r2 = r2.f(r11)
            goto L_0x007f
        L_0x007e:
            r2 = r4
        L_0x007f:
            com.caverock.androidsvg.SVG$o r5 = r12.f20067u
            if (r5 == 0) goto L_0x0087
            float r4 = r5.g(r11)
        L_0x0087:
            com.caverock.androidsvg.SVG$b r5 = r12.f20062p
            if (r5 == 0) goto L_0x0124
            float r6 = r5.f19984c
            float r6 = r2 / r6
            float r5 = r5.f19985d
            float r5 = r4 / r5
            com.caverock.androidsvg.PreserveAspectRatio r7 = r12.f20050o
            if (r7 == 0) goto L_0x0098
            goto L_0x009a
        L_0x0098:
            com.caverock.androidsvg.PreserveAspectRatio r7 = com.caverock.androidsvg.PreserveAspectRatio.f19907e
        L_0x009a:
            com.caverock.androidsvg.PreserveAspectRatio r8 = com.caverock.androidsvg.PreserveAspectRatio.f19906d
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x00b5
            com.caverock.androidsvg.PreserveAspectRatio$Scale r8 = r7.b()
            com.caverock.androidsvg.PreserveAspectRatio$Scale r9 = com.caverock.androidsvg.PreserveAspectRatio.Scale.slice
            if (r8 != r9) goto L_0x00af
            float r5 = java.lang.Math.max(r6, r5)
            goto L_0x00b3
        L_0x00af:
            float r5 = java.lang.Math.min(r6, r5)
        L_0x00b3:
            r6 = r5
            r5 = r6
        L_0x00b5:
            float r13 = -r13
            float r13 = r13 * r6
            float r0 = -r0
            float r0 = r0 * r5
            r3.preTranslate(r13, r0)
            android.graphics.Canvas r13 = r11.f20193a
            r13.concat(r3)
            com.caverock.androidsvg.SVG$b r13 = r12.f20062p
            float r0 = r13.f19984c
            float r0 = r0 * r6
            float r13 = r13.f19985d
            float r13 = r13 * r5
            int[] r8 = com.caverock.androidsvg.h.a.f20201a
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r9 = r7.a()
            int r9 = r9.ordinal()
            r9 = r8[r9]
            r10 = 1073741824(0x40000000, float:2.0)
            switch(r9) {
                case 1: goto L_0x00df;
                case 2: goto L_0x00df;
                case 3: goto L_0x00df;
                case 4: goto L_0x00dc;
                case 5: goto L_0x00dc;
                case 6: goto L_0x00dc;
                default: goto L_0x00da;
            }
        L_0x00da:
            r0 = r1
            goto L_0x00e4
        L_0x00dc:
            float r0 = r2 - r0
            goto L_0x00e2
        L_0x00df:
            float r0 = r2 - r0
            float r0 = r0 / r10
        L_0x00e2:
            float r0 = r1 - r0
        L_0x00e4:
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r7 = r7.a()
            int r7 = r7.ordinal()
            r7 = r8[r7]
            r8 = 2
            if (r7 == r8) goto L_0x0105
            r8 = 3
            if (r7 == r8) goto L_0x0102
            r8 = 5
            if (r7 == r8) goto L_0x0105
            r8 = 6
            if (r7 == r8) goto L_0x0102
            r8 = 7
            if (r7 == r8) goto L_0x0105
            r8 = 8
            if (r7 == r8) goto L_0x0102
            goto L_0x0109
        L_0x0102:
            float r13 = r4 - r13
            goto L_0x0108
        L_0x0105:
            float r13 = r4 - r13
            float r13 = r13 / r10
        L_0x0108:
            float r1 = r1 - r13
        L_0x0109:
            com.caverock.androidsvg.h$h r13 = r11.f20196d
            com.caverock.androidsvg.SVG$Style r13 = r13.f20232a
            java.lang.Boolean r13 = r13.f19963v
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x0118
            r11.W0(r0, r1, r2, r4)
        L_0x0118:
            r3.reset()
            r3.preScale(r6, r5)
            android.graphics.Canvas r13 = r11.f20193a
            r13.concat(r3)
            goto L_0x013d
        L_0x0124:
            float r13 = -r13
            float r0 = -r0
            r3.preTranslate(r13, r0)
            android.graphics.Canvas r13 = r11.f20193a
            r13.concat(r3)
            com.caverock.androidsvg.h$h r13 = r11.f20196d
            com.caverock.androidsvg.SVG$Style r13 = r13.f20232a
            java.lang.Boolean r13 = r13.f19963v
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x013d
            r11.W0(r1, r1, r2, r4)
        L_0x013d:
            boolean r13 = r11.u0()
            r0 = 0
            r11.N0(r12, r0)
            if (r13 == 0) goto L_0x014a
            r11.r0(r12)
        L_0x014a:
            r11.Z0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.P0(com.caverock.androidsvg.SVG$q, com.caverock.androidsvg.h$c):void");
    }

    private void Q(SVG.k0 k0Var, SVG.k0 k0Var2) {
        if (k0Var.f20037m == null) {
            k0Var.f20037m = k0Var2.f20037m;
        }
        if (k0Var.f20038n == null) {
            k0Var.f20038n = k0Var2.f20038n;
        }
        if (k0Var.f20039o == null) {
            k0Var.f20039o = k0Var2.f20039o;
        }
        if (k0Var.f20040p == null) {
            k0Var.f20040p = k0Var2.f20040p;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q0(com.caverock.androidsvg.SVG.k r10) {
        /*
            r9 = this;
            com.caverock.androidsvg.h$h r0 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r0 = r0.f20232a
            java.lang.String r1 = r0.f19965x
            if (r1 != 0) goto L_0x0011
            java.lang.String r2 = r0.f19966y
            if (r2 != 0) goto L_0x0011
            java.lang.String r0 = r0.f19967z
            if (r0 != 0) goto L_0x0011
            return
        L_0x0011:
            java.lang.String r0 = "Marker reference '%s' not found"
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0030
            com.caverock.androidsvg.SVG r5 = r10.f20042a
            com.caverock.androidsvg.SVG$l0 r1 = r5.P(r1)
            if (r1 == 0) goto L_0x0023
            com.caverock.androidsvg.SVG$q r1 = (com.caverock.androidsvg.SVG.q) r1
            goto L_0x0031
        L_0x0023:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.caverock.androidsvg.h$h r5 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r5 = r5.f20232a
            java.lang.String r5 = r5.f19965x
            r1[r3] = r5
            N(r0, r1)
        L_0x0030:
            r1 = r2
        L_0x0031:
            com.caverock.androidsvg.h$h r5 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r5 = r5.f20232a
            java.lang.String r5 = r5.f19966y
            if (r5 == 0) goto L_0x0051
            com.caverock.androidsvg.SVG r6 = r10.f20042a
            com.caverock.androidsvg.SVG$l0 r5 = r6.P(r5)
            if (r5 == 0) goto L_0x0044
            com.caverock.androidsvg.SVG$q r5 = (com.caverock.androidsvg.SVG.q) r5
            goto L_0x0052
        L_0x0044:
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.caverock.androidsvg.h$h r6 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r6 = r6.f20232a
            java.lang.String r6 = r6.f19966y
            r5[r3] = r6
            N(r0, r5)
        L_0x0051:
            r5 = r2
        L_0x0052:
            com.caverock.androidsvg.h$h r6 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r6 = r6.f20232a
            java.lang.String r6 = r6.f19967z
            if (r6 == 0) goto L_0x0072
            com.caverock.androidsvg.SVG r7 = r10.f20042a
            com.caverock.androidsvg.SVG$l0 r6 = r7.P(r6)
            if (r6 == 0) goto L_0x0065
            com.caverock.androidsvg.SVG$q r6 = (com.caverock.androidsvg.SVG.q) r6
            goto L_0x0073
        L_0x0065:
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.caverock.androidsvg.h$h r7 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r7 = r7.f20232a
            java.lang.String r7 = r7.f19967z
            r6[r3] = r7
            N(r0, r6)
        L_0x0072:
            r6 = r2
        L_0x0073:
            boolean r0 = r10 instanceof com.caverock.androidsvg.SVG.u
            if (r0 == 0) goto L_0x0085
            com.caverock.androidsvg.h$b r0 = new com.caverock.androidsvg.h$b
            com.caverock.androidsvg.SVG$u r10 = (com.caverock.androidsvg.SVG.u) r10
            com.caverock.androidsvg.SVG$v r10 = r10.f20080o
            r0.<init>(r10)
            java.util.List r10 = r0.f()
            goto L_0x0096
        L_0x0085:
            boolean r0 = r10 instanceof com.caverock.androidsvg.SVG.p
            if (r0 == 0) goto L_0x0090
            com.caverock.androidsvg.SVG$p r10 = (com.caverock.androidsvg.SVG.p) r10
            java.util.List r10 = r9.p(r10)
            goto L_0x0096
        L_0x0090:
            com.caverock.androidsvg.SVG$y r10 = (com.caverock.androidsvg.SVG.y) r10
            java.util.List r10 = r9.q(r10)
        L_0x0096:
            if (r10 != 0) goto L_0x0099
            return
        L_0x0099:
            int r0 = r10.size()
            if (r0 != 0) goto L_0x00a0
            return
        L_0x00a0:
            com.caverock.androidsvg.h$h r7 = r9.f20196d
            com.caverock.androidsvg.SVG$Style r7 = r7.f20232a
            r7.f19967z = r2
            r7.f19966y = r2
            r7.f19965x = r2
            if (r1 == 0) goto L_0x00b5
            java.lang.Object r2 = r10.get(r3)
            com.caverock.androidsvg.h$c r2 = (com.caverock.androidsvg.h.c) r2
            r9.P0(r1, r2)
        L_0x00b5:
            if (r5 == 0) goto L_0x00e6
            int r1 = r10.size()
            r2 = 2
            if (r1 <= r2) goto L_0x00e6
            java.lang.Object r1 = r10.get(r3)
            com.caverock.androidsvg.h$c r1 = (com.caverock.androidsvg.h.c) r1
            java.lang.Object r2 = r10.get(r4)
            com.caverock.androidsvg.h$c r2 = (com.caverock.androidsvg.h.c) r2
            r3 = r4
        L_0x00cb:
            int r7 = r0 + -1
            if (r3 >= r7) goto L_0x00e6
            int r3 = r3 + 1
            java.lang.Object r7 = r10.get(r3)
            com.caverock.androidsvg.h$c r7 = (com.caverock.androidsvg.h.c) r7
            boolean r8 = r2.f20217e
            if (r8 == 0) goto L_0x00e0
            com.caverock.androidsvg.h$c r1 = r9.v0(r1, r2, r7)
            goto L_0x00e1
        L_0x00e0:
            r1 = r2
        L_0x00e1:
            r9.P0(r5, r1)
            r2 = r7
            goto L_0x00cb
        L_0x00e6:
            if (r6 == 0) goto L_0x00f2
            int r0 = r0 - r4
            java.lang.Object r10 = r10.get(r0)
            com.caverock.androidsvg.h$c r10 = (com.caverock.androidsvg.h.c) r10
            r9.P0(r6, r10)
        L_0x00f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.Q0(com.caverock.androidsvg.SVG$k):void");
    }

    private void R(SVG.o0 o0Var, SVG.o0 o0Var2) {
        if (o0Var.f20053m == null) {
            o0Var.f20053m = o0Var2.f20053m;
        }
        if (o0Var.f20054n == null) {
            o0Var.f20054n = o0Var2.f20054n;
        }
        if (o0Var.f20055o == null) {
            o0Var.f20055o = o0Var2.f20055o;
        }
        if (o0Var.f20056p == null) {
            o0Var.f20056p = o0Var2.f20056p;
        }
        if (o0Var.f20057q == null) {
            o0Var.f20057q = o0Var2.f20057q;
        }
    }

    private void R0(SVG.r rVar, SVG.i0 i0Var, SVG.b bVar) {
        float f10;
        float f11;
        G("Mask render", new Object[0]);
        Boolean bool = rVar.f20069o;
        boolean z10 = true;
        if (bool != null && bool.booleanValue()) {
            SVG.o oVar = rVar.f20073s;
            f11 = oVar != null ? oVar.f(this) : bVar.f19984c;
            SVG.o oVar2 = rVar.f20074t;
            f10 = oVar2 != null ? oVar2.g(this) : bVar.f19985d;
        } else {
            SVG.o oVar3 = rVar.f20073s;
            float f12 = 1.2f;
            float e10 = oVar3 != null ? oVar3.e(this, 1.0f) : 1.2f;
            SVG.o oVar4 = rVar.f20074t;
            if (oVar4 != null) {
                f12 = oVar4.e(this, 1.0f);
            }
            f11 = e10 * bVar.f19984c;
            f10 = f12 * bVar.f19985d;
        }
        if (f11 != 0.0f && f10 != 0.0f) {
            a1();
            C0229h U = U(rVar);
            this.f20196d = U;
            U.f20232a.f19954m = Float.valueOf(1.0f);
            boolean u02 = u0();
            this.f20193a.save();
            Boolean bool2 = rVar.f20070p;
            if (bool2 != null && !bool2.booleanValue()) {
                z10 = false;
            }
            if (!z10) {
                this.f20193a.translate(bVar.f19982a, bVar.f19983b);
                this.f20193a.scale(bVar.f19984c, bVar.f19985d);
            }
            N0(rVar, false);
            this.f20193a.restore();
            if (u02) {
                s0(i0Var, bVar);
            }
            Z0();
        }
    }

    private void S(SVG.x xVar, String str) {
        SVG.l0 P = xVar.f20042a.P(str);
        if (P == null) {
            h1("Pattern reference '%s' not found", str);
        } else if (!(P instanceof SVG.x)) {
            N("Pattern href attributes must point to other pattern elements", new Object[0]);
        } else if (P == xVar) {
            N("Circular reference in pattern href attribute '%s'", str);
        } else {
            SVG.x xVar2 = (SVG.x) P;
            if (xVar.f20093q == null) {
                xVar.f20093q = xVar2.f20093q;
            }
            if (xVar.f20094r == null) {
                xVar.f20094r = xVar2.f20094r;
            }
            if (xVar.f20095s == null) {
                xVar.f20095s = xVar2.f20095s;
            }
            if (xVar.f20096t == null) {
                xVar.f20096t = xVar2.f20096t;
            }
            if (xVar.f20097u == null) {
                xVar.f20097u = xVar2.f20097u;
            }
            if (xVar.f20098v == null) {
                xVar.f20098v = xVar2.f20098v;
            }
            if (xVar.f20099w == null) {
                xVar.f20099w = xVar2.f20099w;
            }
            if (xVar.f20009i.isEmpty()) {
                xVar.f20009i = xVar2.f20009i;
            }
            if (xVar.f20062p == null) {
                xVar.f20062p = xVar2.f20062p;
            }
            if (xVar.f20050o == null) {
                xVar.f20050o = xVar2.f20050o;
            }
            String str2 = xVar2.f20100x;
            if (str2 != null) {
                S(xVar, str2);
            }
        }
    }

    private void S0(SVG.q0 q0Var) {
        Set<String> a10;
        String language = Locale.getDefault().getLanguage();
        i s10 = SVG.s();
        for (SVG.l0 next : q0Var.getChildren()) {
            if (next instanceof SVG.e0) {
                SVG.e0 e0Var = (SVG.e0) next;
                if (e0Var.b() == null && ((a10 = e0Var.a()) == null || (!a10.isEmpty() && a10.contains(language)))) {
                    Set<String> requiredFeatures = e0Var.getRequiredFeatures();
                    if (requiredFeatures != null) {
                        if (f20192o == null) {
                            d0();
                        }
                        if (requiredFeatures.isEmpty()) {
                            continue;
                        } else if (!f20192o.containsAll(requiredFeatures)) {
                            continue;
                        }
                    }
                    Set<String> l10 = e0Var.l();
                    if (l10 != null) {
                        if (!l10.isEmpty() && s10 != null) {
                            Iterator<String> it2 = l10.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!s10.a(it2.next())) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    Set<String> m10 = e0Var.m();
                    if (m10 != null) {
                        if (!m10.isEmpty() && s10 != null) {
                            for (String c10 : m10) {
                                if (s10.c(c10, this.f20196d.f20232a.f19958q.intValue(), String.valueOf(this.f20196d.f20232a.f19959r)) == null) {
                                }
                            }
                        }
                    }
                    I0(next);
                    return;
                }
            }
        }
    }

    private void T(SVG.i0 i0Var, Path path, SVG.x xVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        SVG.i0 i0Var2 = i0Var;
        SVG.x xVar2 = xVar;
        Boolean bool = xVar2.f20093q;
        boolean z10 = bool != null && bool.booleanValue();
        String str = xVar2.f20100x;
        if (str != null) {
            S(xVar2, str);
        }
        if (z10) {
            SVG.o oVar = xVar2.f20096t;
            f13 = oVar != null ? oVar.f(this) : 0.0f;
            SVG.o oVar2 = xVar2.f20097u;
            f12 = oVar2 != null ? oVar2.g(this) : 0.0f;
            SVG.o oVar3 = xVar2.f20098v;
            f11 = oVar3 != null ? oVar3.f(this) : 0.0f;
            SVG.o oVar4 = xVar2.f20099w;
            f10 = oVar4 != null ? oVar4.g(this) : 0.0f;
        } else {
            SVG.o oVar5 = xVar2.f20096t;
            float e10 = oVar5 != null ? oVar5.e(this, 1.0f) : 0.0f;
            SVG.o oVar6 = xVar2.f20097u;
            float e11 = oVar6 != null ? oVar6.e(this, 1.0f) : 0.0f;
            SVG.o oVar7 = xVar2.f20098v;
            float e12 = oVar7 != null ? oVar7.e(this, 1.0f) : 0.0f;
            SVG.o oVar8 = xVar2.f20099w;
            float e13 = oVar8 != null ? oVar8.e(this, 1.0f) : 0.0f;
            SVG.b bVar = i0Var2.f20025h;
            float f15 = bVar.f19982a;
            float f16 = bVar.f19984c;
            f13 = (e10 * f16) + f15;
            float f17 = bVar.f19983b;
            float f18 = bVar.f19985d;
            float f19 = e12 * f16;
            f10 = e13 * f18;
            f12 = (e11 * f18) + f17;
            f11 = f19;
        }
        if (f11 != 0.0f && f10 != 0.0f) {
            PreserveAspectRatio preserveAspectRatio = xVar2.f20050o;
            if (preserveAspectRatio == null) {
                preserveAspectRatio = PreserveAspectRatio.f19907e;
            }
            a1();
            this.f20193a.clipPath(path);
            C0229h hVar = new C0229h();
            d1(hVar, SVG.Style.a());
            hVar.f20232a.f19963v = Boolean.FALSE;
            this.f20196d = V(xVar2, hVar);
            SVG.b bVar2 = i0Var2.f20025h;
            Matrix matrix = xVar2.f20095s;
            if (matrix != null) {
                this.f20193a.concat(matrix);
                Matrix matrix2 = new Matrix();
                if (xVar2.f20095s.invert(matrix2)) {
                    SVG.b bVar3 = i0Var2.f20025h;
                    SVG.b bVar4 = i0Var2.f20025h;
                    SVG.b bVar5 = i0Var2.f20025h;
                    float[] fArr = {bVar3.f19982a, bVar3.f19983b, bVar3.b(), bVar4.f19983b, bVar4.b(), i0Var2.f20025h.c(), bVar5.f19982a, bVar5.c()};
                    matrix2.mapPoints(fArr);
                    float f20 = fArr[0];
                    float f21 = fArr[1];
                    RectF rectF = new RectF(f20, f21, f20, f21);
                    for (int i10 = 2; i10 <= 6; i10 += 2) {
                        float f22 = fArr[i10];
                        if (f22 < rectF.left) {
                            rectF.left = f22;
                        }
                        if (f22 > rectF.right) {
                            rectF.right = f22;
                        }
                        float f23 = fArr[i10 + 1];
                        if (f23 < rectF.top) {
                            rectF.top = f23;
                        }
                        if (f23 > rectF.bottom) {
                            rectF.bottom = f23;
                        }
                    }
                    float f24 = rectF.left;
                    float f25 = rectF.top;
                    bVar2 = new SVG.b(f24, f25, rectF.right - f24, rectF.bottom - f25);
                }
            }
            float floor = f13 + (((float) Math.floor((double) ((bVar2.f19982a - f13) / f11))) * f11);
            float b10 = bVar2.b();
            float c10 = bVar2.c();
            SVG.b bVar6 = new SVG.b(0.0f, 0.0f, f11, f10);
            boolean u02 = u0();
            for (float floor2 = f12 + (((float) Math.floor((double) ((bVar2.f19983b - f12) / f10))) * f10); floor2 < c10; floor2 += f10) {
                float f26 = floor;
                while (f26 < b10) {
                    bVar6.f19982a = f26;
                    bVar6.f19983b = floor2;
                    a1();
                    if (!this.f20196d.f20232a.f19963v.booleanValue()) {
                        f14 = floor;
                        W0(bVar6.f19982a, bVar6.f19983b, bVar6.f19984c, bVar6.f19985d);
                    } else {
                        f14 = floor;
                    }
                    SVG.b bVar7 = xVar2.f20062p;
                    if (bVar7 != null) {
                        this.f20193a.concat(t(bVar6, bVar7, preserveAspectRatio));
                    } else {
                        Boolean bool2 = xVar2.f20094r;
                        boolean z11 = bool2 == null || bool2.booleanValue();
                        this.f20193a.translate(f26, floor2);
                        if (!z11) {
                            Canvas canvas = this.f20193a;
                            SVG.b bVar8 = i0Var2.f20025h;
                            canvas.scale(bVar8.f19984c, bVar8.f19985d);
                        }
                    }
                    for (SVG.l0 I0 : xVar2.f20009i) {
                        I0(I0);
                    }
                    Z0();
                    f26 += f11;
                    floor = f14;
                }
                float f27 = floor;
            }
            if (u02) {
                r0(xVar2);
            }
            Z0();
        }
    }

    private void T0(SVG.x0 x0Var) {
        G("TextPath render", new Object[0]);
        e1(this.f20196d, x0Var);
        if (I() && g1()) {
            SVG.l0 P = x0Var.f20042a.P(x0Var.f20101o);
            if (P == null) {
                N("TextPath reference '%s' not found", x0Var.f20101o);
                return;
            }
            SVG.u uVar = (SVG.u) P;
            Path f10 = new d(uVar.f20080o).f();
            Matrix matrix = uVar.f20036n;
            if (matrix != null) {
                f10.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(f10, false);
            SVG.o oVar = x0Var.f20102p;
            float e10 = oVar != null ? oVar.e(this, pathMeasure.getLength()) : 0.0f;
            SVG.Style.TextAnchor W = W();
            if (W != SVG.Style.TextAnchor.Start) {
                float s10 = s(x0Var);
                if (W == SVG.Style.TextAnchor.Middle) {
                    s10 /= 2.0f;
                }
                e10 -= s10;
            }
            x((SVG.i0) x0Var.d());
            boolean u02 = u0();
            M(x0Var, new e(f10, e10, 0.0f));
            if (u02) {
                r0(x0Var);
            }
        }
    }

    private C0229h U(SVG.l0 l0Var) {
        C0229h hVar = new C0229h();
        d1(hVar, SVG.Style.a());
        return V(l0Var, hVar);
    }

    private boolean U0() {
        return this.f20196d.f20232a.f19954m.floatValue() < 1.0f || this.f20196d.f20232a.G != null;
    }

    private C0229h V(SVG.l0 l0Var, C0229h hVar) {
        ArrayList<SVG.j0> arrayList = new ArrayList<>();
        while (true) {
            if (l0Var instanceof SVG.j0) {
                arrayList.add(0, (SVG.j0) l0Var);
            }
            SVG.h0 h0Var = l0Var.f20043b;
            if (h0Var == null) {
                break;
            }
            l0Var = (SVG.l0) h0Var;
        }
        for (SVG.j0 e12 : arrayList) {
            e1(hVar, e12);
        }
        C0229h hVar2 = this.f20196d;
        hVar.f20238g = hVar2.f20238g;
        hVar.f20237f = hVar2.f20237f;
        return hVar;
    }

    private void V0() {
        this.f20196d = new C0229h();
        this.f20197e = new Stack<>();
        d1(this.f20196d, SVG.Style.a());
        C0229h hVar = this.f20196d;
        hVar.f20237f = null;
        hVar.f20239h = false;
        this.f20197e.push(new C0229h(hVar));
        this.f20199g = new Stack<>();
        this.f20198f = new Stack<>();
    }

    private SVG.Style.TextAnchor W() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.f20196d.f20232a;
        if (style.f19961t == SVG.Style.TextDirection.LTR || (textAnchor = style.f19962u) == SVG.Style.TextAnchor.Middle) {
            return style.f19962u;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.End : textAnchor2;
    }

    private void W0(float f10, float f11, float f12, float f13) {
        float f14 = f12 + f10;
        float f15 = f13 + f11;
        SVG.c cVar = this.f20196d.f20232a.f19964w;
        if (cVar != null) {
            f10 += cVar.f19994d.f(this);
            f11 += this.f20196d.f20232a.f19964w.f19991a.g(this);
            f14 -= this.f20196d.f20232a.f19964w.f19992b.f(this);
            f15 -= this.f20196d.f20232a.f19964w.f19993c.g(this);
        }
        this.f20193a.clipRect(f10, f11, f14, f15);
    }

    private Path.FillType X() {
        SVG.Style.FillRule fillRule = this.f20196d.f20232a.F;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void X0(C0229h hVar, boolean z10, SVG.m0 m0Var) {
        SVG.f fVar;
        SVG.Style style = hVar.f20232a;
        float floatValue = (z10 ? style.f19945d : style.f19947f).floatValue();
        if (m0Var instanceof SVG.f) {
            fVar = (SVG.f) m0Var;
        } else if (m0Var instanceof SVG.g) {
            fVar = hVar.f20232a.f19955n;
        } else {
            return;
        }
        (z10 ? hVar.f20235d : hVar.f20236e).setColor(F(fVar.f20008a, floatValue));
    }

    private void Y0(boolean z10, SVG.b0 b0Var) {
        C0229h hVar;
        SVG.m0 m0Var;
        boolean z11 = true;
        boolean e02 = e0(b0Var.f20033e, 2147483648L);
        if (z10) {
            if (e02) {
                C0229h hVar2 = this.f20196d;
                SVG.Style style = hVar2.f20232a;
                SVG.m0 m0Var2 = b0Var.f20033e.H;
                style.f19943b = m0Var2;
                if (m0Var2 == null) {
                    z11 = false;
                }
                hVar2.f20233b = z11;
            }
            if (e0(b0Var.f20033e, 4294967296L)) {
                this.f20196d.f20232a.f19945d = b0Var.f20033e.I;
            }
            if (e0(b0Var.f20033e, 6442450944L)) {
                hVar = this.f20196d;
                m0Var = hVar.f20232a.f19943b;
            } else {
                return;
            }
        } else {
            if (e02) {
                C0229h hVar3 = this.f20196d;
                SVG.Style style2 = hVar3.f20232a;
                SVG.m0 m0Var3 = b0Var.f20033e.H;
                style2.f19946e = m0Var3;
                if (m0Var3 == null) {
                    z11 = false;
                }
                hVar3.f20234c = z11;
            }
            if (e0(b0Var.f20033e, 4294967296L)) {
                this.f20196d.f20232a.f19947f = b0Var.f20033e.I;
            }
            if (e0(b0Var.f20033e, 6442450944L)) {
                hVar = this.f20196d;
                m0Var = hVar.f20232a.f19946e;
            } else {
                return;
            }
        }
        X0(hVar, z10, m0Var);
    }

    private void Z0() {
        this.f20193a.restore();
        this.f20196d = this.f20197e.pop();
    }

    private void a1() {
        this.f20193a.save();
        this.f20197e.push(this.f20196d);
        this.f20196d = new C0229h(this.f20196d);
    }

    private String b1(String str, boolean z10, boolean z11) {
        String str2;
        if (this.f20196d.f20239h) {
            str2 = "[\\n\\t]";
        } else {
            str = str.replaceAll("\\n", "").replaceAll("\\t", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (z10) {
                str = str.replaceAll("^\\s+", "");
            }
            if (z11) {
                str = str.replaceAll("\\s+$", "");
            }
            str2 = "\\s{2,}";
        }
        return str.replaceAll(str2, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private Path.FillType c0() {
        SVG.Style.FillRule fillRule = this.f20196d.f20232a.f19944c;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void c1(SVG.i0 i0Var) {
        if (i0Var.f20043b != null && i0Var.f20025h != null) {
            Matrix matrix = new Matrix();
            if (this.f20199g.peek().invert(matrix)) {
                SVG.b bVar = i0Var.f20025h;
                SVG.b bVar2 = i0Var.f20025h;
                SVG.b bVar3 = i0Var.f20025h;
                float[] fArr = {bVar.f19982a, bVar.f19983b, bVar.b(), bVar2.f19983b, bVar2.b(), i0Var.f20025h.c(), bVar3.f19982a, bVar3.c()};
                matrix.preConcat(this.f20193a.getMatrix());
                matrix.mapPoints(fArr);
                float f10 = fArr[0];
                float f11 = fArr[1];
                RectF rectF = new RectF(f10, f11, f10, f11);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f12 = fArr[i10];
                    if (f12 < rectF.left) {
                        rectF.left = f12;
                    }
                    if (f12 > rectF.right) {
                        rectF.right = f12;
                    }
                    float f13 = fArr[i10 + 1];
                    if (f13 < rectF.top) {
                        rectF.top = f13;
                    }
                    if (f13 > rectF.bottom) {
                        rectF.bottom = f13;
                    }
                }
                SVG.i0 i0Var2 = (SVG.i0) this.f20198f.peek();
                SVG.b bVar4 = i0Var2.f20025h;
                if (bVar4 == null) {
                    i0Var2.f20025h = SVG.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
                } else {
                    bVar4.e(SVG.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
                }
            }
        }
    }

    private static synchronized void d0() {
        synchronized (h.class) {
            HashSet<String> hashSet = new HashSet<>();
            f20192o = hashSet;
            hashSet.add("Structure");
            f20192o.add("BasicStructure");
            f20192o.add("ConditionalProcessing");
            f20192o.add("Image");
            f20192o.add("Style");
            f20192o.add("ViewportAttribute");
            f20192o.add("Shape");
            f20192o.add("BasicText");
            f20192o.add("PaintAttribute");
            f20192o.add("BasicPaintAttribute");
            f20192o.add("OpacityAttribute");
            f20192o.add("BasicGraphicsAttribute");
            f20192o.add("Marker");
            f20192o.add("Gradient");
            f20192o.add("Pattern");
            f20192o.add("Clip");
            f20192o.add("BasicClip");
            f20192o.add("Mask");
            f20192o.add("View");
        }
    }

    private void d1(C0229h hVar, SVG.Style style) {
        Integer num;
        SVG.Style style2;
        int intValue;
        Paint.Join join;
        Paint paint;
        Paint.Cap cap;
        Paint paint2;
        if (e0(style, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)) {
            hVar.f20232a.f19955n = style.f19955n;
        }
        if (e0(style, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH)) {
            hVar.f20232a.f19954m = style.f19954m;
        }
        boolean z10 = false;
        if (e0(style, 1)) {
            hVar.f20232a.f19943b = style.f19943b;
            SVG.m0 m0Var = style.f19943b;
            hVar.f20233b = (m0Var == null || m0Var == SVG.f.f20007c) ? false : true;
        }
        if (e0(style, 4)) {
            hVar.f20232a.f19945d = style.f19945d;
        }
        if (e0(style, 6149)) {
            X0(hVar, true, hVar.f20232a.f19943b);
        }
        if (e0(style, 2)) {
            hVar.f20232a.f19944c = style.f19944c;
        }
        if (e0(style, 8)) {
            hVar.f20232a.f19946e = style.f19946e;
            SVG.m0 m0Var2 = style.f19946e;
            hVar.f20234c = (m0Var2 == null || m0Var2 == SVG.f.f20007c) ? false : true;
        }
        if (e0(style, 16)) {
            hVar.f20232a.f19947f = style.f19947f;
        }
        if (e0(style, 6168)) {
            X0(hVar, false, hVar.f20232a.f19946e);
        }
        if (e0(style, 34359738368L)) {
            hVar.f20232a.L = style.L;
        }
        if (e0(style, 32)) {
            SVG.Style style3 = hVar.f20232a;
            SVG.o oVar = style.f19948g;
            style3.f19948g = oVar;
            hVar.f20236e.setStrokeWidth(oVar.d(this));
        }
        if (e0(style, 64)) {
            hVar.f20232a.f19949h = style.f19949h;
            int i10 = a.f20202b[style.f19949h.ordinal()];
            if (i10 == 1) {
                paint2 = hVar.f20236e;
                cap = Paint.Cap.BUTT;
            } else if (i10 == 2) {
                paint2 = hVar.f20236e;
                cap = Paint.Cap.ROUND;
            } else if (i10 == 3) {
                paint2 = hVar.f20236e;
                cap = Paint.Cap.SQUARE;
            }
            paint2.setStrokeCap(cap);
        }
        if (e0(style, 128)) {
            hVar.f20232a.f19950i = style.f19950i;
            int i11 = a.f20203c[style.f19950i.ordinal()];
            if (i11 == 1) {
                paint = hVar.f20236e;
                join = Paint.Join.MITER;
            } else if (i11 == 2) {
                paint = hVar.f20236e;
                join = Paint.Join.ROUND;
            } else if (i11 == 3) {
                paint = hVar.f20236e;
                join = Paint.Join.BEVEL;
            }
            paint.setStrokeJoin(join);
        }
        if (e0(style, 256)) {
            hVar.f20232a.f19951j = style.f19951j;
            hVar.f20236e.setStrokeMiter(style.f19951j.floatValue());
        }
        if (e0(style, 512)) {
            hVar.f20232a.f19952k = style.f19952k;
        }
        if (e0(style, 1024)) {
            hVar.f20232a.f19953l = style.f19953l;
        }
        Typeface typeface = null;
        if (e0(style, 1536)) {
            SVG.o[] oVarArr = hVar.f20232a.f19952k;
            if (oVarArr != null) {
                int length = oVarArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float d10 = hVar.f20232a.f19952k[i13 % length].d(this);
                    fArr[i13] = d10;
                    f10 += d10;
                }
                if (f10 != 0.0f) {
                    float d11 = hVar.f20232a.f19953l.d(this);
                    if (d11 < 0.0f) {
                        d11 = (d11 % f10) + f10;
                    }
                    hVar.f20236e.setPathEffect(new DashPathEffect(fArr, d11));
                }
            }
            hVar.f20236e.setPathEffect((PathEffect) null);
        }
        if (e0(style, 16384)) {
            float Y = Y();
            hVar.f20232a.f19957p = style.f19957p;
            hVar.f20235d.setTextSize(style.f19957p.e(this, Y));
            hVar.f20236e.setTextSize(style.f19957p.e(this, Y));
        }
        if (e0(style, 8192)) {
            hVar.f20232a.f19956o = style.f19956o;
        }
        if (e0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
            if (style.f19958q.intValue() == -1 && hVar.f20232a.f19958q.intValue() > 100) {
                style2 = hVar.f20232a;
                intValue = style2.f19958q.intValue() - 100;
            } else if (style.f19958q.intValue() != 1 || hVar.f20232a.f19958q.intValue() >= 900) {
                style2 = hVar.f20232a;
                num = style.f19958q;
                style2.f19958q = num;
            } else {
                style2 = hVar.f20232a;
                intValue = style2.f19958q.intValue() + 100;
            }
            num = Integer.valueOf(intValue);
            style2.f19958q = num;
        }
        if (e0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
            hVar.f20232a.f19959r = style.f19959r;
        }
        if (e0(style, 106496)) {
            if (hVar.f20232a.f19956o != null && this.f20195c != null) {
                i s10 = SVG.s();
                for (String next : hVar.f20232a.f19956o) {
                    SVG.Style style4 = hVar.f20232a;
                    Typeface z11 = z(next, style4.f19958q, style4.f19959r);
                    if (z11 != null || s10 == null) {
                        typeface = z11;
                        continue;
                    } else {
                        typeface = s10.c(next, hVar.f20232a.f19958q.intValue(), String.valueOf(hVar.f20232a.f19959r));
                        continue;
                    }
                    if (typeface != null) {
                        break;
                    }
                }
            }
            if (typeface == null) {
                SVG.Style style5 = hVar.f20232a;
                typeface = z(f20191n, style5.f19958q, style5.f19959r);
            }
            hVar.f20235d.setTypeface(typeface);
            hVar.f20236e.setTypeface(typeface);
        }
        if (e0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_URI)) {
            hVar.f20232a.f19960s = style.f19960s;
            Paint paint3 = hVar.f20235d;
            SVG.Style.TextDecoration textDecoration = style.f19960s;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.LineThrough;
            paint3.setStrikeThruText(textDecoration == textDecoration2);
            Paint paint4 = hVar.f20235d;
            SVG.Style.TextDecoration textDecoration3 = style.f19960s;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.Underline;
            paint4.setUnderlineText(textDecoration3 == textDecoration4);
            hVar.f20236e.setStrikeThruText(style.f19960s == textDecoration2);
            Paint paint5 = hVar.f20236e;
            if (style.f19960s == textDecoration4) {
                z10 = true;
            }
            paint5.setUnderlineText(z10);
        }
        if (e0(style, 68719476736L)) {
            hVar.f20232a.f19961t = style.f19961t;
        }
        if (e0(style, PlaybackStateCompat.ACTION_SET_REPEAT_MODE)) {
            hVar.f20232a.f19962u = style.f19962u;
        }
        if (e0(style, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED)) {
            hVar.f20232a.f19963v = style.f19963v;
        }
        if (e0(style, 2097152)) {
            hVar.f20232a.f19965x = style.f19965x;
        }
        if (e0(style, 4194304)) {
            hVar.f20232a.f19966y = style.f19966y;
        }
        if (e0(style, 8388608)) {
            hVar.f20232a.f19967z = style.f19967z;
        }
        if (e0(style, 16777216)) {
            hVar.f20232a.A = style.A;
        }
        if (e0(style, 33554432)) {
            hVar.f20232a.B = style.B;
        }
        if (e0(style, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
            hVar.f20232a.f19964w = style.f19964w;
        }
        if (e0(style, 268435456)) {
            hVar.f20232a.E = style.E;
        }
        if (e0(style, 536870912)) {
            hVar.f20232a.F = style.F;
        }
        if (e0(style, 1073741824)) {
            hVar.f20232a.G = style.G;
        }
        if (e0(style, 67108864)) {
            hVar.f20232a.C = style.C;
        }
        if (e0(style, 134217728)) {
            hVar.f20232a.D = style.D;
        }
        if (e0(style, 8589934592L)) {
            hVar.f20232a.J = style.J;
        }
        if (e0(style, 17179869184L)) {
            hVar.f20232a.K = style.K;
        }
        if (e0(style, 137438953472L)) {
            hVar.f20232a.M = style.M;
        }
    }

    private boolean e0(SVG.Style style, long j10) {
        return (style.f19942a & j10) != 0;
    }

    private void e1(C0229h hVar, SVG.j0 j0Var) {
        hVar.f20232a.b(j0Var.f20043b == null);
        SVG.Style style = j0Var.f20033e;
        if (style != null) {
            d1(hVar, style);
        }
        if (this.f20195c.C()) {
            for (CSSParser.l next : this.f20195c.e()) {
                if (CSSParser.l(this.f20200h, next.f19894a, j0Var)) {
                    d1(hVar, next.f19895b);
                }
            }
        }
        SVG.Style style2 = j0Var.f20034f;
        if (style2 != null) {
            d1(hVar, style2);
        }
    }

    private void f0(boolean z10, SVG.b bVar, SVG.k0 k0Var) {
        float f10;
        float f11;
        float f12;
        float f13;
        SVG.b bVar2 = bVar;
        SVG.k0 k0Var2 = k0Var;
        String str = k0Var2.f20030l;
        if (str != null) {
            P(k0Var2, str);
        }
        Boolean bool = k0Var2.f20027i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0229h hVar = this.f20196d;
        Paint paint = z10 ? hVar.f20235d : hVar.f20236e;
        if (z11) {
            SVG.b a02 = a0();
            SVG.o oVar = k0Var2.f20037m;
            float f14 = oVar != null ? oVar.f(this) : 0.0f;
            SVG.o oVar2 = k0Var2.f20038n;
            float g10 = oVar2 != null ? oVar2.g(this) : 0.0f;
            SVG.o oVar3 = k0Var2.f20039o;
            float f15 = oVar3 != null ? oVar3.f(this) : a02.f19984c;
            SVG.o oVar4 = k0Var2.f20040p;
            f11 = f15;
            f13 = f14;
            f12 = g10;
            f10 = oVar4 != null ? oVar4.g(this) : 0.0f;
        } else {
            SVG.o oVar5 = k0Var2.f20037m;
            float e10 = oVar5 != null ? oVar5.e(this, 1.0f) : 0.0f;
            SVG.o oVar6 = k0Var2.f20038n;
            float e11 = oVar6 != null ? oVar6.e(this, 1.0f) : 0.0f;
            SVG.o oVar7 = k0Var2.f20039o;
            float e12 = oVar7 != null ? oVar7.e(this, 1.0f) : 1.0f;
            SVG.o oVar8 = k0Var2.f20040p;
            f13 = e10;
            f10 = oVar8 != null ? oVar8.e(this, 1.0f) : 0.0f;
            f12 = e11;
            f11 = e12;
        }
        a1();
        this.f20196d = U(k0Var2);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar2.f19982a, bVar2.f19983b);
            matrix.preScale(bVar2.f19984c, bVar2.f19985d);
        }
        Matrix matrix2 = k0Var2.f20028j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = k0Var2.f20026h.size();
        if (size == 0) {
            Z0();
            C0229h hVar2 = this.f20196d;
            if (z10) {
                hVar2.f20233b = false;
            } else {
                hVar2.f20234c = false;
            }
        } else {
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator<SVG.l0> it2 = k0Var2.f20026h.iterator();
            float f16 = -1.0f;
            while (it2.hasNext()) {
                SVG.c0 c0Var = (SVG.c0) it2.next();
                Float f17 = c0Var.f19995h;
                float floatValue = f17 != null ? f17.floatValue() : 0.0f;
                if (i10 == 0 || floatValue >= f16) {
                    fArr[i10] = floatValue;
                    f16 = floatValue;
                } else {
                    fArr[i10] = f16;
                }
                a1();
                e1(this.f20196d, c0Var);
                SVG.Style style = this.f20196d.f20232a;
                SVG.f fVar = (SVG.f) style.C;
                if (fVar == null) {
                    fVar = SVG.f.f20006b;
                }
                iArr[i10] = F(fVar.f20008a, style.D.floatValue());
                i10++;
                Z0();
            }
            if ((f13 == f11 && f12 == f10) || size == 1) {
                Z0();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG.GradientSpread gradientSpread = k0Var2.f20029k;
            if (gradientSpread != null) {
                if (gradientSpread == SVG.GradientSpread.reflect) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (gradientSpread == SVG.GradientSpread.repeat) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Z0();
            LinearGradient linearGradient = new LinearGradient(f13, f12, f11, f10, iArr, fArr, tileMode);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            paint.setAlpha(C(this.f20196d.f20232a.f19945d.floatValue()));
        }
    }

    private void f1() {
        SVG.f fVar;
        SVG.Style style = this.f20196d.f20232a;
        SVG.m0 m0Var = style.J;
        if (m0Var instanceof SVG.f) {
            fVar = (SVG.f) m0Var;
        } else if (m0Var instanceof SVG.g) {
            fVar = style.f19955n;
        } else {
            return;
        }
        int i10 = fVar.f20008a;
        Float f10 = style.K;
        if (f10 != null) {
            i10 = F(i10, f10.floatValue());
        }
        this.f20193a.drawColor(i10);
    }

    private Path g0(SVG.d dVar) {
        SVG.d dVar2 = dVar;
        SVG.o oVar = dVar2.f19997o;
        float f10 = 0.0f;
        float f11 = oVar != null ? oVar.f(this) : 0.0f;
        SVG.o oVar2 = dVar2.f19998p;
        if (oVar2 != null) {
            f10 = oVar2.g(this);
        }
        float d10 = dVar2.f19999q.d(this);
        float f12 = f11 - d10;
        float f13 = f10 - d10;
        float f14 = f11 + d10;
        float f15 = f10 + d10;
        if (dVar2.f20025h == null) {
            float f16 = 2.0f * d10;
            dVar2.f20025h = new SVG.b(f12, f13, f16, f16);
        }
        float f17 = f20187j * d10;
        Path path = new Path();
        path.moveTo(f11, f13);
        float f18 = f11 + f17;
        float f19 = f10 - f17;
        Path path2 = path;
        path2.cubicTo(f18, f13, f14, f19, f14, f10);
        float f20 = f10 + f17;
        path2.cubicTo(f14, f20, f18, f15, f11, f15);
        float f21 = f11 - f17;
        path2.cubicTo(f21, f15, f12, f20, f12, f10);
        path2.cubicTo(f12, f19, f21, f13, f11, f13);
        path.close();
        return path;
    }

    /* access modifiers changed from: private */
    public boolean g1() {
        Boolean bool = this.f20196d.f20232a.B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void h(SVG.k kVar, Path path, Matrix matrix) {
        Path path2;
        e1(this.f20196d, kVar);
        if (I() && g1()) {
            Matrix matrix2 = kVar.f20036n;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            if (kVar instanceof SVG.a0) {
                path2 = k0((SVG.a0) kVar);
            } else if (kVar instanceof SVG.d) {
                path2 = g0((SVG.d) kVar);
            } else if (kVar instanceof SVG.i) {
                path2 = h0((SVG.i) kVar);
            } else if (kVar instanceof SVG.y) {
                path2 = j0((SVG.y) kVar);
            } else {
                return;
            }
            u(kVar);
            path.setFillType(X());
            path.addPath(path2, matrix);
        }
    }

    private Path h0(SVG.i iVar) {
        SVG.i iVar2 = iVar;
        SVG.o oVar = iVar2.f20021o;
        float f10 = 0.0f;
        float f11 = oVar != null ? oVar.f(this) : 0.0f;
        SVG.o oVar2 = iVar2.f20022p;
        if (oVar2 != null) {
            f10 = oVar2.g(this);
        }
        float f12 = iVar2.f20023q.f(this);
        float g10 = iVar2.f20024r.g(this);
        float f13 = f11 - f12;
        float f14 = f10 - g10;
        float f15 = f11 + f12;
        float f16 = f10 + g10;
        if (iVar2.f20025h == null) {
            iVar2.f20025h = new SVG.b(f13, f14, f12 * 2.0f, 2.0f * g10);
        }
        float f17 = f12 * f20187j;
        float f18 = f20187j * g10;
        Path path = new Path();
        path.moveTo(f11, f14);
        float f19 = f11 + f17;
        float f20 = f10 - f18;
        Path path2 = path;
        path.cubicTo(f19, f14, f15, f20, f15, f10);
        float f21 = f18 + f10;
        Path path3 = path2;
        path3.cubicTo(f15, f21, f19, f16, f11, f16);
        float f22 = f11 - f17;
        path3.cubicTo(f22, f16, f13, f21, f13, f10);
        path3.cubicTo(f13, f20, f22, f14, f11, f14);
        path2.close();
        return path2;
    }

    /* access modifiers changed from: private */
    public static void h1(String str, Object... objArr) {
        Log.w(f20186i, String.format(str, objArr));
    }

    private void i(SVG.u uVar, Path path, Matrix matrix) {
        e1(this.f20196d, uVar);
        if (I() && g1()) {
            Matrix matrix2 = uVar.f20036n;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            Path f10 = new d(uVar.f20080o).f();
            if (uVar.f20025h == null) {
                uVar.f20025h = r(f10);
            }
            u(uVar);
            path.setFillType(X());
            path.addPath(f10, matrix);
        }
    }

    private Path i0(SVG.p pVar) {
        SVG.o oVar = pVar.f20058o;
        float f10 = 0.0f;
        float f11 = oVar == null ? 0.0f : oVar.f(this);
        SVG.o oVar2 = pVar.f20059p;
        float g10 = oVar2 == null ? 0.0f : oVar2.g(this);
        SVG.o oVar3 = pVar.f20060q;
        float f12 = oVar3 == null ? 0.0f : oVar3.f(this);
        SVG.o oVar4 = pVar.f20061r;
        if (oVar4 != null) {
            f10 = oVar4.g(this);
        }
        if (pVar.f20025h == null) {
            pVar.f20025h = new SVG.b(Math.min(f11, f12), Math.min(g10, f10), Math.abs(f12 - f11), Math.abs(f10 - g10));
        }
        Path path = new Path();
        path.moveTo(f11, g10);
        path.lineTo(f12, f10);
        return path;
    }

    private void j(SVG.l0 l0Var, boolean z10, Path path, Matrix matrix) {
        if (I()) {
            E();
            if (l0Var instanceof SVG.b1) {
                if (z10) {
                    l((SVG.b1) l0Var, path, matrix);
                } else {
                    N("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
            } else if (l0Var instanceof SVG.u) {
                i((SVG.u) l0Var, path, matrix);
            } else if (l0Var instanceof SVG.u0) {
                k((SVG.u0) l0Var, path, matrix);
            } else if (l0Var instanceof SVG.k) {
                h((SVG.k) l0Var, path, matrix);
            } else {
                N("Invalid %s element found in clipPath definition", l0Var.toString());
            }
            D();
        }
    }

    private Path j0(SVG.y yVar) {
        Path path = new Path();
        float[] fArr = yVar.f20104o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = yVar.f20104o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (yVar instanceof SVG.z) {
            path.close();
        }
        if (yVar.f20025h == null) {
            yVar.f20025h = r(path);
        }
        return path;
    }

    private void k(SVG.u0 u0Var, Path path, Matrix matrix) {
        e1(this.f20196d, u0Var);
        if (I()) {
            Matrix matrix2 = u0Var.f20082s;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            List<SVG.o> list = u0Var.f20105o;
            float f10 = 0.0f;
            float f11 = (list == null || list.size() == 0) ? 0.0f : u0Var.f20105o.get(0).f(this);
            List<SVG.o> list2 = u0Var.f20106p;
            float g10 = (list2 == null || list2.size() == 0) ? 0.0f : u0Var.f20106p.get(0).g(this);
            List<SVG.o> list3 = u0Var.f20107q;
            float f12 = (list3 == null || list3.size() == 0) ? 0.0f : u0Var.f20107q.get(0).f(this);
            List<SVG.o> list4 = u0Var.f20108r;
            if (!(list4 == null || list4.size() == 0)) {
                f10 = u0Var.f20108r.get(0).g(this);
            }
            if (this.f20196d.f20232a.f19962u != SVG.Style.TextAnchor.Start) {
                float s10 = s(u0Var);
                if (this.f20196d.f20232a.f19962u == SVG.Style.TextAnchor.Middle) {
                    s10 /= 2.0f;
                }
                f11 -= s10;
            }
            if (u0Var.f20025h == null) {
                i iVar = new i(f11, g10);
                M(u0Var, iVar);
                RectF rectF = iVar.f20243d;
                u0Var.f20025h = new SVG.b(rectF.left, rectF.top, rectF.width(), iVar.f20243d.height());
            }
            u(u0Var);
            Path path2 = new Path();
            M(u0Var, new g(f11 + f12, g10 + f10, path2));
            path.setFillType(X());
            path.addPath(path2, matrix);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Path k0(com.caverock.androidsvg.SVG.a0 r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            com.caverock.androidsvg.SVG$o r2 = r1.f19978s
            r3 = 0
            if (r2 != 0) goto L_0x000f
            com.caverock.androidsvg.SVG$o r4 = r1.f19979t
            if (r4 != 0) goto L_0x000f
            r2 = r3
            goto L_0x0017
        L_0x000f:
            if (r2 != 0) goto L_0x0019
            com.caverock.androidsvg.SVG$o r2 = r1.f19979t
            float r2 = r2.g(r0)
        L_0x0017:
            r4 = r2
            goto L_0x0028
        L_0x0019:
            com.caverock.androidsvg.SVG$o r4 = r1.f19979t
            float r2 = r2.f(r0)
            if (r4 != 0) goto L_0x0022
            goto L_0x0017
        L_0x0022:
            com.caverock.androidsvg.SVG$o r4 = r1.f19979t
            float r4 = r4.g(r0)
        L_0x0028:
            com.caverock.androidsvg.SVG$o r5 = r1.f19976q
            float r5 = r5.f(r0)
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r2 = java.lang.Math.min(r2, r5)
            com.caverock.androidsvg.SVG$o r5 = r1.f19977r
            float r5 = r5.g(r0)
            float r5 = r5 / r6
            float r4 = java.lang.Math.min(r4, r5)
            com.caverock.androidsvg.SVG$o r5 = r1.f19974o
            if (r5 == 0) goto L_0x0049
            float r5 = r5.f(r0)
            goto L_0x004a
        L_0x0049:
            r5 = r3
        L_0x004a:
            com.caverock.androidsvg.SVG$o r6 = r1.f19975p
            if (r6 == 0) goto L_0x0054
            float r6 = r6.g(r0)
            r13 = r6
            goto L_0x0055
        L_0x0054:
            r13 = r3
        L_0x0055:
            com.caverock.androidsvg.SVG$o r6 = r1.f19976q
            float r6 = r6.f(r0)
            com.caverock.androidsvg.SVG$o r7 = r1.f19977r
            float r7 = r7.g(r0)
            com.caverock.androidsvg.SVG$b r8 = r1.f20025h
            if (r8 != 0) goto L_0x006c
            com.caverock.androidsvg.SVG$b r8 = new com.caverock.androidsvg.SVG$b
            r8.<init>(r5, r13, r6, r7)
            r1.f20025h = r8
        L_0x006c:
            float r15 = r5 + r6
            float r1 = r13 + r7
            android.graphics.Path r14 = new android.graphics.Path
            r14.<init>()
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 == 0) goto L_0x00d6
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x007f
            goto L_0x00d6
        L_0x007f:
            r3 = 1057841801(0x3f0d6289, float:0.5522848)
            float r16 = r2 * r3
            float r3 = r3 * r4
            float r12 = r13 + r4
            r14.moveTo(r5, r12)
            float r17 = r12 - r3
            float r11 = r5 + r2
            float r21 = r11 - r16
            r6 = r14
            r7 = r5
            r8 = r17
            r9 = r21
            r10 = r13
            r24 = r11
            r22 = r12
            r12 = r13
            r6.cubicTo(r7, r8, r9, r10, r11, r12)
            float r2 = r15 - r2
            r14.lineTo(r2, r13)
            float r6 = r2 + r16
            r7 = r14
            r8 = r6
            r9 = r13
            r10 = r15
            r11 = r17
            r12 = r15
            r13 = r22
            r7.cubicTo(r8, r9, r10, r11, r12, r13)
            float r12 = r1 - r4
            r14.lineTo(r15, r12)
            float r10 = r12 + r3
            r3 = r14
            r16 = r10
            r17 = r6
            r18 = r1
            r19 = r2
            r20 = r1
            r14.cubicTo(r15, r16, r17, r18, r19, r20)
            r2 = r24
            r3.lineTo(r2, r1)
            r6 = r3
            r7 = r21
            r8 = r1
            r9 = r5
            r11 = r5
            r6.cubicTo(r7, r8, r9, r10, r11, r12)
            goto L_0x00e3
        L_0x00d6:
            r3 = r14
            r3.moveTo(r5, r13)
            r3.lineTo(r15, r13)
            r3.lineTo(r15, r1)
            r3.lineTo(r5, r1)
        L_0x00e3:
            r3.lineTo(r5, r13)
            r3.close()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.k0(com.caverock.androidsvg.SVG$a0):android.graphics.Path");
    }

    private void l(SVG.b1 b1Var, Path path, Matrix matrix) {
        e1(this.f20196d, b1Var);
        if (I() && g1()) {
            Matrix matrix2 = b1Var.f20041o;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            SVG.l0 P = b1Var.f20042a.P(b1Var.f19986p);
            if (P == null) {
                N("Use reference '%s' not found", b1Var.f19986p);
                return;
            }
            u(b1Var);
            j(P, false, path, matrix);
        }
    }

    private Path l0(SVG.u0 u0Var) {
        List<SVG.o> list = u0Var.f20105o;
        float f10 = 0.0f;
        float f11 = (list == null || list.size() == 0) ? 0.0f : u0Var.f20105o.get(0).f(this);
        List<SVG.o> list2 = u0Var.f20106p;
        float g10 = (list2 == null || list2.size() == 0) ? 0.0f : u0Var.f20106p.get(0).g(this);
        List<SVG.o> list3 = u0Var.f20107q;
        float f12 = (list3 == null || list3.size() == 0) ? 0.0f : u0Var.f20107q.get(0).f(this);
        List<SVG.o> list4 = u0Var.f20108r;
        if (!(list4 == null || list4.size() == 0)) {
            f10 = u0Var.f20108r.get(0).g(this);
        }
        if (this.f20196d.f20232a.f19962u != SVG.Style.TextAnchor.Start) {
            float s10 = s(u0Var);
            if (this.f20196d.f20232a.f19962u == SVG.Style.TextAnchor.Middle) {
                s10 /= 2.0f;
            }
            f11 -= s10;
        }
        if (u0Var.f20025h == null) {
            i iVar = new i(f11, g10);
            M(u0Var, iVar);
            RectF rectF = iVar.f20243d;
            u0Var.f20025h = new SVG.b(rectF.left, rectF.top, rectF.width(), iVar.f20243d.height());
        }
        Path path = new Path();
        M(u0Var, new g(f11 + f12, g10 + f10, path));
        return path;
    }

    /* access modifiers changed from: private */
    public static void m(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, SVG.w wVar) {
        float f17;
        SVG.w wVar2;
        float f18 = f14;
        boolean z12 = z11;
        float f19 = f15;
        float f20 = f16;
        if (f10 != f19 || f11 != f20) {
            if (f12 == 0.0f) {
                f17 = f19;
                wVar2 = wVar;
            } else if (f13 == 0.0f) {
                wVar2 = wVar;
                f17 = f19;
            } else {
                float abs = Math.abs(f12);
                float abs2 = Math.abs(f13);
                double radians = Math.toRadians(((double) f18) % 360.0d);
                double cos = Math.cos(radians);
                double sin = Math.sin(radians);
                double d10 = ((double) (f10 - f19)) / 2.0d;
                double d11 = ((double) (f11 - f20)) / 2.0d;
                double d12 = (cos * d10) + (sin * d11);
                double d13 = ((-sin) * d10) + (d11 * cos);
                double d14 = (double) (abs * abs);
                double d15 = (double) (abs2 * abs2);
                double d16 = d12 * d12;
                double d17 = d13 * d13;
                double d18 = (d16 / d14) + (d17 / d15);
                if (d18 > 0.99999d) {
                    double sqrt = Math.sqrt(d18) * 1.00001d;
                    abs = (float) (((double) abs) * sqrt);
                    abs2 = (float) (sqrt * ((double) abs2));
                    d14 = (double) (abs * abs);
                    d15 = (double) (abs2 * abs2);
                }
                double d19 = -1.0d;
                double d20 = z10 == z12 ? -1.0d : 1.0d;
                double d21 = d14 * d15;
                double d22 = d14 * d17;
                double d23 = d15 * d16;
                double d24 = ((d21 - d22) - d23) / (d22 + d23);
                if (d24 < 0.0d) {
                    d24 = 0.0d;
                }
                double sqrt2 = d20 * Math.sqrt(d24);
                double d25 = (double) abs;
                double d26 = (double) abs2;
                double d27 = ((d25 * d13) / d26) * sqrt2;
                float f21 = abs2;
                double d28 = sqrt2 * (-((d26 * d12) / d25));
                float f22 = abs;
                double d29 = (((double) (f10 + f15)) / 2.0d) + ((cos * d27) - (sin * d28));
                double d30 = (((double) (f11 + f16)) / 2.0d) + (sin * d27) + (cos * d28);
                double d31 = (d12 - d27) / d25;
                double d32 = (d13 - d28) / d26;
                double d33 = ((-d12) - d27) / d25;
                double d34 = ((-d13) - d28) / d26;
                double d35 = (d31 * d31) + (d32 * d32);
                double acos = (d32 < 0.0d ? -1.0d : 1.0d) * Math.acos(d31 / Math.sqrt(d35));
                double sqrt3 = Math.sqrt(d35 * ((d33 * d33) + (d34 * d34)));
                double d36 = (d31 * d33) + (d32 * d34);
                if ((d31 * d34) - (d32 * d33) >= 0.0d) {
                    d19 = 1.0d;
                }
                double B = d19 * B(d36 / sqrt3);
                if (!z11 && B > 0.0d) {
                    B -= 6.283185307179586d;
                } else if (z11 && B < 0.0d) {
                    B += 6.283185307179586d;
                }
                float[] n10 = n(acos % 6.283185307179586d, B % 6.283185307179586d);
                Matrix matrix = new Matrix();
                matrix.postScale(f22, f21);
                matrix.postRotate(f14);
                matrix.postTranslate((float) d29, (float) d30);
                matrix.mapPoints(n10);
                n10[n10.length - 2] = f15;
                n10[n10.length - 1] = f16;
                for (int i10 = 0; i10 < n10.length; i10 += 6) {
                    wVar.c(n10[i10], n10[i10 + 1], n10[i10 + 2], n10[i10 + 3], n10[i10 + 4], n10[i10 + 5]);
                }
                return;
            }
            wVar2.e(f17, f20);
        }
    }

    private void m0(boolean z10, SVG.b bVar, SVG.o0 o0Var) {
        float f10;
        float f11;
        float f12;
        SVG.b bVar2 = bVar;
        SVG.o0 o0Var2 = o0Var;
        String str = o0Var2.f20030l;
        if (str != null) {
            P(o0Var2, str);
        }
        Boolean bool = o0Var2.f20027i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0229h hVar = this.f20196d;
        Paint paint = z10 ? hVar.f20235d : hVar.f20236e;
        if (z11) {
            SVG.o oVar = new SVG.o(50.0f, SVG.Unit.percent);
            SVG.o oVar2 = o0Var2.f20053m;
            float f13 = oVar2 != null ? oVar2.f(this) : oVar.f(this);
            SVG.o oVar3 = o0Var2.f20054n;
            float g10 = oVar3 != null ? oVar3.g(this) : oVar.g(this);
            SVG.o oVar4 = o0Var2.f20055o;
            f10 = oVar4 != null ? oVar4.d(this) : oVar.d(this);
            f12 = f13;
            f11 = g10;
        } else {
            SVG.o oVar5 = o0Var2.f20053m;
            float e10 = oVar5 != null ? oVar5.e(this, 1.0f) : 0.5f;
            SVG.o oVar6 = o0Var2.f20054n;
            float e11 = oVar6 != null ? oVar6.e(this, 1.0f) : 0.5f;
            SVG.o oVar7 = o0Var2.f20055o;
            f12 = e10;
            f10 = oVar7 != null ? oVar7.e(this, 1.0f) : 0.5f;
            f11 = e11;
        }
        a1();
        this.f20196d = U(o0Var2);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar2.f19982a, bVar2.f19983b);
            matrix.preScale(bVar2.f19984c, bVar2.f19985d);
        }
        Matrix matrix2 = o0Var2.f20028j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = o0Var2.f20026h.size();
        if (size == 0) {
            Z0();
            C0229h hVar2 = this.f20196d;
            if (z10) {
                hVar2.f20233b = false;
            } else {
                hVar2.f20234c = false;
            }
        } else {
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator<SVG.l0> it2 = o0Var2.f20026h.iterator();
            float f14 = -1.0f;
            while (true) {
                float f15 = 0.0f;
                if (!it2.hasNext()) {
                    break;
                }
                SVG.c0 c0Var = (SVG.c0) it2.next();
                Float f16 = c0Var.f19995h;
                if (f16 != null) {
                    f15 = f16.floatValue();
                }
                if (i10 == 0 || f15 >= f14) {
                    fArr[i10] = f15;
                    f14 = f15;
                } else {
                    fArr[i10] = f14;
                }
                a1();
                e1(this.f20196d, c0Var);
                SVG.Style style = this.f20196d.f20232a;
                SVG.f fVar = (SVG.f) style.C;
                if (fVar == null) {
                    fVar = SVG.f.f20006b;
                }
                iArr[i10] = F(fVar.f20008a, style.D.floatValue());
                i10++;
                Z0();
            }
            if (f10 == 0.0f || size == 1) {
                Z0();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG.GradientSpread gradientSpread = o0Var2.f20029k;
            if (gradientSpread != null) {
                if (gradientSpread == SVG.GradientSpread.reflect) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (gradientSpread == SVG.GradientSpread.repeat) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Z0();
            RadialGradient radialGradient = new RadialGradient(f12, f11, f10, iArr, fArr, tileMode);
            radialGradient.setLocalMatrix(matrix);
            paint.setShader(radialGradient);
            paint.setAlpha(C(this.f20196d.f20232a.f19945d.floatValue()));
        }
    }

    private static float[] n(double d10, double d11) {
        int ceil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) ceil);
        double d13 = d12 / 2.0d;
        double sin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[(ceil * 6)];
        int i10 = 0;
        for (int i11 = 0; i11 < ceil; i11++) {
            double d14 = d10 + (((double) i11) * d12);
            double cos = Math.cos(d14);
            double sin2 = Math.sin(d14);
            int i12 = i10 + 1;
            fArr[i10] = (float) (cos - (sin * sin2));
            int i13 = i12 + 1;
            fArr[i12] = (float) (sin2 + (cos * sin));
            d12 = d12;
            double d15 = d14 + d12;
            double cos2 = Math.cos(d15);
            double sin3 = Math.sin(d15);
            int i14 = i13 + 1;
            fArr[i13] = (float) ((sin * sin3) + cos2);
            int i15 = i14 + 1;
            fArr[i14] = (float) (sin3 - (sin * cos2));
            int i16 = i15 + 1;
            fArr[i15] = (float) cos2;
            i10 = i16 + 1;
            fArr[i16] = (float) sin3;
        }
        return fArr;
    }

    private SVG.b n0(SVG.o oVar, SVG.o oVar2, SVG.o oVar3, SVG.o oVar4) {
        float f10 = 0.0f;
        float f11 = oVar != null ? oVar.f(this) : 0.0f;
        if (oVar2 != null) {
            f10 = oVar2.g(this);
        }
        SVG.b a02 = a0();
        return new SVG.b(f11, f10, oVar3 != null ? oVar3.f(this) : a02.f19984c, oVar4 != null ? oVar4.g(this) : a02.f19985d);
    }

    @TargetApi(19)
    private Path o(SVG.i0 i0Var, SVG.b bVar) {
        Path o02;
        SVG.l0 P = i0Var.f20042a.P(this.f20196d.f20232a.E);
        boolean z10 = false;
        if (P == null) {
            N("ClipPath reference '%s' not found", this.f20196d.f20232a.E);
            return null;
        }
        SVG.e eVar = (SVG.e) P;
        this.f20197e.push(this.f20196d);
        this.f20196d = U(eVar);
        Boolean bool = eVar.f20005p;
        if (bool == null || bool.booleanValue()) {
            z10 = true;
        }
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(bVar.f19982a, bVar.f19983b);
            matrix.preScale(bVar.f19984c, bVar.f19985d);
        }
        Matrix matrix2 = eVar.f20041o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (SVG.l0 next : eVar.f20009i) {
            if ((next instanceof SVG.i0) && (o02 = o0((SVG.i0) next, true)) != null) {
                path.op(o02, Path.Op.UNION);
            }
        }
        if (this.f20196d.f20232a.E != null) {
            if (eVar.f20025h == null) {
                eVar.f20025h = r(path);
            }
            Path o10 = o(eVar, eVar.f20025h);
            if (o10 != null) {
                path.op(o10, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f20196d = this.f20197e.pop();
        return path;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e3, code lost:
        if (r7 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00f6, code lost:
        if (r7 != null) goto L_0x00f8;
     */
    @android.annotation.TargetApi(19)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Path o0(com.caverock.androidsvg.SVG.i0 r6, boolean r7) {
        /*
            r5 = this;
            java.util.Stack<com.caverock.androidsvg.h$h> r0 = r5.f20197e
            com.caverock.androidsvg.h$h r1 = r5.f20196d
            r0.push(r1)
            com.caverock.androidsvg.h$h r0 = new com.caverock.androidsvg.h$h
            com.caverock.androidsvg.h$h r1 = r5.f20196d
            r0.<init>(r1)
            r5.f20196d = r0
            r5.e1(r0, r6)
            boolean r0 = r5.I()
            r1 = 0
            if (r0 == 0) goto L_0x0130
            boolean r0 = r5.g1()
            if (r0 != 0) goto L_0x0022
            goto L_0x0130
        L_0x0022:
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.b1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x007f
            if (r7 != 0) goto L_0x0031
            java.lang.String r7 = "<use> elements inside a <clipPath> cannot reference another <use>"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            N(r7, r0)
        L_0x0031:
            r7 = r6
            com.caverock.androidsvg.SVG$b1 r7 = (com.caverock.androidsvg.SVG.b1) r7
            com.caverock.androidsvg.SVG r0 = r6.f20042a
            java.lang.String r4 = r7.f19986p
            com.caverock.androidsvg.SVG$l0 r0 = r0.P(r4)
            if (r0 != 0) goto L_0x0054
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r7 = r7.f19986p
            r6[r3] = r7
            java.lang.String r7 = "Use reference '%s' not found"
            N(r7, r6)
            java.util.Stack<com.caverock.androidsvg.h$h> r6 = r5.f20197e
            java.lang.Object r6 = r6.pop()
            com.caverock.androidsvg.h$h r6 = (com.caverock.androidsvg.h.C0229h) r6
            r5.f20196d = r6
            return r1
        L_0x0054:
            boolean r2 = r0 instanceof com.caverock.androidsvg.SVG.i0
            if (r2 != 0) goto L_0x0063
            java.util.Stack<com.caverock.androidsvg.h$h> r6 = r5.f20197e
            java.lang.Object r6 = r6.pop()
            com.caverock.androidsvg.h$h r6 = (com.caverock.androidsvg.h.C0229h) r6
            r5.f20196d = r6
            return r1
        L_0x0063:
            com.caverock.androidsvg.SVG$i0 r0 = (com.caverock.androidsvg.SVG.i0) r0
            android.graphics.Path r0 = r5.o0(r0, r3)
            if (r0 != 0) goto L_0x006c
            return r1
        L_0x006c:
            com.caverock.androidsvg.SVG$b r1 = r7.f20025h
            if (r1 != 0) goto L_0x0076
            com.caverock.androidsvg.SVG$b r1 = r5.r(r0)
            r7.f20025h = r1
        L_0x0076:
            android.graphics.Matrix r7 = r7.f20041o
            if (r7 == 0) goto L_0x0102
            r0.transform(r7)
            goto L_0x0102
        L_0x007f:
            boolean r7 = r6 instanceof com.caverock.androidsvg.SVG.k
            if (r7 == 0) goto L_0x00e6
            r7 = r6
            com.caverock.androidsvg.SVG$k r7 = (com.caverock.androidsvg.SVG.k) r7
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.u
            if (r0 == 0) goto L_0x00a3
            r0 = r6
            com.caverock.androidsvg.SVG$u r0 = (com.caverock.androidsvg.SVG.u) r0
            com.caverock.androidsvg.h$d r2 = new com.caverock.androidsvg.h$d
            com.caverock.androidsvg.SVG$v r0 = r0.f20080o
            r2.<init>(r0)
            android.graphics.Path r0 = r2.f()
            com.caverock.androidsvg.SVG$b r2 = r6.f20025h
            if (r2 != 0) goto L_0x00d4
            com.caverock.androidsvg.SVG$b r2 = r5.r(r0)
            r6.f20025h = r2
            goto L_0x00d4
        L_0x00a3:
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.a0
            if (r0 == 0) goto L_0x00af
            r0 = r6
            com.caverock.androidsvg.SVG$a0 r0 = (com.caverock.androidsvg.SVG.a0) r0
            android.graphics.Path r0 = r5.k0(r0)
            goto L_0x00d4
        L_0x00af:
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.d
            if (r0 == 0) goto L_0x00bb
            r0 = r6
            com.caverock.androidsvg.SVG$d r0 = (com.caverock.androidsvg.SVG.d) r0
            android.graphics.Path r0 = r5.g0(r0)
            goto L_0x00d4
        L_0x00bb:
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.i
            if (r0 == 0) goto L_0x00c7
            r0 = r6
            com.caverock.androidsvg.SVG$i r0 = (com.caverock.androidsvg.SVG.i) r0
            android.graphics.Path r0 = r5.h0(r0)
            goto L_0x00d4
        L_0x00c7:
            boolean r0 = r6 instanceof com.caverock.androidsvg.SVG.y
            if (r0 == 0) goto L_0x00d3
            r0 = r6
            com.caverock.androidsvg.SVG$y r0 = (com.caverock.androidsvg.SVG.y) r0
            android.graphics.Path r0 = r5.j0(r0)
            goto L_0x00d4
        L_0x00d3:
            r0 = r1
        L_0x00d4:
            if (r0 != 0) goto L_0x00d7
            return r1
        L_0x00d7:
            com.caverock.androidsvg.SVG$b r1 = r7.f20025h
            if (r1 != 0) goto L_0x00e1
            com.caverock.androidsvg.SVG$b r1 = r5.r(r0)
            r7.f20025h = r1
        L_0x00e1:
            android.graphics.Matrix r7 = r7.f20036n
            if (r7 == 0) goto L_0x00fb
            goto L_0x00f8
        L_0x00e6:
            boolean r7 = r6 instanceof com.caverock.androidsvg.SVG.u0
            if (r7 == 0) goto L_0x0122
            r7 = r6
            com.caverock.androidsvg.SVG$u0 r7 = (com.caverock.androidsvg.SVG.u0) r7
            android.graphics.Path r0 = r5.l0(r7)
            if (r0 != 0) goto L_0x00f4
            return r1
        L_0x00f4:
            android.graphics.Matrix r7 = r7.f20082s
            if (r7 == 0) goto L_0x00fb
        L_0x00f8:
            r0.transform(r7)
        L_0x00fb:
            android.graphics.Path$FillType r7 = r5.X()
            r0.setFillType(r7)
        L_0x0102:
            com.caverock.androidsvg.h$h r7 = r5.f20196d
            com.caverock.androidsvg.SVG$Style r7 = r7.f20232a
            java.lang.String r7 = r7.E
            if (r7 == 0) goto L_0x0117
            com.caverock.androidsvg.SVG$b r7 = r6.f20025h
            android.graphics.Path r6 = r5.o(r6, r7)
            if (r6 == 0) goto L_0x0117
            android.graphics.Path$Op r7 = android.graphics.Path.Op.INTERSECT
            r0.op(r6, r7)
        L_0x0117:
            java.util.Stack<com.caverock.androidsvg.h$h> r6 = r5.f20197e
            java.lang.Object r6 = r6.pop()
            com.caverock.androidsvg.h$h r6 = (com.caverock.androidsvg.h.C0229h) r6
            r5.f20196d = r6
            return r0
        L_0x0122:
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.String r6 = r6.n()
            r7[r3] = r6
            java.lang.String r6 = "Invalid %s element found in clipPath definition"
            N(r6, r7)
            return r1
        L_0x0130:
            java.util.Stack<com.caverock.androidsvg.h$h> r6 = r5.f20197e
            java.lang.Object r6 = r6.pop()
            com.caverock.androidsvg.h$h r6 = (com.caverock.androidsvg.h.C0229h) r6
            r5.f20196d = r6
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.o0(com.caverock.androidsvg.SVG$i0, boolean):android.graphics.Path");
    }

    private List<c> p(SVG.p pVar) {
        SVG.o oVar = pVar.f20058o;
        float f10 = 0.0f;
        float f11 = oVar != null ? oVar.f(this) : 0.0f;
        SVG.o oVar2 = pVar.f20059p;
        float g10 = oVar2 != null ? oVar2.g(this) : 0.0f;
        SVG.o oVar3 = pVar.f20060q;
        float f12 = oVar3 != null ? oVar3.f(this) : 0.0f;
        SVG.o oVar4 = pVar.f20061r;
        if (oVar4 != null) {
            f10 = oVar4.g(this);
        }
        float f13 = f10;
        ArrayList arrayList = new ArrayList(2);
        float f14 = f12 - f11;
        float f15 = f13 - g10;
        arrayList.add(new c(f11, g10, f14, f15));
        arrayList.add(new c(f12, f13, f14, f15));
        return arrayList;
    }

    private void p0() {
        this.f20198f.pop();
        this.f20199g.pop();
    }

    private List<c> q(SVG.y yVar) {
        SVG.y yVar2 = yVar;
        int length = yVar2.f20104o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = yVar2.f20104o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = yVar2.f20104o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f20213a, f13 - cVar.f20214b);
            float f14 = f12;
            f11 = f13;
            f10 = f14;
        }
        if (yVar2 instanceof SVG.z) {
            float[] fArr3 = yVar2.f20104o;
            float f15 = fArr3[0];
            if (f10 != f15) {
                float f16 = fArr3[1];
                if (f11 != f16) {
                    cVar.a(f15, f16);
                    arrayList.add(cVar);
                    c cVar2 = new c(f15, f16, f15 - cVar.f20213a, f16 - cVar.f20214b);
                    cVar2.b((c) arrayList.get(0));
                    arrayList.add(cVar2);
                    arrayList.set(0, cVar2);
                }
            }
        } else {
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void q0(SVG.h0 h0Var) {
        this.f20198f.push(h0Var);
        this.f20199g.push(this.f20193a.getMatrix());
    }

    private SVG.b r(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private void r0(SVG.i0 i0Var) {
        s0(i0Var, i0Var.f20025h);
    }

    private float s(SVG.w0 w0Var) {
        k kVar = new k(this, (a) null);
        M(w0Var, kVar);
        return kVar.f20246b;
    }

    private void s0(SVG.i0 i0Var, SVG.b bVar) {
        if (this.f20196d.f20232a.G != null) {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.f20193a.saveLayer((RectF) null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f20193a.saveLayer((RectF) null, paint2, 31);
            SVG.r rVar = (SVG.r) this.f20195c.P(this.f20196d.f20232a.G);
            R0(rVar, i0Var, bVar);
            this.f20193a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.f20193a.saveLayer((RectF) null, paint3, 31);
            R0(rVar, i0Var, bVar);
            this.f20193a.restore();
            this.f20193a.restore();
        }
        Z0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0066, code lost:
        r3 = r3 - r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0082, code lost:
        if (r12 != 8) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Matrix t(com.caverock.androidsvg.SVG.b r10, com.caverock.androidsvg.SVG.b r11, com.caverock.androidsvg.PreserveAspectRatio r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L_0x0099
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r12.a()
            if (r1 != 0) goto L_0x000f
            goto L_0x0099
        L_0x000f:
            float r1 = r10.f19984c
            float r2 = r11.f19984c
            float r1 = r1 / r2
            float r2 = r10.f19985d
            float r3 = r11.f19985d
            float r2 = r2 / r3
            float r3 = r11.f19982a
            float r3 = -r3
            float r4 = r11.f19983b
            float r4 = -r4
            com.caverock.androidsvg.PreserveAspectRatio r5 = com.caverock.androidsvg.PreserveAspectRatio.f19906d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L_0x0035
            float r11 = r10.f19982a
            float r10 = r10.f19983b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
        L_0x0031:
            r0.preTranslate(r3, r4)
            return r0
        L_0x0035:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r5 = r12.b()
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio.Scale.slice
            if (r5 != r6) goto L_0x0042
            float r1 = java.lang.Math.max(r1, r2)
            goto L_0x0046
        L_0x0042:
            float r1 = java.lang.Math.min(r1, r2)
        L_0x0046:
            float r2 = r10.f19984c
            float r2 = r2 / r1
            float r5 = r10.f19985d
            float r5 = r5 / r1
            int[] r6 = com.caverock.androidsvg.h.a.f20201a
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L_0x0062;
                case 2: goto L_0x0062;
                case 3: goto L_0x0062;
                case 4: goto L_0x005e;
                case 5: goto L_0x005e;
                case 6: goto L_0x005e;
                default: goto L_0x005d;
            }
        L_0x005d:
            goto L_0x0067
        L_0x005e:
            float r7 = r11.f19984c
            float r7 = r7 - r2
            goto L_0x0066
        L_0x0062:
            float r7 = r11.f19984c
            float r7 = r7 - r2
            float r7 = r7 / r8
        L_0x0066:
            float r3 = r3 - r7
        L_0x0067:
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L_0x0089
            r2 = 3
            if (r12 == r2) goto L_0x0085
            r2 = 5
            if (r12 == r2) goto L_0x0089
            r2 = 6
            if (r12 == r2) goto L_0x0085
            r2 = 7
            if (r12 == r2) goto L_0x0089
            r2 = 8
            if (r12 == r2) goto L_0x0085
            goto L_0x008e
        L_0x0085:
            float r11 = r11.f19985d
            float r11 = r11 - r5
            goto L_0x008d
        L_0x0089:
            float r11 = r11.f19985d
            float r11 = r11 - r5
            float r11 = r11 / r8
        L_0x008d:
            float r4 = r4 - r11
        L_0x008e:
            float r11 = r10.f19982a
            float r10 = r10.f19983b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            goto L_0x0031
        L_0x0099:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.t(com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.PreserveAspectRatio):android.graphics.Matrix");
    }

    private void t0(SVG.l0 l0Var, j jVar) {
        float f10;
        float f11;
        float f12;
        SVG.Style.TextAnchor W;
        if (jVar.a((SVG.w0) l0Var)) {
            if (l0Var instanceof SVG.x0) {
                a1();
                T0((SVG.x0) l0Var);
            } else {
                boolean z10 = true;
                if (l0Var instanceof SVG.t0) {
                    G("TSpan render", new Object[0]);
                    a1();
                    SVG.t0 t0Var = (SVG.t0) l0Var;
                    e1(this.f20196d, t0Var);
                    if (I()) {
                        List<SVG.o> list = t0Var.f20105o;
                        if (list == null || list.size() <= 0) {
                            z10 = false;
                        }
                        boolean z11 = jVar instanceof f;
                        float f13 = 0.0f;
                        if (z11) {
                            float f14 = !z10 ? ((f) jVar).f20225b : t0Var.f20105o.get(0).f(this);
                            List<SVG.o> list2 = t0Var.f20106p;
                            f11 = (list2 == null || list2.size() == 0) ? ((f) jVar).f20226c : t0Var.f20106p.get(0).g(this);
                            List<SVG.o> list3 = t0Var.f20107q;
                            f10 = (list3 == null || list3.size() == 0) ? 0.0f : t0Var.f20107q.get(0).f(this);
                            List<SVG.o> list4 = t0Var.f20108r;
                            if (!(list4 == null || list4.size() == 0)) {
                                f13 = t0Var.f20108r.get(0).g(this);
                            }
                            f12 = f13;
                            f13 = f14;
                        } else {
                            f12 = 0.0f;
                            f11 = 0.0f;
                            f10 = 0.0f;
                        }
                        if (z10 && (W = W()) != SVG.Style.TextAnchor.Start) {
                            float s10 = s(t0Var);
                            if (W == SVG.Style.TextAnchor.Middle) {
                                s10 /= 2.0f;
                            }
                            f13 -= s10;
                        }
                        x((SVG.i0) t0Var.d());
                        if (z11) {
                            f fVar = (f) jVar;
                            fVar.f20225b = f13 + f10;
                            fVar.f20226c = f11 + f12;
                        }
                        boolean u02 = u0();
                        M(t0Var, jVar);
                        if (u02) {
                            r0(t0Var);
                        }
                    }
                } else if (l0Var instanceof SVG.s0) {
                    a1();
                    SVG.s0 s0Var = (SVG.s0) l0Var;
                    e1(this.f20196d, s0Var);
                    if (I()) {
                        x((SVG.i0) s0Var.d());
                        SVG.l0 P = l0Var.f20042a.P(s0Var.f20075o);
                        if (P == null || !(P instanceof SVG.w0)) {
                            N("Tref reference '%s' not found", s0Var.f20075o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            O((SVG.w0) P, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            Z0();
        }
    }

    private void u(SVG.i0 i0Var) {
        v(i0Var, i0Var.f20025h);
    }

    private boolean u0() {
        SVG.l0 P;
        if (!U0()) {
            return false;
        }
        this.f20193a.saveLayerAlpha((RectF) null, C(this.f20196d.f20232a.f19954m.floatValue()), 31);
        this.f20197e.push(this.f20196d);
        C0229h hVar = new C0229h(this.f20196d);
        this.f20196d = hVar;
        String str = hVar.f20232a.G;
        if (str != null && ((P = this.f20195c.P(str)) == null || !(P instanceof SVG.r))) {
            N("Mask reference '%s' not found", this.f20196d.f20232a.G);
            this.f20196d.f20232a.G = null;
        }
        return true;
    }

    private void v(SVG.i0 i0Var, SVG.b bVar) {
        Path o10;
        if (this.f20196d.f20232a.E != null && (o10 = o(i0Var, bVar)) != null) {
            this.f20193a.clipPath(o10);
        }
    }

    private c v0(c cVar, c cVar2, c cVar3) {
        float L = L(cVar2.f20215c, cVar2.f20216d, cVar2.f20213a - cVar.f20213a, cVar2.f20214b - cVar.f20214b);
        if (L == 0.0f) {
            L = L(cVar2.f20215c, cVar2.f20216d, cVar3.f20213a - cVar2.f20213a, cVar3.f20214b - cVar2.f20214b);
        }
        int i10 = (L > 0.0f ? 1 : (L == 0.0f ? 0 : -1));
        if (i10 > 0) {
            return cVar2;
        }
        if (i10 == 0 && (cVar2.f20215c > 0.0f || cVar2.f20216d >= 0.0f)) {
            return cVar2;
        }
        cVar2.f20215c = -cVar2.f20215c;
        cVar2.f20216d = -cVar2.f20216d;
        return cVar2;
    }

    private void w(SVG.i0 i0Var, SVG.b bVar) {
        SVG.l0 P = i0Var.f20042a.P(this.f20196d.f20232a.E);
        if (P == null) {
            N("ClipPath reference '%s' not found", this.f20196d.f20232a.E);
            return;
        }
        SVG.e eVar = (SVG.e) P;
        if (eVar.f20009i.isEmpty()) {
            this.f20193a.clipRect(0, 0, 0, 0);
            return;
        }
        Boolean bool = eVar.f20005p;
        boolean z10 = bool == null || bool.booleanValue();
        if (!(i0Var instanceof SVG.l) || z10) {
            E();
            if (!z10) {
                Matrix matrix = new Matrix();
                matrix.preTranslate(bVar.f19982a, bVar.f19983b);
                matrix.preScale(bVar.f19984c, bVar.f19985d);
                this.f20193a.concat(matrix);
            }
            Matrix matrix2 = eVar.f20041o;
            if (matrix2 != null) {
                this.f20193a.concat(matrix2);
            }
            this.f20196d = U(eVar);
            u(eVar);
            Path path = new Path();
            for (SVG.l0 j10 : eVar.f20009i) {
                j(j10, true, path, new Matrix());
            }
            this.f20193a.clipPath(path);
            D();
            return;
        }
        h1("<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)", i0Var.n());
    }

    private void w0(SVG.d dVar) {
        G("Circle render", new Object[0]);
        SVG.o oVar = dVar.f19999q;
        if (oVar != null && !oVar.i()) {
            e1(this.f20196d, dVar);
            if (I() && g1()) {
                Matrix matrix = dVar.f20036n;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                Path g02 = g0(dVar);
                c1(dVar);
                x(dVar);
                u(dVar);
                boolean u02 = u0();
                if (this.f20196d.f20233b) {
                    J(dVar, g02);
                }
                if (this.f20196d.f20234c) {
                    K(g02);
                }
                if (u02) {
                    r0(dVar);
                }
            }
        }
    }

    private void x(SVG.i0 i0Var) {
        SVG.m0 m0Var = this.f20196d.f20232a.f19943b;
        if (m0Var instanceof SVG.t) {
            H(true, i0Var.f20025h, (SVG.t) m0Var);
        }
        SVG.m0 m0Var2 = this.f20196d.f20232a.f19946e;
        if (m0Var2 instanceof SVG.t) {
            H(false, i0Var.f20025h, (SVG.t) m0Var2);
        }
    }

    private void x0(SVG.i iVar) {
        G("Ellipse render", new Object[0]);
        SVG.o oVar = iVar.f20023q;
        if (oVar != null && iVar.f20024r != null && !oVar.i() && !iVar.f20024r.i()) {
            e1(this.f20196d, iVar);
            if (I() && g1()) {
                Matrix matrix = iVar.f20036n;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                Path h02 = h0(iVar);
                c1(iVar);
                x(iVar);
                u(iVar);
                boolean u02 = u0();
                if (this.f20196d.f20233b) {
                    J(iVar, h02);
                }
                if (this.f20196d.f20234c) {
                    K(h02);
                }
                if (u02) {
                    r0(iVar);
                }
            }
        }
    }

    private Bitmap y(String str) {
        int indexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (indexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(indexOf - 7, indexOf))) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str.substring(indexOf + 1), 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e10) {
            Log.e(f20186i, "Could not decode bad Data URL", e10);
            return null;
        }
    }

    private void y0(SVG.l lVar) {
        G("Group render", new Object[0]);
        e1(this.f20196d, lVar);
        if (I()) {
            Matrix matrix = lVar.f20041o;
            if (matrix != null) {
                this.f20193a.concat(matrix);
            }
            u(lVar);
            boolean u02 = u0();
            N0(lVar, true);
            if (u02) {
                r0(lVar);
            }
            c1(lVar);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0052, code lost:
        if (r6.equals("monospace") == false) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Typeface z(java.lang.String r6, java.lang.Integer r7, com.caverock.androidsvg.SVG.Style.FontStyle r8) {
        /*
            r5 = this;
            com.caverock.androidsvg.SVG$Style$FontStyle r0 = com.caverock.androidsvg.SVG.Style.FontStyle.Italic
            r1 = 1
            r2 = 0
            if (r8 != r0) goto L_0x0008
            r8 = r1
            goto L_0x0009
        L_0x0008:
            r8 = r2
        L_0x0009:
            int r7 = r7.intValue()
            r0 = 500(0x1f4, float:7.0E-43)
            r3 = 3
            r4 = 2
            if (r7 <= r0) goto L_0x0019
            if (r8 == 0) goto L_0x0017
            r7 = r3
            goto L_0x001e
        L_0x0017:
            r7 = r1
            goto L_0x001e
        L_0x0019:
            if (r8 == 0) goto L_0x001d
            r7 = r4
            goto L_0x001e
        L_0x001d:
            r7 = r2
        L_0x001e:
            r6.hashCode()
            int r8 = r6.hashCode()
            r0 = -1
            switch(r8) {
                case -1536685117: goto L_0x0055;
                case -1431958525: goto L_0x004c;
                case -1081737434: goto L_0x0041;
                case 109326717: goto L_0x0036;
                case 1126973893: goto L_0x002b;
                default: goto L_0x0029;
            }
        L_0x0029:
            r1 = r0
            goto L_0x005f
        L_0x002b:
            java.lang.String r8 = "cursive"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x0034
            goto L_0x0029
        L_0x0034:
            r1 = 4
            goto L_0x005f
        L_0x0036:
            java.lang.String r8 = "serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x003f
            goto L_0x0029
        L_0x003f:
            r1 = r3
            goto L_0x005f
        L_0x0041:
            java.lang.String r8 = "fantasy"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x004a
            goto L_0x0029
        L_0x004a:
            r1 = r4
            goto L_0x005f
        L_0x004c:
            java.lang.String r8 = "monospace"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x005f
            goto L_0x0029
        L_0x0055:
            java.lang.String r8 = "sans-serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x005e
            goto L_0x0029
        L_0x005e:
            r1 = r2
        L_0x005f:
            switch(r1) {
                case 0: goto L_0x006e;
                case 1: goto L_0x006b;
                case 2: goto L_0x006e;
                case 3: goto L_0x0064;
                case 4: goto L_0x006e;
                default: goto L_0x0062;
            }
        L_0x0062:
            r6 = 0
            goto L_0x0071
        L_0x0064:
            android.graphics.Typeface r6 = android.graphics.Typeface.SERIF
        L_0x0066:
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            goto L_0x0071
        L_0x006b:
            android.graphics.Typeface r6 = android.graphics.Typeface.MONOSPACE
            goto L_0x0066
        L_0x006e:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            goto L_0x0066
        L_0x0071:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.h.z(java.lang.String, java.lang.Integer, com.caverock.androidsvg.SVG$Style$FontStyle):android.graphics.Typeface");
    }

    private void z0(SVG.n nVar) {
        SVG.o oVar;
        String str;
        int i10 = 0;
        G("Image render", new Object[0]);
        SVG.o oVar2 = nVar.f20047s;
        if (oVar2 != null && !oVar2.i() && (oVar = nVar.f20048t) != null && !oVar.i() && (str = nVar.f20044p) != null) {
            PreserveAspectRatio preserveAspectRatio = nVar.f20050o;
            if (preserveAspectRatio == null) {
                preserveAspectRatio = PreserveAspectRatio.f19907e;
            }
            Bitmap y10 = y(str);
            if (y10 == null) {
                i s10 = SVG.s();
                if (s10 != null) {
                    y10 = s10.d(nVar.f20044p);
                } else {
                    return;
                }
            }
            if (y10 == null) {
                N("Could not locate image '%s'", nVar.f20044p);
                return;
            }
            SVG.b bVar = new SVG.b(0.0f, 0.0f, (float) y10.getWidth(), (float) y10.getHeight());
            e1(this.f20196d, nVar);
            if (I() && g1()) {
                Matrix matrix = nVar.f20049u;
                if (matrix != null) {
                    this.f20193a.concat(matrix);
                }
                SVG.o oVar3 = nVar.f20045q;
                float f10 = oVar3 != null ? oVar3.f(this) : 0.0f;
                SVG.o oVar4 = nVar.f20046r;
                this.f20196d.f20237f = new SVG.b(f10, oVar4 != null ? oVar4.g(this) : 0.0f, nVar.f20047s.f(this), nVar.f20048t.f(this));
                if (!this.f20196d.f20232a.f19963v.booleanValue()) {
                    SVG.b bVar2 = this.f20196d.f20237f;
                    W0(bVar2.f19982a, bVar2.f19983b, bVar2.f19984c, bVar2.f19985d);
                }
                nVar.f20025h = this.f20196d.f20237f;
                c1(nVar);
                u(nVar);
                boolean u02 = u0();
                f1();
                this.f20193a.save();
                this.f20193a.concat(t(this.f20196d.f20237f, bVar, preserveAspectRatio));
                if (this.f20196d.f20232a.M != SVG.Style.RenderQuality.optimizeSpeed) {
                    i10 = 2;
                }
                this.f20193a.drawBitmap(y10, 0.0f, 0.0f, new Paint(i10));
                this.f20193a.restore();
                if (u02) {
                    r0(nVar);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void O0(SVG svg, g gVar) {
        SVG.b bVar;
        PreserveAspectRatio preserveAspectRatio;
        if (gVar != null) {
            this.f20195c = svg;
            SVG.d0 z10 = svg.z();
            if (z10 == null) {
                h1("Nothing to render. Document is empty.", new Object[0]);
                return;
            }
            if (gVar.f()) {
                SVG.j0 p10 = this.f20195c.p(gVar.f20184e);
                if (p10 == null || !(p10 instanceof SVG.c1)) {
                    Log.w(f20186i, String.format("View element with id \"%s\" not found.", new Object[]{gVar.f20184e}));
                    return;
                }
                SVG.c1 c1Var = (SVG.c1) p10;
                bVar = c1Var.f20062p;
                if (bVar == null) {
                    Log.w(f20186i, String.format("View element with id \"%s\" is missing a viewBox attribute.", new Object[]{gVar.f20184e}));
                    return;
                }
                preserveAspectRatio = c1Var.f20050o;
            } else {
                bVar = gVar.g() ? gVar.f20183d : z10.f20062p;
                preserveAspectRatio = gVar.d() ? gVar.f20181b : z10.f20050o;
            }
            if (gVar.c()) {
                svg.a(gVar.f20180a);
            }
            if (gVar.e()) {
                CSSParser.m mVar = new CSSParser.m();
                this.f20200h = mVar;
                mVar.f19897a = svg.p(gVar.f20182c);
            }
            V0();
            A(z10);
            a1();
            SVG.b bVar2 = new SVG.b(gVar.f20185f);
            SVG.o oVar = z10.f20002s;
            if (oVar != null) {
                bVar2.f19984c = oVar.e(this, bVar2.f19984c);
            }
            SVG.o oVar2 = z10.f20003t;
            if (oVar2 != null) {
                bVar2.f19985d = oVar2.e(this, bVar2.f19985d);
            }
            H0(z10, bVar2, bVar, preserveAspectRatio);
            Z0();
            if (gVar.c()) {
                svg.b();
                return;
            }
            return;
        }
        throw new NullPointerException("renderOptions shouldn't be null");
    }

    /* access modifiers changed from: package-private */
    public float Y() {
        return this.f20196d.f20235d.getTextSize();
    }

    /* access modifiers changed from: package-private */
    public float Z() {
        return this.f20196d.f20235d.getTextSize() / 2.0f;
    }

    /* access modifiers changed from: package-private */
    public SVG.b a0() {
        C0229h hVar = this.f20196d;
        SVG.b bVar = hVar.f20238g;
        return bVar != null ? bVar : hVar.f20237f;
    }

    /* access modifiers changed from: package-private */
    public float b0() {
        return this.f20194b;
    }
}
