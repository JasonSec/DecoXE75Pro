package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.adapter.b;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.viewmodel.v0;
import gk.v1;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class ConnectionTypeSelectActivity extends BaseActivity {
    public static final String V1 = "ipv6_connect_type";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f70516b2 = "ipv6_connect_bridge_support";

    /* renamed from: i2  reason: collision with root package name */
    public static final String f70517i2 = "ipv6_connect_6rd_support";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f70518x1 = "first_connect_type";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f70519y1 = "current_connect_type";
    private v0 Q;
    private v1 S;
    private boolean W = true;
    private boolean X = false;
    private boolean Y = true;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private EnumWanConnectType f70520b1;

    /* renamed from: i1  reason: collision with root package name */
    private final List<EnumWanConnectType> f70521i1 = new ArrayList();

    /* renamed from: v1  reason: collision with root package name */
    private c f70522v1;

    private void o2() {
        Intent intent = getIntent();
        intent.putExtra(f70519y1, this.f70520b1);
        setResult(-1, intent);
        finish();
    }

    private void p2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.X = extras.getBoolean(V1, false);
            this.W = extras.getBoolean(f70518x1, true);
            this.f70520b1 = (EnumWanConnectType) extras.getSerializable(f70519y1);
            this.Y = extras.getBoolean(f70516b2, true);
            this.Z = extras.getBoolean(f70517i2, false);
        }
    }

    private void q2() {
        if (this.X) {
            s2();
        } else {
            r2();
        }
    }

    private void r2() {
        EnumWanConnectType enumWanConnectType;
        List<EnumWanConnectType> list;
        this.f70521i1.clear();
        if (!this.W) {
            this.f70521i1.add(EnumWanConnectType.DYNAMIC_IPV4);
            list = this.f70521i1;
            enumWanConnectType = EnumWanConnectType.STATIC_IP;
        } else if (this.Q.v()) {
            t2();
            return;
        } else {
            this.f70521i1.add(EnumWanConnectType.DYNAMIC_IPV4);
            this.f70521i1.add(EnumWanConnectType.STATIC_IP);
            this.f70521i1.add(EnumWanConnectType.PPPOE_V4);
            if (!this.Q.f0()) {
                if (this.Q.n0()) {
                    this.f70521i1.add(EnumWanConnectType.L2TP);
                }
                if (this.Q.s0()) {
                    this.f70521i1.add(EnumWanConnectType.PPTP);
                }
                if (this.Q.i0()) {
                    this.f70521i1.add(EnumWanConnectType.DS_LITE);
                }
                if (this.Q.v0() && this.Q.w0()) {
                    this.f70521i1.add(EnumWanConnectType.V6_PLUS);
                    list = this.f70521i1;
                    enumWanConnectType = EnumWanConnectType.OCN;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        list.add(enumWanConnectType);
    }

    private void s2() {
        this.f70521i1.clear();
        this.f70521i1.add(EnumWanConnectType.DYNAMIC_IPV6);
        this.f70521i1.add(EnumWanConnectType.PPPOE_V6);
        if (this.Y) {
            this.f70521i1.add(EnumWanConnectType.IPV6TOIPV4);
        }
        if (this.Z) {
            this.f70521i1.add(EnumWanConnectType.IPV6_6RD);
        }
        if (this.Y) {
            this.f70521i1.add(EnumWanConnectType.BRIDGE);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void t2() {
        /*
            r2 = this;
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4
            r0.add(r1)
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.w0()
            if (r0 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.A()
            if (r0 == 0) goto L_0x0034
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_V6_PLUS
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_IPV6_OPTION
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.MAP_E_OCN
        L_0x0030:
            r0.add(r1)
            goto L_0x0048
        L_0x0034:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.v0()
            if (r0 == 0) goto L_0x0048
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.V6_PLUS
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.OCN
            goto L_0x0030
        L_0x0048:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.n()
            if (r0 == 0) goto L_0x006d
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_TRANSIX
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_XPASS
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_V6_CONNECT
            r0.add(r1)
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE_OTHER
        L_0x0069:
            r0.add(r1)
            goto L_0x007a
        L_0x006d:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.i0()
            if (r0 == 0) goto L_0x007a
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE
            goto L_0x0069
        L_0x007a:
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.STATIC_IP
            r0.add(r1)
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.n0()
            if (r0 == 0) goto L_0x0090
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            r0.add(r1)
        L_0x0090:
            com.tplink.tpm5.component.more.wan.viewmodel.v0 r0 = r2.Q
            boolean r0 = r0.s0()
            if (r0 == 0) goto L_0x009f
            java.util.List<com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType> r0 = r2.f70521i1
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            r0.add(r1)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.ConnectionTypeSelectActivity.t2():void");
    }

    private void u2() {
        l2(R.string.advanced_internet_connection_type);
        b bVar = new b(this.f70521i1, this.f70520b1);
        bVar.setHasStableIds(true);
        this.S.f85826b.setAdapter(bVar);
        bVar.g(new h(this, bVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(b bVar, View view) {
        EnumWanConnectType enumWanConnectType;
        if (this.f70522v1 == null) {
            this.f70522v1 = new c();
        }
        if (!this.f70522v1.b(d.b("com/tplink/tpm5/component/more/wan/view/ConnectionTypeSelectActivity", "lambda$initView$0", new Object[]{view})) && (enumWanConnectType = (EnumWanConnectType) view.getTag()) != null) {
            this.f70520b1 = enumWanConnectType;
            bVar.h(enumWanConnectType);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        o2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        o2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        v1 c10 = v1.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        this.Q = (v0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(v0.class);
        p2();
        q2();
        u2();
    }
}
