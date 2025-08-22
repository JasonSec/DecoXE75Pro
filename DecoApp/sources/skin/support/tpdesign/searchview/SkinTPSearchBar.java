package skin.support.tpdesign.searchview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.tplink.design.searchview.TPSearchBar;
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

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B1\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\b\b\u0002\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006'"}, d2 = {"Lskin/support/tpdesign/searchview/SkinTPSearchBar;", "T", "Lcom/tplink/design/searchview/TPSearchBar;", "Lskin/support/widget/h;", "Lkotlin/d1;", "N", "M", "O", "", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "drawableStateChanged", "color", "setSearchTextColor", "setSearchHintTextColor", "setTintBackground", "applySkin", "Lskin/support/widget/a;", "M3", "Lskin/support/widget/a;", "backgroundTintHelper", "E4", "I", "searchTextColorId", "M4", "searchHintColorId", "S4", "tinTBackgroundColorId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "skin-support-tpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class SkinTPSearchBar<T> extends TPSearchBar<T> implements h {
    private int E4;
    @NotNull
    private final a M3;
    private int M4;
    private int S4;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSearchBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkinTPSearchBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        a aVar = new a(this);
        this.M3 = aVar;
        aVar.e(attributeSet, i10, i11);
        m E = m.E(getContext(), attributeSet, b.q.SkinTPSearchBar, i10, i11 == 0 ? TPSearchBar.O2.a() : i11);
        int i12 = b.q.SkinTPSearchBar_android_textColor;
        if (E.A(i12)) {
            this.E4 = E.s(i12, 0);
        }
        int i13 = b.q.SkinTPSearchBar_android_textColorHint;
        if (E.A(i13)) {
            this.M4 = E.s(i13, 0);
        }
        int i14 = b.q.SkinTPSearchBar_searchViewTintBackground;
        if (E.A(i14)) {
            this.S4 = E.s(i14, 0);
        }
        E.G();
        N();
        M();
        O();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkinTPSearchBar(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.searchBarStyle : i10, (i12 & 8) != 0 ? TPSearchBar.O2.a() : i11);
    }

    private final void M() {
        int b10 = d.b(this.M4);
        this.M4 = b10;
        if (b10 != 0) {
            super.setSearchHintTextColor(e.e(getContext(), this.M4));
        }
    }

    private final void N() {
        int b10 = d.b(this.E4);
        this.E4 = b10;
        if (b10 != 0) {
            super.setSearchTextColor(e.e(getContext(), this.E4));
        }
    }

    private final void O() {
        int b10 = d.b(this.S4);
        this.S4 = b10;
        if (b10 != 0) {
            super.setTintBackground(e.e(getContext(), this.S4));
        }
    }

    public void applySkin() {
        this.M3.a();
        N();
        M();
        O();
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.M3.c();
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        this.M3.f(i10);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        this.M3.h(colorStateList);
    }

    public void setSearchHintTextColor(int i10) {
        super.setSearchHintTextColor(i10);
        this.M4 = 0;
        M();
    }

    public void setSearchTextColor(int i10) {
        super.setSearchTextColor(i10);
        this.E4 = 0;
        N();
    }

    public void setTintBackground(int i10) {
        super.setTintBackground(i10);
        this.S4 = 0;
        O();
    }
}
