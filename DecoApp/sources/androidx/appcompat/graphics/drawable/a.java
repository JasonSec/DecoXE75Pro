package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.b;
import androidx.appcompat.graphics.drawable.d;
import androidx.appcompat.widget.r0;
import androidx.collection.h;
import androidx.collection.m;
import androidx.core.content.res.q;
import androidx.core.graphics.drawable.p;
import androidx.vectordrawable.graphics.drawable.i;
import f.a;
import f.b;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class a extends d implements p {
    private static final String A = "item";
    private static final String B = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    private static final String C = ": <transition> tag requires 'fromId' & 'toId' attributes";
    private static final String D = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* renamed from: y  reason: collision with root package name */
    private static final String f530y = "a";

    /* renamed from: z  reason: collision with root package name */
    private static final String f531z = "transition";

    /* renamed from: t  reason: collision with root package name */
    private c f532t;

    /* renamed from: u  reason: collision with root package name */
    private g f533u;

    /* renamed from: v  reason: collision with root package name */
    private int f534v;

    /* renamed from: w  reason: collision with root package name */
    private int f535w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f536x;

    private static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        private final Animatable f537a;

        b(Animatable animatable) {
            super();
            this.f537a = animatable;
        }

        public void c() {
            this.f537a.start();
        }

        public void d() {
            this.f537a.stop();
        }
    }

    static class c extends d.a {
        private static final long M = 4294967296L;
        private static final long N = 8589934592L;
        h<Long> K;
        m<Integer> L;

        c(@Nullable c cVar, @NonNull a aVar, @Nullable Resources resources) {
            super(cVar, aVar, resources);
            m<Integer> mVar;
            if (cVar != null) {
                this.K = cVar.K;
                mVar = cVar.L;
            } else {
                this.K = new h<>();
                mVar = new m<>();
            }
            this.L = mVar;
        }

        private static long H(int i10, int i11) {
            return ((long) i11) | (((long) i10) << 32);
        }

        /* access modifiers changed from: package-private */
        public int F(@NonNull int[] iArr, @NonNull Drawable drawable, int i10) {
            int D = super.D(iArr, drawable);
            this.L.p(D, Integer.valueOf(i10));
            return D;
        }

        /* access modifiers changed from: package-private */
        public int G(int i10, int i11, @NonNull Drawable drawable, boolean z10) {
            int a10 = super.a(drawable);
            long H = H(i10, i11);
            long j10 = z10 ? N : 0;
            long j11 = (long) a10;
            this.K.a(H, Long.valueOf(j11 | j10));
            if (z10) {
                this.K.a(H(i11, i10), Long.valueOf(M | j11 | j10));
            }
            return a10;
        }

        /* access modifiers changed from: package-private */
        public int I(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return this.L.j(i10, 0).intValue();
        }

        /* access modifiers changed from: package-private */
        public int J(@NonNull int[] iArr) {
            int E = super.E(iArr);
            return E >= 0 ? E : super.E(StateSet.WILD_CARD);
        }

        /* access modifiers changed from: package-private */
        public int K(int i10, int i11) {
            return (int) this.K.j(H(i10, i11), -1L).longValue();
        }

        /* access modifiers changed from: package-private */
        public boolean L(int i10, int i11) {
            return (this.K.j(H(i10, i11), -1L).longValue() & M) != 0;
        }

        /* access modifiers changed from: package-private */
        public boolean M(int i10, int i11) {
            return (this.K.j(H(i10, i11), -1L).longValue() & N) != 0;
        }

        @NonNull
        public Drawable newDrawable() {
            return new a(this, (Resources) null);
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }

        /* access modifiers changed from: package-private */
        public void v() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }
    }

    private static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.c f538a;

        d(androidx.vectordrawable.graphics.drawable.c cVar) {
            super();
            this.f538a = cVar;
        }

        public void c() {
            this.f538a.start();
        }

        public void d() {
            this.f538a.stop();
        }
    }

    private static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ObjectAnimator f539a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f540b;

        e(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z10 ? numberOfFrames - 1 : 0;
            int i11 = z10 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z10);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", new int[]{i10, i11});
            a.b.a(ofInt, true);
            ofInt.setDuration((long) fVar.a());
            ofInt.setInterpolator(fVar);
            this.f540b = z11;
            this.f539a = ofInt;
        }

        public boolean a() {
            return this.f540b;
        }

        public void b() {
            this.f539a.reverse();
        }

        public void c() {
            this.f539a.start();
        }

        public void d() {
            this.f539a.cancel();
        }
    }

    private static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private int[] f541a;

        /* renamed from: b  reason: collision with root package name */
        private int f542b;

        /* renamed from: c  reason: collision with root package name */
        private int f543c;

        f(AnimationDrawable animationDrawable, boolean z10) {
            b(animationDrawable, z10);
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f543c;
        }

        /* access modifiers changed from: package-private */
        public int b(AnimationDrawable animationDrawable, boolean z10) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f542b = numberOfFrames;
            int[] iArr = this.f541a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f541a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f541a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z10 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f543c = i10;
            return i10;
        }

        public float getInterpolation(float f10) {
            int i10 = (int) ((f10 * ((float) this.f543c)) + 0.5f);
            int i11 = this.f542b;
            int[] iArr = this.f541a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (((float) i12) / ((float) i11)) + (i12 < i11 ? ((float) i10) / ((float) this.f543c) : 0.0f);
        }
    }

    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this((c) null, (Resources) null);
    }

    a(@Nullable c cVar, @Nullable Resources resources) {
        super((d.a) null);
        this.f534v = -1;
        this.f535w = -1;
        i(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020 A[Catch:{ IOException | XmlPullParserException -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001b A[Catch:{ IOException | XmlPullParserException -> 0x0028 }] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.appcompat.graphics.drawable.a B(@androidx.annotation.NonNull android.content.Context r6, @androidx.annotation.DrawableRes int r7, @androidx.annotation.Nullable android.content.res.Resources.Theme r8) {
        /*
            java.lang.String r0 = "parser error"
            android.content.res.Resources r1 = r6.getResources()     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            android.content.res.XmlResourceParser r7 = r1.getXml(r7)     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r7)     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
        L_0x000e:
            int r3 = r7.next()     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            r4 = 2
            if (r3 == r4) goto L_0x0019
            r5 = 1
            if (r3 == r5) goto L_0x0019
            goto L_0x000e
        L_0x0019:
            if (r3 != r4) goto L_0x0020
            androidx.appcompat.graphics.drawable.a r6 = C(r6, r1, r7, r2, r8)     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            return r6
        L_0x0020:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
            throw r6     // Catch:{ XmlPullParserException -> 0x002a, IOException -> 0x0028 }
        L_0x0028:
            r6 = move-exception
            goto L_0x002b
        L_0x002a:
            r6 = move-exception
        L_0x002b:
            java.lang.String r7 = f530y
            android.util.Log.e(r7, r0, r6)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.a.B(android.content.Context, int, android.content.res.Resources$Theme):androidx.appcompat.graphics.drawable.a");
    }

    @NonNull
    public static a C(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.v(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void D() {
        onStateChange(getState());
    }

    private int E(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray s10 = q.s(resources, theme, attributeSet, b.C0160b.AnimatedStateListDrawableItem);
        int resourceId = s10.getResourceId(b.C0160b.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = s10.getResourceId(b.C0160b.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable j10 = resourceId2 > 0 ? r0.h().j(context, resourceId2) : null;
        s10.recycle();
        int[] p10 = p(attributeSet);
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                j10 = xmlPullParser.getName().equals("vector") ? i.f(resources, xmlPullParser, attributeSet, theme) : a.c.a(resources, xmlPullParser, attributeSet, theme);
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + D);
            }
        }
        if (j10 != null) {
            return this.f532t.F(p10, j10, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + D);
    }

    private int F(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray s10 = q.s(resources, theme, attributeSet, b.C0160b.AnimatedStateListDrawableTransition);
        int resourceId = s10.getResourceId(b.C0160b.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = s10.getResourceId(b.C0160b.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = s10.getResourceId(b.C0160b.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable j10 = resourceId3 > 0 ? r0.h().j(context, resourceId3) : null;
        boolean z10 = s10.getBoolean(b.C0160b.AnimatedStateListDrawableTransition_android_reversible, false);
        s10.recycle();
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                j10 = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.c.f(context, resources, xmlPullParser, attributeSet, theme) : a.c.a(resources, xmlPullParser, attributeSet, theme);
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + B);
            }
        }
        if (j10 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + B);
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f532t.G(resourceId, resourceId2, j10, z10);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C);
        }
    }

    private boolean G(int i10) {
        int i11;
        int K;
        g gVar;
        g gVar2 = this.f533u;
        if (gVar2 == null) {
            i11 = d();
        } else if (i10 == this.f534v) {
            return true;
        } else {
            if (i10 != this.f535w || !gVar2.a()) {
                i11 = this.f534v;
                gVar2.d();
            } else {
                gVar2.b();
                this.f534v = this.f535w;
                this.f535w = i10;
                return true;
            }
        }
        this.f533u = null;
        this.f535w = -1;
        this.f534v = -1;
        c cVar = this.f532t;
        int I = cVar.I(i11);
        int I2 = cVar.I(i10);
        if (I2 == 0 || I == 0 || (K = cVar.K(I, I2)) < 0) {
            return false;
        }
        boolean M = cVar.M(I, I2);
        h(K);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            gVar = new e((AnimationDrawable) current, cVar.L(I, I2), M);
        } else if (current instanceof androidx.vectordrawable.graphics.drawable.c) {
            gVar = new d((androidx.vectordrawable.graphics.drawable.c) current);
        } else {
            if (current instanceof Animatable) {
                gVar = new b((Animatable) current);
            }
            return false;
        }
        gVar.c();
        this.f533u = gVar;
        this.f535w = i11;
        this.f534v = i10;
        return true;
    }

    private void w(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals(A)) {
                        E(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals(f531z)) {
                        F(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    private void x(TypedArray typedArray) {
        c cVar = this.f532t;
        cVar.f564d |= a.c.b(typedArray);
        cVar.B(typedArray.getBoolean(b.C0160b.AnimatedStateListDrawableCompat_android_variablePadding, cVar.f569i));
        cVar.x(typedArray.getBoolean(b.C0160b.AnimatedStateListDrawableCompat_android_constantSize, cVar.f572l));
        cVar.y(typedArray.getInt(b.C0160b.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A));
        cVar.z(typedArray.getInt(b.C0160b.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B));
        setDither(typedArray.getBoolean(b.C0160b.AnimatedStateListDrawableCompat_android_dither, cVar.f584x));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: A */
    public c o() {
        return new c(this.f532t, this, (Resources) null);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        super.b();
        this.f536x = false;
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull b.d dVar) {
        super.i(dVar);
        if (dVar instanceof c) {
            this.f532t = (c) dVar;
        }
    }

    public boolean isStateful() {
        return true;
    }

    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f533u;
        if (gVar != null) {
            gVar.d();
            this.f533u = null;
            h(this.f534v);
            this.f534v = -1;
            this.f535w = -1;
        }
    }

    @NonNull
    public Drawable mutate() {
        if (!this.f536x && super.mutate() == this) {
            this.f532t.v();
            this.f536x = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        int J = this.f532t.J(iArr);
        boolean z10 = J != d() && (G(J) || h(J));
        Drawable current = getCurrent();
        return current != null ? z10 | current.setState(iArr) : z10;
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        g gVar = this.f533u;
        if (gVar != null && (visible || z11)) {
            if (z10) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public void v(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray s10 = q.s(resources, theme, attributeSet, b.C0160b.AnimatedStateListDrawableCompat);
        setVisible(s10.getBoolean(b.C0160b.AnimatedStateListDrawableCompat_android_visible, true), true);
        x(s10);
        m(resources);
        s10.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        D();
    }

    public void y(@NonNull int[] iArr, @NonNull Drawable drawable, int i10) {
        androidx.core.util.m.d(drawable);
        this.f532t.F(iArr, drawable, i10);
        onStateChange(getState());
    }

    public <T extends Drawable & Animatable> void z(int i10, int i11, @NonNull T t10, boolean z10) {
        androidx.core.util.m.d(t10);
        this.f532t.G(i10, i11, t10, z10);
    }
}
