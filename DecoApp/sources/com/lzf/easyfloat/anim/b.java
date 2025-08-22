package com.lzf.easyfloat.anim;

import android.animation.Animator;
import android.view.View;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/lzf/easyfloat/anim/b;", "", "Landroid/animation/Animator;", "a", "b", "Landroid/view/View;", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "c", "Landroid/view/WindowManager;", "windowManager", "Lx3/a;", "d", "Lx3/a;", "config", "<init>", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Lx3/a;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final View f27642a;

    /* renamed from: b  reason: collision with root package name */
    private final WindowManager.LayoutParams f27643b;

    /* renamed from: c  reason: collision with root package name */
    private final WindowManager f27644c;

    /* renamed from: d  reason: collision with root package name */
    private final a f27645d;

    public b(@NotNull View view, @NotNull WindowManager.LayoutParams layoutParams, @NotNull WindowManager windowManager, @NotNull a aVar) {
        f0.q(view, "view");
        f0.q(layoutParams, "params");
        f0.q(windowManager, "windowManager");
        f0.q(aVar, "config");
        this.f27642a = view;
        this.f27643b = layoutParams;
        this.f27644c = windowManager;
        this.f27645d = aVar;
    }

    @Nullable
    public final Animator a() {
        com.lzf.easyfloat.interfaces.b A = this.f27645d.A();
        if (A != null) {
            return A.a(this.f27642a, this.f27643b, this.f27644c, this.f27645d.T());
        }
        return null;
    }

    @Nullable
    public final Animator b() {
        com.lzf.easyfloat.interfaces.b A = this.f27645d.A();
        if (A != null) {
            return A.b(this.f27642a, this.f27643b, this.f27644c, this.f27645d.T());
        }
        return null;
    }
}
