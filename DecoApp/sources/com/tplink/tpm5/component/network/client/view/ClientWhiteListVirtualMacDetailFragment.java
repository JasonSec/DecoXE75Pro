package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.tpm5.R;
import gk.w8;
import java.util.Objects;

public class ClientWhiteListVirtualMacDetailFragment extends BaseMvvmFragment<w8> {

    /* renamed from: k  reason: collision with root package name */
    public static final String f72657k = "model_type";

    /* renamed from: l  reason: collision with root package name */
    public static final String f72658l = "Android";

    /* renamed from: m  reason: collision with root package name */
    public static final String f72659m = "iOS";

    /* renamed from: j  reason: collision with root package name */
    private String f72660j = "Android";

    private void p1() {
        if (getArguments() != null && getArguments().containsKey("model_type")) {
            this.f72660j = getArguments().getString("model_type");
        }
    }

    private void q1() {
        if (Objects.equals(this.f72660j, "iOS")) {
            ((w8) this.f28066b).f86123g.setText(R.string.how_to_turn_off_virtual_mac_tip_ios);
            ((w8) this.f28066b).f86124h.setImageResource(R.mipmap.ill_ios_wifi_connect);
            ((w8) this.f28066b).f86118b.setImageResource(R.mipmap.ill_ios_turn_off_virtual_mac);
            ((w8) this.f28066b).f86122f.setVisibility(8);
            ((w8) this.f28066b).f86119c.setVisibility(8);
            return;
        }
        ((w8) this.f28066b).f86123g.setText(R.string.how_to_turn_off_virtual_mac_tip_android);
        ((w8) this.f28066b).f86124h.setImageResource(R.mipmap.ill_android_wifi_connect);
        ((w8) this.f28066b).f86122f.setVisibility(0);
        ((w8) this.f28066b).f86119c.setVisibility(0);
        ((w8) this.f28066b).f86118b.setImageResource(R.mipmap.ill_android_advanced);
        ((w8) this.f28066b).f86119c.setImageResource(R.mipmap.ill_android_mac_address);
    }

    public static ClientWhiteListVirtualMacDetailFragment r1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("model_type", str);
        ClientWhiteListVirtualMacDetailFragment clientWhiteListVirtualMacDetailFragment = new ClientWhiteListVirtualMacDetailFragment();
        clientWhiteListVirtualMacDetailFragment.setArguments(bundle);
        return clientWhiteListVirtualMacDetailFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
        q1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o1 */
    public w8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return w8.d(layoutInflater, viewGroup, false);
    }
}
