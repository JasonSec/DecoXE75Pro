package com.lzf.easyfloat.interfaces;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.lzf.easyfloat.enums.SidePattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\"\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/lzf/easyfloat/interfaces/d;", "", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "parentView", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "Landroid/animation/Animator;", "b", "a", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public interface d {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class a {
        @Nullable
        public static Animator a(d dVar, @NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern) {
            f0.q(view, "view");
            f0.q(viewGroup, "parentView");
            f0.q(sidePattern, "sidePattern");
            return null;
        }

        @Nullable
        public static Animator b(d dVar, @NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern) {
            f0.q(view, "view");
            f0.q(viewGroup, "parentView");
            f0.q(sidePattern, "sidePattern");
            return null;
        }
    }

    @Nullable
    Animator a(@NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern);

    @Nullable
    Animator b(@NotNull View view, @NotNull ViewGroup viewGroup, @NotNull SidePattern sidePattern);
}
