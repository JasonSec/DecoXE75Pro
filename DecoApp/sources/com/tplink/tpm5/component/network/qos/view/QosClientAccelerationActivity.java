package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.qos.dpi.adapter.ClientAccelerateAdapter;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.viewmodel.o;
import gk.y0;
import gm.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.d1;
import sb.c;
import sb.d;
import x2.b;

public class QosClientAccelerationActivity extends BaseActivity {
    private final int Q = 1;
    private final int S = 2;
    private final int W = 4;
    private final int X = 3600;
    private List<ClientSampleModel> Y = new ArrayList();
    private ClientAccelerateAdapter Z;

    /* renamed from: b1  reason: collision with root package name */
    private y0 f74421b1;

    /* renamed from: i1  reason: collision with root package name */
    private o f74422i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f74423v1 = true;

    /* renamed from: x1  reason: collision with root package name */
    protected MenuItem f74424x1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private c f74425y1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.f74425y1 == null) {
            this.f74425y1 = new c();
        }
        if (!this.f74425y1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosClientAccelerationActivity", "lambda$initView$3", new Object[]{view}))) {
            L2((ClientSampleModel) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        L2((ClientSampleModel) view.getTag());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f74425y1 == null) {
            this.f74425y1 = new c();
        }
        if (!this.f74425y1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosClientAccelerationActivity", "lambda$initView$5", new Object[]{view}))) {
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f74425y1 == null) {
            this.f74425y1 = new c();
        }
        if (!this.f74425y1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosClientAccelerationActivity", "lambda$initView$6", new Object[]{view}))) {
            K2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(List list) {
        this.Y.addAll(list);
        Collections.sort(this.Y, o.f74695l);
        M2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(List list) {
        this.Y.clear();
        this.Y.addAll(this.f74422i1.r());
        M2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        if (bool == null) {
            this.f74423v1 = false;
            MenuItem menuItem = this.f74424x1;
            if (menuItem != null) {
                menuItem.setActionView(R.layout.tpds_menu_action_view_toolbar_loading);
                return;
            }
            return;
        }
        boolean booleanValue = bool.booleanValue();
        this.f74423v1 = true;
        if (booleanValue) {
            MenuItem menuItem2 = this.f74424x1;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            finish();
            return;
        }
        MenuItem menuItem3 = this.f74424x1;
        if (menuItem3 != null) {
            menuItem3.setActionView((View) null);
        }
        TPSnackBar.p(this.f74421b1.getRoot(), getString(R.string.common_save_failed), (l<? super TPSnackBar.a, d1>) null);
    }

    /* access modifiers changed from: private */
    /* renamed from: I2 */
    public void F2(DialogInterface dialogInterface, int i10, ClientSampleModel clientSampleModel) {
        int i11 = i10 != 1 ? i10 != 2 ? i10 != 3 ? -1 : 14400 : 7200 : 3600;
        for (ClientSampleModel next : this.Y) {
            if (clientSampleModel != null && Objects.equals(clientSampleModel.T(), next.T())) {
                next.e0(Integer.valueOf(i11));
                next.g0(i11);
            }
        }
        this.Z.s(this.Y);
        MenuItem menuItem = this.f74424x1;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    private void J2(ClientSampleModel clientSampleModel, List<ClientSampleModel> list) {
        boolean z10 = false;
        for (ClientSampleModel T : this.Y) {
            if (Objects.equals(T.T(), clientSampleModel.T())) {
                z10 = true;
            }
        }
        if (!z10) {
            list.add(clientSampleModel);
        }
    }

    private void K2() {
        QosSelectClientFragment a10 = QosSelectClientFragment.f74448y2.a(this.Y);
        a10.show(B0(), QosSelectClientFragment.class.getName());
        a10.J3(new o3(this));
    }

    private void L2(ClientSampleModel clientSampleModel) {
        if (clientSampleModel != null && clientSampleModel.Z() != null) {
            String[] strArr = {getString(R.string.client_duration_always), getString(R.string.common_hour), getString(R.string.common_two_hour), getString(R.string.common_four_hour)};
            b bVar = new b(this);
            bVar.J(R.string.device_clients_high_priority_for);
            bVar.I(strArr, w2(clientSampleModel), new r3(this, clientSampleModel));
            bVar.O();
        }
    }

    private void M2() {
        this.f74421b1.f86554f.getTitle().setText(getString(R.string.qos_clients_selected_count, new Object[]{Integer.valueOf(this.Y.size())}));
        if (this.Y.isEmpty()) {
            this.f74421b1.f86550b.setVisibility(0);
            this.f74421b1.f86552d.setVisibility(8);
        } else {
            this.f74421b1.f86550b.setVisibility(8);
            this.f74421b1.f86552d.setVisibility(0);
            this.Z.s(this.Y);
        }
        MenuItem menuItem = this.f74424x1;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private int w2(ClientSampleModel clientSampleModel) {
        if (clientSampleModel.Z() == null) {
            return 0;
        }
        int intValue = clientSampleModel.Z().intValue();
        if (intValue == 3600) {
            return 1;
        }
        if (intValue != 7200) {
            return intValue != 14400 ? 0 : 3;
        }
        return 2;
    }

    private SpannableStringBuilder x2() {
        return com.tplink.tpm5.util.spannable.d.H().x(this, getString(R.string.vpn_client_add_clients), R.drawable.mp_svg_add, C1(R.attr.colorPrimary), true);
    }

    private void y2() {
        int i10;
        TextView textView;
        if (this.Y.isEmpty()) {
            this.Y.addAll(this.f74422i1.r());
            Collections.sort(this.Y, o.f74695l);
        }
        ClientAccelerateAdapter clientAccelerateAdapter = new ClientAccelerateAdapter(this.Y);
        this.Z = clientAccelerateAdapter;
        clientAccelerateAdapter.setHasStableIds(true);
        this.Z.q(new s3(this));
        if (this.f74422i1.t() == null || !this.f74422i1.t().isSupportServicePriority() || this.f74422i1.t().getNetworkServices() == null || this.f74422i1.t().getNetworkServices().size() <= 1 || !this.f74422i1.t().getNetworkServices().contains("internet")) {
            textView = this.f74421b1.f86551c;
            i10 = R.string.qos_client_acceleration_content;
        } else {
            textView = this.f74421b1.f86551c;
            i10 = R.string.qos_avira_accelerate_client_multi_service_tip;
        }
        textView.setText(i10);
        this.Z.o(new t3(this));
        this.Z.n(new u3(this));
        this.f74421b1.f86553e.setAdapter(this.Z);
        this.f74421b1.f86553e.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f74421b1.f86554f.getAction().setOnClickListener(new v3(this));
        this.f74421b1.f86550b.setBlankActionClickListener(new w3(this));
        this.f74421b1.f86550b.setBlankActionText((CharSequence) x2());
        this.f74421b1.f86550b.setBlankActionContentDescription(getString(R.string.vpn_client_add_clients));
        M2();
        g.g(this.f74421b1.f86554f.getTitle()).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f74425y1 == null) {
            this.f74425y1 = new c();
        }
        if (!this.f74425y1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosClientAccelerationActivity", "lambda$initView$2", new Object[]{view}))) {
            this.Y.removeAll(this.Z.k());
            M2();
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        boolean z10;
        if (this.f74422i1.s().size() != this.Y.size()) {
            return true;
        }
        Iterator<ClientSampleModel> it2 = this.f74422i1.r().iterator();
        do {
            z10 = false;
            if (it2.hasNext()) {
                ClientSampleModel next = it2.next();
                Iterator<ClientSampleModel> it3 = this.Y.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (next.equals(it3.next())) {
                            z10 = true;
                            continue;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } else {
                return false;
            }
        } while (z10);
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.f74422i1 = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        y2();
        this.f74422i1.o().j(this, new p3(this));
        this.f74422i1.y().j(this, new q3(this));
    }

    public void onBackPressed() {
        if (this.f74423v1) {
            super.onBackPressed();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f74424x1 = findItem;
        findItem.setEnabled(O1());
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem == this.f74424x1) {
            List<ClientBean> w10 = this.f74422i1.w(this.Y);
            ArrayList arrayList = new ArrayList();
            for (ClientSampleModel J2 : this.f74422i1.r()) {
                J2(J2, arrayList);
            }
            this.f74422i1.N(w10, this.f74422i1.z(arrayList));
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        y0 c10 = y0.c(getLayoutInflater());
        this.f74421b1 = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.qos_client_acceleration_subtitle);
    }
}
