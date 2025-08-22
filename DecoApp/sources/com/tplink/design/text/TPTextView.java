package com.tplink.design.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.material.textview.MaterialTextView;
import com.tplink.design.tooltip.c;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.d;
import yb.f;
import yb.h;
import yb.i;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010:\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016J\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0016JV\u0010+\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010\"2\b\u0010'\u001a\u0004\u0018\u00010\"2\b\u0010(\u001a\u0004\u0018\u00010\"2\b\u0010)\u001a\u0004\u0018\u00010\"2\b\u0010*\u001a\u0004\u0018\u00010\"R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u0006="}, d2 = {"Lcom/tplink/design/text/TPTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "Lyb/d;", "Lyb/f;", "Lkotlin/d1;", "C", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "", "unit", "", "size", "setTextSize", "Landroid/content/Context;", "context", "resId", "setTextAppearance", "", "tooltip", "setZoomToolTipText", "resid", "setBackgroundResource", "setBackgroundResourceHighContrast", "getBackgroundResourceHighContrast", "Landroid/content/res/ColorStateList;", "color", "setTextColor", "res", "setTextColorResourceHighContrast", "getTextColorResourceHighContrast", "getBackgroundResourceByMode", "Landroid/graphics/drawable/Drawable;", "left", "leftHighColorContrast", "top", "topHighColorContrast", "right", "rightHighColorContrast", "bottom", "bottomHighColorContrast", "setCompoundDrawablesWithIntrinsicBounds", "Lyb/h;", "h", "Lyb/h;", "backgroundHelper", "Lyb/i;", "i", "Lyb/i;", "textColorHelper", "Lcom/tplink/design/text/k;", "j", "Lcom/tplink/design/text/k;", "textViewTextSizeUnitHelper", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTextView extends MaterialTextView implements d, f {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final h f46821h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final i f46822i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final k f46823j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        h hVar = new h(this);
        this.f46821h = hVar;
        i iVar = new i(this);
        this.f46822i = iVar;
        k kVar = new k(this);
        this.f46823j = kVar;
        h.d(hVar, attributeSet, i10, 0, 4, (Object) null);
        AttributeSet attributeSet2 = attributeSet;
        int i11 = i10;
        i.d(iVar, attributeSet2, i11, 0, 4, (Object) null);
        k.e(kVar, attributeSet2, i11, 0, 4, (Object) null);
        C();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 16842884 : i10);
    }

    private final void C() {
        k kVar = this.f46823j;
        if (kVar != null) {
            if (!kVar.i() || getContext().getResources().getConfiguration().fontScale <= 1.0f) {
                c.h(this, (CharSequence) null);
                post(new j(this));
                return;
            }
            String c10 = this.f46823j.c();
            if (c10 == null) {
                c10 = getText().toString();
            }
            c.h(this, c10);
        }
    }

    /* access modifiers changed from: private */
    public static final void D(TPTextView tPTextView) {
        f0.p(tPTextView, "this$0");
        if (g.r(tPTextView)) {
            c.h(tPTextView, tPTextView.getText().toString());
        }
    }

    public int getBackgroundResourceByMode() {
        return this.f46821h.a();
    }

    public int getBackgroundResourceHighContrast() {
        return this.f46821h.b();
    }

    @Nullable
    public ColorStateList getTextColorResourceHighContrast() {
        return this.f46822i.b();
    }

    public void setBackgroundResource(int i10) {
        this.f46821h.e(i10);
        super.setBackgroundResource(this.f46821h.a());
    }

    public void setBackgroundResourceHighContrast(int i10) {
        this.f46821h.f(i10);
        super.setBackgroundResource(this.f46821h.a());
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4, @Nullable Drawable drawable5, @Nullable Drawable drawable6, @Nullable Drawable drawable7, @Nullable Drawable drawable8) {
        if (yb.g.f53357a.f()) {
            if (drawable2 != null) {
                drawable = drawable2;
            }
            if (drawable4 != null) {
                drawable3 = drawable4;
            }
            if (drawable6 != null) {
                drawable5 = drawable6;
            }
            if (drawable8 != null) {
                drawable7 = drawable8;
            }
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable3, drawable5, drawable7);
    }

    public void setText(@Nullable CharSequence charSequence, @Nullable TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        C();
    }

    public void setTextAppearance(@NotNull Context context, int i10) {
        f0.p(context, "context");
        super.setTextAppearance(context, i10);
        this.f46823j.f(context, i10);
        C();
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        i iVar = this.f46822i;
        if (iVar != null) {
            iVar.e(colorStateList);
            colorStateList = this.f46822i.a();
            if (colorStateList == null) {
                return;
            }
        }
        super.setTextColor(colorStateList);
    }

    public void setTextColorResourceHighContrast(@Nullable ColorStateList colorStateList) {
        this.f46822i.f(colorStateList);
        ColorStateList a10 = this.f46822i.a();
        if (a10 != null) {
            super.setTextColor(a10);
        }
    }

    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        this.f46823j.g(i10);
        C();
    }

    public final void setZoomToolTipText(@Nullable String str) {
        this.f46823j.h(str);
        C();
    }
}
