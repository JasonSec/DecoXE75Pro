package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import g8.m;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class OnTheGoWhiteListActivity extends c<m> {
    private final List<String> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private c f37754b2;

    /* renamed from: x1  reason: collision with root package name */
    private k3 f37755x1;

    /* renamed from: y1  reason: collision with root package name */
    private final List<String> f37756y1 = new ArrayList();

    private void E2() {
        T2();
        MenuItem menuItem = this.Z;
        if (menuItem != null) {
            menuItem.setEnabled(I2());
        }
    }

    private void F2() {
        if (I2()) {
            q2();
        } else {
            finish();
        }
    }

    private void G2() {
        a aVar = new a(this.X);
        if (I2()) {
            aVar.e1(this.f37756y1);
            aVar.c1(this.V1);
        }
        b.n(this, (Integer) null, (CharSequence) null);
        ((OnTheGoProfileDetailViewModel) this.M).n(aVar);
    }

    private boolean H2(String str) {
        return this.W.getProfileBlackWebsiteList().contains(str);
    }

    private boolean I2() {
        return d.p(this.W.getProfileWhiteWebsiteList(), this.f37755x1.h());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f37754b2 == null) {
            this.f37754b2 = new c();
        }
        if (!this.f37754b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWhiteListActivity", "lambda$initContentView$0", new Object[]{view}))) {
            Q2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f37754b2 == null) {
            this.f37754b2 = new c();
        }
        if (!this.f37754b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWhiteListActivity", "lambda$initContentView$1", new Object[]{view}))) {
            Q2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            finish();
            return;
        }
        d.w(getString(c.k.common_failed_to_save_changes, new Object[]{getString(c.f.kid_shield_web_filter_allowed_websites_title)}), ((m) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(String str) {
        if (H2(str)) {
            R2(str);
            return;
        }
        this.f37755x1.g(str);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(String str, DialogInterface dialogInterface, int i10) {
        this.V1.remove(str);
        this.f37755x1.g(str);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(String str, DialogInterface dialogInterface, int i10) {
        this.f37756y1.remove(str);
        this.f37755x1.o(this.f37756y1);
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(this, String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    private void Q2() {
        OnTheGoWebsiteFragment H3 = OnTheGoWebsiteFragment.H3((ArrayList) this.f37755x1.h(), ((OnTheGoProfileDetailViewModel) this.M).k(), false);
        H3.G3(new w(this));
        H3.show(B0(), OnTheGoWebsiteFragment.class.getName());
    }

    private void R2(String str) {
        new x2.b(this).J(c.f.kid_shield_allowed_website_conflict_title).m(c.f.kid_shield_allowed_website_conflict_message).B(c.f.kid_shield_add_anyway, new x(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void S2(View view) {
        if (this.f37754b2 == null) {
            this.f37754b2 = new sb.c();
        }
        if (!this.f37754b2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/filter/OnTheGoWhiteListActivity", "showRemoveDlg", new Object[]{view}))) {
            String str = (String) view.getTag();
            new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str).B(c.k.common_remove, new q(this, str)).r(c.f.kid_shield_web_filter_allowed_websites_visit, new r(this, str)).O();
        }
    }

    private void T2() {
        if (this.f37756y1.isEmpty()) {
            ((m) this.J).f47412i.setVisibility(8);
            ((m) this.J).f47408e.setVisibility(8);
            ((m) this.J).f47407d.setVisibility(0);
            ((m) this.J).f47407d.setBlankLabel(c.h.parent_control_web_filter_allowed_websites_empty_note);
            ((m) this.J).f47407d.setBlankActionText((CharSequence) getString(c.f.kid_shield_web_filter_allowed_websites_add));
            return;
        }
        ((m) this.J).f47412i.setVisibility(0);
        ((m) this.J).f47408e.setVisibility(0);
        ((m) this.J).f47407d.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D2 */
    public m t1(@Nullable Bundle bundle) {
        return m.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void i2() {
        super.i2();
        ProfileSummaryBean profileSummaryBean = this.W;
        if (profileSummaryBean == null || profileSummaryBean.getProfileDetailBean() == null) {
            finish();
            return;
        }
        this.f37756y1.clear();
        this.f37756y1.addAll(this.W.getProfileWhiteWebsiteList());
        this.V1.clear();
        this.V1.addAll(this.W.getProfileBlackWebsiteList());
    }

    /* access modifiers changed from: protected */
    public void l2() {
        ((m) this.J).f47409f.f22378b.setTitle(c.f.kid_shield_web_filter_allowed_websites_title);
        ((m) this.J).f47409f.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        ((m) this.J).f47411h.setVisibility(8);
        k3 k3Var = new k3();
        this.f37755x1 = k3Var;
        k3Var.o(this.f37756y1);
        this.f37755x1.n(new t(this));
        ((m) this.J).f47412i.setAdapter(this.f37755x1);
        ((m) this.J).f47405b.setOnClickListener(new u(this));
        ((m) this.J).f47407d.setBlankActionClickListener(new v(this));
        T2();
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((OnTheGoProfileDetailViewModel) this.M).a0().j(this, new s(this));
    }

    public void onBackPressed() {
        F2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        this.Z = menu.findItem(c.g.common_save);
        E2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.common_save) {
            G2();
            return true;
        } else if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            F2();
            return true;
        }
    }
}
