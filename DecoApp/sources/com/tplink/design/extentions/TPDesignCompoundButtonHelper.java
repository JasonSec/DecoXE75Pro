package com.tplink.design.extentions;

import android.animation.Animator;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.material.checkbox.MaterialCheckBox;
import e.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010&\u001a\u00020!¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002J\b\u0010\f\u001a\u00020\u0002H\u0016J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0010J\u001e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0002J\u0010\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\n\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010.\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00108\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010+R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\"\u00104\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u00103R$\u0010;\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010=\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00108\u0006@BX\u000e¢\u0006\f\n\u0004\b7\u0010+\u001a\u0004\b<\u0010-R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010?R\u001b\u0010D\u001a\u00020A8BX\u0002¢\u0006\f\n\u0004\b<\u0010B\u001a\u0004\b5\u0010CR$\u0010G\u001a\u0004\u0018\u00010\u001f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R(\u0010M\u001a\u0004\u0018\u00010H2\b\u0010*\u001a\u0004\u0018\u00010H8\u0006@BX\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR(\u0010N\u001a\u0004\u0018\u00010H2\b\u0010*\u001a\u0004\u0018\u00010H8\u0006@BX\u000e¢\u0006\f\n\u0004\bK\u0010J\u001a\u0004\bI\u0010L¨\u0006Q"}, d2 = {"Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "", "Lkotlin/d1;", "A", "B", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "q", "r", "s", "C", "Landroid/graphics/Canvas;", "canvas", "c", "", "p", "loading", "z", "oldChecked", "oldFromUser", "checked", "t", "Landroid/view/MotionEvent;", "event", "o", "n", "Lcom/tplink/design/extentions/b;", "listener", "w", "Landroid/graphics/drawable/Drawable;", "d", "Landroid/widget/CompoundButton;", "a", "Landroid/widget/CompoundButton;", "e", "()Landroid/widget/CompoundButton;", "compoundButton", "b", "Lcom/tplink/design/extentions/b;", "checkedChangeListener", "<set-?>", "Z", "f", "()Z", "fromUser", "checkChanged", "stateLoading", "i", "v", "(Z)V", "loadingEnable", "g", "Landroid/graphics/drawable/Drawable;", "h", "()Landroid/graphics/drawable/Drawable;", "u", "(Landroid/graphics/drawable/Drawable;)V", "loadingDrawable", "j", "loadingTintEnable", "", "F", "loadingCurrentDegrees", "Landroid/animation/Animator;", "Lkotlin/p;", "()Landroid/animation/Animator;", "loadingAnimator", "k", "y", "originalButtonDrawable", "Landroid/graphics/PorterDuff$Mode;", "l", "Landroid/graphics/PorterDuff$Mode;", "m", "()Landroid/graphics/PorterDuff$Mode;", "originalButtonTintMode", "originalButtonIconTintMode", "<init>", "(Landroid/widget/CompoundButton;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPDesignCompoundButtonHelper {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CompoundButton f46275a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f46276b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f46277c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f46278d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46279e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46280f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Drawable f46281g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f46282h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float f46283i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f46284j = r.a(new TPDesignCompoundButtonHelper$loadingAnimator$2(this));
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Drawable f46285k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private PorterDuff.Mode f46286l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private PorterDuff.Mode f46287m;

    public TPDesignCompoundButtonHelper(@NotNull @NonNull CompoundButton compoundButton) {
        f0.p(compoundButton, "compoundButton");
        this.f46275a = compoundButton;
    }

    private final void A() {
        g().cancel();
        g().start();
    }

    private final void B() {
        g().cancel();
        this.f46283i = 0.0f;
        this.f46275a.invalidate();
    }

    private final Animator g() {
        Object value = this.f46284j.getValue();
        f0.o(value, "<get-loadingAnimator>(...)");
        return (Animator) value;
    }

    /* access modifiers changed from: private */
    public static final void x(TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper, CompoundButton compoundButton, boolean z10) {
        f0.p(tPDesignCompoundButtonHelper, "this$0");
        f0.p(compoundButton, "compoundButton");
        b bVar = tPDesignCompoundButtonHelper.f46276b;
        if (bVar != null) {
            f0.m(bVar);
            bVar.j(compoundButton, z10, tPDesignCompoundButtonHelper.f46277c);
        }
        tPDesignCompoundButtonHelper.f46278d = true;
        tPDesignCompoundButtonHelper.f46277c = false;
    }

    public void C() {
        MaterialCheckBox materialCheckBox;
        PorterDuff.Mode mode;
        boolean z10 = this.f46280f;
        if (z10 && this.f46279e && this.f46285k == null) {
            this.f46285k = d();
            this.f46275a.setButtonTintMode(PorterDuff.Mode.CLEAR);
            CompoundButton compoundButton = this.f46275a;
            if (compoundButton instanceof MaterialCheckBox) {
                materialCheckBox = (MaterialCheckBox) compoundButton;
                mode = PorterDuff.Mode.CLEAR;
            } else {
                return;
            }
        } else if (z10 && !this.f46279e && this.f46285k != null) {
            this.f46285k = null;
            this.f46275a.setButtonTintMode(this.f46286l);
            CompoundButton compoundButton2 = this.f46275a;
            if (compoundButton2 instanceof MaterialCheckBox) {
                materialCheckBox = (MaterialCheckBox) compoundButton2;
                mode = this.f46287m;
                f0.m(mode);
            } else {
                return;
            }
        } else {
            return;
        }
        materialCheckBox.setButtonIconTintMode(mode);
    }

    public final void c(@NotNull Canvas canvas) {
        Drawable drawable;
        f0.p(canvas, "canvas");
        if (this.f46280f && this.f46279e && this.f46281g != null) {
            Drawable d10 = d();
            if (!(d10 == null || (drawable = this.f46281g) == null)) {
                drawable.setBounds(d10.getBounds());
            }
            Drawable drawable2 = this.f46281g;
            f0.m(drawable2);
            Rect bounds = drawable2.getBounds();
            f0.o(bounds, "drawable.bounds");
            int save = canvas.save();
            canvas.scale(0.8f, 0.8f, (float) bounds.centerX(), (float) bounds.centerY());
            canvas.rotate(this.f46283i, (float) bounds.centerX(), (float) bounds.centerY());
            drawable2.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Drawable d() {
        return this.f46275a.getButtonDrawable();
    }

    @NotNull
    public final CompoundButton e() {
        return this.f46275a;
    }

    public final boolean f() {
        return this.f46277c;
    }

    @Nullable
    public final Drawable h() {
        return this.f46281g;
    }

    public final boolean i() {
        return this.f46280f;
    }

    public final boolean j() {
        return this.f46282h;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Drawable k() {
        return this.f46285k;
    }

    @Nullable
    public final PorterDuff.Mode l() {
        return this.f46287m;
    }

    @Nullable
    public final PorterDuff.Mode m() {
        return this.f46286l;
    }

    public final void n() {
        this.f46277c = true;
        this.f46278d = false;
    }

    public final void o(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                }
            }
            this.f46278d = false;
        }
        this.f46277c = true;
        this.f46278d = false;
    }

    public final boolean p() {
        return this.f46279e;
    }

    public void q(@Nullable AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f46275a.getContext().obtainStyledAttributes(attributeSet, b.q.TPDesignCompoundButtonHelper, i10, b.p.Widget_TPDesign_RadioButton);
        f0.o(obtainStyledAttributes, "compoundButton.context.o…ign_RadioButton\n        )");
        this.f46280f = obtainStyledAttributes.getBoolean(b.q.TPDesignCompoundButtonHelper_loadingEnable, false);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPDesignCompoundButtonHelper_loadingIcon, -1);
        if (resourceId != -1) {
            this.f46281g = a.b(this.f46275a.getContext(), resourceId);
        }
        this.f46286l = f.g(obtainStyledAttributes.getInt(b.q.TPDesignCompoundButtonHelper_buttonTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f46287m = f.g(obtainStyledAttributes.getInt(b.q.TPDesignCompoundButtonHelper_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        if (this.f46281g == null) {
            this.f46281g = a.b(this.f46275a.getContext(), b.m.tpds_ic_loading_common);
        }
        int color = obtainStyledAttributes.getColor(b.q.TPLoadingIndicator_loadingIconTint, ContextCompat.getColor(this.f46275a.getContext(), b.e.tpds_color_on_surface));
        Drawable drawable = this.f46281g;
        if (drawable != null) {
            drawable.setTint(color);
        }
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPDesignCompoundButtonHelper_loadingTintEnable, false);
        this.f46282h = z10;
        if (z10) {
            Drawable drawable2 = this.f46281g;
            if (drawable2 != null) {
                drawable2.setTintMode(this.f46286l);
            }
            Drawable drawable3 = this.f46281g;
            if (drawable3 != null) {
                drawable3.setTintList(this.f46275a.getButtonTintList());
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void r() {
        if (this.f46279e) {
            A();
        }
    }

    public final void s() {
        z(false);
    }

    public final void t(boolean z10, boolean z11, boolean z12) {
        if (z11 && z10 != z12) {
            z(true);
        }
        if (!this.f46278d) {
            this.f46277c = false;
        }
    }

    public final void u(@Nullable Drawable drawable) {
        this.f46281g = drawable;
    }

    public final void v(boolean z10) {
        this.f46280f = z10;
    }

    public final void w(@Nullable b bVar) {
        this.f46276b = bVar;
        this.f46275a.setOnCheckedChangeListener(new c(this));
    }

    /* access modifiers changed from: protected */
    public final void y(@Nullable Drawable drawable) {
        this.f46285k = drawable;
    }

    public final void z(boolean z10) {
        if (this.f46280f && this.f46279e != z10) {
            this.f46279e = z10;
            if (z10) {
                A();
            } else {
                B();
            }
        }
    }
}
