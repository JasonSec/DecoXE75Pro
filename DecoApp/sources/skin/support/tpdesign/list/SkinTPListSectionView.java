package skin.support.tpdesign.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tplink.design.list.TPListSectionView;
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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010'\u001a\u00020\t\u0012\b\b\u0002\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u0007R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0007¨\u0006+"}, d2 = {"Lskin/support/tpdesign/list/SkinTPListSectionView;", "Lcom/tplink/design/list/TPListSectionView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "K", "M", "L", "I", "J", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "colorRes", "setActionTextColor", "actionDrawableId", "setActionIcon", "setActionIconTint", "applySkin", "Lskin/support/widget/a;", "v1", "Lskin/support/widget/a;", "backgroundTintHelper", "x1", "actionLoadingIconId", "y1", "titleTextColorId", "V1", "actionTextColorId", "b2", "actionDrawableTintId", "i2", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPListSectionView extends TPListSectionView implements h {
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f104141b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f104142i2;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final a f104143v1;

    /* renamed from: x1  reason: collision with root package name */
    private int f104144x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f104145y1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListSectionView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPListSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.f104143v1 = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPListSectionView, i10, i11);
        int i12 = b.q.SkinTPListSectionView_itemActionLoadingIcon;
        if (E.A(i12)) {
            this.f104144x1 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPListSectionView_itemTitleTextColor;
        if (E.A(i13)) {
            this.f104145y1 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPListSectionView_itemActionTextColor;
        if (E.A(i14)) {
            this.V1 = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPListSectionView_itemActionDrawable;
        if (E.A(i15)) {
            this.f104142i2 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPListSectionView_itemActionDrawableTint;
        if (E.A(i16)) {
            this.f104141b2 = E.s(i16, 0);
        }
        E.G();
        K();
        M();
        L();
        I();
        J();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPListSectionView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.listSectionViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Section : i11);
    }

    private final void I() {
        int b10 = d.b(this.f104142i2);
        this.f104142i2 = b10;
        if (b10 != 0) {
            super.setActionIcon(k.a(getContext(), this.f104142i2));
        }
    }

    private final void J() {
        int b10 = d.b(this.f104141b2);
        this.f104141b2 = b10;
        if (b10 != 0) {
            super.setActionIconTintColorStateList(e.f(getContext(), this.f104141b2));
        }
    }

    private final void K() {
        int b10 = d.b(this.f104144x1);
        this.f104144x1 = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(getContext(), this.f104144x1);
            getActionLoading().setLoadingIcon(a10);
            getTitleLoading().setLoadingIcon(a10);
        }
    }

    private final void L() {
        int b10 = d.b(this.V1);
        this.V1 = b10;
        if (b10 != 0) {
            super.setActionTextColorStateList(e.f(getContext(), this.V1));
        }
    }

    private final void M() {
        int b10 = d.b(this.f104145y1);
        this.f104145y1 = b10;
        if (b10 != 0) {
            getTitle().setTextColor(e.f(getContext(), this.f104145y1));
        }
    }

    public void applySkin() {
        this.f104143v1.a();
        K();
        M();
        L();
        J();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f104143v1.c();
    }

    public void setActionIcon(int i10) {
        this.f104142i2 = i10;
        I();
    }

    public void setActionIconTint(int i10) {
        this.f104141b2 = i10;
        J();
    }

    public void setActionTextColor(int i10) {
        this.V1 = i10;
        L();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.f104143v1.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.f104143v1.h(colorStateList);
    }
}
