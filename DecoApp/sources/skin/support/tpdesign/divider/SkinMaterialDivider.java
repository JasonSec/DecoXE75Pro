package skin.support.tpdesign.divider;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.design.divider.MaterialDivider;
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

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0016\u0010\r\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lskin/support/tpdesign/divider/SkinMaterialDivider;", "Lcom/tplink/design/divider/MaterialDivider;", "Lskin/support/widget/h;", "Lkotlin/d1;", "a", "", "color", "setDividerColor", "colorId", "setDividerColorResource", "applySkin", "g", "I", "dividerColorResId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinMaterialDivider extends MaterialDivider implements h {

    /* renamed from: g  reason: collision with root package name */
    private int f104126g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinMaterialDivider(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinMaterialDivider(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinMaterialDivider(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        m E = m.E(getContext(), attributeSet, b.q.SkinMaterialDivider, i10, b.p.Widget_MaterialComponents_MaterialDivider);
        int i11 = b.q.SkinMaterialDivider_dividerColor;
        if (E.A(i11)) {
            this.f104126g = E.s(i11, 0);
        }
        E.G();
        applySkin();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinMaterialDivider(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.materialDividerStyle : i10);
    }

    private final void a() {
        int b10 = d.b(this.f104126g);
        this.f104126g = b10;
        if (b10 != 0) {
            super.setDividerColor(e.f(getContext(), this.f104126g).getDefaultColor());
        }
    }

    public void applySkin() {
        a();
    }

    public void setDividerColor(int i10) {
        super.setDividerColor(i10);
        this.f104126g = 0;
    }

    public void setDividerColorResource(int i10) {
        super.setDividerColorResource(i10);
        this.f104126g = i10;
        a();
    }
}
