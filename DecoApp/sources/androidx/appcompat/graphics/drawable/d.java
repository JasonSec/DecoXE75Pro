package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.graphics.drawable.b;
import androidx.appcompat.widget.r0;
import androidx.core.content.res.q;
import f.a;
import f.b;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class d extends b {

    /* renamed from: r  reason: collision with root package name */
    private static final String f588r = "StateListDrawableCompat";

    /* renamed from: s  reason: collision with root package name */
    private static final boolean f589s = false;

    /* renamed from: p  reason: collision with root package name */
    private a f590p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f591q;

    static class a extends b.d {
        int[][] J;

        a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[g()][];
            }
        }

        /* access modifiers changed from: package-private */
        public int D(int[] iArr, Drawable drawable) {
            int a10 = a(drawable);
            this.J[a10] = iArr;
            return a10;
        }

        /* access modifiers changed from: package-private */
        public int E(int[] iArr) {
            int[][] iArr2 = this.J;
            int i10 = i();
            for (int i11 = 0; i11 < i10; i11++) {
                if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                    return i11;
                }
            }
            return -1;
        }

        @NonNull
        public Drawable newDrawable() {
            return new d(this, (Resources) null);
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }

        public void r(int i10, int i11) {
            super.r(i10, i11);
            int[][] iArr = new int[i11][];
            System.arraycopy(this.J, 0, iArr, 0, i10);
            this.J = iArr;
        }

        /* access modifiers changed from: package-private */
        public void v() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.J = iArr2;
        }
    }

    public d() {
        this((a) null, (Resources) null);
    }

    d(@Nullable a aVar) {
        if (aVar != null) {
            i(aVar);
        }
    }

    d(a aVar, Resources resources) {
        i(new a(aVar, this, resources));
        onStateChange(getState());
    }

    private void w(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.f590p;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next2 == 3) {
                    return;
                }
                if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                    TypedArray s10 = q.s(resources, theme, attributeSet, b.C0160b.StateListDrawableItem);
                    int resourceId = s10.getResourceId(b.C0160b.StateListDrawableItem_android_drawable, -1);
                    Drawable j10 = resourceId > 0 ? r0.h().j(context, resourceId) : null;
                    s10.recycle();
                    int[] p10 = p(attributeSet);
                    if (j10 == null) {
                        do {
                            next = xmlPullParser.next();
                        } while (next == 4);
                        if (next == 2) {
                            j10 = a.c.a(resources, xmlPullParser, attributeSet, theme);
                        } else {
                            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                    }
                    aVar.D(p10, j10);
                }
            } else {
                return;
            }
        }
    }

    private void x(TypedArray typedArray) {
        a aVar = this.f590p;
        aVar.f564d |= a.c.b(typedArray);
        aVar.f569i = typedArray.getBoolean(b.C0160b.StateListDrawable_android_variablePadding, aVar.f569i);
        aVar.f572l = typedArray.getBoolean(b.C0160b.StateListDrawable_android_constantSize, aVar.f572l);
        aVar.A = typedArray.getInt(b.C0160b.StateListDrawable_android_enterFadeDuration, aVar.A);
        aVar.B = typedArray.getInt(b.C0160b.StateListDrawable_android_exitFadeDuration, aVar.B);
        aVar.f584x = typedArray.getBoolean(b.C0160b.StateListDrawable_android_dither, aVar.f584x);
    }

    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* access modifiers changed from: package-private */
    public void b() {
        super.b();
        this.f591q = false;
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull b.d dVar) {
        super.i(dVar);
        if (dVar instanceof a) {
            this.f590p = (a) dVar;
        }
    }

    public boolean isStateful() {
        return true;
    }

    @NonNull
    public Drawable mutate() {
        if (!this.f591q && super.mutate() == this) {
            this.f590p.v();
            this.f591q = true;
        }
        return this;
    }

    public void n(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.f590p.D(iArr, drawable);
            onStateChange(getState());
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: o */
    public a c() {
        return new a(this.f590p, this, (Resources) null);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int E = this.f590p.E(iArr);
        if (E < 0) {
            E = this.f590p.E(StateSet.WILD_CARD);
        }
        return h(E) || onStateChange;
    }

    /* access modifiers changed from: package-private */
    public int[] p(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i10 = 0;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i11);
            if (!(attributeNameResource == 0 || attributeNameResource == 16842960 || attributeNameResource == 16843161)) {
                int i12 = i10 + 1;
                if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i10] = attributeNameResource;
                i10 = i12;
            }
        }
        return StateSet.trimStateSet(iArr, i10);
    }

    /* access modifiers changed from: package-private */
    public int q() {
        return this.f590p.i();
    }

    /* access modifiers changed from: package-private */
    public Drawable r(int i10) {
        return this.f590p.h(i10);
    }

    /* access modifiers changed from: package-private */
    public int s(int[] iArr) {
        return this.f590p.E(iArr);
    }

    /* access modifiers changed from: package-private */
    public a t() {
        return this.f590p;
    }

    /* access modifiers changed from: package-private */
    public int[] u(int i10) {
        return this.f590p.J[i10];
    }

    public void v(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray s10 = q.s(resources, theme, attributeSet, b.C0160b.StateListDrawable);
        setVisible(s10.getBoolean(b.C0160b.StateListDrawable_android_visible, true), true);
        x(s10);
        m(resources);
        s10.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }
}
