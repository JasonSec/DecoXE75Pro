package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import d.a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

class x {

    /* renamed from: l  reason: collision with root package name */
    private static final String f1653l = "ACTVAutoSizeHelper";

    /* renamed from: m  reason: collision with root package name */
    private static final RectF f1654m = new RectF();

    /* renamed from: n  reason: collision with root package name */
    private static final int f1655n = 12;

    /* renamed from: o  reason: collision with root package name */
    private static final int f1656o = 112;

    /* renamed from: p  reason: collision with root package name */
    private static final int f1657p = 1;
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: q  reason: collision with root package name */
    private static ConcurrentHashMap<String, Method> f1658q = new ConcurrentHashMap<>();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: r  reason: collision with root package name */
    private static ConcurrentHashMap<String, Field> f1659r = new ConcurrentHashMap<>();

    /* renamed from: s  reason: collision with root package name */
    static final float f1660s = -1.0f;

    /* renamed from: t  reason: collision with root package name */
    private static final int f1661t = 1048576;

    /* renamed from: a  reason: collision with root package name */
    private int f1662a = 0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1663b = false;

    /* renamed from: c  reason: collision with root package name */
    private float f1664c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f1665d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f1666e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    private int[] f1667f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    private boolean f1668g = false;

    /* renamed from: h  reason: collision with root package name */
    private TextPaint f1669h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final TextView f1670i;

    /* renamed from: j  reason: collision with root package name */
    private final Context f1671j;

    /* renamed from: k  reason: collision with root package name */
    private final f f1672k;

    @RequiresApi(16)
    private static final class a {
        private a() {
        }

        @DoNotInline
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, @NonNull TextView textView, @NonNull TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i10, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        @DoNotInline
        static int b(@NonNull TextView textView) {
            return textView.getMaxLines();
        }
    }

    @RequiresApi(18)
    private static final class b {
        private b() {
        }

        @DoNotInline
        static boolean a(@NonNull View view) {
            return view.isInLayout();
        }
    }

    @RequiresApi(23)
    private static final class c {
        private c() {
        }

        @DoNotInline
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull f fVar) {
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                fVar.a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w(x.f1653l, "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return obtain.build();
        }
    }

