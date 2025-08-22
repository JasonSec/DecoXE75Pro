package com.github.florent37.runtimepermission.kotlin;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.github.florent37.runtimepermission.c;
import com.github.florent37.runtimepermission.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\f\u001a\u00020\b*\u00020\u000b2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "", "permissions", "Lkotlin/Function1;", "Lcom/github/florent37/runtimepermission/c;", "Lkotlin/d1;", "acceptedblock", "Lcom/github/florent37/runtimepermission/kotlin/b;", "a", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;Lgm/l;)Lcom/github/florent37/runtimepermission/kotlin/b;", "Landroidx/fragment/app/FragmentActivity;", "b", "(Landroidx/fragment/app/FragmentActivity;[Ljava/lang/String;Lgm/l;)Lcom/github/florent37/runtimepermission/kotlin/b;", "runtime-permission-kotlin_release"}, k = 2, mv = {1, 4, 0})
public final class d {
    @NotNull
    public static final b a(@NotNull Fragment fragment, @NotNull String[] strArr, @NotNull l<? super c, d1> lVar) {
        f0.q(fragment, "receiver$0");
        f0.q(strArr, "permissions");
        f0.q(lVar, "acceptedblock");
        e k10 = e.h(fragment.getActivity(), new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).k(new c(lVar));
        f0.h(k10, "RuntimePermission.askPer…onAccepted(acceptedblock)");
        return new b(k10);
    }

    @NotNull
    public static final b b(@NotNull FragmentActivity fragmentActivity, @NotNull String[] strArr, @NotNull l<? super c, d1> lVar) {
        f0.q(fragmentActivity, "receiver$0");
        f0.q(strArr, "permissions");
        f0.q(lVar, "acceptedblock");
        e k10 = e.h(fragmentActivity, new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).k(new c(lVar));
        f0.h(k10, "RuntimePermission.askPer…onAccepted(acceptedblock)");
        return new b(k10);
    }
}
