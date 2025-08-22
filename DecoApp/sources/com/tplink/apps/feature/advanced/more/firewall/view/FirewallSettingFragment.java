package com.tplink.apps.feature.advanced.more.firewall.view;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.firewall.adapter.PopMenuHookAdapter;
import com.tplink.apps.feature.advanced.more.firewall.viewmodel.FirewallViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import java.util.List;
import k7.g;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b1\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J&\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010!\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010 R\u001d\u0010'\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010 R\u001d\u0010*\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010 R\u001d\u0010-\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010 R\u001d\u00100\u001a\u0004\u0018\u00010\u001d8BX\u0002¢\u0006\f\n\u0004\b.\u0010\u0019\u001a\u0004\b/\u0010 ¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/g;", "Lkotlin/d1;", "J1", "K1", "Landroid/view/View;", "view", "Lcom/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment$PopFrom;", "popFrom", "O1", "R1", "Lh4/a;", "info", "U1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B1", "l1", "Lcom/tplink/apps/feature/advanced/more/firewall/viewmodel/FirewallViewModel;", "o", "Lkotlin/p;", "I1", "()Lcom/tplink/apps/feature/advanced/more/firewall/viewmodel/FirewallViewModel;", "viewModel", "Landroid/text/SpannableStringBuilder;", "p", "F1", "()Landroid/text/SpannableStringBuilder;", "spannableStringBlockedWAN", "q", "D1", "spannableStringAllowedWAN", "r", "E1", "spannableStringBlockedLAN", "s", "C1", "spannableStringAllowedLAN", "t", "H1", "spannableStringEnabled", "u", "G1", "spannableStringDisabled", "<init>", "()V", "PopFrom", "more_release"}, k = 1, mv = {1, 7, 1})
public final class FirewallSettingFragment extends Hilt_FirewallSettingFragment<g> {

