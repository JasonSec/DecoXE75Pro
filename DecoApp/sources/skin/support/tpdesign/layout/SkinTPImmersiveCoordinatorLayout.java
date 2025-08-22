package skin.support.tpdesign.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.k;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lskin/support/tpdesign/layout/SkinTPImmersiveCoordinatorLayout;", "Lcom/tplink/design/layout/TPImmersiveCoordinatorLayout;", "Lskin/support/widget/h;", "Lkotlin/d1;", "g0", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "setStatusBarBackgroundResource", "applySkin", "Lskin/support/widget/a;", "K", "Lskin/support/widget/a;", "mBackgroundTintHelper", "L", "I", "mStatusBarBackgroundResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPImmersiveCoordinatorLayout extends TPImmersiveCoordinatorLayout implements h {
    @Nullable
    private final a K;
    private int L;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImmersiveCoordinatorLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImmersiveCoordinatorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPImmersiveCoordinatorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        a aVar = new a(this);
        this.K = aVar;
        aVar.d(attributeSet, i10);
        TypedArray obtainStyledAttributes = i10 == 0 ? getContext().obtainStyledAttributes(attributeSet, b.q.SkinMaterialCoordinatorLayout, 0, b.p.Widget_Support_CoordinatorLayout) : getContext().obtainStyledAttributes(attributeSet, b.q.SkinMaterialCoordinatorLayout, i10, 0);
        f0.o(obtainStyledAttributes, "if (defStyleAttr == 0) g…defStyleAttr, 0\n        )");
        int i11 = b.q.SkinMaterialCoordinatorLayout_statusBarBackground;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.L = obtainStyledAttributes.getResourceId(i11, 0);
        }
        obtainStyledAttributes.recycle();
        g0();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPImmersiveCoordinatorLayout(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.coordinatorLayoutStyle : i10);
    }

    private final void g0() {
        Drawable a10;
        int b10 = d.b(this.L);
        this.L = b10;
        if (b10 != 0 && (a10 = k.a(getContext(), this.L)) != null) {
            setStatusBarBackground(a10);
        }
    }

    public void applySkin() {
        a aVar = this.K;
        if (aVar != null) {
            aVar.a();
        }
        g0();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.K;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.K;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.K;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }

    public void setStatusBarBackgroundResource(int i10) {
        super.setStatusBarBackgroundResource(i10);
        this.L = i10;
        g0();
    }
}
