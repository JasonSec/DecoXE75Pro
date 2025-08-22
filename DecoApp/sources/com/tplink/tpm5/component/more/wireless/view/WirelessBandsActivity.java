package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wireless.adapter.l;
import gk.s7;
import java.util.ArrayList;
import java.util.List;
import x2.b;

public class WirelessBandsActivity extends BaseMvvmActivity<s7> {
    public static final String P = "iot_2g4_remind";
    public static final String Q = "guest_6g1_remind";
    public static final String S = "guest_6g2_remind";
    public static final String W = "main_5g2_remind";
    public static final String X = "bands_remind_tag";
    public static final String Y = "bands_tag";
    public static final String Z = "select_bands_tag";
    private l M;

    class a implements l.a {
        a() {
        }

        public void a() {
            WirelessBandsActivity.this.o2();
        }

        public void b() {
            WirelessBandsActivity.this.p2();
        }
    }

    private void l2(String str, List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String connectionTypeByString : list) {
            EnumConnectionType connectionTypeByString2 = EnumConnectionType.getConnectionTypeByString(connectionTypeByString);
            if (connectionTypeByString2 != null) {
                arrayList.add(connectionTypeByString2);
            }
        }
        for (String connectionTypeByString3 : list2) {
            EnumConnectionType connectionTypeByString4 = EnumConnectionType.getConnectionTypeByString(connectionTypeByString3);
            if (connectionTypeByString4 != null) {
                arrayList2.add(connectionTypeByString4);
            }
        }
        l lVar = new l(str, arrayList, arrayList2);
        this.M = lVar;
        lVar.n(new a());
        ((s7) this.J).f85223c.setAdapter(this.M);
        ((s7) this.J).f85224d.setText(P.equals(str) ? R.string.iot_network_bands_setting_tip : R.string.wireless_band_select_tip);
        boolean contains = arrayList.contains(EnumConnectionType.BAND5_2);
        if (contains || arrayList.contains(EnumConnectionType.BAND6_2)) {
            ((s7) this.J).f85225e.setText(getString(R.string.wireless_band_select_tip_2, new Object[]{getString(contains ? R.string.wireless_band_5_1 : R.string.wireless_band_6_1), getString(contains ? R.string.wireless_band_5_2 : R.string.wireless_band_6_2)}));
            ((s7) this.J).f85225e.setVisibility(0);
            return;
        }
        ((s7) this.J).f85225e.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void o2() {
        new b(this).d(false).r(R.string.common_ok, new l6()).m(R.string.wireless_band_select_empty_tip).O();
    }

    /* access modifiers changed from: private */
    public void p2() {
        new b(this).d(false).r(R.string.common_ok, new m6()).m(R.string.wireless_disallow_close_host_band_2_5).O();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ((s7) this.J).f85226f.f22378b.setTitle((int) R.string.common_band);
        Intent intent = getIntent();
        if (intent != null) {
            l2(intent.getStringExtra(X), intent.getStringArrayListExtra(Y), intent.getStringArrayListExtra(Z));
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public s7 t1(@Nullable Bundle bundle) {
        return s7.c(getLayoutInflater());
    }

    public void onBackPressed() {
        Intent intent = new Intent();
        List<EnumConnectionType> h10 = this.M.h();
        ArrayList arrayList = new ArrayList();
        for (EnumConnectionType connectionType : h10) {
            arrayList.add(connectionType.getConnectionType());
        }
        intent.putStringArrayListExtra(Z, new ArrayList(arrayList));
        setResult(-1, intent);
        finish();
    }
}
