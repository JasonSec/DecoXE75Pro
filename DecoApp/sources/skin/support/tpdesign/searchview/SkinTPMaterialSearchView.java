package skin.support.tpdesign.searchview;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016R\u0016\u0010\u000e\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0018"}, d2 = {"Lskin/support/tpdesign/searchview/SkinTPMaterialSearchView;", "T", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "C", "D", "", "color", "setTextColor", "setHintTextColor", "applySkin", "y", "I", "textColorId", "z", "textColorHintId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPMaterialSearchView<T> extends TPMaterialSearchView<T> implements h {

    /* renamed from: y  reason: collision with root package name */
    private int f104213y;

    /* renamed from: z  reason: collision with root package name */
    private int f104214z;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPMaterialSearchView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPMaterialSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPMaterialSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        m E = m.E(getContext(), attributeSet, b.q.SkinTPMaterialSearchView, i10, 0);
        int i11 = b.q.SkinTPMaterialSearchView_android_textColor;
        if (E.A(i11)) {
            this.f104213y = E.s(i11, 0);
        }
        int i12 = b.q.SkinTPMaterialSearchView_android_textColorHint;
        if (E.A(i12)) {
            this.f104214z = E.s(i12, 0);
        }
        E.G();
        C();
        D();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPMaterialSearchView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void C() {
        int b10 = d.b(this.f104213y);
        this.f104213y = b10;
        if (b10 != 0) {
            super.setTextColor(e.e(getContext(), this.f104213y));
        }
    }

    private final void D() {
        int b10 = d.b(this.f104214z);
        this.f104214z = b10;
        if (b10 != 0) {
            super.setHintTextColor(e.e(getContext(), this.f104214z));
        }
    }

    public void applySkin() {
        C();
        D();
    }

    public void setHintTextColor(int i10) {
        super.setHintTextColor(i10);
        this.f104214z = 0;
        D();
    }

    public void setTextColor(int i10) {
        super.setTextColor(i10);
        this.f104213y = 0;
        C();
    }
}
