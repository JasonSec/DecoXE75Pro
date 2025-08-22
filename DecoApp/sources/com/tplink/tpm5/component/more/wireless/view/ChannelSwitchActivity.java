package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.adapter.c;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.b0;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.v7;
import java.util.List;
import java.util.Objects;
import x2.b;

public class ChannelSwitchActivity extends BaseActivity<v7> {
    private WirelessBandwidthSwitchBean Q = null;
    private List<Integer> S = null;
    private List<Integer> W = null;
    private b0 X;
    private c Y = null;

    private boolean B2() {
        if (this.Q == null || ((v7) this.J).f85866c.I() || Objects.equals(this.Q.getChannel(), this.Y.i())) {
            return false;
        }
        return this.X.g(this.Q.getBandwidth(), this.Y.i());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        r0 = r3.W;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean C2() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r3.Q
            r1 = 0
            if (r0 == 0) goto L_0x0016
            java.lang.Integer r0 = r0.getChannel()
            com.tplink.tpm5.component.more.wireless.adapter.c r2 = r3.Y
            java.lang.Integer r2 = r2.i()
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L_0x0016
            return r1
        L_0x0016:
            java.util.List<java.lang.Integer> r0 = r3.W
            if (r0 == 0) goto L_0x003b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x003b
            T r0 = r3.J
            gk.v7 r0 = (gk.v7) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85866c
            boolean r0 = r0.I()
            if (r0 != 0) goto L_0x003b
            java.util.List<java.lang.Integer> r0 = r3.W
            com.tplink.tpm5.component.more.wireless.adapter.c r2 = r3.Y
            java.lang.Integer r2 = r2.i()
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L_0x003b
            r1 = 1
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.ChannelSwitchActivity.C2():boolean");
    }

    private void D2() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.title)).setText(getString(R.string.wireless_channel_switch_ca_title, new Object[]{this.Y.i()}));
        ExtensionsKt.p0(new b(this, 2132017853).f(inflate).n(getString(R.string.wireless_channel_switch_ca_content, new Object[]{this.X.d()})).B(R.string.common_continue_anyway, new y3(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O(), -1);
    }

    private void E2() {
        new b(this).J(R.string.channel_switch_non_afc_title).m(R.string.channel_switch_non_afc_message).B(R.string.common_switch_anyway, new u3(this)).r(R.string.common_cancel, new v3()).O();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0036, code lost:
        if (java.util.Objects.equals(r0, r3.Q.getChannel()) == false) goto L_0x0054;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void t2() {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r3.Q
            if (r0 == 0) goto L_0x0059
            com.tplink.tpm5.component.more.wireless.adapter.c r0 = r3.Y
            java.lang.Integer r0 = r0.i()
            T r1 = r3.J
            gk.v7 r1 = (gk.v7) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f85866c
            boolean r1 = r1.I()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r2 = r3.Q
            java.lang.Boolean r2 = r2.getAutoChannel()
            boolean r2 = java.util.Objects.equals(r1, r2)
            if (r2 == 0) goto L_0x0039
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0059
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r1 = r3.Q
            java.lang.Integer r1 = r1.getChannel()
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L_0x0059
            goto L_0x0054
        L_0x0039:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x004d
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r3.Q
            r0.setAutoChannel(r2)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r3.Q
            r1 = 0
            r0.setChannel(r1)
            goto L_0x0059
        L_0x004d:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r1 = r3.Q
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.setAutoChannel(r2)
        L_0x0054:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r1 = r3.Q
            r1.setChannel(r0)
        L_0x0059:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "channel_width_band_data"
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r2 = r3.Q
            r0.putExtra(r1, r2)
            r1 = -1
            r3.setResult(r1, r0)
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.ChannelSwitchActivity.t2():void");
    }

    private void u2() {
        if (getIntent() != null) {
            this.Q = (WirelessBandwidthSwitchBean) getIntent().getSerializableExtra(q.f71853l);
            this.S = getIntent().getIntegerArrayListExtra(q.f71854m);
            this.W = getIntent().getIntegerArrayListExtra(q.f71855n);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0047, code lost:
        r0 = r11.W;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v2() {
        /*
            r11 = this;
            r0 = 2131961153(0x7f132541, float:1.9558995E38)
            r11.l2(r0)
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r0 = r11.Q
            r1 = 1
            if (r0 == 0) goto L_0x0095
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.getAutoChannel()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x002c
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            androidx.constraintlayout.widget.Group r0 = r0.f85870g
            r2 = 8
            r0.setVisibility(r2)
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85866c
            r0.setActionChecked(r1)
            goto L_0x003f
        L_0x002c:
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            androidx.constraintlayout.widget.Group r0 = r0.f85870g
            r2 = 0
            r0.setVisibility(r2)
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85866c
            r0.setActionChecked(r2)
        L_0x003f:
            com.tplink.tpm5.component.more.wireless.viewmodel.b0 r0 = r11.X
            boolean r0 = r0.f()
            if (r0 == 0) goto L_0x0054
            java.util.List<java.lang.Integer> r0 = r11.W
            if (r0 == 0) goto L_0x0054
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0054
            java.util.List<java.lang.Integer> r0 = r11.W
            goto L_0x0056
        L_0x0054:
            java.util.List<java.lang.Integer> r0 = r11.S
        L_0x0056:
            r5 = r0
            java.util.Collections.sort(r5)
            com.tplink.tpm5.component.more.wireless.adapter.c r0 = new com.tplink.tpm5.component.more.wireless.adapter.c
            r4 = 2
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean r2 = r11.Q
            java.lang.Integer r6 = r2.getChannel()
            r7 = 0
            java.util.List<java.lang.Integer> r8 = r11.W
            r9 = 0
            r10 = 0
            r2 = r0
            r3 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11.Y = r0
            r0.setHasStableIds(r1)
            com.tplink.tpm5.component.more.wireless.adapter.c r0 = r11.Y
            com.tplink.tpm5.component.more.wireless.view.w3 r2 = new com.tplink.tpm5.component.more.wireless.view.w3
            r2.<init>(r11)
            r0.p(r2)
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f85871h
            com.tplink.tpm5.component.more.wireless.adapter.c r2 = r11.Y
            r0.setAdapter(r2)
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f85866c
            com.tplink.tpm5.component.more.wireless.view.x3 r2 = new com.tplink.tpm5.component.more.wireless.view.x3
            r2.<init>(r11)
            r0.setActionCheckedChangeListener(r2)
        L_0x0095:
            T r0 = r11.J
            gk.v7 r0 = (gk.v7) r0
            android.widget.TextView r0 = r0.f85872i
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.m(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.ChannelSwitchActivity.v2():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((v7) this.J).f85872i.setText(String.format("%s%s", new Object[]{getString(R.string.wireless_channel_width_switch_select_channel), getString(R.string.common_str_with_parenthesis, new Object[]{str})}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((v7) this.J).f85870g.setVisibility(z10 ? 8 : 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        t2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        t2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (b0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(b0.class);
        u2();
        v2();
    }

    public void onBackPressed() {
        if (B2()) {
            D2();
        } else if (C2()) {
            E2();
        } else {
            t2();
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public v7 t1(@Nullable Bundle bundle) {
        return v7.c(getLayoutInflater());
    }
}
