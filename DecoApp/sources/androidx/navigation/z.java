package androidx.navigation;

import androidx.annotation.IdRes;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0017\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 B#\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u001e\u001a\u00020\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001f\u0010\"J\u001e\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0004*\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001J\r\u0010\b\u001a\u00020\u0006*\u00020\u0003H\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006#"}, d2 = {"Landroidx/navigation/z;", "Landroidx/navigation/x;", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "D", "navDestination", "Lkotlin/d1;", "m", "o", "destination", "k", "l", "Landroidx/navigation/n0;", "h", "Landroidx/navigation/n0;", "n", "()Landroidx/navigation/n0;", "provider", "", "i", "I", "startDestinationId", "", "j", "Ljava/lang/String;", "startDestinationRoute", "", "Ljava/util/List;", "destinations", "id", "startDestination", "<init>", "(Landroidx/navigation/n0;II)V", "route", "(Landroidx/navigation/n0;Ljava/lang/String;Ljava/lang/String;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public class z extends x<NavGraph> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final n0 f12798h;
    @IdRes

    /* renamed from: i  reason: collision with root package name */
    private int f12799i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f12800j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final List<NavDestination> f12801k = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "NavGraphBuilder(provider, startDestination = startDestination.toString(), route = id.toString())", imports = {}))
    public z(@NotNull n0 n0Var, @IdRes int i10, @IdRes int i11) {
        super(n0Var.e(c0.class), i10);
        f0.p(n0Var, "provider");
        this.f12798h = n0Var;
        this.f12799i = i11;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(@NotNull n0 n0Var, @NotNull String str, @Nullable String str2) {
        super(n0Var.e(c0.class), str2);
        f0.p(n0Var, "provider");
        f0.p(str, "startDestination");
        this.f12798h = n0Var;
        this.f12800j = str;
    }

    public final void k(@NotNull NavDestination navDestination) {
        f0.p(navDestination, RtspHeaders.Values.DESTINATION);
        this.f12801k.add(navDestination);
    }

    @NotNull
    /* renamed from: l */
    public NavGraph c() {
        NavGraph navGraph = (NavGraph) super.c();
        navGraph.h0(this.f12801k);
        int i10 = this.f12799i;
        if (i10 != 0 || this.f12800j != null) {
            String str = this.f12800j;
            if (str != null) {
                f0.m(str);
                navGraph.v0(str);
            } else {
                navGraph.u0(i10);
            }
            return navGraph;
        } else if (i() != null) {
            throw new IllegalStateException("You must set a start destination route");
        } else {
            throw new IllegalStateException("You must set a start destination id");
        }
    }

    public final <D extends NavDestination> void m(@NotNull x<? extends D> xVar) {
        f0.p(xVar, "navDestination");
        this.f12801k.add(xVar.c());
    }

    @NotNull
    public final n0 n() {
        return this.f12798h;
    }

    public final void o(@NotNull NavDestination navDestination) {
        f0.p(navDestination, "<this>");
        k(navDestination);
    }
}
