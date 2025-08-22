package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.adapter.ConnectionTypeSelectAdapter;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.l;

@AndroidEntryPoint
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApLanTypeSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/l;", "Lkotlin/d1;", "v1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t1", "l1", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter;", "o", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter;", "adapter", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "p", "Lkotlin/p;", "u1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "viewModel", "<init>", "()V", "q", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanSettingsApLanTypeSelectFragment extends Hilt_LanSettingsApLanTypeSelectFragment<l> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f32157q = new a((u) null);
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private ConnectionTypeSelectAdapter f32158o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f32159p = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanSettingsApLanTypeSelectFragment$special$$inlined$activityViewModels$default$1(this), new LanSettingsApLanTypeSelectFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanSettingsApLanTypeSelectFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApLanTypeSelectFragment$a;", "", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApLanTypeSelectFragment;", "a", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final LanSettingsApLanTypeSelectFragment a() {
            return new LanSettingsApLanTypeSelectFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApLanTypeSelectFragment$b", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter$a;", "", "type", "Lkotlin/d1;", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ConnectionTypeSelectAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanSettingsApLanTypeSelectFragment f32160a;

        b(LanSettingsApLanTypeSelectFragment lanSettingsApLanTypeSelectFragment) {
            this.f32160a = lanSettingsApLanTypeSelectFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "type");
            this.f32160a.u1().X(str);
            this.f32160a.getParentFragmentManager().r1();
        }
    }

    /* access modifiers changed from: private */
    public final LanSettingsViewModel u1() {
        return (LanSettingsViewModel) this.f32159p.getValue();
    }

    private final void v1() {
        ((l) N0()).f34924c.f22378b.setTitle(getString(c.e.mp_wl_connection_type));
        j1(((l) N0()).f34924c.f22378b);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        ConnectionTypeSelectAdapter connectionTypeSelectAdapter = new ConnectionTypeSelectAdapter(requireContext, new b(this));
        this.f32158o = connectionTypeSelectAdapter;
        connectionTypeSelectAdapter.m(u1().A());
        ((l) N0()).f34923b.setAdapter(this.f32158o);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        v1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t1 */
    public l q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l c10 = l.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }
}
