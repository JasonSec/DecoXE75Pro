package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tplink.apps.feature.parentalcontrols.scaffold.view.ParentalControlAviraScaffoldFragment;
import com.tplink.apps.feature.security.homeshield.view.AntivirusScanScaffoldFragment;
import com.tplink.apps.feature.security.norton.view.NortonTabFragment;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.extentions.WindowInsetsFrameLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.Norton360PurchaseAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.UserRatingAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.dashboard.adapter.h;
import com.tplink.tpm5.component.dashboard.view.tip.SecurityGuideTipView;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.dashboard.viewmodel.q;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.more.scaffold.view.MoreScaffoldFragment;
import com.tplink.tpm5.component.network.device.view.x4;
import com.tplink.tpm5.component.network.scaffold.adapter.i;
import com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentalControlTMScaffoldFragment;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.widget.dropdown.TPDropDownView;
import com.tplink.tpm5.widget.seekbar.TPRatingBar;
import gk.z8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ub.b;

public class DashboardFragment extends BaseFragment<z8> {
    private static final String A = NetworkScaffoldFragment.class.getName();
    private static final String B = ParentalControlAviraScaffoldFragment.class.getName();
    private static final String C = ParentalControlTMScaffoldFragment.class.getName();
    private static final String D = MoreScaffoldFragment.class.getName();
    private static final String E = AntivirusScanScaffoldFragment.class.getName();
    private static final String F = NortonTabFragment.class.getName();
    private static final String G = "current_tab_fragment";
    private static final String H = "mask_fragment";
    private static final String I = "mask_fragment_args";
    private static final String J = "dialog_user_rate";
    private static final String K = "dialog_user_feedback";
    private static final String L = "dialog_firmware_upgrade";
    private static final String M = "dialog_local_connection";
    private static final int P = 10;

    /* renamed from: z  reason: collision with root package name */
    public static final String f60702z = "DashboardFragment";

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, Fragment> f60703l = new androidx.collection.a();

    /* renamed from: m  reason: collision with root package name */
    private Fragment f60704m = null;

    /* renamed from: n  reason: collision with root package name */
    private Fragment f60705n = null;

    /* renamed from: o  reason: collision with root package name */
    private boolean f60706o = true;

    /* renamed from: p  reason: collision with root package name */
    private q f60707p = null;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public d1 f60708q = null;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public z8 f60709r;

    /* renamed from: s  reason: collision with root package name */
    private i f60710s = null;

    /* renamed from: t  reason: collision with root package name */
    private h f60711t = null;

    /* renamed from: u  reason: collision with root package name */
    private TPSearchBar f60712u = null;

    /* renamed from: v  reason: collision with root package name */
    private ub.b<GenericNetwork> f60713v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public SecurityGuideTipView f60714w = null;

    /* renamed from: x  reason: collision with root package name */
    private final Map<String, androidx.appcompat.app.c> f60715x = new androidx.collection.a(2);

    /* renamed from: y  reason: collision with root package name */
    private sb.c f60716y;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f60717a;

        a(View view) {
            this.f60717a = view;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Boolean b() {
            if (g.q(DashboardFragment.this.getContext())) {
                DashboardFragment.this.f60709r.f86856c.setSelectedItemId(R.id.tab_security);
            }
            return Boolean.TRUE;
        }

        public void onGlobalLayout() {
            if (DashboardFragment.this.getContext() != null) {
                this.f60717a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (DashboardFragment.this.f60714w != null) {
                    DashboardFragment.this.f60714w.J();
                    DashboardFragment.this.f60714w.L(new k0(this));
                }
                ((z8) DashboardFragment.this.f28066b).f86860g.setVisibility(0);
                ((z8) DashboardFragment.this.f28066b).f86860g.addView(DashboardFragment.this.f60714w);
                BadgeDrawable f10 = ((z8) DashboardFragment.this.f28066b).f86856c.f(R.id.tab_security);
                f10.P(8388661);
                f10.f0(com.tplink.libtputility.platform.a.b(DashboardFragment.this.getContext(), 2.0f));
            }
        }
    }

