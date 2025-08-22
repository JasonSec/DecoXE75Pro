package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH&J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0016R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00180\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001c0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\"\u0010$\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00180%8\u0006¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b\u0019\u0010'R#\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001c0%8\u0006¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b\u001d\u0010'¨\u0006,"}, d2 = {"Landroidx/navigation/p0;", "", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "Lkotlin/d1;", "i", "j", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "a", "popUpTo", "", "saveState", "g", "h", "f", "entry", "e", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "backStackLock", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "b", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_backStack", "", "c", "_transitionsInProgress", "d", "Z", "()Z", "k", "(Z)V", "isNavigating", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "transitionsInProgress", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public abstract class p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ReentrantLock f12722a = new ReentrantLock(true);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final MutableStateFlow<List<NavBackStackEntry>> f12723b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final MutableStateFlow<Set<NavBackStackEntry>> f12724c;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d  reason: collision with root package name */
    private boolean f12725d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final StateFlow<List<NavBackStackEntry>> f12726e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final StateFlow<Set<NavBackStackEntry>> f12727f;

    public p0() {
        MutableStateFlow<List<NavBackStackEntry>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.F());
        this.f12723b = MutableStateFlow;
        MutableStateFlow<Set<NavBackStackEntry>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(f1.k());
        this.f12724c = MutableStateFlow2;
        this.f12726e = FlowKt.asStateFlow(MutableStateFlow);
        this.f12727f = FlowKt.asStateFlow(MutableStateFlow2);
    }

    @NotNull
    public abstract NavBackStackEntry a(@NotNull NavDestination navDestination, @Nullable Bundle bundle);

    @NotNull
    public final StateFlow<List<NavBackStackEntry>> b() {
        return this.f12726e;
    }

    @NotNull
    public final StateFlow<Set<NavBackStackEntry>> c() {
        return this.f12727f;
    }

    public final boolean d() {
        return this.f12725d;
    }

    public void e(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "entry");
        MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow = this.f12724c;
        mutableStateFlow.setValue(g1.y(mutableStateFlow.getValue(), navBackStackEntry));
    }

    @CallSuper
    public void f(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        MutableStateFlow<List<NavBackStackEntry>> mutableStateFlow = this.f12723b;
        mutableStateFlow.setValue(CollectionsKt___CollectionsKt.z4(CollectionsKt___CollectionsKt.l4(mutableStateFlow.getValue(), CollectionsKt___CollectionsKt.k3(this.f12723b.getValue())), navBackStackEntry));
    }

    public void g(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
        f0.p(navBackStackEntry, "popUpTo");
        ReentrantLock reentrantLock = this.f12722a;
        reentrantLock.lock();
        try {
            MutableStateFlow<List<NavBackStackEntry>> mutableStateFlow = this.f12723b;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = mutableStateFlow.getValue().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (!(!f0.g((NavBackStackEntry) next, navBackStackEntry))) {
                    break;
                }
                arrayList.add(next);
            }
            mutableStateFlow.setValue(arrayList);
            d1 d1Var = d1.f92397a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void h(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
        Object obj;
        boolean z11;
        f0.p(navBackStackEntry, "popUpTo");
        MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow = this.f12724c;
        mutableStateFlow.setValue(g1.D(mutableStateFlow.getValue(), navBackStackEntry));
        List value = this.f12726e.getValue();
        ListIterator listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj;
            if (f0.g(navBackStackEntry2, navBackStackEntry) || this.f12726e.getValue().lastIndexOf(navBackStackEntry2) >= this.f12726e.getValue().lastIndexOf(navBackStackEntry)) {
                z11 = false;
                continue;
            } else {
                z11 = true;
                continue;
            }
            if (z11) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) obj;
        if (navBackStackEntry3 != null) {
            MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow2 = this.f12724c;
            mutableStateFlow2.setValue(g1.D(mutableStateFlow2.getValue(), navBackStackEntry3));
        }
        g(navBackStackEntry, z10);
    }

    public void i(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f12722a;
        reentrantLock.lock();
        try {
            MutableStateFlow<List<NavBackStackEntry>> mutableStateFlow = this.f12723b;
            mutableStateFlow.setValue(CollectionsKt___CollectionsKt.z4(mutableStateFlow.getValue(), navBackStackEntry));
            d1 d1Var = d1.f92397a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "backStackEntry");
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) CollectionsKt___CollectionsKt.q3(this.f12726e.getValue());
        if (navBackStackEntry2 != null) {
            MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow = this.f12724c;
            mutableStateFlow.setValue(g1.D(mutableStateFlow.getValue(), navBackStackEntry2));
        }
        MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow2 = this.f12724c;
        mutableStateFlow2.setValue(g1.D(mutableStateFlow2.getValue(), navBackStackEntry));
        i(navBackStackEntry);
    }

    public final void k(boolean z10) {
        this.f12725d = z10;
    }
}