    /* renamed from: v  reason: collision with root package name */
    private static c f29967v;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f29968o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f29969p = r.a(new FirewallSettingFragment$spannableStringBlockedWAN$2(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f29970q = r.a(new FirewallSettingFragment$spannableStringAllowedWAN$2(this));
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f29971r = r.a(new FirewallSettingFragment$spannableStringBlockedLAN$2(this));
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final p f29972s = r.a(new FirewallSettingFragment$spannableStringAllowedLAN$2(this));
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f29973t = r.a(new FirewallSettingFragment$spannableStringEnabled$2(this));
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final p f29974u = r.a(new FirewallSettingFragment$spannableStringDisabled$2(this));

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment$PopFrom;", "", "(Ljava/lang/String;I)V", "FROM_LAN", "FROM_WAN", "more_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum PopFrom {
        FROM_LAN,
        FROM_WAN
    }

    public FirewallSettingFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new FirewallSettingFragment$special$$inlined$viewModels$default$2(new FirewallSettingFragment$special$$inlined$viewModels$default$1(this)));
        this.f29968o = FragmentViewModelLazyKt.h(this, n0.d(FirewallViewModel.class), new FirewallSettingFragment$special$$inlined$viewModels$default$3(c10), new FirewallSettingFragment$special$$inlined$viewModels$default$4((a) null, c10), new FirewallSettingFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final SpannableStringBuilder C1() {
        return (SpannableStringBuilder) this.f29972s.getValue();
    }

    private final SpannableStringBuilder D1() {
        return (SpannableStringBuilder) this.f29970q.getValue();
    }

    private final SpannableStringBuilder E1() {
        return (SpannableStringBuilder) this.f29971r.getValue();
    }

    private final SpannableStringBuilder F1() {
        return (SpannableStringBuilder) this.f29969p.getValue();
    }

    private final SpannableStringBuilder G1() {
        return (SpannableStringBuilder) this.f29974u.getValue();
    }

    private final SpannableStringBuilder H1() {
        return (SpannableStringBuilder) this.f29973t.getValue();
    }

    private final FirewallViewModel I1() {
        return (FirewallViewModel) this.f29968o.getValue();
    }

    private final void J1() {
        I1().l();
    }

    private final void K1() {
        ((g) N0()).f33705j.setOnClickListener(new e(this));
        ((g) N0()).f33703h.setOnClickListener(new f(this));
        ((g) N0()).f33710o.setOnClickListener(new g(this));
        ((g) N0()).f33697b.e(new FirewallSettingFragment$initView$4(this));
        j1(((g) N0()).f33706k);
        TextView textView = ((g) N0()).f33709n;
        f0.o(textView, "viewBinding.tvProtectionType");
        com.tplink.design.util.accessibility.g.g(textView).t();
        TextView textView2 = ((g) N0()).f33707l;
        f0.o(textView2, "viewBinding.tvAdditionalSettings");
        com.tplink.design.util.accessibility.g.g(textView2).t();
    }

    /* access modifiers changed from: private */
    public static final void L1(FirewallSettingFragment firewallSettingFragment, View view) {
        if (f29967v == null) {
            f29967v = new c();
        }
        if (!f29967v.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(firewallSettingFragment, "this$0");
            f.a(firewallSettingFragment).V(c.C0293c.action_firewallSettingFragment_to_spiFirewallFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(FirewallSettingFragment firewallSettingFragment, View view) {
        if (f29967v == null) {
            f29967v = new sb.c();
        }
        if (!f29967v.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(firewallSettingFragment, "this$0");
            f0.o(view, "it");
            firewallSettingFragment.O1(view, PopFrom.FROM_LAN);
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(FirewallSettingFragment firewallSettingFragment, View view) {
        if (f29967v == null) {
            f29967v = new sb.c();
        }
        if (!f29967v.b(d.b("com/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(firewallSettingFragment, "this$0");
            f0.o(view, "it");
            firewallSettingFragment.O1(view, PopFrom.FROM_WAN);
        }
    }

    private final void O1(View view, PopFrom popFrom) {
        AdapterView.OnItemClickListener onItemClickListener;
        TPListPopupWindow tPListPopupWindow;
        if (popFrom == PopFrom.FROM_WAN) {
            List M = CollectionsKt__CollectionsKt.M(new com.tplink.apps.feature.advanced.more.firewall.adapter.a(getString(c.g.mp_ad_firewall_block_recommend), !I1().j().h()), new com.tplink.apps.feature.advanced.more.firewall.adapter.a(getString(c.g.mp_ad_firewall_allow), I1().j().h()));
            Context context = view.getContext();
            f0.o(context, "view.context");
            TPListPopupWindow tPListPopupWindow2 = new TPListPopupWindow(context, view);
            Context context2 = view.getContext();
            f0.o(context2, "view.context");
            tPListPopupWindow = tPListPopupWindow2.k(new PopMenuHookAdapter(context2, M));
            onItemClickListener = new c(this);
        } else {
            List M2 = CollectionsKt__CollectionsKt.M(new com.tplink.apps.feature.advanced.more.firewall.adapter.a(getString(c.g.mp_ad_firewall_allow_recommend), I1().j().g()), new com.tplink.apps.feature.advanced.more.firewall.adapter.a(getString(c.g.mp_ad_firewall_block), !I1().j().g()));
            Context context3 = view.getContext();
            f0.o(context3, "view.context");
            TPListPopupWindow tPListPopupWindow3 = new TPListPopupWindow(context3, view);
            Context context4 = view.getContext();
            f0.o(context4, "view.context");
            tPListPopupWindow = tPListPopupWindow3.k(new PopMenuHookAdapter(context4, M2));
            onItemClickListener = new d(this);
        }
        tPListPopupWindow.o(onItemClickListener).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void P1(FirewallSettingFragment firewallSettingFragment, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(firewallSettingFragment, "this$0");
        h4.a j11 = firewallSettingFragment.I1().j();
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        j11.k(z10);
        firewallSettingFragment.I1().o(firewallSettingFragment.I1().j());
    }

    /* access modifiers changed from: private */
    public static final void Q1(FirewallSettingFragment firewallSettingFragment, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(firewallSettingFragment, "this$0");
        firewallSettingFragment.I1().j().j(i10 == 0);
        firewallSettingFragment.I1().o(firewallSettingFragment.I1().j());
    }

    private final void R1() {
        I1().n().j(getViewLifecycleOwner(), new h(new FirewallSettingFragment$subscribeToViewModel$1(this)));
        I1().k().j(getViewLifecycleOwner(), new i(new FirewallSettingFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void S1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void U1(h4.a aVar) {
        int i10;
        TextView textView;
        I1().j().i(aVar.f());
        I1().j().j(aVar.g());
        I1().j().k(aVar.h());
        if (aVar.f()) {
            ((g) N0()).f33701f.setImageResource(c.b.mp_ad_svg_firewall_guarding);
            textView = ((g) N0()).f33702g;
            i10 = c.g.mp_ad_firewall_guarding;
        } else {
            ((g) N0()).f33701f.setImageResource(c.b.mp_ad_svg_firewall_unguarded);
            textView = ((g) N0()).f33702g;
            i10 = c.g.mp_ad_firewall_unguarded;
        }
        textView.setText(i10);
        ((g) N0()).f33705j.getContent().setVisibility(0);
        ((g) N0()).f33705j.getContent().setText(aVar.f() ? H1() : G1());
        TPTwoLineItemView tPTwoLineItemView = ((g) N0()).f33705j;
        f0.o(tPTwoLineItemView, "viewBinding.spiFirewallItem");
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView).r(new FirewallSettingFragment$updateFirewallSettingInfo$1(this, aVar)).g();
        ((g) N0()).f33703h.getContent().setVisibility(0);
        ((g) N0()).f33703h.getContent().setText(aVar.g() ? C1() : E1());
        TPTwoLineItemView tPTwoLineItemView2 = ((g) N0()).f33703h;
        f0.o(tPTwoLineItemView2, "viewBinding.lanItem");
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView2).r(new FirewallSettingFragment$updateFirewallSettingInfo$2(this, aVar)).g();
        ((g) N0()).f33710o.getContent().setVisibility(0);
        ((g) N0()).f33710o.getContent().setText(aVar.h() ? D1() : F1());
        TPTwoLineItemView tPTwoLineItemView3 = ((g) N0()).f33710o;
        f0.o(tPTwoLineItemView3, "viewBinding.wanItem");
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView3).r(new FirewallSettingFragment$updateFirewallSettingInfo$3(this, aVar)).g();
    }

    public static final /* synthetic */ g z1(FirewallSettingFragment firewallSettingFragment) {
        return (g) firewallSettingFragment.N0();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: B1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        return g.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        J1();
        K1();
        R1();
    }
}