    @RequiresApi(23)
    private static class d extends f {
        d() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) x.p(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    @RequiresApi(29)
    private static class e extends d {
        e() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        /* access modifiers changed from: package-private */
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class f {
        f() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        /* access modifiers changed from: package-private */
        public boolean b(TextView textView) {
            return ((Boolean) x.p(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    x(@NonNull TextView textView) {
        this.f1670i = textView;
        this.f1671j = textView.getContext();
        this.f1672k = Build.VERSION.SDK_INT >= 29 ? new e() : new d();
    }

    private boolean A(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1670i.getText();
        TransformationMethod transformationMethod = this.f1670i.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f1670i)) == null)) {
            text = transformation;
        }
        int b10 = a.b(this.f1670i);
        o(i10);
        StaticLayout e10 = e(text, (Layout.Alignment) p(this.f1670i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), b10);
        return (b10 == -1 || (e10.getLineCount() <= b10 && e10.getLineEnd(e10.getLineCount() - 1) == text.length())) && ((float) e10.getHeight()) <= rectF.bottom;
    }

    private boolean B() {
        return !(this.f1670i instanceof AppCompatEditText);
    }

    private void C(float f10, float f11, float f12) throws IllegalArgumentException {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        } else if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        } else if (f12 > 0.0f) {
            this.f1662a = 1;
            this.f1665d = f10;
            this.f1666e = f11;
            this.f1664c = f12;
            this.f1668g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
    }

    private static <T> T a(@NonNull Object obj, @NonNull String str, @NonNull T t10) {
        try {
            Field m10 = m(str);
            return m10 == null ? t10 : m10.get(obj);
        } catch (IllegalAccessException e10) {
            Log.w(f1653l, "Failed to access TextView#" + str + " member", e10);
            return t10;
        }
    }

    private int[] c(int[] iArr) {
        if (r0 == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (r0 == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    private void d() {
        this.f1662a = 0;
        this.f1665d = -1.0f;
        this.f1666e = -1.0f;
        this.f1664c = -1.0f;
        this.f1667f = new int[0];
        this.f1663b = false;
    }

    private StaticLayout f(CharSequence charSequence, Layout.Alignment alignment, int i10) {
        return new StaticLayout(charSequence, this.f1669h, i10, alignment, ((Float) a(this.f1670i, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) a(this.f1670i, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) a(this.f1670i, "mIncludePad", Boolean.TRUE)).booleanValue());
    }

    private int g(RectF rectF) {
        int length = this.f1667f.length;
        if (length != 0) {
            int i10 = 1;
            int i11 = length - 1;
            int i12 = 0;
            while (i10 <= i11) {
                int i13 = (i10 + i11) / 2;
                if (A(this.f1667f[i13], rectF)) {
                    int i14 = i13 + 1;
                    i12 = i10;
                    i10 = i14;
                } else {
                    i12 = i13 - 1;
                    i11 = i12;
                }
            }
            return this.f1667f[i12];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @Nullable
    private static Field m(@NonNull String str) {
        try {
            Field field = f1659r.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f1659r.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e10) {
            Log.w(f1653l, "Failed to access TextView#" + str + " member", e10);
            return null;
        }
    }

    @Nullable
    private static Method n(@NonNull String str) {
        try {
            Method method = f1658q.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1658q.put(str, method);
            }
            return method;
        } catch (Exception e10) {
            Log.w(f1653l, "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    static <T> T p(@NonNull Object obj, @NonNull String str, @NonNull T t10) {
        try {
            return n(str).invoke(obj, new Object[0]);
        } catch (Exception e10) {
            Log.w(f1653l, "Failed to invoke TextView#" + str + "() method", e10);
            return t10;
        }
    }

    private void v(float f10) {
        if (f10 != this.f1670i.getPaint().getTextSize()) {
            this.f1670i.getPaint().setTextSize(f10);
            boolean a10 = b.a(this.f1670i);
            if (this.f1670i.getLayout() != null) {
                this.f1663b = false;
                try {
                    Method n10 = n("nullLayouts");
                    if (n10 != null) {
                        n10.invoke(this.f1670i, new Object[0]);
                    }
                } catch (Exception e10) {
                    Log.w(f1653l, "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (!a10) {
                    this.f1670i.requestLayout();
                } else {
                    this.f1670i.forceLayout();
                }
                this.f1670i.invalidate();
            }
        }
    }

    private boolean x() {
        if (!B() || this.f1662a != 1) {
            this.f1663b = false;
        } else {
            if (!this.f1668g || this.f1667f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f1666e - this.f1665d) / this.f1664c))) + 1;
                int[] iArr = new int[floor];
                for (int i10 = 0; i10 < floor; i10++) {
                    iArr[i10] = Math.round(this.f1665d + (((float) i10) * this.f1664c));
                }
                this.f1667f = c(iArr);
            }
            this.f1663b = true;
        }
        return this.f1663b;
    }

    private void y(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1667f = c(iArr);
            z();
        }
    }

    private boolean z() {
        int[] iArr = this.f1667f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f1668g = z10;
        if (z10) {
            this.f1662a = 1;
            this.f1665d = (float) iArr[0];
            this.f1666e = (float) iArr[length - 1];
            this.f1664c = -1.0f;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void b() {
        if (q()) {
            if (this.f1663b) {
                if (this.f1670i.getMeasuredHeight() > 0 && this.f1670i.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f1672k.b(this.f1670i) ? 1048576 : (this.f1670i.getMeasuredWidth() - this.f1670i.getTotalPaddingLeft()) - this.f1670i.getTotalPaddingRight();
                    int height = (this.f1670i.getHeight() - this.f1670i.getCompoundPaddingBottom()) - this.f1670i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f1654m;
                        synchronized (rectF) {
                            rectF.setEmpty();
                            rectF.right = (float) measuredWidth;
                            rectF.bottom = (float) height;
                            float g10 = (float) g(rectF);
                            if (g10 != this.f1670i.getTextSize()) {
                                w(0, g10);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1663b = true;
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public StaticLayout e(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11) {
        return c.a(charSequence, alignment, i10, i11, this.f1670i, this.f1669h, this.f1672k);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int h() {
        return Math.round(this.f1666e);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int i() {
        return Math.round(this.f1665d);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int j() {
        return Math.round(this.f1664c);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int[] k() {
        return this.f1667f;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int l() {
        return this.f1662a;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void o(int i10) {
        TextPaint textPaint = this.f1669h;
        if (textPaint == null) {
            this.f1669h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1669h.set(this.f1670i.getPaint());
        this.f1669h.setTextSize((float) i10);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean q() {
        return B() && this.f1662a != 0;
    }

    /* access modifiers changed from: package-private */
    public void r(@Nullable AttributeSet attributeSet, int i10) {
        int resourceId;
        Context context = this.f1671j;
        int[] iArr = a.m.AppCompatTextView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        TextView textView = this.f1670i;
        ViewCompat.z1(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i10, 0);
        int i11 = a.m.AppCompatTextView_autoSizeTextType;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f1662a = obtainStyledAttributes.getInt(i11, 0);
        }
        int i12 = a.m.AppCompatTextView_autoSizeStepGranularity;
        float dimension = obtainStyledAttributes.hasValue(i12) ? obtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = a.m.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = obtainStyledAttributes.hasValue(i13) ? obtainStyledAttributes.getDimension(i13, -1.0f) : -1.0f;
        int i14 = a.m.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = obtainStyledAttributes.hasValue(i14) ? obtainStyledAttributes.getDimension(i14, -1.0f) : -1.0f;
        int i15 = a.m.AppCompatTextView_autoSizePresetSizes;
        if (obtainStyledAttributes.hasValue(i15) && (resourceId = obtainStyledAttributes.getResourceId(i15, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            y(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!B()) {
            this.f1662a = 0;
        } else if (this.f1662a == 1) {
            if (!this.f1668g) {
                DisplayMetrics displayMetrics = this.f1671j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                C(dimension2, dimension3, dimension);
            }
            x();
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void s(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (B()) {
            DisplayMetrics displayMetrics = this.f1671j.getResources().getDisplayMetrics();
            C(TypedValue.applyDimension(i13, (float) i10, displayMetrics), TypedValue.applyDimension(i13, (float) i11, displayMetrics), TypedValue.applyDimension(i13, (float) i12, displayMetrics));
            if (x()) {
                b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void t(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        if (B()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i10 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1671j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr2[i11] = Math.round(TypedValue.applyDimension(i10, (float) iArr[i11], displayMetrics));
                    }
                }
                this.f1667f = c(iArr2);
                if (!z()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1668g = false;
            }
            if (x()) {
                b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void u(int i10) {
        if (!B()) {
            return;
        }
        if (i10 == 0) {
            d();
        } else if (i10 == 1) {
            DisplayMetrics displayMetrics = this.f1671j.getResources().getDisplayMetrics();
            C(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (x()) {
                b();
            }
        } else {
            throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void w(int i10, float f10) {
        Context context = this.f1671j;
        v(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
