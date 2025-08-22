package com.tplink.design.bottomsheet.adapter;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.graphics.drawable.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\n\u0012\b\b\u0001\u0010\u001c\u001a\u00020\n\u0012\b\b\u0001\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8GX\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u001c\u001a\u00020\n8GX\u0004¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0005\u0010\u000e¨\u0006 "}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/h;", "Lcom/tplink/design/bottomsheet/adapter/e;", "", "getTitle", "Landroid/view/MenuItem;", "a", "Landroid/view/MenuItem;", "d", "()Landroid/view/MenuItem;", "menuItem", "", "b", "I", "e", "()I", "textColor", "c", "mTintColor", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "f", "(Landroid/graphics/drawable/Drawable;)V", "icon", "Ljava/lang/String;", "mTitle", "id", "g", "background", "tintColor", "<init>", "(Landroid/view/MenuItem;III)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class h implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final MenuItem f46066a;
    @ColorInt

    /* renamed from: b  reason: collision with root package name */
    private final int f46067b;
    @ColorInt

    /* renamed from: c  reason: collision with root package name */
    private final int f46068c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Drawable f46069d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f46070e;

    /* renamed from: f  reason: collision with root package name */
    private final int f46071f;
    @DrawableRes

    /* renamed from: g  reason: collision with root package name */
    private final int f46072g;

    public h(@NotNull MenuItem menuItem, @ColorInt int i10, @DrawableRes int i11, @ColorInt int i12) {
        Drawable drawable;
        f0.p(menuItem, "menuItem");
        this.f46066a = menuItem;
        this.f46069d = menuItem.getIcon();
        this.f46071f = menuItem.getItemId();
        this.f46070e = String.valueOf(menuItem.getTitle());
        this.f46067b = i10;
        this.f46072g = i11;
        this.f46068c = i12;
        if (i12 != -1 && (drawable = this.f46069d) != null) {
            f0.m(drawable);
            Drawable r10 = d.r(drawable);
            this.f46069d = r10;
            f0.m(r10);
            d.n(r10, i12);
        }
    }

    @DrawableRes
    public final int a() {
        return this.f46072g;
    }

    @Nullable
    public final Drawable b() {
        return this.f46069d;
    }

    public final int c() {
        return this.f46071f;
    }

    @NotNull
    public final MenuItem d() {
        return this.f46066a;
    }

    @ColorInt
    public final int e() {
        return this.f46067b;
    }

    public final void f(@Nullable Drawable drawable) {
        this.f46069d = drawable;
    }

    @NotNull
    public String getTitle() {
        return this.f46070e;
    }
}
