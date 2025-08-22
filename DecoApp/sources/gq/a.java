package gq;

import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import com.tplink.design.extentions.TPDesignCompoundButtonHelper;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.k;
import skin.support.widget.d;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0004R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0012"}, d2 = {"Lgq/a;", "Lskin/support/widget/d;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lkotlin/d1;", "c", "a", "resId", "d", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;", "compoundButtonHelper", "I", "loadingIconResId", "<init>", "(Lcom/tplink/design/extentions/TPDesignCompoundButtonHelper;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPDesignCompoundButtonHelper f98756c;

    /* renamed from: d  reason: collision with root package name */
    private int f98757d;

    public a(@NotNull TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        f0.p(tPDesignCompoundButtonHelper, "compoundButtonHelper");
        this.f98756c = tPDesignCompoundButtonHelper;
    }

    public void a() {
        int b10 = d.b(this.f98757d);
        this.f98757d = b10;
        if (b10 != 0) {
            Drawable a10 = k.a(this.f98756c.e().getContext(), this.f98757d);
            if (this.f98756c.j()) {
                a10.setTintMode(this.f98756c.m());
                a10.setTintList(this.f98756c.e().getButtonTintList());
            }
            this.f98756c.u(a10);
        }
    }

    public final void c(@Nullable AttributeSet attributeSet, int i10) {
        m E = m.E(this.f98756c.e().getContext(), attributeSet, b.q.TPDesignCompoundButtonHelper, i10, b.p.Widget_TPDesign_RadioButton);
        this.f98757d = E.s(b.q.TPDesignCompoundButtonHelper_loadingIcon, b.m.tpds_ic_loading_common);
        E.G();
        a();
    }

    public final void d(@DrawableRes int i10) {
        this.f98757d = i10;
        a();
    }
}
