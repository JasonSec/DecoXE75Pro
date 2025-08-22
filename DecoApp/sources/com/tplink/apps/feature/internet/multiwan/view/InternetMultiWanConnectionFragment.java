package com.tplink.apps.feature.internet.multiwan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.multiwan.viewmodel.InternetMultiWanConnectionViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import o7.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q7.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/internet/multiwan/view/InternetMultiWanConnectionFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/g;", "Lkotlin/d1;", "y1", "", "ipv4Accessible", "ipv6Accessible", "B1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "v1", "l1", "Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetMultiWanConnectionViewModel;", "o", "Lkotlin/p;", "x1", "()Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetMultiWanConnectionViewModel;", "mViewModel", "Lq7/c;", "p", "w1", "()Lq7/c;", "mAdapter", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetMultiWanConnectionFragment extends Hilt_InternetMultiWanConnectionFragment<g> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31291o = FragmentViewModelLazyKt.h(this, n0.d(InternetMultiWanConnectionViewModel.class), new InternetMultiWanConnectionFragment$special$$inlined$activityViewModels$default$1(this), new InternetMultiWanConnectionFragment$special$$inlined$activityViewModels$default$2((a) null, this), new InternetMultiWanConnectionFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f31292p = r.a(new InternetMultiWanConnectionFragment$mAdapter$2(this));

    /* access modifiers changed from: private */
    public static final void A1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void B1(boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(1L);
        }
        if (z11) {
            arrayList.add(2L);
        }
        w1().y(arrayList);
        ((g) N0()).f33902b.setVisibility(arrayList.size() < 2 ? 8 : 0);
    }

    private final c w1() {
        return (c) this.f31292p.getValue();
    }

    private final InternetMultiWanConnectionViewModel x1() {
        return (InternetMultiWanConnectionViewModel) this.f31291o.getValue();
    }

    private final void y1() {
        ((g) N0()).f33903c.setAdapter(w1());
        new d(((g) N0()).f33902b, ((g) N0()).f33903c, new a()).a();
    }

    /* access modifiers changed from: private */
    public static final void z1(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.d.mp_wl_common_ipv4 : c.d.mp_wl_common_ipv6);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        y1();
        x1().u();
        x1().h().j(getViewLifecycleOwner(), new b(new InternetMultiWanConnectionFragment$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        g d10 = g.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
