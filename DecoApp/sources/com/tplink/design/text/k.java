package com.tplink.design.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J$\u0010\r\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0002J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0002R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001c\u0010\u001d\u001a\n \u001b*\u0004\u0018\u00010\u00100\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0016\u0010#\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/design/text/k;", "", "", "b", "Landroid/content/Context;", "context", "ap", "Lkotlin/d1;", "a", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "d", "", "i", "", "tooltip", "h", "c", "unit", "g", "resId", "f", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mView", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "I", "textSizeUnit", "zoomToolTipText", "e", "Z", "markAsAccessibilityHeader", "<init>", "(Landroid/widget/TextView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f46867a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46868b = k.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private int f46869c = 2;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f46870d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46871e;

    public k(@NotNull TextView textView) {
        f0.p(textView, "mView");
        this.f46867a = textView;
    }

    private final void a(Context context, int i10) {
        if (i10 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, b.q.TextAppearance);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…tAppearance\n            )");
            TypedValue peekValue = obtainStyledAttributes.peekValue(b.q.TextAppearance_android_textSize);
            this.f46869c = peekValue != null ? peekValue.getComplexUnit() : 2;
            obtainStyledAttributes.recycle();
        }
    }

    private final int b() {
        return this.f46869c;
    }

    public static /* synthetic */ void e(k kVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        kVar.d(attributeSet, i10, i11);
    }

    @Nullable
    public final String c() {
        return this.f46870d;
    }

    public final void d(@Nullable AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f46867a.getContext().obtainStyledAttributes(attributeSet, b.q.TPTextViewHelper, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            int resourceId = obtainStyledAttributes.getResourceId(b.q.TPTextViewHelper_android_textAppearance, 0);
            Context context = this.f46867a.getContext();
            f0.o(context, "mView.context");
            a(context, resourceId);
            int i12 = b.q.TPTextViewHelper_android_textSize;
            if (obtainStyledAttributes.getDimension(i12, 0.0f) > 0.0f) {
                TypedValue peekValue = obtainStyledAttributes.peekValue(i12);
                this.f46869c = peekValue != null ? peekValue.getComplexUnit() : 2;
            }
            this.f46870d = obtainStyledAttributes.getString(b.q.TPTextViewHelper_zoomToolTipText);
            boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPTextViewHelper_markAsAccessibilityHeader, false);
            this.f46871e = z10;
            if (z10) {
                g.g(this.f46867a).t();
            }
            obtainStyledAttributes.recycle();
        }
    }

    public final void f(@NotNull Context context, int i10) {
        f0.p(context, "context");
        a(context, i10);
    }

    public final void g(int i10) {
        this.f46869c = i10;
    }

    public final void h(@Nullable String str) {
        this.f46870d = str;
    }

    public final boolean i() {
        int i10 = this.f46869c;
        return i10 == 0 || i10 == 1;
    }
}
