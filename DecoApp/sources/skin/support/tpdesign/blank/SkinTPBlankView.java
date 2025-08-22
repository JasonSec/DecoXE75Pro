package skin.support.tpdesign.blank;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.blank.TPBlankView;
import fq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.e;
import skin.support.widget.a;
import skin.support.widget.d;
import skin.support.widget.h;
import skin.support.widget.m;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\t\u0012\b\b\u0002\u0010,\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0005R\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0005R\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0005R\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0005R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0005¨\u0006/"}, d2 = {"Lskin/support/tpdesign/blank/SkinTPBlankView;", "Lcom/tplink/design/blank/TPBlankView;", "Lskin/support/widget/h;", "Lkotlin/d1;", "H", "I", "J", "F", "G", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "text", "setBlankLabel", "", "color", "setBlankLabelColor", "setLoadingLabel", "setBlankActionText", "setBlankActionTextColor", "applySkin", "Lskin/support/widget/a;", "P", "Lskin/support/widget/a;", "backgroundTintHelper", "Q", "blankTextResId", "S", "blankTextColorId", "W", "loadingTextResId", "b1", "blankActionTextResId", "i1", "blankActionTextColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPBlankView extends TPBlankView implements h {
    @NotNull
    private final a P;
    private int Q;
    private int S;
    private int W;

    /* renamed from: b1  reason: collision with root package name */
    private int f104101b1;

    /* renamed from: i1  reason: collision with root package name */
    private int f104102i1;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPBlankView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPBlankView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPBlankView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPBlankView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.P = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPBlankView, i10, i11);
        int i12 = b.q.SkinTPBlankView_android_text;
        if (E.A(i12)) {
            this.Q = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPBlankView_android_textColor;
        if (E.A(i13)) {
            this.S = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPBlankView_loadingText;
        if (E.A(i14)) {
            this.W = E.s(i14, 0);
        }
        int i15 = b.q.SkinTPBlankView_actionText;
        if (E.A(i15)) {
            this.f104101b1 = E.s(i15, 0);
        }
        int i16 = b.q.SkinTPBlankView_actionTextColor;
        if (E.A(i16)) {
            this.f104102i1 = E.s(i16, 0);
        }
        E.G();
        H();
        I();
        J();
        F();
        G();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPBlankView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.blankViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_BlankView : i11);
    }

    private final void F() {
        int b10 = d.b(this.f104101b1);
        this.f104101b1 = b10;
        if (b10 != 0) {
            String u10 = e.u(getContext(), this.f104101b1);
            f0.o(u10, "getString(context, blankActionTextResId)");
            super.setBlankActionText((CharSequence) u10);
        }
    }

    private final void G() {
        int b10 = d.b(this.f104102i1);
        this.f104102i1 = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.f104102i1);
            f0.o(f10, "textColor");
            super.setBlankActionTextColor(f10);
        }
    }

    private final void H() {
        int b10 = d.b(this.Q);
        this.Q = b10;
        if (b10 != 0) {
            String u10 = e.u(getContext(), this.Q);
            f0.o(u10, "getString(context, blankTextResId)");
            super.setBlankLabel((CharSequence) u10);
        }
    }

    private final void I() {
        int b10 = d.b(this.S);
        this.S = b10;
        if (b10 != 0) {
            ColorStateList f10 = e.f(getContext(), this.S);
            f0.o(f10, "textColor");
            super.setBlankLabelColor(f10);
        }
    }

    private final void J() {
        int b10 = d.b(this.W);
        this.W = b10;
        if (b10 != 0) {
            String u10 = e.u(getContext(), this.W);
            f0.o(u10, "getString(context, loadingTextResId)");
            super.setLoadingLabel((CharSequence) u10);
        }
    }

    public void applySkin() {
        this.P.a();
        H();
        I();
        J();
        F();
        G();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.P.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.P.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.P.h(colorStateList);
    }

    public void setBlankActionText(int i10) {
        super.setBlankActionText(i10);
        this.f104101b1 = i10;
        F();
    }

    public void setBlankActionText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        super.setBlankActionText(charSequence);
        this.f104101b1 = 0;
    }

    public void setBlankActionTextColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        super.setBlankActionTextColor(colorStateList);
        this.f104102i1 = 0;
    }

    public void setBlankLabel(int i10) {
        super.setBlankLabel(i10);
        this.Q = i10;
        H();
    }

    public void setBlankLabel(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        super.setBlankLabel(charSequence);
        this.Q = 0;
    }

    public void setBlankLabelColor(@NotNull ColorStateList colorStateList) {
        f0.p(colorStateList, "color");
        super.setBlankLabelColor(colorStateList);
        this.S = 0;
    }

    public void setLoadingLabel(int i10) {
        super.setLoadingLabel(i10);
        this.W = i10;
        J();
    }

    public void setLoadingLabel(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        super.setLoadingLabel(charSequence);
        this.W = 0;
    }
}
