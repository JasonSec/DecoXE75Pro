package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.core.content.res.h;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class e1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1429a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f1430b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f1431c;

    @RequiresApi(21)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @DoNotInline
        static int b(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    private e1(Context context, TypedArray typedArray) {
        this.f1429a = context;
        this.f1430b = typedArray;
    }

    public static e1 E(Context context, int i10, int[] iArr) {
        return new e1(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static e1 F(Context context, AttributeSet attributeSet, int[] iArr) {
        return new e1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static e1 G(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new e1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean A(int i10, TypedValue typedValue) {
        return this.f1430b.getValue(i10, typedValue);
    }

    public TypedArray B() {
        return this.f1430b;
    }

    public boolean C(int i10) {
        return this.f1430b.hasValue(i10);
    }

    public int D() {
        return this.f1430b.length();
    }

    public TypedValue H(int i10) {
        return this.f1430b.peekValue(i10);
    }

    public void I() {
        this.f1430b.recycle();
    }

    public boolean a(int i10, boolean z10) {
        return this.f1430b.getBoolean(i10, z10);
    }

    @RequiresApi(21)
    public int b() {
        return a.a(this.f1430b);
    }

    public int c(int i10, int i11) {
        return this.f1430b.getColor(i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = e.a.a(r2.f1429a, (r0 = r2.f1430b.getResourceId(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.res.ColorStateList d(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.f1430b
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x001a
            android.content.res.TypedArray r0 = r2.f1430b
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x001a
            android.content.Context r1 = r2.f1429a
            android.content.res.ColorStateList r0 = e.a.a(r1, r0)
            if (r0 == 0) goto L_0x001a
            return r0
        L_0x001a:
            android.content.res.TypedArray r0 = r2.f1430b
            android.content.res.ColorStateList r3 = r0.getColorStateList(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.e1.d(int):android.content.res.ColorStateList");
    }

    public float e(int i10, float f10) {
        return this.f1430b.getDimension(i10, f10);
    }

    public int f(int i10, int i11) {
        return this.f1430b.getDimensionPixelOffset(i10, i11);
    }

    public int g(int i10, int i11) {
        return this.f1430b.getDimensionPixelSize(i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r2.f1430b.getResourceId(r3, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.drawable.Drawable h(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.f1430b
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x0018
            android.content.res.TypedArray r0 = r2.f1430b
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x0018
            android.content.Context r3 = r2.f1429a
            android.graphics.drawable.Drawable r3 = e.a.b(r3, r0)
            return r3
        L_0x0018:
            android.content.res.TypedArray r0 = r2.f1430b
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.e1.h(int):android.graphics.drawable.Drawable");
    }

    public Drawable i(int i10) {
        int resourceId;
        if (!this.f1430b.hasValue(i10) || (resourceId = this.f1430b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return g.b().d(this.f1429a, resourceId, true);
    }

    public float j(int i10, float f10) {
        return this.f1430b.getFloat(i10, f10);
    }

    @Nullable
    public Typeface k(@StyleableRes int i10, int i11, @Nullable h.g gVar) {
        int resourceId = this.f1430b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1431c == null) {
            this.f1431c = new TypedValue();
        }
        return h.k(this.f1429a, resourceId, this.f1431c, i11, gVar);
    }

    public float l(int i10, int i11, int i12, float f10) {
        return this.f1430b.getFraction(i10, i11, i12, f10);
    }

    public int m(int i10) {
        return this.f1430b.getIndex(i10);
    }

    public int n() {
        return this.f1430b.getIndexCount();
    }

    public int o(int i10, int i11) {
        return this.f1430b.getInt(i10, i11);
    }

    public int p(int i10, int i11) {
        return this.f1430b.getInteger(i10, i11);
    }

    public int q(int i10, int i11) {
        return this.f1430b.getLayoutDimension(i10, i11);
    }

    public int r(int i10, String str) {
        return this.f1430b.getLayoutDimension(i10, str);
    }

    public String s(int i10) {
        return this.f1430b.getNonResourceString(i10);
    }

    public String t() {
        return this.f1430b.getPositionDescription();
    }

    public int u(int i10, int i11) {
        return this.f1430b.getResourceId(i10, i11);
    }

    public Resources v() {
        return this.f1430b.getResources();
    }

    public String w(int i10) {
        return this.f1430b.getString(i10);
    }

    public CharSequence x(int i10) {
        return this.f1430b.getText(i10);
    }

    public CharSequence[] y(int i10) {
        return this.f1430b.getTextArray(i10);
    }

    public int z(int i10) {
        return a.b(this.f1430b, i10);
    }
}
