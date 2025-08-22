package com.tplink.design.topbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.appbar.MaterialToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0004J\u0016\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u001c\u0010#\u001a\n !*\u0004\u0018\u00010\u00110\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\"¨\u0006-"}, d2 = {"Lcom/tplink/design/topbar/f;", "", "Landroid/content/Context;", "context", "", "resId", "c", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "f", "", "p", "o", "n", "", "tooltip", "m", "e", "j", "b", "d", "a", "unit", "l", "i", "k", "h", "Lcom/google/android/material/appbar/MaterialToolbar;", "Lcom/google/android/material/appbar/MaterialToolbar;", "mView", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "I", "titleTextSizeUnit", "subTitleTextSizeUnit", "actionMenuTextSizeUnit", "titleZoomToolTipText", "g", "subTitleZoomToolTipText", "<init>", "(Lcom/google/android/material/appbar/MaterialToolbar;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialToolbar f46937a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46938b = f.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private int f46939c = 2;

    /* renamed from: d  reason: collision with root package name */
    private int f46940d = 2;

    /* renamed from: e  reason: collision with root package name */
    private int f46941e = 2;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f46942f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f46943g;

    public f(@NotNull MaterialToolbar materialToolbar) {
        f0.p(materialToolbar, "mView");
        this.f46937a = materialToolbar;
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

    public static /* synthetic */ void g(f fVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        fVar.f(attributeSet, i10, i11);
    }

    public final int a() {
        return this.f46940d;
    }

    @Nullable
    public final String b() {
        return this.f46943g;
    }

    public final int d() {
        return this.f46939c;
    }

    @Nullable
    public final String e() {
        return this.f46942f;
    }

    public final void f(@Nullable AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f46937a.getContext().obtainStyledAttributes(attributeSet, b.q.TPMaterialToolBarHelper, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            int resourceId = obtainStyledAttributes.getResourceId(b.q.TPMaterialToolBarHelper_titleTextAppearance, 0);
            Context context = this.f46937a.getContext();
            f0.o(context, "mView.context");
            this.f46939c = c(context, resourceId);
            int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPMaterialToolBarHelper_subtitleTextAppearance, 0);
            Context context2 = this.f46937a.getContext();
            f0.o(context2, "mView.context");
            this.f46940d = c(context2, resourceId2);
            int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPMaterialToolBarHelper_actionMenuTextAppearance, 0);
            Context context3 = this.f46937a.getContext();
            f0.o(context3, "mView.context");
            this.f46941e = c(context3, resourceId3);
            this.f46942f = obtainStyledAttributes.getString(b.q.TPMaterialToolBarHelper_titleZoomToolTipText);
            this.f46943g = obtainStyledAttributes.getString(b.q.TPMaterialToolBarHelper_subTitleZoomToolTipText);
            obtainStyledAttributes.recycle();
        }
    }

    public final void h(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f46940d = c(context, i10);
    }

    public final void i(int i10) {
        this.f46940d = i10;
    }

    public final void j(@Nullable String str) {
        this.f46943g = str;
    }

    public final void k(@NotNull Context context, int i10) {
        f0.p(context, "context");
        this.f46939c = c(context, i10);
    }

    public final void l(int i10) {
        this.f46939c = i10;
    }

    public final void m(@Nullable String str) {
        this.f46942f = str;
    }

    public final boolean n() {
        int i10 = this.f46941e;
        return i10 == 0 || i10 == 1;
    }

    public final boolean o() {
        int i10 = this.f46940d;
        return i10 == 0 || i10 == 1;
    }

    public final boolean p() {
        int i10 = this.f46939c;
        return i10 == 0 || i10 == 1;
    }
}
