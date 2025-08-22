package com.tplink.design.topbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001f\u0010#\"\u0004\b$\u0010%R$\u0010(\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001a\u0010#\"\u0004\b'\u0010%R$\u0010*\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001b\u001a\u0004\b\u0015\u0010#\"\u0004\b)\u0010%¨\u0006-"}, d2 = {"Lcom/tplink/design/topbar/k;", "", "Landroid/content/Context;", "context", "", "resId", "c", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "e", "", "o", "n", "m", "k", "i", "g", "Lcom/tplink/design/topbar/TPTopBar;", "a", "Lcom/tplink/design/topbar/TPTopBar;", "mView", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", "I", "titleTextSizeUnit", "d", "startOptionTextSizeUnit", "endOptionTextSizeUnit", "f", "()Ljava/lang/String;", "l", "(Ljava/lang/String;)V", "titleZoomToolTipText", "j", "startOptionZoomToolTipText", "h", "endOptionZoomToolTipText", "<init>", "(Lcom/tplink/design/topbar/TPTopBar;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTopBar f46948a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46949b = TPTopBar.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private int f46950c = 2;

    /* renamed from: d  reason: collision with root package name */
    private int f46951d = 2;

    /* renamed from: e  reason: collision with root package name */
    private int f46952e = 2;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f46953f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f46954g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f46955h;

    public k(@NotNull TPTopBar tPTopBar) {
        f0.p(tPTopBar, "mView");
        this.f46948a = tPTopBar;
    }

    private final int c(Context context, int i10) {
        if (i10 == 0) {
            return 2;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, b.q.TextAppearance);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…tAppearance\n            )");
        TypedValue peekValue = obtainStyledAttributes.peekValue(b.q.TextAppearance_android_textSize);
        if (peekValue == null) {
            return 2;
        }
        obtainStyledAttributes.recycle();
        return peekValue.getComplexUnit();
    }

    public static /* synthetic */ void f(k kVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        kVar.e(attributeSet, i10, i11);
    }

    @Nullable
    public final String a() {
        return this.f46955h;
    }

    @Nullable
    public final String b() {
        return this.f46954g;
    }

    @Nullable
    public final String d() {
        return this.f46953f;
    }

    public final void e(@Nullable AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f46948a.getContext().obtainStyledAttributes(attributeSet, b.q.TPTopBar, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            int resourceId = obtainStyledAttributes.getResourceId(b.q.TPTopBar_titleTextAppearance, 0);
            Context context = this.f46948a.getContext();
            f0.o(context, "mView.context");
            this.f46950c = c(context, resourceId);
            int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPTopBar_startOptionTextAppearance, 0);
            Context context2 = this.f46948a.getContext();
            f0.o(context2, "mView.context");
            this.f46951d = c(context2, resourceId2);
            int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPTopBar_endOptionTextAppearance, 0);
            Context context3 = this.f46948a.getContext();
            f0.o(context3, "mView.context");
            this.f46952e = c(context3, resourceId3);
            this.f46953f = obtainStyledAttributes.getString(b.q.TPTopBar_titleZoomToolTipText);
            this.f46954g = obtainStyledAttributes.getString(b.q.TPTopBar_startOptionZoomToolTipText);
            this.f46955h = obtainStyledAttributes.getString(b.q.TPTopBar_endOptionZoomToolTipText);
            obtainStyledAttributes.recycle();
        }
    }

    public final void g(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f46952e = c(context, i10);
    }

    public final void h(@Nullable String str) {
        this.f46955h = str;
    }

    public final void i(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f46951d = c(context, i10);
    }

    public final void j(@Nullable String str) {
        this.f46954g = str;
    }

    public final void k(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f46950c = c(context, i10);
    }

    public final void l(@Nullable String str) {
        this.f46953f = str;
    }

    public final boolean m() {
        int i10 = this.f46952e;
        return i10 == 0 || i10 == 1;
    }

    public final boolean n() {
        int i10 = this.f46951d;
        return i10 == 0 || i10 == 1;
    }

    public final boolean o() {
        int i10 = this.f46950c;
        return i10 == 0 || i10 == 1;
    }
}
