package com.tplink.apps.feature.security.norton.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.q;
import com.tplink.apps.feature.security.norton.adapter.z;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.h;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0006\u0010\u0013\u001a\u00020\u0003R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerClientListFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lq8/h;", "Lkotlin/d1;", "K3", "", "D3", "N3", "G3", "", "queryText", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C3", "L2", "q3", "J3", "Lcom/tplink/apps/feature/security/norton/adapter/q;", "V1", "Lcom/tplink/apps/feature/security/norton/adapter/q;", "adapter", "Lcom/tplink/apps/feature/security/norton/adapter/z;", "b2", "Lcom/tplink/apps/feature/security/norton/adapter/z;", "searchAdapter", "i2", "Ljava/lang/String;", "selectClientIP", "Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "v2", "Lkotlin/p;", "F3", "()Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "viewModel", "<init>", "()V", "w2", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerClientListFragment extends BaseMvvmModalSheet<h> {
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public static final a f39801w2 = new a((u) null);

    /* renamed from: x2  reason: collision with root package name */
    public static final float f39802x2 = 0.3f;
    /* access modifiers changed from: private */
    @Nullable
    public q V1;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    public z f39803b2;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public String f39804i2 = "";
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private final p f39805v2 = FragmentViewModelLazyKt.h(this, n0.d(PortCheckerViewModel.class), new PortCheckerClientListFragment$special$$inlined$activityViewModels$default$1(this), new PortCheckerClientListFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortCheckerClientListFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerClientListFragment$a;", "", "", "DIM_AMOUNT", "F", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/security/norton/view/PortCheckerClientListFragment$b", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "Lkotlin/d1;", "b", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TPMaterialSearchView.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerClientListFragment f39806a;

        b(PortCheckerClientListFragment portCheckerClientListFragment) {
            this.f39806a = portCheckerClientListFragment;
        }

        public void a() {
            Window window;
            Dialog dialog = this.f39806a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.3f);
            }
            q y32 = this.f39806a.V1;
            if (y32 != null) {
                List<ClientSampleModel> K = this.f39806a.F3().K();
                PortCheckerClientListFragment portCheckerClientListFragment = this.f39806a;
                Iterator<ClientSampleModel> it2 = K.iterator();
                int i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (f0.g(it2.next().K(), portCheckerClientListFragment.f39804i2)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                y32.h(i10);
            }
        }

        public void b() {
            Window window;
            Dialog dialog = this.f39806a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.0f);
            }
            z z32 = this.f39806a.f39803b2;
            if (z32 != null) {
                z32.r(this.f39806a.F3().U(this.f39806a.f39804i2));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/security/norton/view/PortCheckerClientListFragment$c", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPMaterialSearchView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerClientListFragment f39807a;

        c(PortCheckerClientListFragment portCheckerClientListFragment) {
            this.f39807a = portCheckerClientListFragment;
        }

        public boolean onQueryTextChange(@NotNull String str) {
            f0.p(str, "newText");
            return false;
        }

        public boolean onQueryTextSubmit(@NotNull String str) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            this.f39807a.E3(str);
            return true;
        }
    }

    private final boolean D3() {
        return this.f39804i2.length() > 0;
    }

    /* access modifiers changed from: private */
    public final void E3(String str) {
        z zVar = this.f39803b2;
        if (zVar != null) {
            zVar.s(requireContext(), str);
        }
        z zVar2 = this.f39803b2;
        if (zVar2 != null) {
            zVar2.r(F3().U(this.f39804i2));
        }
    }

    /* access modifiers changed from: private */
    public final PortCheckerViewModel F3() {
        return (PortCheckerViewModel) this.f39805v2.getValue();
    }

    private final void G3() {
        this.f39803b2 = new z(F3().K());
        TPSearchBar tPSearchBar = ((h) Y2()).f51693c;
        FragmentManager B0 = requireActivity().B0();
        f0.o(B0, "requireActivity().supportFragmentManager");
        tPSearchBar.setManager(B0);
        z zVar = this.f39803b2;
        if (zVar != null) {
            zVar.p(new h0(this));
        }
        if (this.f39803b2 != null) {
            TPSearchBar tPSearchBar2 = ((h) Y2()).f51693c;
            z zVar2 = this.f39803b2;
            f0.m(zVar2);
            tPSearchBar2.setSearchViewAdapter(zVar2);
        }
        ((h) Y2()).f51693c.setSearchViewListener(new b(this));
        ((h) Y2()).f51693c.setTextChangeListener(new i0(this));
        ((h) Y2()).f51693c.setOnQueryTextListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void H3(PortCheckerClientListFragment portCheckerClientListFragment, ClientSampleModel clientSampleModel) {
        f0.p(portCheckerClientListFragment, "this$0");
        f0.p(clientSampleModel, "it");
        portCheckerClientListFragment.f39804i2 = String.valueOf(clientSampleModel.K());
        portCheckerClientListFragment.h2(Boolean.valueOf(portCheckerClientListFragment.D3()));
        ((h) portCheckerClientListFragment.Y2()).f51693c.J();
    }

    /* access modifiers changed from: private */
    public static final void I3(PortCheckerClientListFragment portCheckerClientListFragment, String str) {
        f0.p(portCheckerClientListFragment, "this$0");
        if (str == null) {
            str = "";
        }
        portCheckerClientListFragment.E3(str);
    }

    private final void K3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        C2(Integer.valueOf(c.g.mp_hs_security_norton_client_list));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_done));
        V1(new f0(this));
        b2(new g0(this));
        S1(Integer.valueOf(c.d.mp_hs_security_norton_fragment_norton_port_checker_client_list));
        h2(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void L3(PortCheckerClientListFragment portCheckerClientListFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(portCheckerClientListFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        if (portCheckerClientListFragment.f39804i2.length() > 0) {
            portCheckerClientListFragment.F3().j0(portCheckerClientListFragment.f39804i2);
        }
        portCheckerClientListFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void M3(PortCheckerClientListFragment portCheckerClientListFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(portCheckerClientListFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        portCheckerClientListFragment.dismiss();
    }

    private final void N3() {
        String str;
        this.V1 = new q(new j0(this));
        ((h) Y2()).f51692b.setAdapter(this.V1);
        ClientSampleModel clientSampleModel = (ClientSampleModel) CollectionsKt___CollectionsKt.B2(F3().K());
        if (clientSampleModel == null || (str = clientSampleModel.K()) == null) {
            str = "";
        }
        this.f39804i2 = str;
        q qVar = this.V1;
        if (qVar != null) {
            qVar.g(F3().K());
        }
        G3();
    }

    /* access modifiers changed from: private */
    public static final void O3(PortCheckerClientListFragment portCheckerClientListFragment, String str) {
        f0.p(portCheckerClientListFragment, "this$0");
        f0.p(str, "it");
        portCheckerClientListFragment.f39804i2 = str;
        q qVar = portCheckerClientListFragment.V1;
        if (qVar != null) {
            Iterator<ClientSampleModel> it2 = portCheckerClientListFragment.F3().K().iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (f0.g(it2.next().K(), portCheckerClientListFragment.f39804i2)) {
                    break;
                } else {
                    i10++;
                }
            }
            qVar.h(i10);
        }
        portCheckerClientListFragment.h2(Boolean.valueOf(portCheckerClientListFragment.D3()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C3 */
    public h G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        h a10 = h.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public final void J3() {
        int i10 = 0;
        for (Object next : F3().K()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            if (f0.g(((ClientSampleModel) next).K(), F3().getTargetHost())) {
                this.f39804i2 = String.valueOf(F3().getTargetHost());
                q qVar = this.V1;
                if (qVar != null) {
                    qVar.h(i10);
                }
                z zVar = this.f39803b2;
                if (zVar != null) {
                    zVar.q(i10);
                }
                h2(Boolean.valueOf(D3()));
            }
            i10 = i11;
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        K3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        N3();
        J3();
    }
}