    class b implements b.a<GenericNetwork> {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f60720b;

        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(boolean z10, GenericNetwork genericNetwork, View view) {
            if (this.f60720b == null) {
                this.f60720b = new sb.c();
            }
            if (!this.f60720b.b(sb.d.b("com/tplink/tpm5/component/dashboard/view/DashboardFragment$2", "lambda$onBindViewHolder$0", new Object[]{view}))) {
                DashboardFragment.this.c3();
                DashboardFragment.this.k2();
                if (!z10) {
                    DashboardFragment.this.f60708q.x2(genericNetwork);
                }
            }
        }

        public int c(int i10) {
            return R.layout.item_network_expanded;
        }

        /* renamed from: f */
        public void b(GenericNetwork genericNetwork, ub.c cVar, int i10, int i11) {
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.T(R.id.network_item);
            tPTwoLineItemView.setTag(genericNetwork);
            tPTwoLineItemView.getTitle().setText(genericNetwork.L());
            tPTwoLineItemView.setStartIcon(x4.e(genericNetwork.B(), ld.b.v(genericNetwork)));
            boolean W = genericNetwork.W(DashboardFragment.this.f60708q.q0());
            if (W) {
                tPTwoLineItemView.setEndIcon((int) R.drawable.svg_hook);
            } else {
                tPTwoLineItemView.setEndIcon((Drawable) null);
            }
            tPTwoLineItemView.setOnClickListener(new l0(this, W, genericNetwork));
        }
    }

    class c implements TPMaterialSearchView.f {
        c() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    class d implements TPDropDownView.d {
        d() {
        }

        public void a() {
            DashboardFragment.this.f60709r.f86861h.setVisibility(0);
            DashboardFragment.this.f60709r.f86858e.setVisibility(0);
            DashboardFragment.this.f60709r.f86855b.setVisibility(0);
            DashboardFragment.this.f60709r.f86862i.setVisibility(0);
            DashboardFragment.this.u3();
            if (g.q(DashboardFragment.this.f60709r.f86855b.getContext())) {
                DashboardFragment.this.f60709r.f86855b.requestFocus();
                DashboardFragment.this.f60709r.f86855b.sendAccessibilityEvent(8);
            }
        }

        public void b() {
            DashboardFragment.this.f60709r.f86861h.setVisibility(8);
            DashboardFragment.this.f60709r.f86858e.setVisibility(4);
            DashboardFragment.this.f60709r.f86855b.setVisibility(8);
            DashboardFragment.this.f60709r.f86862i.setVisibility(8);
            DashboardFragment.this.f60708q.W((Integer) null);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f60723a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f60723a = r0
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f60723a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.view.DashboardFragment.e.<clinit>():void");
        }
    }

    private static class f extends FragmentManager.m {
        private f() {
        }

        /* synthetic */ f(a aVar) {
            this();
        }

