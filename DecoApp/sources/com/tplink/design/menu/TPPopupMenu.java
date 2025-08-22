package com.tplink.design.menu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.Menu;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.MenuRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\b\u0001\u0010!\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0002J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0018\u0010)\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010*R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,¨\u0006/"}, d2 = {"Lcom/tplink/design/menu/TPPopupMenu;", "", "", "iconEnable", "Lkotlin/d1;", "g", "", "gravity", "i", "popupStyleAttr", "m", "popupStyleRes", "n", "Landroidx/appcompat/widget/q0$e;", "listener", "l", "Landroidx/appcompat/widget/q0$d;", "k", "enable", "j", "Landroidx/appcompat/widget/q0;", "f", "o", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/view/View;", "b", "Landroid/view/View;", "anchor", "c", "I", "menuRes", "d", "Lkotlin/p;", "h", "()Landroidx/appcompat/widget/q0;", "popup", "e", "Landroidx/appcompat/widget/q0$e;", "menuItemClickListener", "Landroidx/appcompat/widget/q0$d;", "onDismissListener", "Z", "<init>", "(Landroid/content/Context;Landroid/view/View;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPPopupMenu {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f46422a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final View f46423b;

    /* renamed from: c  reason: collision with root package name */
    private final int f46424c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f46425d = r.a(new TPPopupMenu$popup$2(this));
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f46426e;
    /* access modifiers changed from: private */
    @AttrRes

    /* renamed from: f  reason: collision with root package name */
    public int f46427f = b.c.popupMenuStyle;
    /* access modifiers changed from: private */
    @StyleRes

    /* renamed from: g  reason: collision with root package name */
    public int f46428g = b.p.Widget_TPDesign_PopupMenu;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private q0.e f46429h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private q0.d f46430i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46431j;

    public TPPopupMenu(@NotNull Context context, @NotNull View view, @MenuRes int i10) {
        f0.p(context, "context");
        f0.p(view, "anchor");
        this.f46422a = context;
        this.f46423b = view;
        this.f46424c = i10;
    }

    @SuppressLint({"RestrictedApi"})
    private final void g(boolean z10) {
        if (z10 && (h().d() instanceof f)) {
            Menu d10 = h().d();
            f0.n(d10, "null cannot be cast to non-null type androidx.appcompat.view.menu.MenuBuilder");
            ((f) d10).h0(true);
        }
    }

    private final q0 h() {
        return (q0) this.f46425d.getValue();
    }

    @NotNull
    public final q0 f() {
        h().e().inflate(this.f46424c, h().d());
        g(this.f46431j);
        h().k(this.f46429h);
        h().j(this.f46430i);
        return h();
    }

    @NotNull
    public final TPPopupMenu i(int i10) {
        this.f46426e = i10;
        return this;
    }

    @NotNull
    public final TPPopupMenu j(boolean z10) {
        this.f46431j = z10;
        return this;
    }

    @NotNull
    public final TPPopupMenu k(@Nullable q0.d dVar) {
        this.f46430i = dVar;
        return this;
    }

    @NotNull
    public final TPPopupMenu l(@Nullable q0.e eVar) {
        this.f46429h = eVar;
        return this;
    }

    @NotNull
    public final TPPopupMenu m(@AttrRes int i10) {
        this.f46427f = i10;
        return this;
    }

    @NotNull
    public final TPPopupMenu n(@StyleRes int i10) {
        this.f46428g = i10;
        return this;
    }

    @NotNull
    public final q0 o() {
        f().l();
        return h();
    }
}
