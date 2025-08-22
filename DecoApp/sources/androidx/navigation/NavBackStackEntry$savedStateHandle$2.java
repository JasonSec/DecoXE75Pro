package androidx.navigation;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a1;
import androidx.lifecycle.m0;
import androidx.lifecycle.w0;
import androidx.navigation.NavBackStackEntry;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/m0;", "a", "()Landroidx/lifecycle/m0;"}, k = 3, mv = {1, 6, 0})
final class NavBackStackEntry$savedStateHandle$2 extends Lambda implements a<m0> {
    final /* synthetic */ NavBackStackEntry this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavBackStackEntry$savedStateHandle$2(NavBackStackEntry navBackStackEntry) {
        super(0);
        this.this$0 = navBackStackEntry;
    }

    @NotNull
    /* renamed from: a */
    public final m0 invoke() {
        if (this.this$0.f12483j) {
            if (this.this$0.f12481h.b() != Lifecycle.State.DESTROYED) {
                return ((NavBackStackEntry.c) new w0((a1) this.this$0, (w0.b) new NavBackStackEntry.b(this.this$0)).a(NavBackStackEntry.c.class)).b();
            }
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
    }
}
