package com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect;

import android.content.Intent;
import android.net.wifi.WifiNetworkSuggestion;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import b.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ec;
import java.util.ArrayList;
import java.util.Iterator;
import sb.c;
import sb.d;

@RequiresApi(api = 30)
public class MeshSaveWiFiInfoFragment extends MeshOnboardingBaseFragment<ec, a> {

    /* renamed from: r  reason: collision with root package name */
    private QsWirelessBean f77698r;

    /* renamed from: s  reason: collision with root package name */
    private final g<Intent> f77699s = G1();

    /* renamed from: t  reason: collision with root package name */
    private c f77700t;

    private void F1() {
        if (this.f77877q != null) {
            this.f77876p.b().setWifiSaved(true);
            this.f77877q.Z(this.f77876p);
            this.f77877q.g(MeshNetworkConnectFragment.j3(this.f77876p), MeshNetworkConnectFragment.class.getName());
        }
    }

    private g<Intent> G1() {
        return registerForActivityResult(new b.n(), new i(this));
    }

    private void H1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshShowWiFiInfoFragment.k3(this.f77876p), MeshShowWiFiInfoFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(ActivityResult activityResult) {
        if (activityResult.c() != -1) {
            H1();
        } else if (activityResult.b() != null && activityResult.b().hasExtra("android.provider.extra.WIFI_NETWORK_RESULT_LIST")) {
            Iterator<Integer> it2 = activityResult.b().getIntegerArrayListExtra("android.provider.extra.WIFI_NETWORK_RESULT_LIST").iterator();
            while (it2.hasNext()) {
                int intValue = it2.next().intValue();
                if (intValue == 0 || intValue == 2) {
                    F1();
                } else {
                    H1();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f77700t == null) {
            this.f77700t = new c();
        }
        if (!this.f77700t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshSaveWiFiInfoFragment", "lambda$initView$0", new Object[]{view}))) {
            L1();
        }
    }

    @NonNull
    public static MeshSaveWiFiInfoFragment K1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshSaveWiFiInfoFragment meshSaveWiFiInfoFragment = new MeshSaveWiFiInfoFragment();
        meshSaveWiFiInfoFragment.setArguments(bundle);
        return meshSaveWiFiInfoFragment;
    }

    private void L1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WifiNetworkSuggestion.Builder().setSsid(this.f77698r.getSsid()).setWpa2Passphrase(this.f77698r.getPassword()).build());
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("android.provider.extra.WIFI_NETWORK_LIST", arrayList);
        Intent intent = new Intent("android.settings.WIFI_ADD_NETWORKS");
        intent.putExtras(bundle);
        try {
            this.f77699s.b(intent);
        } catch (Exception unused) {
            H1();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public ec q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ec.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (this.f77876p.b().getMasterResult() != null) {
            this.f77698r = this.f77876p.b().getMasterResult().getWireless();
        }
        if (this.f77698r == null) {
            this.f77698r = new QsWirelessBean("", "");
        }
        this.f77875o.v3();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((ec) this.f21616j).f81623f.f22378b);
        ((ec) this.f21616j).f81619b.setOnClickListener(new j(this));
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((ec) t10).f81623f.f22378b, ((ec) t10).f81622e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.q3();
    }
}
