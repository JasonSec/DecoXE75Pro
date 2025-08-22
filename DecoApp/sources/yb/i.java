package yb;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\f\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\r\u001a\u0004\u0018\u00010\tJ\b\u0010\u000e\u001a\u0004\u0018\u00010\tR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0017"}, d2 = {"Lyb/i;", "", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "c", "Landroid/content/res/ColorStateList;", "res", "e", "f", "b", "a", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mView", "Landroid/content/res/ColorStateList;", "textColorRes", "textColorResHighContrast", "<init>", "(Landroid/widget/TextView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f53363a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f53364b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ColorStateList f53365c;

    public i(@NotNull TextView textView) {
        f0.p(textView, "mView");
        this.f53363a = textView;
    }

    public static /* synthetic */ void d(i iVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        iVar.c(attributeSet, i10, i11);
    }

    @Nullable
    public final ColorStateList a() {
        ColorStateList colorStateList;
        if (g.f53357a.f() && (colorStateList = this.f53365c) != null && (this.f53363a instanceof f)) {
            return colorStateList;
        }
        ColorStateList colorStateList2 = this.f53364b;
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        return null;
    }

    @Nullable
    public final ColorStateList b() {
        return this.f53365c;
    }

    public final void c(@Nullable AttributeSet attributeSet, int i10, int i11) {
        ColorStateList colorStateList;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f53363a.getContext().obtainStyledAttributes(attributeSet, b.q.TPViewHighColorContrastHelper, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            this.f53364b = obtainStyledAttributes.getColorStateList(b.q.TPViewHighColorContrastHelper_android_textColor);
            this.f53365c = obtainStyledAttributes.getColorStateList(b.q.TPViewHighColorContrastHelper_textColorHighContrast);
            obtainStyledAttributes.recycle();
            if (g.f53357a.f() && (colorStateList = this.f53365c) != null) {
                TextView textView = this.f53363a;
                if (textView instanceof f) {
                    ((f) textView).setTextColorResourceHighContrast(colorStateList);
                    return;
                }
            }
            ColorStateList colorStateList2 = this.f53364b;
            if (colorStateList2 != null) {
                this.f53363a.setTextColor(colorStateList2);
            }
        }
    }

    public final void e(@Nullable ColorStateList colorStateList) {
        this.f53364b = colorStateList;
    }

    public final void f(@Nullable ColorStateList colorStateList) {
        this.f53365c = colorStateList;
    }
}
