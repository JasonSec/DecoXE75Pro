package com.lzf.easyfloat.anim;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/lzf/easyfloat/anim/a;", "", "Landroid/animation/Animator;", "a", "b", "Lcom/lzf/easyfloat/interfaces/d;", "Lcom/lzf/easyfloat/interfaces/d;", "onFloatAnimator", "Landroid/view/View;", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "c", "Landroid/view/ViewGroup;", "parentView", "Lcom/lzf/easyfloat/enums/SidePattern;", "d", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "<init>", "(Lcom/lzf/easyfloat/interfaces/d;Landroid/view/View;Landroid/view/ViewGroup;Lcom/lzf/easyfloat/enums/SidePattern;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final d f27638a;

    /* renamed from: b  reason: collision with root package name */
    private final View f27639b;

    /* renamed from: c  reason: collision with root package name */
    private final ViewGroup f27640c;

    /* renamed from: d  reason: collision with root package name */
    private final SidePattern f27641d;

    public a(@Nullable d dVar, @NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern) {
        f0.q(view, "view");
        f0.q(viewGroup, "parentView");
        f0.q(sidePattern, "sidePattern");
        this.f27638a = dVar;
        this.f27639b = view;
        this.f27640c = viewGroup;
        this.f27641d = sidePattern;
    }

    @Nullable
    public final Animator a() {
        d dVar = this.f27638a;
        if (dVar != null) {
            return dVar.b(this.f27639b, this.f27640c, this.f27641d);
        }
        return null;
    }

    @Nullable
    public final Animator b() {
        d dVar = this.f27638a;
        if (dVar != null) {
            return dVar.a(this.f27639b, this.f27640c, this.f27641d);
        }
        return null;
    }
}
