package com.tplink.design.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.Button;
import com.google.android.material.textview.MaterialTextView;
import com.tplink.design.util.accessibility.e;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016R*\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/design/text/UnderlineTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "", "getAccessibilityClassName", "", "value", "h", "Z", "getShowUnderline", "()Z", "setShowUnderline", "(Z)V", "showUnderline", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class UnderlineTextView extends MaterialTextView {

    /* renamed from: h  reason: collision with root package name */
    private boolean f46847h;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UnderlineTextView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UnderlineTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UnderlineTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, b.q.UnderlineTextView, i10, 0);
        try {
            setShowUnderline(obtainStyledAttributes.getBoolean(e.f46982a.b() ? b.q.UnderlineTextView_showUnderlineHighContrast : b.q.UnderlineTextView_showUnderline, false));
            setTypeface(this.f46847h ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UnderlineTextView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.borderlessButtonStyle : i10);
    }

    @NotNull
    public CharSequence getAccessibilityClassName() {
        String name = Button.class.getName();
        f0.o(name, "Button::class.java.name");
        return name;
    }

    public final boolean getShowUnderline() {
        return this.f46847h;
    }

    public final void setShowUnderline(boolean z10) {
        this.f46847h = z10;
        setPaintFlags(z10 ? getPaintFlags() | 8 : getPaintFlags() & -9);
        invalidate();
    }
}
