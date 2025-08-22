package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.p2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.component.network.client.view.ClientDetailActivity;
import dagger.hilt.android.AndroidEntryPoint;
import g8.b;
import g8.d2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeClientEditActivity extends e0<b, AtHomeProfileDetailViewModel> {
    private d2 Z;

    /* renamed from: b1  reason: collision with root package name */
    private p2 f36493b1;

    /* renamed from: i1  reason: collision with root package name */
    private final List<String> f36494i1 = new ArrayList();

    /* renamed from: v1  reason: collision with root package name */
    private final List<String> f36495v1 = new ArrayList();

    /* renamed from: x1  reason: collision with root package name */
    private boolean f36496x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f36497y1;

    private void C2() {
        if (this.f36496x1) {
            ParentControlRandomMacGuideFragment parentControlRandomMacGuideFragment = new ParentControlRandomMacGuideFragment();
            parentControlRandomMacGuideFragment.I3(new a(this));
            parentControlRandomMacGuideFragment.show(B0(), ParentControlRandomMacGuideFragment.class.getName());
            this.f36496x1 = false;
            ((AtHomeProfileDetailViewModel) this.M).N3();
            return;
        }
        S2();
    }

    private List<String> D2() {
        a aVar = this.Q;
        return (aVar == null || aVar.P() == null) ? new ArrayList() : this.Q.P();
    }

    private void E2(ClientSampleModel clientSampleModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(com.tplink.tpm5.util.extensions.b.f79475b, clientSampleModel.T());
        bundle.putBoolean(ClientDetailActivity.E3, true);
        R1("tplink://modular.platform/feature/client/client_detail", bundle);
    }

    private void F2() {
        ((b) this.J).f47144c.f22390d.setTitle(c.h.family_care_owner_devices);
        ((b) this.J).f47144c.f22390d.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        ((b) this.J).f47144c.f22389c.setTitleEnabled(false);
        ((b) this.J).f47143b.setOnInflateListener(new d(this));
        ViewStub viewStub = (ViewStub) ((b) this.J).getRoot().findViewById(c.d.parent_control_view_stub);
        viewStub.setLayoutResource(c.e.viewstub_parent_control_client_edit);
        viewStub.inflate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface) {
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(ViewStub viewStub, View view) {
        this.Z = d2.a(view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.f36497y1 == null) {
            this.f36497y1 = new sb.c();
        }
        if (!this.f36497y1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientEditActivity", "lambda$initContentView$0", new Object[]{view}))) {
            this.Z.f47225d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f36497y1 == null) {
            this.f36497y1 = new sb.c();
        }
        if (!this.f36497y1.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientEditActivity", "lambda$initContentView$1", new Object[]{view}))) {
            R2((ClientSampleModel) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                ((AtHomeProfileDetailViewModel) this.M).U3(this.Q.g0(), this.f36495v1, this.Q.P());
                finish();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, new Object[]{getString(c.h.family_care_owner_devices)}), ((b) this.J).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(Boolean bool) {
        this.f36496x1 = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(ClientSampleModel clientSampleModel, DialogInterface dialogInterface, int i10) {
        P2(clientSampleModel);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(ClientSampleModel clientSampleModel, DialogInterface dialogInterface, int i10) {
        E2(clientSampleModel);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(List list) {
        this.f36495v1.addAll(list);
        this.f36493b1.o(((AtHomeProfileDetailViewModel) this.M).D2(this.f36495v1));
        Q2(this.f36495v1.isEmpty());
    }

    private void P2(ClientSampleModel clientSampleModel) {
        this.f36495v1.remove(clientSampleModel.T());
        List<ClientSampleModel> D2 = ((AtHomeProfileDetailViewModel) this.M).D2(this.f36495v1);
        this.f36493b1.o(D2);
        T2(D2);
        Q2(this.f36495v1.isEmpty());
    }

    private void Q2(boolean z10) {
        int i10 = 8;
        this.Z.f47226e.setVisibility(z10 ? 8 : 0);
        TPBlankView tPBlankView = this.Z.f47227f;
        if (z10) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void R2(ClientSampleModel clientSampleModel) {
        new x2.b(this, c.l.ThemeOverlay_MP_Dialog_Error_Positive).n(b7.a.b(this, clientSampleModel.V(), clientSampleModel.c0())).B(c.k.common_remove, new f(this, clientSampleModel)).r(c.k.smart_iot_device_info, new g(this, clientSampleModel)).O();
    }

    private void S2() {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean();
        profileBasicInfoBean.setSelectList(this.f36495v1);
        profileBasicInfoBean.setProfileName(this.Q.getName());
        AtHomeClientListFragment y42 = AtHomeClientListFragment.y4(this.Q.g0(), profileBasicInfoBean);
        y42.A4(new e(this));
        y42.show(B0(), AtHomeClientListFragment.class.getName());
    }

    private void T2(List<ClientSampleModel> list) {
        TextView textView;
        String string;
        if (list == null || list.isEmpty()) {
            this.Z.f47225d.setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ClientSampleModel next : list) {
            if (((AtHomeProfileDetailViewModel) this.M).I2(this.Q).contains(next.V())) {
                arrayList.add(next.V());
            }
        }
        String[] strArr = (String[]) new LinkedHashSet(arrayList).toArray(new String[0]);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            sb2.append(strArr[i10]);
            if (i10 != strArr.length - 1) {
                sb2.append(AppInfo.f17638o);
            }
        }
        if (strArr.length == 1) {
            textView = this.Z.f47224c;
            string = getString(c.h.parental_control_same_name_device_tip, new Object[]{sb2});
        } else if (strArr.length > 0) {
            textView = this.Z.f47224c;
            string = getString(c.h.parental_control_same_name_devices_tip, new Object[]{sb2});
        } else {
            this.Z.f47225d.setVisibility(8);
            return;
        }
        textView.setText(string);
        this.Z.f47225d.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: B2 */
    public b t1(@Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void i2() {
        super.i2();
        this.f36494i1.addAll(D2());
        this.f36495v1.addAll(D2());
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileDetailViewModel> j2() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        F2();
        List<ClientSampleModel> B2 = ((AtHomeProfileDetailViewModel) this.M).B2(this.f36494i1);
        Q2(B2.isEmpty());
        this.Z.f47223b.setOnClickListener(new b(this));
        T2(B2);
        p2 p2Var = new p2();
        this.f36493b1 = p2Var;
        p2Var.o(B2);
        this.Z.f47228g.setAdapter(this.f36493b1);
        this.f36493b1.n(new c(this));
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((AtHomeProfileDetailViewModel) this.M).a0().j(this, new h(this));
        ((AtHomeProfileDetailViewModel) this.M).w2();
        ((AtHomeProfileDetailViewModel) this.M).G2().j(this, new i(this));
    }

    public void onBackPressed() {
        if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36495v1, this.f36494i1)) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            a aVar = new a(this.Q.g0());
            aVar.O0(this.f36495v1);
            ((AtHomeProfileDetailViewModel) this.M).H3(aVar);
            return;
        }
        super.onBackPressed();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == c.g.common_add) {
            C2();
            return true;
        } else if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            onBackPressed();
            return true;
        }
    }
}
