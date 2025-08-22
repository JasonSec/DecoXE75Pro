package androidx.navigation;

import gm.l;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/NavDestination;", "destination", "a", "(Landroidx/navigation/NavDestination;)Landroidx/navigation/NavDestination;"}, k = 3, mv = {1, 6, 0})
final class NavController$popBackStackInternal$3 extends Lambda implements l<NavDestination, NavDestination> {

    /* renamed from: a  reason: collision with root package name */
    public static final NavController$popBackStackInternal$3 f12527a = new NavController$popBackStackInternal$3();

    NavController$popBackStackInternal$3() {
        super(1);
    }

    @Nullable
    /* renamed from: a */
    public final NavDestination invoke(@NotNull NavDestination navDestination) {
        f0.p(navDestination, RtspHeaders.Values.DESTINATION);
        NavGraph H = navDestination.H();
        boolean z10 = false;
        if (H != null && H.r0() == navDestination.w()) {
            z10 = true;
        }
        if (z10) {
            return navDestination.H();
        }
        return null;
    }
}