        public void m(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment, @NotNull View view, Bundle bundle) {
            String str;
            super.m(fragmentManager, fragment, view, bundle);
            if (fragment instanceof NetworkScaffoldFragment) {
                str = IAMPageId.PAGE_HOME;
            } else if (fragment instanceof MoreScaffoldFragment) {
                str = IAMPageId.PAGE_MORE;
            } else if (fragment instanceof AntivirusScanScaffoldFragment) {
                str = IAMPageId.PAGE_SECURITY;
            } else if (fragment instanceof ParentalControlAviraScaffoldFragment) {
                str = IAMPageId.PAGE_HOME_SHIELD;
            } else if (fragment instanceof ParentalControlTMScaffoldFragment) {
                str = IAMPageId.PAGE_HOMECARE;
            } else {
                return;
            }
            com.tplink.tpm5.component.account.iac.g.H(str);
            com.tplink.tpm5.component.account.iac.g.D(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(List list, View view, GenericNetwork genericNetwork) {
        this.f60710s.v(genericNetwork, list);
        c3();
        this.f60707p.x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(GenericNetwork genericNetwork, boolean z10) {
        k2();
        if (!z10) {
            this.f60708q.x2(genericNetwork);
            this.f60707p.x();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DialogInterface dialogInterface) {
        this.f60715x.remove(M);
        this.f60707p.m0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(DialogInterface dialogInterface, int i10) {
        ExtensionsKt.w(getActivity());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        FeedBackWebActivity.j4(requireActivity(), "https://www.tp-link.com/app/deco/feedback/?contentCategory=Suggestion&app=deco");
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface) {
        this.f60715x.remove(K);
        this.f60707p.m0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f60716y == null) {
            this.f60716y = new sb.c();
        }
        if (!this.f60716y.b(sb.d.b("com/tplink/tpm5/component/dashboard/view/DashboardFragment", "lambda$showUserRateDialog$13", new Object[]{view}))) {
            sk.c.k().v(a.b.f59310r, a.C0470a.U0, new UserRatingAnalysisBean(str).toString());
            cVar.dismiss();
            this.f60715x.remove(J);
            this.f60707p.m0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K2() {
        return g.s(getContext().getString(R.string.app_star_rating), getContext().getString(R.string.app_rate_star0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L2() {
        return getContext().getString(R.string.app_star_rating_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 M2(String str) {
        q2(str, 5);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 N2(String str) {
        q2(str, 4);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 O2(String str) {
        q2(str, 3);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 P2(String str) {
        q2(str, 2);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ kotlin.d1 Q2(String str) {
        q2(str, 1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(String str, TPRatingBar tPRatingBar, int i10, boolean z10) {
        q2(str, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(String str, androidx.appcompat.app.c cVar) {
        ImageView imageView = (ImageView) cVar.findViewById(R.id.dlg_rating_close);
        TextView textView = (TextView) cVar.findViewById(R.id.dlg_rating_title);
        TPRatingBar tPRatingBar = (TPRatingBar) cVar.findViewById(R.id.dlg_rating_rating_bar);
        if (textView != null) {
            g.g(textView).m(true);
        }
        if (imageView != null) {
            g.g(imageView).g();
            imageView.setOnClickListener(new a(this, str, cVar));
        }
        if (tPRatingBar != null) {
            g.g(tPRatingBar).g().r(new l(this)).h(new w(this)).q(R.string.app_rate_stars5, getContext().getString(R.string.app_rate_stars5), new d0(this, str)).q(R.string.app_rate_stars4, getContext().getString(R.string.app_rate_stars4), new e0(this, str)).q(R.string.app_rate_stars3, getContext().getString(R.string.app_rate_stars3), new f0(this, str)).q(R.string.app_rate_stars2, getContext().getString(R.string.app_rate_stars2), new g0(this, str)).q(R.string.app_rate_star1, getContext().getString(R.string.app_rate_star1), new h0(this, str));
            tPRatingBar.setOnRatingChangeListener(new i0(this, str));
        }
        p.t().I1(false);
        sk.c.k().v(a.b.f59310r, a.C0470a.T0, new UserRatingAnalysisBean(str).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(Boolean bool) {
        b3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(GenericNetwork genericNetwork) {
        g3();
        this.f60710s.v(genericNetwork, this.f60708q.K0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            O0(FirmwareActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(Integer num) {
        if (num != null) {
            this.f60709r.f86858e.j();
            if (this.f60706o) {
                this.f60706o = false;
                e3(num.intValue());
            }
        } else if (this.f60709r.f86858e.m()) {
            this.f60709r.f86858e.h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((z8) this.f21616j).f86856c.setSelectedItemId((SubscriptionGroup.HOMESHIELD_PARENTALCONTROL.equals(str) || SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS.equals(str)) ? R.id.tab_family : R.id.tab_security);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(String str) {
        BottomNavigationView bottomNavigationView;
        int i10;
        int i11 = e.f60723a[EnumMsgSubscribeType.fromString(str).ordinal()];
        if (i11 == 1) {
            bottomNavigationView = ((z8) this.f21616j).f86856c;
            i10 = R.id.tab_security;
        } else if (i11 == 2) {
            bottomNavigationView = ((z8) this.f21616j).f86856c;
            i10 = R.id.tab_family;
        } else {
            return;
        }
        bottomNavigationView.setSelectedItemId(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2() {
        ((z8) this.f21616j).f86856c.setSelectedItemId(R.id.tab_family);
    }

    private void a3(TPSearchBar tPSearchBar) {
        List<GenericNetwork> K0 = this.f60708q.K0();
        ub.b<GenericNetwork> bVar = new ub.b<>(K0, new b());
        this.f60713v = bVar;
        bVar.k(new r(this, K0));
        tPSearchBar.setTextChangeListener(new s(this, K0));
        tPSearchBar.setOnQueryTextListener(new c());
        tPSearchBar.setManager(getChildFragmentManager());
        tPSearchBar.setSearchViewAdapter(this.f60713v);
    }

    private void b3() {
        g3();
        i2();
        if (s2()) {
            this.f60707p.p0();
        }
    }

    /* access modifiers changed from: private */
    public void c3() {
        if (isAdded()) {
            f0 u10 = getChildFragmentManager().u();
            Fragment s02 = getChildFragmentManager().s0(TPSearchBar.f46655w3);
            Objects.requireNonNull(s02);
            u10.B(s02).r();
        }
    }

    private void d3(String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0 u10 = childFragmentManager.u();
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next.getTag() != null) {
                this.f60703l.put(next.getTag(), next);
            }
            u10.y(next);
        }
        if (getContext() != null) {
            Fragment fragment = this.f60703l.get(str);
            this.f60704m = fragment;
            if (fragment == null) {
                Fragment a10 = childFragmentManager.G0().a(getContext().getClassLoader(), str);
                this.f60704m = a10;
                this.f60703l.put(str, a10);
            }
            if (this.f60704m.isAdded()) {
                u10.T(this.f60704m);
            } else {
                u10.g(R.id.dashboard_network_content, this.f60704m, str);
            }
        }
        u10.r();
    }

    private void e3(int i10) {
        if (getContext() != null) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843499, typedValue, true);
            ((ViewGroup.MarginLayoutParams) this.f60709r.f86861h.getLayoutParams()).setMargins(0, i10 + TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()), 0, 0);
            this.f60709r.f86861h.requestLayout();
        }
    }

    private void f3(@NonNull RecyclerView recyclerView) {
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.f60710s = new i(new ArrayList(), this.f60708q.q0());
        this.f60711t = new h();
        this.f60710s.u(new p(this));
        concatAdapter.f(this.f60710s);
        concatAdapter.f(this.f60711t);
        recyclerView.setAdapter(concatAdapter);
    }

    private void g3() {
        boolean R = this.f60707p.R();
        boolean z10 = this.f60707p.Q() || s2();
        ((z8) this.f21616j).f86856c.getMenu().findItem(R.id.tab_family).setVisible(R);
        if (!R && ((z8) this.f21616j).f86856c.getSelectedItemId() == R.id.tab_family) {
            ((z8) this.f21616j).f86856c.setSelectedItemId(R.id.tab_network);
        }
        ((z8) this.f21616j).f86856c.getMenu().findItem(R.id.tab_security).setVisible(z10);
        if (!z10 && ((z8) this.f21616j).f86856c.getSelectedItemId() == R.id.tab_security) {
            ((z8) this.f21616j).f86856c.setSelectedItemId(R.id.tab_network);
        }
    }

    private void h3(String str, String str2, Bundle bundle) {
        Fragment fragment;
        if (getContext() != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0 u10 = childFragmentManager.u();
            if (xd.b.i(str)) {
                Fragment fragment2 = this.f60705n;
                if (fragment2 != null) {
                    u10.B(fragment2);
                    Fragment fragment3 = this.f60704m;
                    if (fragment3 != null) {
                        u10.T(fragment3);
                    }
                    ((z8) this.f21616j).f86859f.setVisibility(0);
                    ((z8) this.f21616j).f86856c.setVisibility(0);
                }
                fragment = null;
            } else {
                fragment = childFragmentManager.G0().a(getContext().getClassLoader(), str);
                fragment.setArguments(bundle);
                u10.D(R.id.dashboard_container, fragment, str2);
                Fragment fragment4 = this.f60704m;
                if (fragment4 != null) {
                    u10.y(fragment4);
                    ((z8) this.f21616j).f86856c.setVisibility(8);
                }
            }
            u10.r();
            this.f60705n = fragment;
        }
    }

    private void i2() {
        View findViewById;
        if (getContext() != null && s2() && this.f60708q.g1() && (findViewById = this.f60709r.f86856c.findViewById(R.id.tab_security)) != null && this.f60714w == null) {
            this.f60714w = new SecurityGuideTipView(findViewById, getContext(), (AttributeSet) null, 0);
            findViewById.getViewTreeObserver().addOnGlobalLayoutListener(new a(findViewById));
        }
    }

    private void i3(Boolean bool) {
        if (getContext() != null && bool != null) {
            androidx.appcompat.app.c cVar = this.f60715x.get(M);
            if (cVar == null) {
                cVar = new x2.b(requireContext()).J(R.string.dashboard_local_connection_update_deco_app_dialog_title).m(Boolean.TRUE.equals(bool) ? R.string.advanced_feature_local_connection_un_support_tdp_ver_tip : R.string.onboarding_optimize_connect_local_connect_update_app_tip_1).y(new c(this)).B(R.string.common_upgrade_now, new d(this)).r(R.string.common_cancel, new e()).d(false).a();
                this.f60715x.put(M, cVar);
            }
            cVar.show();
        }
    }

    private void j2() {
        for (Map.Entry next : this.f60715x.entrySet()) {
            if (next.getValue() != null) {
                ((androidx.appcompat.app.c) next.getValue()).dismiss();
            }
        }
        this.f60715x.clear();
    }

    private void j3(Bundle bundle) {
        g3();
        if (bundle == null) {
            String str = A;
            o3(str, str);
            n3((String) null, (String) null, true, (Bundle) null);
            return;
        }
        d3(bundle.getString(G, A));
        String string = bundle.getString(H, (String) null);
        n3(string, string, true, bundle.getBundle(I));
    }

    /* access modifiers changed from: private */
    public void k2() {
        if (this.f60709r.f86858e.m()) {
            this.f60709r.f86858e.h();
        }
    }

    private void k3() {
        if (getContext() != null) {
            androidx.appcompat.app.c cVar = this.f60715x.get(K);
            if (cVar == null) {
                cVar = new x2.b(getContext()).J(R.string.dashboard_rating_dialog_feedback_title).m(R.string.dashboard_rating_dialog_feedback_msg).B(R.string.dashboard_rating_dialog_feedback_agree, new a0(this)).r(R.string.dashboard_rating_dialog_feedback_reject, new b0()).y(new c0(this)).a();
                this.f60715x.put(K, cVar);
            }
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: l2 */
    public void B2(String str, List<GenericNetwork> list) {
        if (str.isEmpty()) {
            this.f60713v.l(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (GenericNetwork next : list) {
            if (next.L().toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(next);
            }
        }
        this.f60713v.l(arrayList);
    }

    private void l3(Boolean bool, String str) {
        if (getContext() != null && Boolean.TRUE.equals(bool)) {
            if (!this.f60707p.j0()) {
                yf.b.m().k(new yf.a(yf.e.f68404t, null), 0);
                return;
            }
            androidx.appcompat.app.c cVar = this.f60715x.get(J);
            if (cVar == null) {
                cVar = com.tplink.design.extentions.f.o(new x2.b(getContext()).L(R.layout.layout_dashboard_rating_dialog).d(false), new z(this, str));
                this.f60715x.put(J, cVar);
            }
            if (!cVar.isShowing()) {
                cVar.show();
            }
        }
    }

    private void m2(Map<String, Long> map, String str) {
        if (getContext() != null) {
            if (map == null) {
                androidx.appcompat.app.c remove = this.f60715x.remove(L);
                if (remove != null) {
                    remove.dismiss();
                    return;
                }
                return;
            }
            androidx.appcompat.app.c cVar = this.f60715x.get(L);
            if (cVar == null) {
                cVar = new x2.b(getContext()).n(str).B(R.string.update, new v(this, map)).r(R.string.btn_later, new x(this, map)).y(new y(this, map)).d(false).a();
                this.f60715x.put(L, cVar);
            }
            cVar.show();
        }
    }

    private void m3() {
        this.f60707p.G().j(getViewLifecycleOwner(), new f(this));
        this.f60707p.H().j(getViewLifecycleOwner(), new g(this));
        this.f60707p.E().j(getViewLifecycleOwner(), new h(this));
        this.f60707p.I().j(getViewLifecycleOwner(), new i(this));
        this.f60708q.C0().j(getViewLifecycleOwner(), new j(this));
        this.f60708q.H0().j(getViewLifecycleOwner(), new k(this));
        this.f60708q.T0().j(getViewLifecycleOwner(), new m(this));
        this.f60708q.G0().j(getViewLifecycleOwner(), new n(this));
        this.f60708q.E0();
        this.f60708q.F0().j(getViewLifecycleOwner(), new o(this));
    }

    private void n2(String str, String str2, Bundle bundle) {
        androidx.appcompat.app.c h10 = com.tplink.design.dialog.b.h(requireContext(), Integer.valueOf(R.string.firmwire_force_upgrade_tip), (CharSequence) null, Integer.valueOf(R.drawable.svg_firmware_force_upgrade));
        if (h10 != null) {
            h10.setOnDismissListener(new t(this, str, str2, bundle));
        }
    }

    private void n3(String str, String str2, boolean z10, Bundle bundle) {
        Fragment fragment;
        if (getContext() == null) {
            return;
        }
        if (!z10 && (fragment = this.f60705n) != null && fragment.getClass().getName().equals(str)) {
            return;
        }
        if (ForceUpgradeFragment.class.getName().equals(str)) {
            n2(str, str2, bundle);
        } else {
            h3(str, str2, bundle);
        }
    }

    /* access modifiers changed from: private */
    public void o2(xf.a aVar) {
        if (aVar != null) {
            n3(aVar.b(), aVar.b(), aVar.c(), aVar.a());
        }
    }

    private void o3(String str, String str2) {
        p3(str, str2, getArguments());
    }

    private void p2(String str) {
        if (A.equals(str)) {
            ((z8) this.f21616j).f86856c.setSelectedItemId(R.id.tab_network);
        }
    }

    private void p3(String str, String str2, Bundle bundle) {
        if (getContext() != null) {
            Fragment fragment = this.f60704m;
            if (fragment == null || !fragment.getClass().getName().equals(str)) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Fragment fragment2 = this.f60703l.get(str);
                if (fragment2 == null) {
                    fragment2 = childFragmentManager.G0().a(getContext().getClassLoader(), str);
                    this.f60703l.put(str, fragment2);
                }
                if (bundle != null) {
                    fragment2.setArguments(bundle);
                }
                f0 u10 = childFragmentManager.u();
                Fragment fragment3 = this.f60704m;
                if (fragment3 != null) {
                    u10.y(fragment3);
                }
                if (fragment2.isAdded() || childFragmentManager.s0(str2) != null) {
                    u10.T(fragment2);
                } else {
                    u10.g(R.id.dashboard_network_content, fragment2, str2);
                }
                u10.r();
                this.f60704m = fragment2;
            }
        }
    }

    private void q2(String str, int i10) {
        p.t().I1(true);
        this.f21617k.postDelayed(new u(this, str, i10), 150);
    }

    private void r2() {
        if (getContext() != null) {
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_dashboard_drop_down_collapsed, (ViewGroup) null, false);
            View inflate2 = LayoutInflater.from(getContext()).inflate(R.layout.layout_dashboard_drop_down_expanded, (ViewGroup) null, false);
            this.f60709r.f86858e.setHeaderView(inflate);
            this.f60709r.f86858e.setExpandedView(inflate2);
            TPSearchBar tPSearchBar = (TPSearchBar) inflate.findViewById(R.id.search_bar);
            this.f60712u = tPSearchBar;
            a3(tPSearchBar);
            this.f60709r.f86858e.setDropDownListener(new d());
            this.f60709r.f86855b.setOnClickListener(new q(this));
            f3((RecyclerView) this.f60709r.f86858e.findViewById(R.id.expanded_list));
        }
    }

    private void r3(Bundle bundle) {
        if (bundle != null) {
            boolean z10 = bundle.getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77931i, false);
            boolean z11 = bundle.getBoolean("is_working_mode_reboot", false);
            String string = bundle.getString("switch_tab_page_name");
            this.f60707p.h0(z10);
            if (!TextUtils.isEmpty(string)) {
                p2(string);
            }
            WindowInsetsFrameLayout windowInsetsFrameLayout = ((z8) this.f21616j).f86859f;
            if (z11) {
                windowInsetsFrameLayout.setVisibility(4);
                this.f60707p.K(bundle);
                yf.b.m().k(new yf.a(yf.e.K, null), 0);
                return;
            }
            windowInsetsFrameLayout.setVisibility(0);
            if (bundle.getBoolean(com.tplink.tpm5.component.appwidget.i.H, false)) {
                this.f21617k.postDelayed(new j0(this), 300);
            }
        }
    }

    private boolean s2() {
        return this.f60707p.P() && !this.f60708q.w1();
    }

    /* access modifiers changed from: private */
    public void s3(Boolean bool) {
        if (this.f60710s != null && this.f60711t != null && bool != null) {
            List<GenericNetwork> K0 = this.f60708q.K0();
            this.f60710s.v(this.f60708q.q0(), K0);
            this.f60711t.g(bool.booleanValue());
            v3(K0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t2(MenuItem menuItem) {
        String str;
        SecurityGuideTipView securityGuideTipView;
        int itemId = menuItem.getItemId();
        if (!(itemId == R.id.tab_network || (securityGuideTipView = this.f60714w) == null || securityGuideTipView.getVisibility() != 0)) {
            this.f60714w.setVisibility(8);
        }
        if (itemId == R.id.tab_network) {
            sk.c.k().u("CategoryNetwork", a.C0470a.J2);
            String str2 = A;
            o3(str2, str2);
            return true;
        } else if (itemId == R.id.tab_family) {
            String str3 = this.f60708q.s1() ? B : C;
            sk.c.k().u("CategoryParentalControl", a.C0470a.J2);
            o3(str3, str3);
            return true;
        } else if (itemId == R.id.tab_security) {
            if (s2()) {
                if (this.f60708q.R0() != null) {
                    q3(this.f60708q.R0().getState());
                }
                this.f60708q.k2();
                ((z8) this.f28066b).f86856c.i(R.id.tab_security);
                str = F;
            } else {
                str = E;
            }
            o3(str, str);
            sk.c.k().u("CategorySecurity", a.C0470a.J2);
            return true;
        } else if (itemId != R.id.tab_more) {
            return false;
        } else {
            sk.c.k().u(a.b.f59289j, a.C0470a.J2);
            String str4 = D;
            o3(str4, str4);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public void t3(yf.a<?> aVar) {
        if (aVar != null && aVar.b() != null) {
            String b10 = aVar.b();
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case -1471170828:
                    if (b10.equals(yf.e.S)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -571127360:
                    if (b10.equals(yf.e.f68394o)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 125082520:
                    if (b10.equals(yf.e.f68404t)) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    i3((Boolean) aVar.a());
                    return;
                case 1:
                    m2((Map) aVar.a(), getString(aVar.d() == 3 ? R.string.dashboard_some_deco_need_to_upgrade_notice : R.string.update_fw_available));
                    return;
                case 2:
                    n nVar = (n) aVar.a();
                    if (nVar != null) {
                        l3((Boolean) nVar.f9453b, (String) nVar.f9452a);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Map map, DialogInterface dialogInterface, int i10) {
        this.f60707p.i0(map);
        O0(FirmwareActivity.class);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public void u3() {
        int i10;
        TPSearchBar tPSearchBar;
        if (this.f60712u != null) {
            if (this.f60710s.getItemCount() < 10) {
                tPSearchBar = this.f60712u;
                i10 = 8;
            } else {
                tPSearchBar = this.f60712u;
                i10 = 0;
            }
            tPSearchBar.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Map map, DialogInterface dialogInterface, int i10) {
        this.f60707p.i0(map);
        dialogInterface.dismiss();
    }

    private void v3(List<GenericNetwork> list) {
        ub.b<GenericNetwork> bVar = this.f60713v;
        if (bVar != null) {
            bVar.l(list);
        }
        u3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(Map map, DialogInterface dialogInterface) {
        this.f60707p.k0(map);
        this.f60715x.remove(L);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(String str, String str2, Bundle bundle, DialogInterface dialogInterface) {
        h3(str, str2, bundle);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(String str, int i10) {
        androidx.appcompat.app.c remove = this.f60715x.remove(J);
        if (remove != null) {
            remove.dismiss();
        }
        sk.c.k().v(a.b.f59310r, a.C0470a.S0, new UserRatingAnalysisBean(str, Integer.valueOf(i10)).toString());
        if (i10 >= 4) {
            ExtensionsKt.w(getActivity());
            this.f60707p.m0();
            return;
        }
        k3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f60716y == null) {
            this.f60716y = new sb.c();
        }
        if (!this.f60716y.b(sb.d.b("com/tplink/tpm5/component/dashboard/view/DashboardFragment", "lambda$initDropDownView$3", new Object[]{view}))) {
            k2();
        }
    }

    public boolean b1(Intent intent) {
        super.b1(intent);
        r3(intent.getExtras());
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: h2 */
    public z8 q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        z8 d10 = z8.d(layoutInflater, viewGroup, false);
        this.f60709r = d10;
        d10.f86856c.setOnItemSelectedListener(new b(this));
        this.f60709r.f86856c.setItemIconTintList((ColorStateList) null);
        com.tplink.design.extentions.f.n(this.f60709r.f86856c);
        return this.f60709r;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f60707p = (q) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(q.class);
        this.f60708q = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        r2();
        j3(bundle);
        m3();
        r3(getArguments());
    }

    public boolean m() {
        if (!this.f60709r.f86858e.m()) {
            return super.m();
        }
        this.f60709r.f86858e.h();
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        getChildFragmentManager().B1(new f((a) null), true);
    }

    public void onDestroyView() {
        j2();
        super.onDestroyView();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        k2();
        return false;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Fragment fragment = this.f60704m;
        if (fragment != null) {
            bundle.putString(G, fragment.getClass().getName());
        }
        Fragment fragment2 = this.f60705n;
        if (fragment2 != null) {
            bundle.putString(H, fragment2.getClass().getName());
            bundle.putBundle(I, this.f60705n.getArguments());
        }
    }

    public void q3(int i10) {
        sk.c.k().v("N360", "PurchaseState", new Norton360PurchaseAnalysisBean(i10).toString());
    }
}
