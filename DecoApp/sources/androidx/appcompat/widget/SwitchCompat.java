package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.text.EmojiCompat;
import d.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

public class SwitchCompat extends CompoundButton implements j0 {
    private static final String V1 = "android.widget.Switch";

    /* renamed from: b2  reason: collision with root package name */
    private static final int f1271b2 = 1;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f1272i1 = 250;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f1273i2 = 2;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f1274v1 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f1275v2 = 3;

    /* renamed from: w2  reason: collision with root package name */
    private static final Property<SwitchCompat, Float> f1276w2 = new a(Float.class, "thumbPos");

    /* renamed from: x1  reason: collision with root package name */
    private static final int f1277x1 = 1;

    /* renamed from: x2  reason: collision with root package name */
    private static final int[] f1278x2 = {16842912};

    /* renamed from: y1  reason: collision with root package name */
    private static final int f1279y1 = 2;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private final TextPaint I;
    private ColorStateList J;
    private Layout K;
    private Layout L;
    @Nullable
    private TransformationMethod M;
    ObjectAnimator P;
    private final r Q;
    @NonNull
    private i S;
    @Nullable
    private c W;

    /* renamed from: a  reason: collision with root package name */
    private Drawable f1280a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f1281b;

    /* renamed from: b1  reason: collision with root package name */
    private final Rect f1282b1;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f1283c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1284d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1285e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1286f;

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f1287g;

    /* renamed from: h  reason: collision with root package name */
    private PorterDuff.Mode f1288h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1289i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1290j;

    /* renamed from: k  reason: collision with root package name */
    private int f1291k;

    /* renamed from: l  reason: collision with root package name */
    private int f1292l;

    /* renamed from: m  reason: collision with root package name */
    private int f1293m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1294n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f1295o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f1296p;

    /* renamed from: q  reason: collision with root package name */
    private CharSequence f1297q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f1298r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1299s;

    /* renamed from: t  reason: collision with root package name */
    private int f1300t;

    /* renamed from: u  reason: collision with root package name */
    private int f1301u;

    /* renamed from: v  reason: collision with root package name */
    private float f1302v;

    /* renamed from: w  reason: collision with root package name */
    private float f1303w;

    /* renamed from: x  reason: collision with root package name */
    private VelocityTracker f1304x;

    /* renamed from: y  reason: collision with root package name */
    private int f1305y;

