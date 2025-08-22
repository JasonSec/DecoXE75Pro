package skin.support.tpdesign.text;

import android.util.AttributeSet;
import com.tplink.design.text.TPTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import skin.support.content.res.e;
import skin.support.widget.d;
import skin.support.widget.m;
import yb.f;
import yb.g;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0016R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0013"}, d2 = {"Lskin/support/tpdesign/text/b;", "Lskin/support/widget/d;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lkotlin/d1;", "c", "a", "Lcom/tplink/design/text/TPTextView;", "Lcom/tplink/design/text/TPTextView;", "tpTextView", "d", "I", "textColorId", "e", "textColorIdHighContrast", "<init>", "(Lcom/tplink/design/text/TPTextView;)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class b extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private TPTextView f104256c;

    /* renamed from: d  reason: collision with root package name */
    private int f104257d;

    /* renamed from: e  reason: collision with root package name */
    private int f104258e;

    public b(@NotNull TPTextView tPTextView) {
        f0.p(tPTextView, "tpTextView");
        this.f104256c = tPTextView;
    }

    public void a() {
        this.f104258e = d.b(this.f104258e);
        this.f104257d = d.b(this.f104257d);
        if (g.f53357a.f() && this.f104258e != 0) {
            TPTextView tPTextView = this.f104256c;
            if (tPTextView instanceof f) {
                tPTextView.setTextColorResourceHighContrast(e.f(tPTextView.getContext(), this.f104258e));
                return;
            }
        }
        if (this.f104257d != 0) {
            TPTextView tPTextView2 = this.f104256c;
            tPTextView2.setTextColor(e.f(tPTextView2.getContext(), this.f104257d));
        }
    }

    public final void c(@Nullable AttributeSet attributeSet, int i10) {
        if (attributeSet != null) {
            m E = m.E(this.f104256c.getContext(), attributeSet, b.q.TPViewHighColorContrastHelper, i10, 0);
            this.f104257d = E.s(b.q.TPViewHighColorContrastHelper_android_textColor, 0);
            this.f104258e = E.s(b.q.TPViewHighColorContrastHelper_textColorHighContrast, 0);
            E.G();
        }
        a();
    }
}
