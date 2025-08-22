package skin.support.tpdesign.topbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tplink.design.topbar.TPTopBar;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\u000b\u0012\b\b\u0002\u00103\u001a\u00020\u000b¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0014J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010 R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010 R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010 ¨\u00066"}, d2 = {"Lskin/support/tpdesign/topbar/SkinTPTopBar;", "Lcom/tplink/design/topbar/TPTopBar;", "Lskin/support/widget/h;", "Lkotlin/d1;", "g0", "d0", "e0", "f0", "a0", "b0", "c0", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "iconId", "setStartOptionIcon", "Landroid/graphics/drawable/Drawable;", "icon", "tintResId", "setStartOptionIconTint", "setEndOptionIcon", "setEndOptionIconTint", "applySkin", "Lskin/support/widget/a;", "v1", "Lskin/support/widget/a;", "backgroundTintHelper", "x1", "I", "titleTextColorId", "y1", "startIconId", "V1", "startIconTintId", "b2", "startOptionTextColorId", "i2", "endIconId", "v2", "endIconTintId", "w2", "endOptionTextColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPTopBar extends TPTopBar implements h {
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f104259b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f104260i2;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final a f104261v1;

    /* renamed from: v2  reason: collision with root package name */
    private int f104262v2;

    /* renamed from: w2  reason: collision with root package name */
    private int f104263w2;

    /* renamed from: x1  reason: collision with root package name */
    private int f104264x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f104265y1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTopBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.f104261v1 = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPTopBar, i10, i11);
        int i12 = b.q.SkinTPTopBar_titleTextColor;
        if (E.A(i12)) {
            this.f104264x1 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPTopBar_startOptionIcon;
        if (E.A(i13)) {
            this.f104265y1 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPTopBar_startOptionIconTint;
        if (E.A(i14)) {
            this.V1 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPTopBar_startOptionTextColor;
        if (E.A(i15)) {
            this.f104259b2 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPTopBar_endOptionIcon;
        if (E.A(i16)) {
            this.f104260i2 = E.s(i16, 0);
        }
        int i17 = b.q.SkinTPTopBar_endOptionIconTint;
        if (E.A(i17)) {
            this.f104262v2 = E.s(i17, 0);
        }
        int i18 = b.q.SkinTPTopBar_endOptionTextColor;
        if (E.A(i18)) {
            this.f104263w2 = E.s(i18, 0);
        }
        E.G();
        g0();
        d0();
        e0();
        f0();
        a0();
        b0();
        c0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPTopBar(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.topBarStyle : i10, (i12 & 8) != 0 ? TPTopBar.W.a() : i11);
    }

    private final void a0() {
        int b10 = d.b(this.f104260i2);
        this.f104260i2 = b10;
        if (b10 != 0) {
            super.setEndOptionIcon(k.a(getContext(), this.f104260i2));
        }
    }

    private final void b0() {
        int b10 = d.b(this.f104262v2);
        this.f104262v2 = b10;
        if (b10 != 0) {
            getMEndOptionIconView().setIconTint(e.f(getContext(), this.f104262v2));
        }
    }

    private final void c0() {
        int b10 = d.b(this.f104263w2);
        this.f104263w2 = b10;
        if (b10 != 0) {
            getMEndOptionIconView().setTextColor(e.f(getContext(), this.f104263w2));
        }
    }

    private final void d0() {
        int b10 = d.b(this.f104265y1);
        this.f104265y1 = b10;
        if (b10 != 0) {
            super.setStartOptionIcon(k.a(getContext(), this.f104265y1));
        }
    }

    private final void e0() {
        int b10 = d.b(this.V1);
        this.V1 = b10;
        if (b10 != 0) {
            getMStartOptionIconView().setIconTint(e.f(getContext(), this.V1));
        }
    }

    private final void f0() {
        int b10 = d.b(this.f104259b2);
        this.f104259b2 = b10;
        if (b10 != 0) {
            getMStartOptionIconView().setTextColor(e.f(getContext(), this.f104259b2));
        }
    }

    private final void g0() {
        int b10 = d.b(this.f104264x1);
        this.f104264x1 = b10;
        if (b10 != 0) {
            getMTitleTv().setTextColor(e.f(getContext(), this.f104264x1));
        }
    }

    public void applySkin() {
        this.f104261v1.a();
        g0();
        d0();
        e0();
        f0();
        a0();
        b0();
        c0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f104261v1.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.f104261v1.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.f104261v1.h(colorStateList);
    }

    public void setEndOptionIcon(int i10) {
        super.setEndOptionIcon(i10);
        this.f104260i2 = i10;
        a0();
    }

    public void setEndOptionIcon(@Nullable Drawable drawable) {
        super.setEndOptionIcon(drawable);
        this.f104260i2 = 0;
        a0();
    }

    public void setEndOptionIconTint(int i10) {
        super.setEndOptionIconTint(i10);
        this.f104262v2 = i10;
        b0();
    }

    public void setEndOptionIconTint(@Nullable ColorStateList colorStateList) {
        super.setEndOptionIconTint(colorStateList);
        this.f104262v2 = 0;
        b0();
    }

    public void setStartOptionIcon(int i10) {
        super.setStartOptionIcon(i10);
        this.f104265y1 = i10;
        d0();
    }

    public void setStartOptionIcon(@Nullable Drawable drawable) {
        super.setStartOptionIcon(drawable);
        this.f104265y1 = 0;
        d0();
    }

    public void setStartOptionIconTint(int i10) {
        super.setStartOptionIconTint(i10);
        this.V1 = i10;
        e0();
    }

    public void setStartOptionIconTint(@Nullable ColorStateList colorStateList) {
        super.setStartOptionIconTint(colorStateList);
        this.V1 = 0;
        e0();
    }
}
