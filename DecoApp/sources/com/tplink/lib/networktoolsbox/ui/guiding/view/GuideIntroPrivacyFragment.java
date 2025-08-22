package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.Gson;
import com.tplink.design.bottomsheet.adapter.g;
import com.tplink.lib.networktoolsbox.b;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GATimeMSec;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import ec.a;
import gm.l;
import ic.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J \u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8FX\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPrivacyFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/u0;", "Lkotlin/d1;", "T0", "Z0", "U0", "S0", "X0", "", "title", "url", "action", "R0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "O0", "G0", "", "f", "J", "timeStamp", "Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "g", "Lkotlin/p;", "Q0", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "mViewModel", "Ljc/b;", "h", "P0", "()Ljc/b;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroPrivacyFragment extends BaseFragment<u0> {

    /* renamed from: i  reason: collision with root package name */
    private static c f54316i;

    /* renamed from: f  reason: collision with root package name */
    private long f54317f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54318g = r.a(new GuideIntroPrivacyFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f54319h = r.a(new GuideIntroPrivacyFragment$adapter$2(this));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPrivacyFragment$a", "Lcom/tplink/design/bottomsheet/adapter/g;", "Landroid/view/MenuItem;", "item", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GuideIntroPrivacyFragment f54320a;

        a(GuideIntroPrivacyFragment guideIntroPrivacyFragment) {
            this.f54320a = guideIntroPrivacyFragment;
        }

        public void a(@NotNull MenuItem menuItem) {
            GuideIntroPrivacyFragment guideIntroPrivacyFragment;
            String string;
            String str;
            String str2;
            f0.p(menuItem, "item");
            int itemId = menuItem.getItemId();
            if (itemId == c.i.tools_bottom_pp_item) {
                guideIntroPrivacyFragment = this.f54320a;
                string = guideIntroPrivacyFragment.getString(c.r.tools_privacy_policy);
                f0.o(string, "getString(R.string.tools_privacy_policy)");
                str = b.f53820f;
                str2 = a.C0487a.f65971n;
            } else if (itemId == c.i.tools_bottom_tou_item) {
                guideIntroPrivacyFragment = this.f54320a;
                string = guideIntroPrivacyFragment.getString(c.r.tools_terms_of_use);
                f0.o(string, "getString(R.string.tools_terms_of_use)");
                str = b.f53821g;
                str2 = a.C0487a.f65973o;
            } else {
                return;
            }
            guideIntroPrivacyFragment.R0(string, str, str2);
        }
    }

    public static final /* synthetic */ u0 L0(GuideIntroPrivacyFragment guideIntroPrivacyFragment) {
        return (u0) guideIntroPrivacyFragment.u0();
    }

    /* access modifiers changed from: private */
    public final GuideViewModel Q0() {
        return (GuideViewModel) this.f54318g.getValue();
    }

    /* access modifiers changed from: private */
    public final void R0(String str, String str2, String str3) {
        com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", str).withString("url", str2).navigation();
        sk.c.k().u(a.b.f65998d, str3);
    }

    private final void S0() {
        ((u0) u0()).f66838e.setAdapter(P0());
        int e10 = h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null);
        ((u0) u0()).f66838e.addItemDecoration(new e.b().j((int) getResources().getDimension(c.g.tools_margin_16), e10, 0).h());
        ((u0) u0()).f66838e.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    private final void T0() {
        U0();
        S0();
    }

    private final void U0() {
        ((u0) u0()).f66835b.setOnClickListener(new h(this));
        ((u0) u0()).f66836c.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void V0(GuideIntroPrivacyFragment guideIntroPrivacyFragment, View view) {
        if (f54316i == null) {
            f54316i = new sb.c();
        }
        if (!f54316i.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPrivacyFragment", "setOnClickListener$lambda$1", new Object[]{view}))) {
            f0.p(guideIntroPrivacyFragment, "this$0");
            ExtensionKt.L(guideIntroPrivacyFragment, c.i.action_guideIntroPrivacyFragment_to_guideIntroFirstShareFragment);
            long currentTimeMillis = System.currentTimeMillis() - guideIntroPrivacyFragment.f54317f;
            if (currentTimeMillis > 0) {
                sk.c.k().v(a.b.f65998d, a.C0487a.f65977q, new Gson().z(new GATimeMSec(currentTimeMillis)));
            }
            guideIntroPrivacyFragment.Q0().getAgreeAndContinueBtnEnable().q(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(GuideIntroPrivacyFragment guideIntroPrivacyFragment, View view) {
        if (f54316i == null) {
            f54316i = new sb.c();
        }
        if (!f54316i.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPrivacyFragment", "setOnClickListener$lambda$2", new Object[]{view}))) {
            f0.p(guideIntroPrivacyFragment, "this$0");
            guideIntroPrivacyFragment.X0();
        }
    }

    private final void X0() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        com.tplink.design.bottomsheet.c h10 = new com.tplink.design.bottomsheet.a(requireContext, ((u0) u0()).getRoot(), 0, 4, (u) null).x(0).v(c.m.tools_menu_guide_bottom_sheet).n(c.f.tools_colorBackground).u(c.f.tools_textColorPrimary).s(new a(this)).h();
        h10.setOnCancelListener(new g());
        h10.show();
    }

    /* access modifiers changed from: private */
    public static final void Y0(DialogInterface dialogInterface) {
    }

    private final void Z0() {
        Q0().getAgreeAndContinueBtnEnable().j(this, new f(new GuideIntroPrivacyFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        T0();
        Z0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: O0 */
    public u0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        u0 d10 = u0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final jc.b P0() {
        return (jc.b) this.f54319h.getValue();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        this.f54317f = System.currentTimeMillis();
    }
}
