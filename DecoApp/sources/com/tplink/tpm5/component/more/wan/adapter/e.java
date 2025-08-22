package com.tplink.tpm5.component.more.wan.adapter;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment;
import com.tplink.tpm5.component.more.wan.view.IPv6ConnectionDetailFragment;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionSettingActivity;

public class e extends d {
    public e(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    public Fragment g(int i10) {
        Long l10 = this.f70342l.get(i10);
        this.f70343m.add(l10);
        Fragment iPv4ConnectionDetailFragment = l10.longValue() == 1 ? new IPv4ConnectionDetailFragment() : l10.longValue() == 2 ? new IPv6ConnectionDetailFragment() : null;
        if (iPv4ConnectionDetailFragment == null) {
            iPv4ConnectionDetailFragment = new IPv4ConnectionDetailFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(InternetConnectionSettingActivity.Q, true);
        iPv4ConnectionDetailFragment.setArguments(bundle);
        return iPv4ConnectionDetailFragment;
    }
}
