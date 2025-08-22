package com.tplink.design.image;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.d;
import yb.e;
import yb.h;
import yb.j;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/tplink/design/image/TPImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lyb/d;", "Lyb/e;", "", "resid", "Lkotlin/d1;", "setBackgroundResource", "setBackgroundResourceHighContrast", "getBackgroundResourceHighContrast", "getBackgroundResourceByMode", "resId", "setImageResource", "setImageResourceHighContrast", "getImageResourceHighContrast", "b", "Lyb/h;", "d", "Lkotlin/p;", "getBackgroundHelper", "()Lyb/h;", "backgroundHelper", "Lyb/j;", "e", "getSrcHelper", "()Lyb/j;", "srcHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPImageView extends AppCompatImageView implements d, e {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f46295d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f46296e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImageView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f46295d = r.a(new TPImageView$backgroundHelper$2(this));
        this.f46296e = r.a(new TPImageView$srcHelper$2(this));
        h.d(getBackgroundHelper(), attributeSet, i10, 0, 4, (Object) null);
        j.e(getSrcHelper(), attributeSet, i10, 0, 4, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPImageView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final h getBackgroundHelper() {
        return (h) this.f46295d.getValue();
    }

    private final j getSrcHelper() {
        return (j) this.f46296e.getValue();
    }

    public int b() {
        return getSrcHelper().a();
    }

    public int getBackgroundResourceByMode() {
        return getBackgroundHelper().a();
    }

    public int getBackgroundResourceHighContrast() {
        return getBackgroundHelper().b();
    }

    public int getImageResourceHighContrast() {
        return getSrcHelper().c();
    }

    public void setBackgroundResource(int i10) {
        getBackgroundHelper().e(i10);
        super.setBackgroundResource(getBackgroundHelper().a());
    }

    public void setBackgroundResourceHighContrast(int i10) {
        getBackgroundHelper().f(i10);
        super.setBackgroundResource(getBackgroundHelper().a());
    }

    public void setImageResource(int i10) {
        getSrcHelper().f(i10);
        super.setImageResource(getSrcHelper().a());
    }

    public void setImageResourceHighContrast(int i10) {
        getSrcHelper().g(i10);
        super.setImageResource(getSrcHelper().a());
    }
}
