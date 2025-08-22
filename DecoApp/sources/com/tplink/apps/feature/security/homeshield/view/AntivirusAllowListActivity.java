package com.tplink.apps.feature.security.homeshield.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.adapter.AntivirusAllowListAdapter;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o8.a;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AntivirusAllowListActivity extends o4<a> {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f39237b1 = "ANTIVIRUS_SECURITY_TYPE";
    private AntivirusSecurityType S = AntivirusSecurityType.WEB_PROTECTION;
    private AntivirusAllowListViewModel W;
    private AntivirusAllowListAdapter X;
    private MenuItem Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == -1) {
                G2();
            } else if (intValue != 0) {
                TPSnackBar.u(getString(c.k.common_save_failed), ((a) this.J).getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Integer num) {
        if (num.intValue() != 0) {
            TPSnackBar.u(getString(c.k.common_save_failed), ((a) this.J).getRoot());
        }
    }

    private void E2() {
        if (this.X.getItemCount() > this.W.w(this.S)) {
            G2();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.blacklist_add_client_select_clients, 0));
        arrayList.add(new TPSimplePopupMenuItem(c.k.block_list_add_by_mac_address, 0));
        new TPListPopupWindow(this, ((a) this.J).f49234d.f22378b.findViewById(c.g.common_add)).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new s(this)).m(-getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal)).f().a();
    }

    private void F2(AntivirusWhitelistClient antivirusWhitelistClient) {
        x2.b bVar = new x2.b(this);
        int i10 = c.f.exceptions_remove_client;
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(antivirusWhitelistClient.getName()) ? antivirusWhitelistClient.getMac() : antivirusWhitelistClient.getName();
        bVar.n(getString(i10, objArr)).B(c.k.common_remove, new k(this, antivirusWhitelistClient)).r(c.k.common_cancel, new l()).O();
    }

    private void H2() {
        this.W.B().j(this, new p(this));
        this.W.u().j(this, new q(this));
        this.W.z().j(this, new r(this));
    }

    /* access modifiers changed from: private */
    public void I2(List<n8.b> list) {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setVisible(true);
        }
        int i10 = 0;
        ((a) this.J).f49232b.setLoading(false);
        this.X.k(list);
        TPBlankView tPBlankView = ((a) this.J).f49232b;
        if (this.X.getItemCount() > 1) {
            i10 = 8;
        }
        tPBlankView.setVisibility(i10);
    }

    private void u2() {
        if (getIntent() != null && getIntent().hasExtra("ANTIVIRUS_SECURITY_TYPE")) {
            this.S = (AntivirusSecurityType) getIntent().getSerializableExtra("ANTIVIRUS_SECURITY_TYPE");
        }
    }

    private void v2() {
        ((a) this.J).f49234d.f22378b.setTitle(c.f.exceptions);
        ((a) this.J).f49232b.setLoading(true);
        ((a) this.J).f49232b.setVisibility(0);
        ((a) this.J).f49232b.setBlankActionClickListener(new n(this));
        AntivirusAllowListAdapter antivirusAllowListAdapter = new AntivirusAllowListAdapter(new ArrayList(), this.S);
        this.X = antivirusAllowListAdapter;
        antivirusAllowListAdapter.i(new o(this));
        ((a) this.J).f49233c.setAdapter(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusAllowListActivity", "lambda$initView$0", new Object[]{view}))) {
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusAllowListActivity", "lambda$initView$1", new Object[]{view}))) {
            F2((AntivirusWhitelistClient) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(AdapterView adapterView, View view, int i10, long j10) {
        Class cls;
        FragmentManager fragmentManager;
        TPModalBottomSheet tPModalBottomSheet;
        if (i10 == 0) {
            tPModalBottomSheet = AllowListSelectClientsFragment.K3(this.S);
            fragmentManager = B0();
            cls = AllowListSelectClientsFragment.class;
        } else if (i10 == 1) {
            tPModalBottomSheet = AllowListAddByMacAddressFragment.R3(this.S);
            fragmentManager = B0();
            cls = AllowListAddByMacAddressFragment.class;
        } else {
            return;
        }
        tPModalBottomSheet.show(fragmentManager, cls.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(AntivirusWhitelistClient antivirusWhitelistClient, DialogInterface dialogInterface, int i10) {
        this.W.O(this.S, Collections.singletonList(antivirusWhitelistClient.getMac()));
        dialogInterface.dismiss();
    }

    public void G2() {
        new x2.b(this).n(getString(c.f.exceptions_add_limit_tip, new Object[]{Integer.valueOf(this.W.w(this.S))})).B(c.k.common_ok, new m()).O();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (AntivirusAllowListViewModel) new w0(this).a(AntivirusAllowListViewModel.class);
        u2();
        v2();
        H2();
        this.W.y(this.S);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(c.g.common_add);
        this.Y = findItem;
        AntivirusAllowListViewModel antivirusAllowListViewModel = this.W;
        findItem.setVisible(antivirusAllowListViewModel != null && antivirusAllowListViewModel.E());
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        E2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: t2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }
}
