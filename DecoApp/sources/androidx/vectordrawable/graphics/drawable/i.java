package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.q;
import androidx.core.graphics.a2;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class i extends h {

    /* renamed from: k  reason: collision with root package name */
    static final String f14875k = "VectorDrawableCompat";

    /* renamed from: l  reason: collision with root package name */
    static final PorterDuff.Mode f14876l = PorterDuff.Mode.SRC_IN;

    /* renamed from: m  reason: collision with root package name */
    private static final String f14877m = "clip-path";

    /* renamed from: n  reason: collision with root package name */
    private static final String f14878n = "group";

    /* renamed from: o  reason: collision with root package name */
    private static final String f14879o = "path";

    /* renamed from: p  reason: collision with root package name */
    private static final String f14880p = "vector";

    /* renamed from: q  reason: collision with root package name */
    private static final int f14881q = 0;

    /* renamed from: r  reason: collision with root package name */
    private static final int f14882r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f14883s = 2;

    /* renamed from: t  reason: collision with root package name */
    private static final int f14884t = 0;

    /* renamed from: u  reason: collision with root package name */
    private static final int f14885u = 1;

    /* renamed from: v  reason: collision with root package name */
    private static final int f14886v = 2;

    /* renamed from: w  reason: collision with root package name */
    private static final int f14887w = 2048;

    /* renamed from: x  reason: collision with root package name */
    private static final boolean f14888x = false;

    /* renamed from: b  reason: collision with root package name */
    private h f14889b;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuffColorFilter f14890c;

    /* renamed from: d  reason: collision with root package name */
    private ColorFilter f14891d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f14892e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f14893f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable.ConstantState f14894g;

    /* renamed from: h  reason: collision with root package name */
    private final float[] f14895h;

    /* renamed from: i  reason: collision with root package name */
    private final Matrix f14896i;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f14897j;

    private static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        private void j(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f14925b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f14924a = a2.d(string2);
            }
            this.f14926c = q.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public boolean e() {
            return true;
        }

        public void i(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (q.r(xmlPullParser, "pathData")) {
                TypedArray s10 = q.s(resources, theme, attributeSet, a.I);
                j(s10, xmlPullParser);
                s10.recycle();
            }
        }
    }

    private static class c extends f {

        /* renamed from: f  reason: collision with root package name */
        private int[] f14898f;

        /* renamed from: g  reason: collision with root package name */
        androidx.core.content.res.d f14899g;

        /* renamed from: h  reason: collision with root package name */
        float f14900h = 0.0f;

        /* renamed from: i  reason: collision with root package name */
        androidx.core.content.res.d f14901i;

        /* renamed from: j  reason: collision with root package name */
        float f14902j = 1.0f;

        /* renamed from: k  reason: collision with root package name */
        float f14903k = 1.0f;

        /* renamed from: l  reason: collision with root package name */
        float f14904l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        float f14905m = 1.0f;

        /* renamed from: n  reason: collision with root package name */
        float f14906n = 0.0f;

        /* renamed from: o  reason: collision with root package name */
        Paint.Cap f14907o = Paint.Cap.BUTT;

        /* renamed from: p  reason: collision with root package name */
        Paint.Join f14908p = Paint.Join.MITER;

        /* renamed from: q  reason: collision with root package name */
        float f14909q = 4.0f;

        c() {
        }

        c(c cVar) {
            super(cVar);
            this.f14898f = cVar.f14898f;
            this.f14899g = cVar.f14899g;
            this.f14900h = cVar.f14900h;
            this.f14902j = cVar.f14902j;
            this.f14901i = cVar.f14901i;
            this.f14926c = cVar.f14926c;
            this.f14903k = cVar.f14903k;
            this.f14904l = cVar.f14904l;
            this.f14905m = cVar.f14905m;
            this.f14906n = cVar.f14906n;
            this.f14907o = cVar.f14907o;
            this.f14908p = cVar.f14908p;
            this.f14909q = cVar.f14909q;
        }

        private Paint.Cap i(int i10, Paint.Cap cap) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join j(int i10, Paint.Join join) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void l(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f14898f = null;
            if (q.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f14925b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f14924a = a2.d(string2);
                }
                Resources.Theme theme2 = theme;
                this.f14901i = q.i(typedArray, xmlPullParser, theme2, "fillColor", 1, 0);
                this.f14903k = q.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f14903k);
                this.f14907o = i(q.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f14907o);
                this.f14908p = j(q.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f14908p);
                this.f14909q = q.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f14909q);
                this.f14899g = q.i(typedArray, xmlPullParser, theme2, "strokeColor", 3, 0);
                this.f14902j = q.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f14902j);
                this.f14900h = q.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f14900h);
                this.f14905m = q.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f14905m);
                this.f14906n = q.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f14906n);
                this.f14904l = q.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f14904l);
                this.f14926c = q.k(typedArray, xmlPullParser, "fillType", 13, this.f14926c);
            }
        }

        public boolean a() {
            return this.f14901i.i() || this.f14899g.i();
        }

        public boolean b(int[] iArr) {
            return this.f14899g.j(iArr) | this.f14901i.j(iArr);
        }

        public void c(Resources.Theme theme) {
        }

        public boolean d() {
            return this.f14898f != null;
        }

        /* access modifiers changed from: package-private */
        public float getFillAlpha() {
            return this.f14903k;
        }

        /* access modifiers changed from: package-private */
        @ColorInt
        public int getFillColor() {
            return this.f14901i.e();
        }

        /* access modifiers changed from: package-private */
        public float getStrokeAlpha() {
            return this.f14902j;
        }

        /* access modifiers changed from: package-private */
        @ColorInt
        public int getStrokeColor() {
            return this.f14899g.e();
        }

        /* access modifiers changed from: package-private */
        public float getStrokeWidth() {
            return this.f14900h;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathEnd() {
            return this.f14905m;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathOffset() {
            return this.f14906n;
        }

        /* access modifiers changed from: package-private */
        public float getTrimPathStart() {
            return this.f14904l;
        }

        public void k(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s10 = q.s(resources, theme, attributeSet, a.f14823t);
            l(s10, xmlPullParser, theme);
            s10.recycle();
        }

        /* access modifiers changed from: package-private */
        public void setFillAlpha(float f10) {
            this.f14903k = f10;
        }

        /* access modifiers changed from: package-private */
        public void setFillColor(int i10) {
            this.f14901i.k(i10);
        }

        /* access modifiers changed from: package-private */
        public void setStrokeAlpha(float f10) {
            this.f14902j = f10;
        }

        /* access modifiers changed from: package-private */
        public void setStrokeColor(int i10) {
            this.f14899g.k(i10);
        }

        /* access modifiers changed from: package-private */
        public void setStrokeWidth(float f10) {
            this.f14900h = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathEnd(float f10) {
            this.f14905m = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathOffset(float f10) {
            this.f14906n = f10;
        }

        /* access modifiers changed from: package-private */
        public void setTrimPathStart(float f10) {
            this.f14904l = f10;
        }
    }

    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f14910a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f14911b;

        /* renamed from: c  reason: collision with root package name */
        float f14912c;

        /* renamed from: d  reason: collision with root package name */
        private float f14913d;

        /* renamed from: e  reason: collision with root package name */
        private float f14914e;

        /* renamed from: f  reason: collision with root package name */
        private float f14915f;

        /* renamed from: g  reason: collision with root package name */
        private float f14916g;

        /* renamed from: h  reason: collision with root package name */
        private float f14917h;

        /* renamed from: i  reason: collision with root package name */
        private float f14918i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f14919j;

        /* renamed from: k  reason: collision with root package name */
        int f14920k;

        /* renamed from: l  reason: collision with root package name */
        private int[] f14921l;

        /* renamed from: m  reason: collision with root package name */
        private String f14922m;

        public d() {
            super();
            this.f14910a = new Matrix();
            this.f14911b = new ArrayList<>();
            this.f14912c = 0.0f;
            this.f14913d = 0.0f;
            this.f14914e = 0.0f;
            this.f14915f = 1.0f;
            this.f14916g = 1.0f;
            this.f14917h = 0.0f;
            this.f14918i = 0.0f;
            this.f14919j = new Matrix();
            this.f14922m = null;
        }

        public d(d dVar, androidx.collection.a<String, Object> aVar) {
            super();
            f fVar;
            this.f14910a = new Matrix();
            this.f14911b = new ArrayList<>();
            this.f14912c = 0.0f;
            this.f14913d = 0.0f;
            this.f14914e = 0.0f;
            this.f14915f = 1.0f;
            this.f14916g = 1.0f;
            this.f14917h = 0.0f;
            this.f14918i = 0.0f;
            Matrix matrix = new Matrix();
            this.f14919j = matrix;
            this.f14922m = null;
            this.f14912c = dVar.f14912c;
            this.f14913d = dVar.f14913d;
            this.f14914e = dVar.f14914e;
            this.f14915f = dVar.f14915f;
            this.f14916g = dVar.f14916g;
            this.f14917h = dVar.f14917h;
            this.f14918i = dVar.f14918i;
            this.f14921l = dVar.f14921l;
            String str = dVar.f14922m;
            this.f14922m = str;
            this.f14920k = dVar.f14920k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f14919j);
            ArrayList<e> arrayList = dVar.f14911b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f14911b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f14911b.add(fVar);
                    String str2 = fVar.f14925b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        private void d() {
            this.f14919j.reset();
            this.f14919j.postTranslate(-this.f14913d, -this.f14914e);
            this.f14919j.postScale(this.f14915f, this.f14916g);
            this.f14919j.postRotate(this.f14912c, 0.0f, 0.0f);
            this.f14919j.postTranslate(this.f14917h + this.f14913d, this.f14918i + this.f14914e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f14921l = null;
            this.f14912c = q.j(typedArray, xmlPullParser, androidx.constraintlayout.motion.widget.f.f7009i, 5, this.f14912c);
            this.f14913d = typedArray.getFloat(1, this.f14913d);
            this.f14914e = typedArray.getFloat(2, this.f14914e);
            this.f14915f = q.j(typedArray, xmlPullParser, "scaleX", 3, this.f14915f);
            this.f14916g = q.j(typedArray, xmlPullParser, "scaleY", 4, this.f14916g);
            this.f14917h = q.j(typedArray, xmlPullParser, "translateX", 6, this.f14917h);
            this.f14918i = q.j(typedArray, xmlPullParser, "translateY", 7, this.f14918i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f14922m = string;
            }
            d();
        }

        public boolean a() {
            for (int i10 = 0; i10 < this.f14911b.size(); i10++) {
                if (this.f14911b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        public boolean b(int[] iArr) {
            boolean z10 = false;
            for (int i10 = 0; i10 < this.f14911b.size(); i10++) {
                z10 |= this.f14911b.get(i10).b(iArr);
            }
            return z10;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s10 = q.s(resources, theme, attributeSet, a.f14805k);
            e(s10, xmlPullParser);
            s10.recycle();
        }

        public String getGroupName() {
            return this.f14922m;
        }

        public Matrix getLocalMatrix() {
            return this.f14919j;
        }

        public float getPivotX() {
            return this.f14913d;
        }

        public float getPivotY() {
            return this.f14914e;
        }

        public float getRotation() {
            return this.f14912c;
        }

        public float getScaleX() {
            return this.f14915f;
        }

        public float getScaleY() {
            return this.f14916g;
        }

        public float getTranslateX() {
            return this.f14917h;
        }

        public float getTranslateY() {
            return this.f14918i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f14913d) {
                this.f14913d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f14914e) {
                this.f14914e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f14912c) {
                this.f14912c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f14915f) {
                this.f14915f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f14916g) {
                this.f14916g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f14917h) {
                this.f14917h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f14918i) {
                this.f14918i = f10;
                d();
            }
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static abstract class f extends e {

        /* renamed from: e  reason: collision with root package name */
        protected static final int f14923e = 0;

        /* renamed from: a  reason: collision with root package name */
        protected a2.b[] f14924a = null;

        /* renamed from: b  reason: collision with root package name */
        String f14925b;

        /* renamed from: c  reason: collision with root package name */
        int f14926c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f14927d;

        public f() {
            super();
        }

        public f(f fVar) {
            super();
            this.f14925b = fVar.f14925b;
            this.f14927d = fVar.f14927d;
            this.f14924a = a2.f(fVar.f14924a);
        }

        public void c(Resources.Theme theme) {
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public String f(a2.b[] bVarArr) {
            String str = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
            for (int i10 = 0; i10 < bVarArr.length; i10++) {
                str = str + bVarArr[i10].f8851a + ":";
                float[] fArr = bVarArr[i10].f8852b;
                for (int i11 = 0; i11 < fArr.length; i11++) {
                    str = str + fArr[i11] + AppInfo.f17638o;
                }
            }
            return str;
        }

        public void g(int i10) {
            String str = "";
            for (int i11 = 0; i11 < i10; i11++) {
                str = str + "    ";
            }
            Log.v(i.f14875k, str + "current path is :" + this.f14925b + " pathData is " + f(this.f14924a));
        }

        public a2.b[] getPathData() {
            return this.f14924a;
        }

        public String getPathName() {
            return this.f14925b;
        }

        public void h(Path path) {
            path.reset();
            a2.b[] bVarArr = this.f14924a;
            if (bVarArr != null) {
                a2.b.e(bVarArr, path);
            }
        }

        public void setPathData(a2.b[] bVarArr) {
            if (!a2.b(this.f14924a, bVarArr)) {
                this.f14924a = a2.f(bVarArr);
            } else {
                a2.k(this.f14924a, bVarArr);
            }
        }
    }

    private static class g {

        /* renamed from: q  reason: collision with root package name */
        private static final Matrix f14928q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f14929a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f14930b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f14931c;

        /* renamed from: d  reason: collision with root package name */
        Paint f14932d;

        /* renamed from: e  reason: collision with root package name */
        Paint f14933e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f14934f;

        /* renamed from: g  reason: collision with root package name */
        private int f14935g;

        /* renamed from: h  reason: collision with root package name */
        final d f14936h;

        /* renamed from: i  reason: collision with root package name */
        float f14937i;

        /* renamed from: j  reason: collision with root package name */
        float f14938j;

        /* renamed from: k  reason: collision with root package name */
        float f14939k;

        /* renamed from: l  reason: collision with root package name */
        float f14940l;

        /* renamed from: m  reason: collision with root package name */
        int f14941m;

        /* renamed from: n  reason: collision with root package name */
        String f14942n;

        /* renamed from: o  reason: collision with root package name */
        Boolean f14943o;

        /* renamed from: p  reason: collision with root package name */
        final androidx.collection.a<String, Object> f14944p;

        public g() {
            this.f14931c = new Matrix();
            this.f14937i = 0.0f;
            this.f14938j = 0.0f;
            this.f14939k = 0.0f;
            this.f14940l = 0.0f;
            this.f14941m = 255;
            this.f14942n = null;
            this.f14943o = null;
            this.f14944p = new androidx.collection.a<>();
            this.f14936h = new d();
            this.f14929a = new Path();
            this.f14930b = new Path();
        }

        public g(g gVar) {
            this.f14931c = new Matrix();
            this.f14937i = 0.0f;
            this.f14938j = 0.0f;
            this.f14939k = 0.0f;
            this.f14940l = 0.0f;
            this.f14941m = 255;
            this.f14942n = null;
            this.f14943o = null;
            androidx.collection.a<String, Object> aVar = new androidx.collection.a<>();
            this.f14944p = aVar;
            this.f14936h = new d(gVar.f14936h, aVar);
            this.f14929a = new Path(gVar.f14929a);
            this.f14930b = new Path(gVar.f14930b);
            this.f14937i = gVar.f14937i;
            this.f14938j = gVar.f14938j;
            this.f14939k = gVar.f14939k;
            this.f14940l = gVar.f14940l;
            this.f14935g = gVar.f14935g;
            this.f14941m = gVar.f14941m;
            this.f14942n = gVar.f14942n;
            String str = gVar.f14942n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f14943o = gVar.f14943o;
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f14910a.set(matrix);
            dVar.f14910a.preConcat(dVar.f14919j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f14911b.size(); i12++) {
                e eVar = dVar.f14911b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f14910a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = ((float) i10) / this.f14939k;
            float f11 = ((float) i11) / this.f14940l;
            float min = Math.min(f10, f11);
            Matrix matrix = dVar.f14910a;
            this.f14931c.set(matrix);
            this.f14931c.postScale(f10, f11);
            float e10 = e(matrix);
            if (e10 != 0.0f) {
                fVar.h(this.f14929a);
                Path path = this.f14929a;
                this.f14930b.reset();
                if (fVar.e()) {
                    this.f14930b.setFillType(fVar.f14926c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f14930b.addPath(path, this.f14931c);
                    canvas.clipPath(this.f14930b);
                    return;
                }
                c cVar = (c) fVar;
                float f12 = cVar.f14904l;
                if (!(f12 == 0.0f && cVar.f14905m == 1.0f)) {
                    float f13 = cVar.f14906n;
                    float f14 = (f12 + f13) % 1.0f;
                    float f15 = (cVar.f14905m + f13) % 1.0f;
                    if (this.f14934f == null) {
                        this.f14934f = new PathMeasure();
                    }
                    this.f14934f.setPath(this.f14929a, false);
                    float length = this.f14934f.getLength();
                    float f16 = f14 * length;
                    float f17 = f15 * length;
                    path.reset();
                    if (f16 > f17) {
                        this.f14934f.getSegment(f16, length, path, true);
                        this.f14934f.getSegment(0.0f, f17, path, true);
                    } else {
                        this.f14934f.getSegment(f16, f17, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f14930b.addPath(path, this.f14931c);
                if (cVar.f14901i.l()) {
                    androidx.core.content.res.d dVar2 = cVar.f14901i;
                    if (this.f14933e == null) {
                        Paint paint = new Paint(1);
                        this.f14933e = paint;
                        paint.setStyle(Paint.Style.FILL);
                    }
                    Paint paint2 = this.f14933e;
                    if (dVar2.h()) {
                        Shader f18 = dVar2.f();
                        f18.setLocalMatrix(this.f14931c);
                        paint2.setShader(f18);
                        paint2.setAlpha(Math.round(cVar.f14903k * 255.0f));
                    } else {
                        paint2.setShader((Shader) null);
                        paint2.setAlpha(255);
                        paint2.setColor(i.a(dVar2.e(), cVar.f14903k));
                    }
                    paint2.setColorFilter(colorFilter);
                    this.f14930b.setFillType(cVar.f14926c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f14930b, paint2);
                }
                if (cVar.f14899g.l()) {
                    androidx.core.content.res.d dVar3 = cVar.f14899g;
                    if (this.f14932d == null) {
                        Paint paint3 = new Paint(1);
                        this.f14932d = paint3;
                        paint3.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint4 = this.f14932d;
                    Paint.Join join = cVar.f14908p;
                    if (join != null) {
                        paint4.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.f14907o;
                    if (cap != null) {
                        paint4.setStrokeCap(cap);
                    }
                    paint4.setStrokeMiter(cVar.f14909q);
                    if (dVar3.h()) {
                        Shader f19 = dVar3.f();
                        f19.setLocalMatrix(this.f14931c);
                        paint4.setShader(f19);
                        paint4.setAlpha(Math.round(cVar.f14902j * 255.0f));
                    } else {
                        paint4.setShader((Shader) null);
                        paint4.setAlpha(255);
                        paint4.setColor(i.a(dVar3.e(), cVar.f14902j));
                    }
                    paint4.setColorFilter(colorFilter);
                    paint4.setStrokeWidth(cVar.f14900h * min * e10);
                    canvas.drawPath(this.f14930b, paint4);
                }
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a10 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot((double) fArr[0], (double) fArr[1]), (float) Math.hypot((double) fArr[2], (double) fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a10) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f14936h, f14928q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f14943o == null) {
                this.f14943o = Boolean.valueOf(this.f14936h.a());
            }
            return this.f14943o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f14936h.b(iArr);
        }

        public float getAlpha() {
            return ((float) getRootAlpha()) / 255.0f;
        }

        public int getRootAlpha() {
            return this.f14941m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f14941m = i10;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f14945a;

        /* renamed from: b  reason: collision with root package name */
        g f14946b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f14947c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f14948d;

        /* renamed from: e  reason: collision with root package name */
        boolean f14949e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f14950f;

        /* renamed from: g  reason: collision with root package name */
        int[] f14951g;

        /* renamed from: h  reason: collision with root package name */
        ColorStateList f14952h;

        /* renamed from: i  reason: collision with root package name */
        PorterDuff.Mode f14953i;

        /* renamed from: j  reason: collision with root package name */
        int f14954j;

        /* renamed from: k  reason: collision with root package name */
        boolean f14955k;

        /* renamed from: l  reason: collision with root package name */
        boolean f14956l;

        /* renamed from: m  reason: collision with root package name */
        Paint f14957m;

        public h() {
            this.f14947c = null;
            this.f14948d = i.f14876l;
            this.f14946b = new g();
        }

        public h(h hVar) {
            this.f14947c = null;
            this.f14948d = i.f14876l;
            if (hVar != null) {
                this.f14945a = hVar.f14945a;
                g gVar = new g(hVar.f14946b);
                this.f14946b = gVar;
                if (hVar.f14946b.f14933e != null) {
                    gVar.f14933e = new Paint(hVar.f14946b.f14933e);
                }
                if (hVar.f14946b.f14932d != null) {
                    this.f14946b.f14932d = new Paint(hVar.f14946b.f14932d);
                }
                this.f14947c = hVar.f14947c;
                this.f14948d = hVar.f14948d;
                this.f14949e = hVar.f14949e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f14950f.getWidth() && i11 == this.f14950f.getHeight();
        }

        public boolean b() {
            return !this.f14956l && this.f14952h == this.f14947c && this.f14953i == this.f14948d && this.f14955k == this.f14949e && this.f14954j == this.f14946b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f14950f == null || !a(i10, i11)) {
                this.f14950f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f14956l = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f14950f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f14957m == null) {
                Paint paint = new Paint();
                this.f14957m = paint;
                paint.setFilterBitmap(true);
            }
            this.f14957m.setAlpha(this.f14946b.getRootAlpha());
            this.f14957m.setColorFilter(colorFilter);
            return this.f14957m;
        }

        public boolean f() {
            return this.f14946b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f14946b.f();
        }

        public int getChangingConfigurations() {
            return this.f14945a;
        }

        public boolean h(int[] iArr) {
            boolean g10 = this.f14946b.g(iArr);
            this.f14956l |= g10;
            return g10;
        }

        public void i() {
            this.f14952h = this.f14947c;
            this.f14953i = this.f14948d;
            this.f14954j = this.f14946b.getRootAlpha();
            this.f14955k = this.f14949e;
            this.f14956l = false;
        }

        public void j(int i10, int i11) {
            this.f14950f.eraseColor(0);
            this.f14946b.b(new Canvas(this.f14950f), i10, i11, (ColorFilter) null);
        }

        @NonNull
        public Drawable newDrawable() {
            return new i(this);
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }
    }

    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.graphics.drawable.i$i  reason: collision with other inner class name */
    private static class C0145i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f14958a;

        public C0145i(Drawable.ConstantState constantState) {
            this.f14958a = constantState;
        }

        public boolean canApplyTheme() {
            return this.f14958a.canApplyTheme();
        }

        public int getChangingConfigurations() {
            return this.f14958a.getChangingConfigurations();
        }

        public Drawable newDrawable() {
            i iVar = new i();
            iVar.f14874a = (VectorDrawable) this.f14958a.newDrawable();
            return iVar;
        }

        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.f14874a = (VectorDrawable) this.f14958a.newDrawable(resources);
            return iVar;
        }

        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.f14874a = (VectorDrawable) this.f14958a.newDrawable(resources, theme);
            return iVar;
        }
    }

    i() {
        this.f14893f = true;
        this.f14895h = new float[9];
        this.f14896i = new Matrix();
        this.f14897j = new Rect();
        this.f14889b = new h();
    }

    i(@NonNull h hVar) {
        this.f14893f = true;
        this.f14895h = new float[9];
        this.f14896i = new Matrix();
        this.f14897j = new Rect();
        this.f14889b = hVar;
        this.f14890c = o(this.f14890c, hVar.f14947c, hVar.f14948d);
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (((float) Color.alpha(i10)) * f10)) << 24);
    }

    @Nullable
    public static i e(@NonNull Resources resources, @DrawableRes int i10, @Nullable Resources.Theme theme) {
        i iVar = new i();
        iVar.f14874a = androidx.core.content.res.h.g(resources, i10, theme);
        iVar.f14894g = new C0145i(iVar.f14874a.getConstantState());
        return iVar;
    }

    public static i f(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    private void i(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i10;
        int i11;
        h hVar = this.f14889b;
        g gVar = hVar.f14946b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f14936h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (f14879o.equals(name)) {
                    c cVar = new c();
                    cVar.k(resources, attributeSet, theme, xmlPullParser);
                    dVar.f14911b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f14944p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f14945a = cVar.f14927d | hVar.f14945a;
                    z10 = false;
                } else {
                    if (f14877m.equals(name)) {
                        b bVar = new b();
                        bVar.i(resources, attributeSet, theme, xmlPullParser);
                        dVar.f14911b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f14944p.put(bVar.getPathName(), bVar);
                        }
                        i10 = hVar.f14945a;
                        i11 = bVar.f14927d;
                    } else if (f14878n.equals(name)) {
                        d dVar2 = new d();
                        dVar2.c(resources, attributeSet, theme, xmlPullParser);
                        dVar.f14911b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.f14944p.put(dVar2.getGroupName(), dVar2);
                        }
                        i10 = hVar.f14945a;
                        i11 = dVar2.f14920k;
                    }
                    hVar.f14945a = i11 | i10;
                }
            } else if (eventType == 3 && f14878n.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean j() {
        return isAutoMirrored() && androidx.core.graphics.drawable.d.f(this) == 1;
    }

    private static PorterDuff.Mode k(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void l(d dVar, int i10) {
        String str = "";
        for (int i11 = 0; i11 < i10; i11++) {
            str = str + "    ";
        }
        Log.v(f14875k, str + "current group is :" + dVar.getGroupName() + " rotation is " + dVar.f14912c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("matrix is :");
        sb2.append(dVar.getLocalMatrix().toString());
        Log.v(f14875k, sb2.toString());
        for (int i12 = 0; i12 < dVar.f14911b.size(); i12++) {
            e eVar = dVar.f14911b.get(i12);
            if (eVar instanceof d) {
                l((d) eVar, i10 + 1);
            } else {
                ((f) eVar).g(i10 + 1);
            }
        }
    }

    private void n(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f14889b;
        g gVar = hVar.f14946b;
        hVar.f14948d = k(q.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList g10 = q.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (g10 != null) {
            hVar.f14947c = g10;
        }
        hVar.f14949e = q.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f14949e);
        gVar.f14939k = q.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f14939k);
        float j10 = q.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f14940l);
        gVar.f14940l = j10;
        if (gVar.f14939k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (j10 > 0.0f) {
            gVar.f14937i = typedArray.getDimension(3, gVar.f14937i);
            float dimension = typedArray.getDimension(2, gVar.f14938j);
            gVar.f14938j = dimension;
            if (gVar.f14937i <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                gVar.setAlpha(q.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    gVar.f14942n = string;
                    gVar.f14944p.put(string, gVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    public boolean canApplyTheme() {
        Drawable drawable = this.f14874a;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.d.b(drawable);
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f14897j);
        if (this.f14897j.width() > 0 && this.f14897j.height() > 0) {
            ColorFilter colorFilter = this.f14891d;
            if (colorFilter == null) {
                colorFilter = this.f14890c;
            }
            canvas.getMatrix(this.f14896i);
            this.f14896i.getValues(this.f14895h);
            float abs = Math.abs(this.f14895h[0]);
            float abs2 = Math.abs(this.f14895h[4]);
            float abs3 = Math.abs(this.f14895h[1]);
            float abs4 = Math.abs(this.f14895h[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) this.f14897j.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) this.f14897j.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f14897j;
                canvas.translate((float) rect.left, (float) rect.top);
                if (j()) {
                    canvas.translate((float) this.f14897j.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f14897j.offsetTo(0, 0);
                this.f14889b.c(min, min2);
                if (!this.f14893f) {
                    this.f14889b.j(min, min2);
                } else if (!this.f14889b.b()) {
                    this.f14889b.j(min, min2);
                    this.f14889b.i();
                }
                this.f14889b.d(canvas, colorFilter, this.f14897j);
                canvas.restoreToCount(save);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public float g() {
        g gVar;
        h hVar = this.f14889b;
        if (hVar == null || (gVar = hVar.f14946b) == null) {
            return 1.0f;
        }
        float f10 = gVar.f14937i;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        float f11 = gVar.f14938j;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        float f12 = gVar.f14940l;
        if (f12 == 0.0f) {
            return 1.0f;
        }
        float f13 = gVar.f14939k;
        if (f13 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f13 / f10, f12 / f11);
    }

    public int getAlpha() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.d(drawable) : this.f14889b.f14946b.getRootAlpha();
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f14889b.getChangingConfigurations();
    }

    public ColorFilter getColorFilter() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.e(drawable) : this.f14891d;
    }

    public Drawable.ConstantState getConstantState() {
        if (this.f14874a != null) {
            return new C0145i(this.f14874a.getConstantState());
        }
        this.f14889b.f14945a = getChangingConfigurations();
        return this.f14889b;
    }

    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f14889b.f14946b.f14938j;
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f14889b.f14946b.f14937i;
    }

    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    public int getOpacity() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* access modifiers changed from: package-private */
    public Object h(String str) {
        return this.f14889b.f14946b.f14944p.get(str);
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f14889b;
        hVar.f14946b = new g();
        TypedArray s10 = q.s(resources, theme, attributeSet, a.f14785a);
        n(s10, xmlPullParser, theme);
        s10.recycle();
        hVar.f14945a = getChangingConfigurations();
        hVar.f14956l = true;
        i(resources, xmlPullParser, attributeSet, theme);
        this.f14890c = o(this.f14890c, hVar.f14947c, hVar.f14948d);
    }

    public void invalidateSelf() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public boolean isAutoMirrored() {
        Drawable drawable = this.f14874a;
        return drawable != null ? androidx.core.graphics.drawable.d.h(drawable) : this.f14889b.f14949e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        r0 = r1.f14889b.f14947c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        r0 = r1.f14889b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f14874a
            if (r0 == 0) goto L_0x0009
            boolean r0 = r0.isStateful()
            return r0
        L_0x0009:
            boolean r0 = super.isStateful()
            if (r0 != 0) goto L_0x0028
            androidx.vectordrawable.graphics.drawable.i$h r0 = r1.f14889b
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.g()
            if (r0 != 0) goto L_0x0028
            androidx.vectordrawable.graphics.drawable.i$h r0 = r1.f14889b
            android.content.res.ColorStateList r0 = r0.f14947c
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r0 = 0
            goto L_0x0029
        L_0x0028:
            r0 = 1
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.i.isStateful():boolean");
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
        this.f14893f = z10;
    }

    public Drawable mutate() {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f14892e && super.mutate() == this) {
            this.f14889b = new h(this.f14889b);
            this.f14892e = true;
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public PorterDuffColorFilter o(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f14889b;
        ColorStateList colorStateList = hVar.f14947c;
        if (colorStateList == null || (mode = hVar.f14948d) == null) {
            z10 = false;
        } else {
            this.f14890c = o(this.f14890c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f14889b.f14946b.getRootAlpha() != i10) {
            this.f14889b.f14946b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.j(drawable, z10);
        } else {
            this.f14889b.f14949e = z10;
        }
    }

    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f14891d = colorFilter;
        invalidateSelf();
    }

    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    public void setTint(int i10) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f14889b;
        if (hVar.f14947c != colorStateList) {
            hVar.f14947c = colorStateList;
            this.f14890c = o(this.f14890c, colorStateList, hVar.f14948d);
            invalidateSelf();
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.p(drawable, mode);
            return;
        }
        h hVar = this.f14889b;
        if (hVar.f14948d != mode) {
            hVar.f14948d = mode;
            this.f14890c = o(this.f14890c, hVar.f14947c, mode);
            invalidateSelf();
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f14874a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f14874a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