    /* renamed from: z  reason: collision with root package name */
    float f1306z;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1306z);
        }

        /* renamed from: b */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    @RequiresApi(18)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(ObjectAnimator objectAnimator, boolean z10) {
            objectAnimator.setAutoCancel(z10);
        }
    }

    static class c extends EmojiCompat.e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<SwitchCompat> f1307a;

        c(SwitchCompat switchCompat) {
            this.f1307a = new WeakReference(switchCompat);
        }

        public void a(@Nullable Throwable th2) {
            SwitchCompat switchCompat = this.f1307a.get();
            if (switchCompat != null) {
                switchCompat.k();
            }
        }

        public void b() {
            SwitchCompat switchCompat = this.f1307a.get();
            if (switchCompat != null) {
                switchCompat.k();
            }
        }
    }

    public SwitchCompat(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.switchStyle);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1281b = null;
        this.f1283c = null;
        this.f1284d = false;
        this.f1285e = false;
        this.f1287g = null;
        this.f1288h = null;
        this.f1289i = false;
        this.f1290j = false;
        this.f1304x = VelocityTracker.obtain();
        this.H = true;
        this.f1282b1 = new Rect();
        z0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = a.m.SwitchCompat;
        e1 G2 = e1.G(context, attributeSet, iArr, i10, 0);
        ViewCompat.z1(this, context, iArr, attributeSet, G2.B(), i10, 0);
        Drawable h10 = G2.h(a.m.SwitchCompat_android_thumb);
        this.f1280a = h10;
        if (h10 != null) {
            h10.setCallback(this);
        }
        Drawable h11 = G2.h(a.m.SwitchCompat_track);
        this.f1286f = h11;
        if (h11 != null) {
            h11.setCallback(this);
        }
        setTextOnInternal(G2.x(a.m.SwitchCompat_android_textOn));
        setTextOffInternal(G2.x(a.m.SwitchCompat_android_textOff));
        this.f1299s = G2.a(a.m.SwitchCompat_showText, true);
        this.f1291k = G2.g(a.m.SwitchCompat_thumbTextPadding, 0);
        this.f1292l = G2.g(a.m.SwitchCompat_switchMinWidth, 0);
        this.f1293m = G2.g(a.m.SwitchCompat_switchPadding, 0);
        this.f1294n = G2.a(a.m.SwitchCompat_splitTrack, false);
        ColorStateList d10 = G2.d(a.m.SwitchCompat_thumbTint);
        if (d10 != null) {
            this.f1281b = d10;
            this.f1284d = true;
        }
        PorterDuff.Mode e10 = g0.e(G2.o(a.m.SwitchCompat_thumbTintMode, -1), (PorterDuff.Mode) null);
        if (this.f1283c != e10) {
            this.f1283c = e10;
            this.f1285e = true;
        }
        if (this.f1284d || this.f1285e) {
            c();
        }
        ColorStateList d11 = G2.d(a.m.SwitchCompat_trackTint);
        if (d11 != null) {
            this.f1287g = d11;
            this.f1289i = true;
        }
        PorterDuff.Mode e11 = g0.e(G2.o(a.m.SwitchCompat_trackTintMode, -1), (PorterDuff.Mode) null);
        if (this.f1288h != e11) {
            this.f1288h = e11;
            this.f1290j = true;
        }
        if (this.f1289i || this.f1290j) {
            d();
        }
        int u10 = G2.u(a.m.SwitchCompat_switchTextAppearance, 0);
        if (u10 != 0) {
            setSwitchTextAppearance(context, u10);
        }
        r rVar = new r(this);
        this.Q = rVar;
        rVar.m(attributeSet, i10);
        G2.I();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1301u = viewConfiguration.getScaledTouchSlop();
        this.f1305y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private void a(boolean z10) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f1276w2, new float[]{z10 ? 1.0f : 0.0f});
        this.P = ofFloat;
        ofFloat.setDuration(250);
        b.a(this.P, true);
        this.P.start();
    }

    private void c() {
        Drawable drawable = this.f1280a;
        if (drawable == null) {
            return;
        }
        if (this.f1284d || this.f1285e) {
            Drawable mutate = d.r(drawable).mutate();
            this.f1280a = mutate;
            if (this.f1284d) {
                d.o(mutate, this.f1281b);
            }
            if (this.f1285e) {
                d.p(this.f1280a, this.f1283c);
            }
            if (this.f1280a.isStateful()) {
                this.f1280a.setState(getDrawableState());
            }
        }
    }

    private void d() {
        Drawable drawable = this.f1286f;
        if (drawable == null) {
            return;
        }
        if (this.f1289i || this.f1290j) {
            Drawable mutate = d.r(drawable).mutate();
            this.f1286f = mutate;
            if (this.f1289i) {
                d.o(mutate, this.f1287g);
            }
            if (this.f1290j) {
                d.p(this.f1286f, this.f1288h);
            }
            if (this.f1286f.isStateful()) {
                this.f1286f.setState(getDrawableState());
            }
        }
    }

    private void e() {
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void f(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private static float g(float f10, float f11, float f12) {
        return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.S == null) {
            this.S = new i(this);
        }
        return this.S;
    }

    private boolean getTargetCheckedState() {
        return this.f1306z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((p1.b(this) ? 1.0f - this.f1306z : this.f1306z) * ((float) getThumbScrollRange())) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1286f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f1282b1;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1280a;
        Rect d10 = drawable2 != null ? g0.d(drawable2) : g0.f1452c;
        return ((((this.A - this.C) - rect.left) - rect.right) - d10.left) - d10.right;
    }

    @Nullable
    private CharSequence h(@Nullable CharSequence charSequence) {
        TransformationMethod f10 = getEmojiTextViewHelper().f(this.M);
        return f10 != null ? f10.getTransformation(charSequence, this) : charSequence;
    }

    private boolean i(float f10, float f11) {
        if (this.f1280a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1280a.getPadding(this.f1282b1);
        int i10 = this.E;
        int i11 = this.f1301u;
        int i12 = i10 - i11;
        int i13 = (this.D + thumbOffset) - i11;
        Rect rect = this.f1282b1;
        return f10 > ((float) i13) && f10 < ((float) ((((this.C + i13) + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.G + i11));
    }

    private Layout j(CharSequence charSequence) {
        TextPaint textPaint = this.I;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1297q;
            if (charSequence == null) {
                charSequence = getResources().getString(a.k.abc_capital_off);
            }
            ViewCompat.q2(this, charSequence);
        }
    }

    private void m() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1295o;
            if (charSequence == null) {
                charSequence = getResources().getString(a.k.abc_capital_on);
            }
            ViewCompat.q2(this, charSequence);
        }
    }

    private void n(int i10, int i11) {
        setSwitchTypeface(i10 != 1 ? i10 != 2 ? i10 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i11);
    }

    private void o() {
        if (this.W == null && this.S.b() && EmojiCompat.n()) {
            EmojiCompat b10 = EmojiCompat.b();
            int f10 = b10.f();
            if (f10 == 3 || f10 == 0) {
                c cVar = new c(this);
                this.W = cVar;
                b10.y(cVar);
            }
        }
    }

    private void p(MotionEvent motionEvent) {
        this.f1300t = 0;
        boolean z10 = true;
        boolean z11 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z11) {
            this.f1304x.computeCurrentVelocity(1000);
            float xVelocity = this.f1304x.getXVelocity();
            if (Math.abs(xVelocity) <= ((float) this.f1305y)) {
                z10 = getTargetCheckedState();
            } else if (!p1.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z10 = false;
            }
        } else {
            z10 = isChecked;
        }
        if (z10 != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z10);
        f(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f1297q = charSequence;
        this.f1298r = h(charSequence);
        this.L = null;
        if (this.f1299s) {
            o();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1295o = charSequence;
        this.f1296p = h(charSequence);
        this.K = null;
        if (this.f1299s) {
            o();
        }
    }

    public boolean b() {
        return getEmojiTextViewHelper().b();
    }

    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f1282b1;
        int i12 = this.D;
        int i13 = this.E;
        int i14 = this.F;
        int i15 = this.G;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f1280a;
        Rect d10 = drawable != null ? g0.d(drawable) : g0.f1452c;
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (d10 != null) {
                int i17 = d10.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = d10.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = d10.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = d10.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                    this.f1286f.setBounds(i12, i10, i14, i11);
                }
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f1286f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f1280a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.C + rect.right;
            this.f1280a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                d.l(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f1280a;
        if (drawable != null) {
            d.k(drawable, f10, f11);
        }
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null) {
            d.k(drawable2, f10, f11);
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1280a;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null && drawable2.isStateful()) {
            z10 |= drawable2.setState(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    public int getCompoundPaddingLeft() {
        if (!p1.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1293m : compoundPaddingLeft;
    }

    public int getCompoundPaddingRight() {
        if (p1.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1293m : compoundPaddingRight;
    }

    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.G(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f1299s;
    }

    public boolean getSplitTrack() {
        return this.f1294n;
    }

    public int getSwitchMinWidth() {
        return this.f1292l;
    }

    public int getSwitchPadding() {
        return this.f1293m;
    }

    public CharSequence getTextOff() {
        return this.f1297q;
    }

    public CharSequence getTextOn() {
        return this.f1295o;
    }

    public Drawable getThumbDrawable() {
        return this.f1280a;
    }

    /* access modifiers changed from: protected */
    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getThumbPosition() {
        return this.f1306z;
    }

    public int getThumbTextPadding() {
        return this.f1291k;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f1281b;
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.f1283c;
    }

    public Drawable getTrackDrawable() {
        return this.f1286f;
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f1287g;
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.f1288h;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1280a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.P.end();
            this.P = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void k() {
        setTextOnInternal(this.f1295o);
        setTextOffInternal(this.f1297q);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f1278x2);
        }
        return onCreateDrawableState;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        Rect rect = this.f1282b1;
        Drawable drawable = this.f1286f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i11 = this.E;
        int i12 = this.G;
        int i13 = i11 + rect.top;
        int i14 = i12 - rect.bottom;
        Drawable drawable2 = this.f1280a;
        if (drawable != null) {
            if (!this.f1294n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect d10 = g0.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d10.left;
                rect.right -= d10.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.K : this.L;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                this.I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i10 = bounds.left + bounds.right;
            } else {
                i10 = getWidth();
            }
            canvas.translate((float) ((i10 / 2) - (layout.getWidth() / 2)), (float) (((i13 + i14) / 2) - (layout.getHeight() / 2)));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(V1);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(V1);
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1295o : this.f1297q;
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(text);
                sb2.append(' ');
                sb2.append(charSequence);
                accessibilityNodeInfo.setText(sb2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        super.onLayout(z10, i10, i11, i12, i13);
        int i20 = 0;
        if (this.f1280a != null) {
            Rect rect = this.f1282b1;
            Drawable drawable = this.f1286f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect d10 = g0.d(this.f1280a);
            i14 = Math.max(0, d10.left - rect.left);
            i20 = Math.max(0, d10.right - rect.right);
        } else {
            i14 = 0;
        }
        if (p1.b(this)) {
            i16 = getPaddingLeft() + i14;
            i15 = ((this.A + i16) - i14) - i20;
        } else {
            i15 = (getWidth() - getPaddingRight()) - i20;
            i16 = (i15 - this.A) + i14 + i20;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            i19 = this.B;
            i18 = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i19 / 2);
        } else if (gravity != 80) {
            i18 = getPaddingTop();
            i19 = this.B;
        } else {
            i17 = getHeight() - getPaddingBottom();
            i18 = i17 - this.B;
            this.D = i16;
            this.E = i18;
            this.G = i17;
            this.F = i15;
        }
        i17 = i19 + i18;
        this.D = i16;
        this.E = i18;
        this.G = i17;
        this.F = i15;
    }

    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        if (this.f1299s) {
            if (this.K == null) {
                this.K = j(this.f1296p);
            }
            if (this.L == null) {
                this.L = j(this.f1298r);
            }
        }
        Rect rect = this.f1282b1;
        Drawable drawable = this.f1280a;
        int i14 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i13 = (this.f1280a.getIntrinsicWidth() - rect.left) - rect.right;
            i12 = this.f1280a.getIntrinsicHeight();
        } else {
            i13 = 0;
            i12 = 0;
        }
        this.C = Math.max(this.f1299s ? Math.max(this.K.getWidth(), this.L.getWidth()) + (this.f1291k * 2) : 0, i13);
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i14 = this.f1286f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i15 = rect.left;
        int i16 = rect.right;
        Drawable drawable3 = this.f1280a;
        if (drawable3 != null) {
            Rect d10 = g0.d(drawable3);
            i15 = Math.max(i15, d10.left);
            i16 = Math.max(i16, d10.right);
        }
        int max = this.H ? Math.max(this.f1292l, (this.C * 2) + i15 + i16) : this.f1292l;
        int max2 = Math.max(i14, i12);
        this.A = max;
        this.B = max2;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1295o : this.f1297q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        if (r0 != 3) goto L_0x00b7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f1304x
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L_0x009d
            r2 = 2
            if (r0 == r1) goto L_0x0089
            if (r0 == r2) goto L_0x0016
            r3 = 3
            if (r0 == r3) goto L_0x0089
            goto L_0x00b7
        L_0x0016:
            int r0 = r6.f1300t
            if (r0 == r1) goto L_0x0055
            if (r0 == r2) goto L_0x001e
            goto L_0x00b7
        L_0x001e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f1302v
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L_0x0032
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L_0x003b
        L_0x0032:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0038
            r2 = r3
            goto L_0x003b
        L_0x0038:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r0
        L_0x003b:
            boolean r0 = androidx.appcompat.widget.p1.b(r6)
            if (r0 == 0) goto L_0x0042
            float r2 = -r2
        L_0x0042:
            float r0 = r6.f1306z
            float r0 = r0 + r2
            float r0 = g(r0, r4, r3)
            float r2 = r6.f1306z
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0054
            r6.f1302v = r7
            r6.setThumbPosition(r0)
        L_0x0054:
            return r1
        L_0x0055:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f1302v
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1301u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L_0x007b
            float r4 = r6.f1303w
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1301u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b7
        L_0x007b:
            r6.f1300t = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f1302v = r0
            r6.f1303w = r3
            return r1
        L_0x0089:
            int r0 = r6.f1300t
            if (r0 != r2) goto L_0x0094
            r6.p(r7)
            super.onTouchEvent(r7)
            return r1
        L_0x0094:
            r0 = 0
            r6.f1300t = r0
            android.view.VelocityTracker r0 = r6.f1304x
            r0.clear()
            goto L_0x00b7
        L_0x009d:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto L_0x00b7
            boolean r3 = r6.i(r0, r2)
            if (r3 == 0) goto L_0x00b7
            r6.f1300t = r1
            r6.f1302v = r0
            r6.f1303w = r2
        L_0x00b7:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean isChecked = isChecked();
        if (isChecked) {
            m();
        } else {
            l();
        }
        if (getWindowToken() == null || !ViewCompat.U0(this)) {
            e();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        a(isChecked);
    }

    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.H(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
        setTextOnInternal(this.f1295o);
        setTextOffInternal(this.f1297q);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public final void setEnforceSwitchWidth(boolean z10) {
        this.H = z10;
        invalidate();
    }

    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f1299s != z10) {
            this.f1299s = z10;
            requestLayout();
            if (z10) {
                o();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f1294n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f1292l = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f1293m = i10;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i10) {
        e1 E2 = e1.E(context, i10, a.m.TextAppearance);
        ColorStateList d10 = E2.d(a.m.TextAppearance_android_textColor);
        if (d10 == null) {
            d10 = getTextColors();
        }
        this.J = d10;
        int g10 = E2.g(a.m.TextAppearance_android_textSize, 0);
        if (g10 != 0) {
            float f10 = (float) g10;
            if (f10 != this.I.getTextSize()) {
                this.I.setTextSize(f10);
                requestLayout();
            }
        }
        n(E2.o(a.m.TextAppearance_android_typeface, -1), E2.o(a.m.TextAppearance_android_textStyle, -1));
        this.M = E2.a(a.m.TextAppearance_textAllCaps, false) ? new g.a(getContext()) : null;
        setTextOnInternal(this.f1295o);
        setTextOffInternal(this.f1297q);
        E2.I();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.I.getTypeface() != null && !this.I.getTypeface().equals(typeface)) || (this.I.getTypeface() == null && typeface != null)) {
            this.I.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setSwitchTypeface(Typeface typeface, int i10) {
        float f10 = 0.0f;
        boolean z10 = false;
        if (i10 > 0) {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(defaultFromStyle);
            int i11 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i10;
            TextPaint textPaint = this.I;
            if ((i11 & 1) != 0) {
                z10 = true;
            }
            textPaint.setFakeBoldText(z10);
            TextPaint textPaint2 = this.I;
            if ((i11 & 2) != 0) {
                f10 = -0.25f;
            }
            textPaint2.setTextSkewX(f10);
            return;
        }
        this.I.setFakeBoldText(false);
        this.I.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked()) {
            l();
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1280a;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f1280a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    /* access modifiers changed from: package-private */
    public void setThumbPosition(float f10) {
        this.f1306z = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(e.a.b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f1291k = i10;
        requestLayout();
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f1281b = colorStateList;
        this.f1284d = true;
        c();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1283c = mode;
        this.f1285e = true;
        c();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1286f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f1286f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(e.a.b(getContext(), i10));
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f1287g = colorStateList;
        this.f1289i = true;
        d();
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1288h = mode;
        this.f1290j = true;
        d();
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1280a || drawable == this.f1286f;
    }
}
