package skin.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final Context f104377a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f104378b;

    private m(Context context, TypedArray typedArray) {
        this.f104377a = context;
        this.f104378b = typedArray;
    }

    public static m C(Context context, int i10, int[] iArr) {
        return new m(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static m D(Context context, AttributeSet attributeSet, int[] iArr) {
        return new m(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static m E(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new m(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean A(int i10) {
        return this.f104378b.hasValue(i10);
    }

    public int B() {
        return this.f104378b.length();
    }

    public TypedValue F(int i10) {
        return this.f104378b.peekValue(i10);
    }

    public void G() {
        this.f104378b.recycle();
    }

    public boolean a(int i10, boolean z10) {
        return this.f104378b.getBoolean(i10, z10);
    }

    @RequiresApi(21)
    public int b() {
        return this.f104378b.getChangingConfigurations();
    }

    public int c(int i10, int i11) {
        return this.f104378b.getColor(i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = e.a.a(r2.f104377a, (r0 = r2.f104378b.getResourceId(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.res.ColorStateList d(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.f104378b
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x001a
            android.content.res.TypedArray r0 = r2.f104378b
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x001a
            android.content.Context r1 = r2.f104377a
            android.content.res.ColorStateList r0 = e.a.a(r1, r0)
            if (r0 == 0) goto L_0x001a
            return r0
        L_0x001a:
            android.content.res.TypedArray r0 = r2.f104378b
            android.content.res.ColorStateList r3 = r0.getColorStateList(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.m.d(int):android.content.res.ColorStateList");
    }

    public float e(int i10, float f10) {
        return this.f104378b.getDimension(i10, f10);
    }

    public int f(int i10, int i11) {
        return this.f104378b.getDimensionPixelOffset(i10, i11);
    }

    public int g(int i10, int i11) {
        return this.f104378b.getDimensionPixelSize(i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r2.f104378b.getResourceId(r3, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.drawable.Drawable h(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.f104378b
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x0018
            android.content.res.TypedArray r0 = r2.f104378b
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x0018
            android.content.Context r3 = r2.f104377a
            android.graphics.drawable.Drawable r3 = e.a.b(r3, r0)
            return r3
        L_0x0018:
            android.content.res.TypedArray r0 = r2.f104378b
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.m.h(int):android.graphics.drawable.Drawable");
    }

    public float i(int i10, float f10) {
        return this.f104378b.getFloat(i10, f10);
    }

    public float j(int i10, int i11, int i12, float f10) {
        return this.f104378b.getFraction(i10, i11, i12, f10);
    }

    public int k(int i10) {
        return this.f104378b.getIndex(i10);
    }

    public int l() {
        return this.f104378b.getIndexCount();
    }

    public int m(int i10, int i11) {
        return this.f104378b.getInt(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f104378b.getInteger(i10, i11);
    }

    public int o(int i10, int i11) {
        return this.f104378b.getLayoutDimension(i10, i11);
    }

    public int p(int i10, String str) {
        return this.f104378b.getLayoutDimension(i10, str);
    }

    public String q(int i10) {
        return this.f104378b.getNonResourceString(i10);
    }

    public String r() {
        return this.f104378b.getPositionDescription();
    }

    public int s(int i10, int i11) {
        return this.f104378b.getResourceId(i10, i11);
    }

    public Resources t() {
        return this.f104378b.getResources();
    }

    public String u(int i10) {
        return this.f104378b.getString(i10);
    }

    public CharSequence v(int i10) {
        return this.f104378b.getText(i10);
    }

    public CharSequence[] w(int i10) {
        return this.f104378b.getTextArray(i10);
    }

    public int x(int i10) {
        return this.f104378b.getType(i10);
    }

    public boolean y(int i10, TypedValue typedValue) {
        return this.f104378b.getValue(i10, typedValue);
    }

    public TypedArray z() {
        return this.f104378b;
    }
}
