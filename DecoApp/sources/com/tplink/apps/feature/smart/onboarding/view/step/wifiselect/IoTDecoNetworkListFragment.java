package com.tplink.apps.feature.smart.onboarding.view.step.wifiselect;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.smart.onboarding.adapter.IoTDecoNetworkListAdapter;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.NetworkAttributesBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceCommunicationViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import i5.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y8.d2;
import y8.m;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001e\u0010\f\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0004H\u0014J\b\u0010\u0018\u001a\u00020\u0004H\u0014J\b\u0010\u0019\u001a\u00020\u0004H\u0014R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/m;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/IoTDeviceCommunicationViewModel;", "Lkotlin/d1;", "H1", "Li5/b;", "item", "C1", "", "availableList", "selectedItem", "K1", "L1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B1", "Ljava/lang/Class;", "p1", "v1", "q1", "r1", "Lcom/tplink/apps/feature/smart/onboarding/adapter/IoTDecoNetworkListAdapter;", "n", "Lcom/tplink/apps/feature/smart/onboarding/adapter/IoTDecoNetworkListAdapter;", "adapter", "o", "Ljava/util/List;", "<init>", "()V", "p", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class IoTDecoNetworkListFragment extends IoTBaseFragment<m, IoTDeviceCommunicationViewModel> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f41697p = new a((u) null);
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private static final String f41698q = n0.d(IoTDecoNetworkListFragment.class).t();
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final String f41699r = "NetworkHelpFragment";

    /* renamed from: s  reason: collision with root package name */
    private static c f41700s;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private IoTDecoNetworkListAdapter f41701n;

    /* renamed from: o  reason: collision with root package name */
    private List<? extends b> f41702o;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment;", "a", "", "TAG", "Ljava/lang/String;", "TAG_NETWORK_HELP", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final IoTDecoNetworkListFragment a(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
            IoTDecoNetworkListFragment ioTDecoNetworkListFragment = new IoTDecoNetworkListFragment();
            ioTDecoNetworkListFragment.setArguments(bundle);
            return ioTDecoNetworkListFragment;
        }
    }

    private final void C1(b bVar) {
        td.a.l(f41698q, "goNextPage");
        L1(bVar);
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            this.f41094l.b().setAccessPointBean(new com.tplink.apps.feature.smart.onboarding.bean.a(bVar.f(), bVar.e(), bVar.c()));
            if (this.f41094l.b().getTssIotDeviceList() != null) {
                this.f41094l.b().setNetworkType(bVar.d());
            }
            eVar.V(this.f41094l);
            eVar.l();
            List<? extends b> list = this.f41702o;
            if (list != null) {
                if (list == null) {
                    f0.S("availableList");
                    list = null;
                }
                K1(list, bVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(IoTDecoNetworkListFragment ioTDecoNetworkListFragment, View view) {
        if (f41700s == null) {
            f41700s = new c();
        }
        if (!f41700s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ioTDecoNetworkListFragment, "this$0");
            ioTDecoNetworkListFragment.m();
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(IoTDecoNetworkListFragment ioTDecoNetworkListFragment, View view) {
        if (f41700s == null) {
            f41700s = new c();
        }
        if (!f41700s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ioTDecoNetworkListFragment, "this$0");
            IoTDecoNetworkListAdapter ioTDecoNetworkListAdapter = ioTDecoNetworkListFragment.f41701n;
            b k10 = ioTDecoNetworkListAdapter != null ? ioTDecoNetworkListAdapter.k() : null;
            if (k10 != null) {
                ioTDecoNetworkListFragment.C1(k10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(IoTDecoNetworkListFragment ioTDecoNetworkListFragment, View view) {
        if (f41700s == null) {
            f41700s = new c();
        }
        if (!f41700s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ioTDecoNetworkListFragment, "this$0");
            ioTDecoNetworkListFragment.H1();
        }
    }

    @JvmStatic
    @NotNull
    public static final IoTDecoNetworkListFragment G1(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41697p.a(cVar);
    }

    private final void H1() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(c.f.mp_svg_nav_help).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.i.mp_iot_talkback_close).h(false).f(c.f.mp_iot_sheet_deco_network_list).g(new a());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, f41699r);
    }

    /* access modifiers changed from: private */
    public static final void I1(TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        d2 a10 = d2.a(view);
        f0.o(a10, "bind(view)");
        a10.f52830e.setOnClickListener(new e(tPModalBottomSheet));
        TextView textView = a10.f52829d;
        f0.o(textView, "sheetBinding.title");
        g.g(textView).m(true);
    }

    /* access modifiers changed from: private */
    public static final void J1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f41700s == null) {
            f41700s = new sb.c();
        }
        if (!f41700s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/wifiselect/IoTDecoNetworkListFragment", "showTipsBottomSheet$lambda$5$lambda$4", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            tPModalBottomSheet.dismiss();
        }
    }

    private final void K1(List<? extends b> list, b bVar) {
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : list) {
            String d10 = bVar2.d();
            String str = h0.f73000b;
            if (d10 != null) {
                switch (d10.hashCode()) {
                    case -1967822518:
                        boolean equals = d10.equals("NETWORK_MAIN");
                        break;
                    case -877904825:
                        if (d10.equals("NETWORK_GUEST")) {
                            str = "guest";
                            break;
                        } else {
                            break;
                        }
                    case 213613117:
                        if (d10.equals("NETWORK_IOT")) {
                            str = "iot";
                            break;
                        } else {
                            break;
                        }
                    case 213616863:
                        if (d10.equals("NETWORK_MLO")) {
                            str = h0.f73003e;
                            break;
                        } else {
                            break;
                        }
                }
            }
            arrayList.add(new NetworkAttributesBean(str, bVar2.c(), Boolean.valueOf(bVar2.f().equals(bVar.f()))));
        }
        Y0("CategoryIoTQuickSetup", "ActionSelectNetwork", new IotOnBoardingAnalysisBean((List<NetworkAttributesBean>) arrayList).toString());
    }

    private final void L1(b bVar) {
        Y0("CategorySmart", "ActionIoTOnboardingSelectNetwork", new IotOnBoardingAnalysisBean(bVar).toString());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m d10 = m.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<IoTDeviceCommunicationViewModel> p1() {
        return IoTDeviceCommunicationViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        TextView textView = ((m) N0()).f53043c;
        f0.o(textView, "viewBinding.innerTitleTextView");
        g.g(textView).m(true);
        List<b> v10 = ((IoTDeviceCommunicationViewModel) this.f41092j).v();
        f0.o(v10, "mViewModel.fetchAvailableList()");
        this.f41702o = v10;
        List<? extends b> list = null;
        if (v10 == null) {
            f0.S("availableList");
            v10 = null;
        }
        if (v10.size() == 1) {
            List<? extends b> list2 = this.f41702o;
            if (list2 == null) {
                f0.S("availableList");
            } else {
                list = list2;
            }
            C1((b) list.get(0));
            return;
        }
        List<? extends b> list3 = this.f41702o;
        if (list3 == null) {
            f0.S("availableList");
        } else {
            list = list3;
        }
        IoTDecoNetworkListAdapter ioTDecoNetworkListAdapter = new IoTDecoNetworkListAdapter(list);
        this.f41701n = ioTDecoNetworkListAdapter;
        ioTDecoNetworkListAdapter.setHasStableIds(true);
        ((m) N0()).f53044d.setNavigationOnClickListener(new b(this));
        ((m) N0()).f53046f.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((m) N0()).f53046f.setAdapter(this.f41701n);
        ((m) N0()).f53047g.setOnClickListener(new c(this));
        TextView textView2 = ((m) N0()).f53048h;
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String string = getString(c.i.mp_iot_not_all_network_displayed);
        f0.o(string, "getString(R.string.mp_io…ot_all_network_displayed)");
        textView2.setText(H.C(requireContext, string, c.f.mp_svg_nav_help_highlight, false, false, (a.c) null));
        ((m) N0()).f53048h.setOnClickListener(new d(this));
        TextView textView3 = ((m) N0()).f53048h;
        f0.o(textView3, "viewBinding.tipTv");
        g.g(textView3).g().r(new IoTDecoNetworkListFragment$initView$4(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
