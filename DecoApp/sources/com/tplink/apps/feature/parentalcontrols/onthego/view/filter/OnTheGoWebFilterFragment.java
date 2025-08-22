package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.ProfileInternetContentBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import dagger.hilt.android.AndroidEntryPoint;
import i8.j;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class OnTheGoWebFilterFragment extends b<j> {

    /* renamed from: u  reason: collision with root package name */
    private boolean f37750u;

    /* renamed from: v  reason: collision with root package name */
    private c f37751v;

    private void T1(boolean z10) {
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(this.f37726j);
        profileUpdateParams.setTerminalId(this.f37727k);
        ProfileInternetContentBean profileInternetContentBean = new ProfileInternetContentBean();
        ProfileInternetContentBean.WebFilteringBean webFilteringBean = new ProfileInternetContentBean.WebFilteringBean();
        webFilteringBean.setExplicitContent(Boolean.valueOf(z10));
        profileInternetContentBean.setWebFiltering(webFilteringBean);
        profileUpdateParams.setInternetContent(profileInternetContentBean);
        this.f37729m.N5(profileUpdateParams);
    }

    private SpannableString U1(int i10, String str) {
        return a.H().n(requireContext(), i10, str, "sans-serif-medium", e7.c.d(requireContext(), 17), B0(b.c.colorSecondaryVariant));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f37751v == null) {
            this.f37751v = new c();
        }
        if (!this.f37751v.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWebFilterFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f37728l.isShowAdvanced()) {
                n0.g(requireActivity());
                return;
            }
            this.f37750u = false;
            e2(false);
            T1(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        if (this.f37751v == null) {
            this.f37751v = new c();
        }
        if (!this.f37751v.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWebFilterFragment", "lambda$initView$1", new Object[]{view})) && this.f37728l.isShowAdvanced()) {
            n0.g(requireActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f37751v == null) {
            this.f37751v = new c();
        }
        if (!this.f37751v.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWebFilterFragment", "lambda$initView$2", new Object[]{view}))) {
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y1() {
        return getString(c.f.on_the_go_profile_web_filter_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f37751v == null) {
            this.f37751v = new sb.c();
        }
        if (!this.f37751v.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWebFilterFragment", "lambda$initView$4", new Object[]{view}))) {
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            com.tplink.design.dialog.b.d();
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.kid_shield_web_filter_title)), ((j) this.f28066b).getRoot());
            e2(!this.f37750u);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(DialogInterface dialogInterface, int i10) {
        if (this.f37728l.isShowAdvanced()) {
            n0.g(requireActivity());
            return;
        }
        this.f37750u = true;
        e2(true);
        T1(false);
    }

    public static OnTheGoWebFilterFragment c2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoWebFilterFragment onTheGoWebFilterFragment = new OnTheGoWebFilterFragment();
        onTheGoWebFilterFragment.setArguments(bundle);
        return onTheGoWebFilterFragment;
    }

    private void d2() {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.f.kid_shield_web_filter_explicit_dlg_msg).B(c.f.kid_shield_web_filter_explicit_dlg_msg_allow, new o(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void e2(boolean z10) {
        TPSingleLineItemView tPSingleLineItemView = ((j) this.f28066b).f48066e;
        int i10 = 0;
        int i11 = c.f.kid_shield_web_filter_explicit_title;
        tPSingleLineItemView.setTitleText(z10 ? U1(i11, getString(c.f.kid_shield_web_filter_explicit_allowed)) : getString(i11, getString(c.f.kid_shield_web_filter_explicit_not_allowed)));
        ((j) this.f28066b).f48066e.setDescriptionText(getString(z10 ? c.f.kid_shield_web_filter_explicit_allowed_content : c.f.kid_shield_web_filter_explicit_not_allowed_content));
        Button button = ((j) this.f28066b).f48064c;
        if (!z10) {
            i10 = 8;
        }
        button.setVisibility(i10);
        ((j) this.f28066b).f48066e.setEndIcon(z10 ? c.b.svg_explicit_content_alert : c.f.mp_svg_nav_more_secondary);
        ((j) this.f28066b).f48066e.getEndIcon().setContentDescription((z10 || g.q(requireContext())) ? null : getString(c.k.m6_setting_more_title));
        ((j) this.f28066b).f48066e.getEndIcon().setImportantForAccessibility((z10 || g.q(requireContext())) ? 2 : 1);
        ((j) this.f28066b).f48066e.getEndIcon().setClickable(!z10);
    }

    /* access modifiers changed from: protected */
    public void E1() {
        this.f37729m.a0().j(getViewLifecycleOwner(), new i(this));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_CONTENT_FILTER;
    }

    /* access modifiers changed from: protected */
    /* renamed from: S1 */
    public j q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        j d10 = j.d(layoutInflater, viewGroup, false);
        d10.f48070i.f22378b.setTitle(c.h.kid_shield_web_filter_title);
        setHasOptionsMenu(true);
        return d10;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem menuItem = this.f37730n;
        if (menuItem != null) {
            menuItem.setIcon(c.b.svg_allow_website);
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
        MenuItem menuItem = this.f37730n;
        if (menuItem != null) {
            menuItem.setEnabled(true);
            this.f37730n.setTitle((CharSequence) null);
            p0.p(this.f37730n, getString(c.f.kid_shield_web_filter_allowed_websites_title));
        }
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return c.i.mp_menu_add;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return c.g.common_add;
    }

    /* access modifiers changed from: protected */
    public void x1() {
        if (this.f37728l.isShowAdvanced()) {
            n0.g(requireActivity());
            return;
        }
        Intent intent = new Intent(requireActivity(), OnTheGoWhiteListActivity.class);
        intent.putExtra(OnTheGoProfileCreateFragment.M3, this.f37726j);
        intent.putExtra(OnTheGoBaseFragment.f37725o, this.f37727k);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ProfileSummaryBean profileSummaryBean = this.f37728l;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            r1();
            return;
        }
        boolean z10 = !this.f37728l.getProfileDetailBean().getInternetContent().getWebFiltering().getExplicitContent().booleanValue();
        this.f37750u = z10;
        e2(z10);
        ((j) this.f28066b).f48065d.setClickable(false);
        ((j) this.f28066b).f48064c.setOnClickListener(new j(this));
        ((j) this.f28066b).f48067f.setOnClickListener(new k(this));
        ((j) this.f28066b).f48066e.getEndIcon().setOnClickListener(new l(this));
        if (this.f37728l.isShowAdvanced()) {
            ((j) this.f28066b).f48063b.setVisibility(0);
            this.f37729m.a5(getChildFragmentManager(), this.f37728l.getAdvancedStatus());
            ((j) this.f28066b).f48069h.setTitleText((CharSequence) U1(c.f.kid_shield_web_filter_malicious_allow_title, getString(c.f.kid_shield_web_filter_explicit_allowed)));
            ((j) this.f28066b).f48067f.setVisibility(0);
            ((j) this.f28066b).f48069h.setEndIcon(c.b.svg_explicit_content_alert);
        } else {
            ((j) this.f28066b).f48063b.setVisibility(8);
            ((j) this.f28066b).f48069h.setTitleText(c.f.kid_shield_web_filter_malicious_title);
            ((j) this.f28066b).f48067f.setVisibility(8);
            ((j) this.f28066b).f48069h.setEndIcon((Drawable) null);
        }
        g.g(((j) this.f28066b).f48066e).h(new m(this));
        if (g.q(requireContext())) {
            ((j) this.f28066b).f48066e.getEndIcon().setClickable(false);
            ((j) this.f28066b).f48066e.setOnClickListener(new n(this));
        }
    }
}
