package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.XmlRes;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import x.a;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f8821a = new ThreadLocal<>();

    private m() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0016  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList a(@androidx.annotation.NonNull android.content.Context r4, @androidx.annotation.NonNull android.content.res.Resources r5, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r6, @androidx.annotation.Nullable android.content.res.Resources.Theme r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r6)
        L_0x0004:
            int r1 = r6.next()
            r2 = 2
            if (r1 == r2) goto L_0x000f
            r3 = 1
            if (r1 == r3) goto L_0x000f
            goto L_0x0004
        L_0x000f:
            if (r1 != r2) goto L_0x0016
            android.content.res.ColorStateList r4 = b(r4, r5, r6, r0, r7)
            return r4
        L_0x0016:
            org.xmlpull.v1.XmlPullParserException r4 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r5 = "No start tag found"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.m.a(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }

    @NonNull
    public static ColorStateList b(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(context, resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    @NonNull
    private static TypedValue c() {
        ThreadLocal<TypedValue> threadLocal = f8821a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @Nullable
    public static ColorStateList d(@NonNull Context context, @NonNull Resources resources, @XmlRes int i10, @Nullable Resources.Theme theme) {
        try {
            return a(context, resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object[]] */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        if (r10.hasValue(r12) != false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0083, code lost:
        if (r10.hasValue(r12) != false) goto L_0x0088;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0099  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.content.res.ColorStateList e(@androidx.annotation.NonNull android.content.Context r18, @androidx.annotation.NonNull android.content.res.Resources r19, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r20, @androidx.annotation.NonNull android.util.AttributeSet r21, @androidx.annotation.Nullable android.content.res.Resources.Theme r22) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = r22
            int r4 = r20.getDepth()
            r5 = 1
            int r4 = r4 + r5
            r6 = 20
            int[][] r7 = new int[r6][]
            int[] r6 = new int[r6]
            r9 = 0
        L_0x0015:
            int r10 = r20.next()
            if (r10 == r5) goto L_0x00df
            int r11 = r20.getDepth()
            if (r11 >= r4) goto L_0x0024
            r12 = 3
            if (r10 == r12) goto L_0x00df
        L_0x0024:
            r12 = 2
            if (r10 != r12) goto L_0x00da
            if (r11 > r4) goto L_0x00da
            java.lang.String r10 = r20.getName()
            java.lang.String r11 = "item"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0037
            goto L_0x00da
        L_0x0037:
            int[] r10 = t.a.j.ColorStateListItem
            android.content.res.TypedArray r10 = h(r1, r3, r2, r10)
            int r11 = t.a.j.ColorStateListItem_android_color
            r12 = -1
            int r11 = r10.getResourceId(r11, r12)
            if (r11 == r12) goto L_0x0059
            boolean r12 = f(r1, r11)
            if (r12 != 0) goto L_0x0059
            android.content.res.XmlResourceParser r12 = r1.getXml(r11)     // Catch:{ Exception -> 0x0059 }
            android.content.res.ColorStateList r12 = a(r0, r1, r12, r3)     // Catch:{ Exception -> 0x0059 }
            int r11 = r12.getDefaultColor()     // Catch:{ Exception -> 0x0059 }
            goto L_0x005d
        L_0x0059:
            int r11 = skin.support.content.res.e.e(r0, r11)
        L_0x005d:
            int r12 = t.a.j.ColorStateListItem_android_alpha
            boolean r13 = r10.hasValue(r12)
            r14 = 1065353216(0x3f800000, float:1.0)
            if (r13 == 0) goto L_0x006c
        L_0x0067:
            float r14 = r10.getFloat(r12, r14)
            goto L_0x0075
        L_0x006c:
            int r12 = t.a.j.ColorStateListItem_alpha
            boolean r13 = r10.hasValue(r12)
            if (r13 == 0) goto L_0x0075
            goto L_0x0067
        L_0x0075:
            boolean r12 = androidx.core.os.BuildCompat.i()
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r12 == 0) goto L_0x0086
            int r12 = t.a.j.ColorStateListItem_android_lStar
            boolean r15 = r10.hasValue(r12)
            if (r15 == 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            int r12 = t.a.j.ColorStateListItem_lStar
        L_0x0088:
            float r12 = r10.getFloat(r12, r13)
            r10.recycle()
            int r10 = r21.getAttributeCount()
            int[] r13 = new int[r10]
            r5 = 0
            r15 = 0
        L_0x0097:
            if (r15 >= r10) goto L_0x00c5
            int r8 = r2.getAttributeNameResource(r15)
            r0 = 16843173(0x10101a5, float:2.3694738E-38)
            if (r8 == r0) goto L_0x00c0
            r0 = 16843551(0x101031f, float:2.3695797E-38)
            if (r8 == r0) goto L_0x00c0
            int r0 = t.a.C0184a.alpha
            if (r8 == r0) goto L_0x00c0
            int r0 = t.a.C0184a.lStar
            if (r8 == r0) goto L_0x00c0
            int r0 = r5 + 1
            r16 = r0
            r0 = 0
            boolean r17 = r2.getAttributeBooleanValue(r15, r0)
            if (r17 == 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            int r8 = -r8
        L_0x00bc:
            r13[r5] = r8
            r5 = r16
        L_0x00c0:
            int r15 = r15 + 1
            r0 = r18
            goto L_0x0097
        L_0x00c5:
            int[] r0 = android.util.StateSet.trimStateSet(r13, r5)
            int r5 = g(r11, r14, r12)
            int[] r6 = androidx.core.content.res.g.a(r6, r9, r5)
            java.lang.Object[] r0 = androidx.core.content.res.g.c(r7, r9, r0)
            r7 = r0
            int[][] r7 = (int[][]) r7
            int r9 = r9 + 1
        L_0x00da:
            r5 = 1
            r0 = r18
            goto L_0x0015
        L_0x00df:
            int[] r0 = new int[r9]
            int[][] r1 = new int[r9][]
            r2 = 0
            java.lang.System.arraycopy(r6, r2, r0, r2, r9)
            java.lang.System.arraycopy(r7, r2, r1, r2, r9)
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.m.e(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }

    private static boolean f(@NonNull Resources resources, @ColorRes int i10) {
        TypedValue c10 = c();
        resources.getValue(i10, c10, true);
        int i11 = c10.type;
        return i11 >= 28 && i11 <= 31;
    }

    @ColorInt
    private static int g(@ColorInt int i10, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 100.0d) float f11) {
        boolean z10 = f11 >= 0.0f && f11 <= 100.0f;
        if (f10 == 1.0f && !z10) {
            return i10;
        }
        int e10 = a.e((int) ((((float) Color.alpha(i10)) * f10) + 0.5f), 0, 255);
        if (z10) {
            a c10 = a.c(i10);
            i10 = a.p(c10.j(), c10.i(), f11);
        }
        return (i10 & 16777215) | (e10 << 24);
    }

    private static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
