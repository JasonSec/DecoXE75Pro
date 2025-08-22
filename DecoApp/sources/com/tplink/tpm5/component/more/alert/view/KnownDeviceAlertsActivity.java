package com.tplink.tpm5.component.more.alert.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import bg.e;
import cg.y;
import com.tplink.design.toast.TPToast;
import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import gk.r3;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class KnownDeviceAlertsActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f61132b1 = "known_device_alerts";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f61133i1 = "connection_alert_item";
    private y Q;
    private NotificationInfoResult S;
    private ConnectionAlertBean W;
    private e X;
    private r3 Y;
    private c Z;

    /* access modifiers changed from: private */
    public void A2(ConnectionAlertBean connectionAlertBean) {
        if (connectionAlertBean != null) {
            b.D(getString(R.string.alert_client_create_all_failed_tip), this.Y.getRoot());
            NotificationClientBean z22 = z2(this.X.i(), connectionAlertBean);
            if (z22 != null) {
                this.X.i().remove(z22);
            }
            S2(connectionAlertBean, false);
            this.X.q(this.Q.G(this.S.getClientList()));
            M2();
            Q2(this.X.g());
        }
    }

    /* access modifiers changed from: private */
    public void B2(ConnectionAlertBean connectionAlertBean) {
        if (connectionAlertBean != null) {
            if (this.X.i() != null && !this.X.i().isEmpty()) {
                NotificationClientBean z22 = z2(this.X.i(), connectionAlertBean);
                if (z22 != null) {
                    this.X.i().remove(z22);
                }
                if (connectionAlertBean.v()) {
                    b.D(getString(R.string.alert_client_create_part_offline_failed_tip), this.Y.getRoot());
                } else if (this.X.i().isEmpty()) {
                    TPToast.r(this, new t());
                }
            }
            S2(connectionAlertBean, true);
            this.X.q(this.Q.G(this.S.getClientList()));
            M2();
            Q2(this.X.g());
        }
    }

    /* access modifiers changed from: private */
    public void C2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            this.S.getClientList().remove(this.W.k());
            this.X.m(this.W);
            Q2(this.X.g());
            M2();
            return;
        }
        O2();
    }

    /* access modifiers changed from: private */
    public void D2(ConnectionAlertBean connectionAlertBean) {
        if (this.X.i() != null && !this.X.i().isEmpty()) {
            if (connectionAlertBean == null) {
                b.D(getString(R.string.alert_item_update_failed_tip), this.Y.getRoot());
            }
            NotificationClientBean z22 = z2(this.X.i(), connectionAlertBean);
            if (z22 != null) {
                this.X.i().remove(z22);
            }
        }
        if (connectionAlertBean != null) {
            this.W.k().setAlertMethod(connectionAlertBean.k().getAlertMethod());
            this.W.k().setClientStatusList(connectionAlertBean.k().getClientStatusList());
            S2(connectionAlertBean, true);
            this.X.q(this.Q.G(this.S.getClientList()));
            M2();
        }
    }

    /* access modifiers changed from: private */
    public void E2(Boolean bool) {
        if (bool != null) {
            this.Y.f84921f.getActionSwitch().setStateLoading(false);
            this.Y.f84921f.getActionSwitch().setClickable(false);
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                this.S.setNotificationStatus(this.Y.f84921f.I() ? 1 : 0);
                M2();
                return;
            }
            b.D(getString(R.string.alert_item_update_failed_tip), this.Y.getRoot());
            R2(this.S.isNotificationEnable(), this.X.g());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/alert/view/KnownDeviceAlertsActivity", "lambda$bindView$0", new Object[]{view}))) {
            P2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        R2(z10, this.X.g());
        if (z11) {
            this.Q.b0(z10);
            this.Y.f84921f.getActionSwitch().setStateLoading(true);
            this.Y.f84921f.getActionSwitch().setClickable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        this.Q.y(this.W.k().getClientId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(boolean z10, NotificationClientBean notificationClientBean) {
        if (z10) {
            this.S.getClientList().add(notificationClientBean);
        }
        this.X.f(notificationClientBean);
        this.X.q(this.Q.G(this.S.getClientList()));
        Q2(this.X.g());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/alert/view/KnownDeviceAlertsActivity", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            this.W = (ConnectionAlertBean) view.getTag();
            P2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L2(View view) {
        this.W = (ConnectionAlertBean) view.getTag();
        N2();
        return true;
    }

    private void M2() {
        Intent intent = new Intent();
        intent.putExtra(f61132b1, this.S);
        setResult(-1, intent);
    }

    private void N2() {
        new x2.b(this).J(R.string.alert_action_delete).n(getString(R.string.alert_action_delete_tip, new Object[]{this.W.getName() == null ? this.W.p() == null ? getString(R.string.common_unknown_device) : this.W.p() : this.W.getName()})).d(false).B(R.string.common_delete, new w(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void O2() {
        new x2.b(this).m(R.string.alert_client_delete_failed_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void P2(boolean z10) {
        ConnectionAlertDetailFragment U3 = z10 ? ConnectionAlertDetailFragment.U3((ConnectionAlertBean) null, this.S.getClientList()) : ConnectionAlertDetailFragment.U3(this.W, (List<NotificationClientBean>) null);
        U3.V3(new u(this, z10));
        U3.show(B0(), ConnectionAlertDetailFragment.class.getName());
    }

    private void Q2(List<ConnectionAlertBean> list) {
        if (list == null || list.isEmpty()) {
            this.Y.f84917b.setVisibility(0);
            this.Y.f84918c.setVisibility(8);
            return;
        }
        this.Y.f84917b.setVisibility(8);
        this.Y.f84918c.setVisibility(0);
    }

    private void R2(boolean z10, List<ConnectionAlertBean> list) {
        if (z10) {
            this.Y.f84918c.setVisibility(0);
            this.Y.f84919d.setVisibility(0);
            Q2(list);
            return;
        }
        this.Y.f84918c.setVisibility(8);
        this.Y.f84919d.setVisibility(8);
        this.Y.f84917b.setVisibility(8);
    }

    private void S2(ConnectionAlertBean connectionAlertBean, boolean z10) {
        if (connectionAlertBean == null) {
            return;
        }
        if (!z10 || connectionAlertBean.k() != null) {
            String clientId = connectionAlertBean.k() != null ? connectionAlertBean.k().getClientId() : connectionAlertBean.t();
            if (this.S.getClientList() == null) {
                this.S.setClientList(new ArrayList());
            }
            for (NotificationClientBean next : this.S.getClientList()) {
                if (Objects.equals(next.getClientId(), clientId)) {
                    if (z10) {
                        next.setAlertMethod(connectionAlertBean.k().getAlertMethod());
                        next.setClientId(connectionAlertBean.k().getClientId());
                        next.setClientStatusList(connectionAlertBean.k().getClientStatusList());
                        return;
                    }
                    this.S.getClientList().remove(next);
                    return;
                }
            }
        }
    }

    private NotificationClientBean z2(List<NotificationClientBean> list, ConnectionAlertBean connectionAlertBean) {
        String clientId = connectionAlertBean != null ? connectionAlertBean.k() != null ? connectionAlertBean.k().getClientId() : connectionAlertBean.t() : null;
        for (NotificationClientBean next : list) {
            if (next != null && Objects.equals(next.getClientId(), clientId)) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        if (bundle != null) {
            this.W = (ConnectionAlertBean) bundle.getParcelable(f61133i1);
        }
        NotificationInfoResult notificationInfoResult = (NotificationInfoResult) getIntent().getParcelableExtra(f61132b1);
        this.S = notificationInfoResult;
        e eVar = new e(this.Q.G(notificationInfoResult.getClientList()));
        this.X = eVar;
        eVar.setHasStableIds(true);
        this.X.o(new x(this));
        this.X.p(new y(this));
        this.Y.f84918c.setAdapter(this.X);
        this.Y.f84918c.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Y.f84921f.setActionChecked(this.S.isNotificationEnable());
        this.Q.H().j(this, new z(this));
        this.Q.D().j(this, new a0(this));
        this.Q.C().j(this, new b0(this));
        this.Q.F().j(this, new c0(this));
        this.Q.E().j(this, new d0(this));
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ConnectionAlertBean connectionAlertBean = this.W;
        if (connectionAlertBean != null) {
            bundle.putParcelable(f61133i1, connectionAlertBean);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        r3 c10 = r3.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.known_device_alerts_item_title);
        this.Y.f84919d.getAction().setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.mp_svg_add, 0, 0, 0);
        this.Y.f84919d.getAction().setVisibility(0);
        this.Y.f84919d.getAction().setContentDescription(getString(R.string.common_add));
        this.Y.f84919d.getAction().setOnClickListener(new s(this));
        this.Y.f84921f.setActionCheckedChangeListener(new v(this));
    }
}
