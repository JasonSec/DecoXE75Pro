package com.tplink.design.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 H2\u00020\u0001:\u0002IJB1\b\u0007\u0012\u0006\u0010A\u001a\u00020@\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B\u0012\b\b\u0002\u0010D\u001a\u00020\u0006\u0012\b\b\u0002\u0010E\u001a\u00020\u0006¢\u0006\u0004\bF\u0010GJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J(\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J(\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0016R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0016R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0016R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0016R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0016R\u001c\u00107\u001a\b\u0018\u000104R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R$\u0010?\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006K"}, d2 = {"Lcom/tplink/design/text/TPTextViewDrawable;", "Lcom/google/android/material/textview/MaterialTextView;", "Lkotlin/d1;", "F", "Landroid/graphics/drawable/Drawable;", "drawable", "", "tag", "drawableWidth", "drawableHeight", "E", "getStepNumber", "number", "setStepNumber", "Landroid/graphics/Canvas;", "canvas", "onDraw", "w", "h", "oldw", "oldh", "onSizeChanged", "I", "drawableStartWidth", "i", "drawableTopWidth", "j", "drawableEndWidth", "k", "drawableBottomWidth", "l", "drawableStartHeight", "m", "drawableTopHeight", "n", "drawableEndHeight", "o", "drawableBottomHeight", "", "p", "Z", "alignCenter", "q", "stepNumber", "r", "stepTotal", "s", "mWidth", "t", "mHeight", "u", "drawableMode", "Lcom/tplink/design/text/TPTextViewDrawable$b;", "v", "Lcom/tplink/design/text/TPTextViewDrawable$b;", "stepDrawable", "stepNumberBackgroundEnable", "x", "Ljava/lang/Integer;", "getStepNumberBackgroundTint", "()Ljava/lang/Integer;", "setStepNumberBackgroundTint", "(Ljava/lang/Integer;)V", "stepNumberBackgroundTint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "y", "a", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTextViewDrawable extends MaterialTextView {
    public static final int A = 1;
    public static final int B = 2;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final a f46824y = new a((u) null);

    /* renamed from: z  reason: collision with root package name */
    public static final int f46825z = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f46826h;

    /* renamed from: i  reason: collision with root package name */
    private int f46827i;

    /* renamed from: j  reason: collision with root package name */
    private int f46828j;

    /* renamed from: k  reason: collision with root package name */
    private int f46829k;

    /* renamed from: l  reason: collision with root package name */
    private int f46830l;

    /* renamed from: m  reason: collision with root package name */
    private int f46831m;

    /* renamed from: n  reason: collision with root package name */
    private int f46832n;

    /* renamed from: o  reason: collision with root package name */
    private int f46833o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f46834p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f46835q;

    /* renamed from: r  reason: collision with root package name */
    private int f46836r;

    /* renamed from: s  reason: collision with root package name */
    private int f46837s;

    /* renamed from: t  reason: collision with root package name */
    private int f46838t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public int f46839u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private b f46840v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f46841w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private Integer f46842x;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/design/text/TPTextViewDrawable$a;", "", "", "DRAWABLE_BULLET_POINT", "I", "DRAWABLE_NORMAL", "DRAWABLE_NUMBER", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/tplink/design/text/TPTextViewDrawable$b;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "a", "", "f", "e", "c", "d", "originalPixelSize", "b", "draw", "", "getIntrinsicWidth", "getIntrinsicHeight", "alpha", "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "getOpacity", "", "Ljava/lang/String;", "ltrText", "rtlText", "I", "bulletPointWidth", "<init>", "(Lcom/tplink/design/text/TPTextViewDrawable;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends Drawable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f46843a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f46844b;

        /* renamed from: c  reason: collision with root package name */
        private final int f46845c;

        public b() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(TPTextViewDrawable.this.f46835q);
            sb2.append('.');
            this.f46843a = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append('.');
            sb3.append(TPTextViewDrawable.this.f46835q);
            this.f46844b = sb3.toString();
            this.f46845c = TPTextViewDrawable.this.getResources().getDimensionPixelSize(b.f.tpds_all_dp_6);
        }

        private final void a(Canvas canvas) {
            if (TPTextViewDrawable.this.f46841w) {
                float textSize = TPTextViewDrawable.this.getPaint().getTextSize();
                int color = TPTextViewDrawable.this.getPaint().getColor();
                TextPaint paint = TPTextViewDrawable.this.getPaint();
                Integer stepNumberBackgroundTint = TPTextViewDrawable.this.getStepNumberBackgroundTint();
                f0.m(stepNumberBackgroundTint);
                paint.setColor(stepNumberBackgroundTint.intValue());
                TPTextViewDrawable.this.getPaint().setTextSize(b(textSize));
                canvas.drawOval(0.0f, 0.0f, c(), d(), TPTextViewDrawable.this.getPaint());
                TPTextViewDrawable.this.getPaint().setColor(color);
                canvas.drawText(String.valueOf(TPTextViewDrawable.this.f46835q), (c() - TPTextViewDrawable.this.getPaint().measureText(String.valueOf(TPTextViewDrawable.this.f46835q))) / 2.0f, f(), TPTextViewDrawable.this.getPaint());
                TPTextViewDrawable.this.getPaint().setTextSize(textSize);
                return;
            }
            canvas.drawText(TPTextViewDrawable.this.getResources().getConfiguration().getLayoutDirection() == 1 ? this.f46844b : this.f46843a, 0.0f, f(), TPTextViewDrawable.this.getPaint());
        }

        private final float b(float f10) {
            return TypedValue.applyDimension(2, (f10 / TPTextViewDrawable.this.getContext().getResources().getDisplayMetrics().scaledDensity) - ((float) 2), TPTextViewDrawable.this.getContext().getResources().getDisplayMetrics());
        }

        private final float c() {
            return u.t(e(), TPTextViewDrawable.this.getPaint().measureText(String.valueOf(TPTextViewDrawable.this.f46835q)) + ((float) TPTextViewDrawable.this.getResources().getDimensionPixelSize(b.f.tpds_all_dp_4)));
        }

        private final float d() {
            return TPTextViewDrawable.this.f46839u == 1 ? TPTextViewDrawable.this.f46841w ? c() : e() : (float) this.f46845c;
        }

        private final float e() {
            return TPTextViewDrawable.this.getPaint().getFontMetrics().bottom - TPTextViewDrawable.this.getPaint().getFontMetrics().top;
        }

        private final float f() {
            float f10 = (float) 2;
            return ((d() / f10) + (e() / f10)) - TPTextViewDrawable.this.getPaint().getFontMetrics().bottom;
        }

        public void draw(@NotNull Canvas canvas) {
            f0.p(canvas, "canvas");
            if (TPTextViewDrawable.this.f46839u == 1) {
                a(canvas);
                return;
            }
            canvas.drawOval(0.0f, f(), (float) this.f46845c, f() + ((float) this.f46845c), TPTextViewDrawable.this.getPaint());
        }

        public int getIntrinsicHeight() {
            return (int) (e() * ((float) TPTextViewDrawable.this.getLineCount()));
        }

        public int getIntrinsicWidth() {
            return TPTextViewDrawable.this.f46839u == 1 ? TPTextViewDrawable.this.f46841w ? (int) c() : (int) TPTextViewDrawable.this.getPaint().measureText(this.f46843a) : this.f46845c + TPTextViewDrawable.this.getResources().getDimensionPixelSize(b.f.tpds_all_dp_2);
        }

        public int getOpacity() {
            return -3;
        }

        public void setAlpha(int i10) {
            TPTextViewDrawable.this.getPaint().setAlpha(i10);
        }

        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            TPTextViewDrawable.this.getPaint().setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextViewDrawable(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPTextViewDrawable);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…eable.TPTextViewDrawable)");
        this.f46826h = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableStartWidth, 0);
        this.f46827i = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableTopWidth, 0);
        this.f46828j = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableEndWidth, 0);
        this.f46829k = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableBottomWidth, 0);
        this.f46830l = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableStartHeight, 0);
        this.f46831m = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableTopHeight, 0);
        this.f46832n = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableEndHeight, 0);
        this.f46833o = obtainStyledAttributes.getDimensionPixelSize(b.q.TPTextViewDrawable_drawableBottomHeight, 0);
        this.f46834p = obtainStyledAttributes.getBoolean(b.q.TPTextViewDrawable_isAlignCenter, true);
        this.f46839u = obtainStyledAttributes.getInt(b.q.TPTextViewDrawable_drawableMode, 0);
        this.f46835q = obtainStyledAttributes.getInt(b.q.TPTextViewDrawable_stepNumber, 0);
        this.f46836r = obtainStyledAttributes.getInt(b.q.TPTextViewDrawable_stepTotal, 0);
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPTextViewDrawable_stepNumberBackgroundEnable, false);
        this.f46841w = z10;
        if (z10) {
            this.f46842x = Integer.valueOf(obtainStyledAttributes.getColor(b.q.TPTextViewDrawable_stepNumberBackgroundTint, ContextCompat.getColor(context, b.e.tpds_text_color_secondary_alpha_20)));
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextViewDrawable(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 16842884 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void E(Drawable drawable, int i10, int i11, int i12) {
        int i13;
        int i14;
        int intrinsicWidth = i11 == 0 ? drawable.getIntrinsicWidth() : i11;
        int intrinsicHeight = i12 == 0 ? drawable.getIntrinsicHeight() : i12;
        double intrinsicHeight2 = ((double) drawable.getIntrinsicHeight()) / ((double) drawable.getIntrinsicWidth());
        if (!(i11 == 0 && i12 == 0)) {
            if (i11 == 0) {
                intrinsicWidth = (int) (((double) intrinsicHeight) / intrinsicHeight2);
            }
            if (i12 == 0) {
                intrinsicHeight = (int) (((double) intrinsicWidth) * intrinsicHeight2);
            }
        }
        int i15 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                int i16 = this.f46834p ? 0 : ((-this.f46837s) / 2) + (intrinsicWidth / 2);
                intrinsicWidth += i16;
                i14 = intrinsicHeight + 0;
                i15 = i16;
                i13 = 0;
            } else if (i10 != 2) {
                i13 = 0;
                intrinsicWidth = 0;
                i14 = 0;
            }
            drawable.setBounds(i15, i13, intrinsicWidth, i14);
        }
        i13 = this.f46834p ? 0 : (((-getLineCount()) * getLineHeight()) / 2) + (getLineHeight() / 2);
        i14 = intrinsicHeight + i13;
        drawable.setBounds(i15, i13, intrinsicWidth, i14);
    }

    private final void F() {
        String str;
        StringBuilder sb2;
        String string;
        if (this.f46840v == null) {
            this.f46840v = new b();
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) this.f46840v, (Drawable) null, (Drawable) null, (Drawable) null);
        int i10 = this.f46839u;
        String str2 = ", ";
        if (i10 == 1) {
            if (this.f46836r == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.f46835q);
                str2 = ". ";
                sb2.append(str2);
                sb2.append(getText());
                str = sb2.toString();
                setContentDescription(str);
            }
            sb2 = new StringBuilder();
            string = getContext().getString(b.o.tpds_steptext_index_content_number, new Object[]{Integer.valueOf(this.f46835q), Integer.valueOf(this.f46836r)});
        } else if (i10 != 2 || this.f46836r == 0 || this.f46835q == 0) {
            str = String.valueOf(getText());
            setContentDescription(str);
        } else {
            sb2 = new StringBuilder();
            string = getContext().getString(b.o.tpds_steptext_index_content_point, new Object[]{Integer.valueOf(this.f46835q), Integer.valueOf(this.f46836r)});
        }
        sb2.append(string);
        sb2.append(str2);
        sb2.append(getText());
        str = sb2.toString();
        setContentDescription(str);
    }

    public final int getStepNumber() {
        return this.f46835q;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer getStepNumberBackgroundTint() {
        return this.f46842x;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        if (this.f46839u != 0) {
            F();
        }
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f46839u == 0) {
            this.f46837s = i10;
            this.f46838t = i11;
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            f0.o(compoundDrawablesRelative, "this.compoundDrawablesRelative");
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = compoundDrawablesRelative[1];
            Drawable drawable3 = compoundDrawablesRelative[2];
            Drawable drawable4 = compoundDrawablesRelative[3];
            if (drawable != null) {
                E(drawable, 0, this.f46826h, this.f46830l);
            }
            if (drawable2 != null) {
                E(drawable2, 1, this.f46827i, this.f46831m);
            }
            if (drawable3 != null) {
                E(drawable3, 2, this.f46828j, this.f46832n);
            }
            if (drawable4 != null) {
                E(drawable4, 3, this.f46829k, this.f46833o);
            }
            setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        }
    }

    public final void setStepNumber(int i10) {
        if (this.f46839u != 1) {
            this.f46839u = 1;
        }
        this.f46835q = i10;
    }

    /* access modifiers changed from: protected */
    public final void setStepNumberBackgroundTint(@Nullable Integer num) {
        this.f46842x = num;
    }
}
