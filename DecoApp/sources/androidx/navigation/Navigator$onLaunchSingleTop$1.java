package androidx.navigation;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/navigation/NavDestination;", "D", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/d1;", "a", "(Landroidx/navigation/NavOptionsBuilder;)V"}, k = 3, mv = {1, 6, 0})
final class Navigator$onLaunchSingleTop$1 extends Lambda implements l<NavOptionsBuilder, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final Navigator$onLaunchSingleTop$1 f12592a = new Navigator$onLaunchSingleTop$1();

    Navigator$onLaunchSingleTop$1() {
        super(1);
    }

    public final void a(@NotNull NavOptionsBuilder navOptionsBuilder) {
        f0.p(navOptionsBuilder, "$this$navOptions");
        navOptionsBuilder.m(true);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((NavOptionsBuilder) obj);
        return d1.f92397a;
    }
}
