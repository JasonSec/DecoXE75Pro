package com.tplink.tpm5.component.more.wan.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.component.more.wan.view.IPv4ConnectionDetailFragment;
import com.tplink.tpm5.component.more.wan.view.IPv6ConnectionDetailFragment;

public class c extends d {
    public c(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    public Fragment g(int i10) {
        Long l10 = this.f70342l.get(i10);
        this.f70343m.add(l10);
        Fragment iPv4ConnectionDetailFragment = l10.longValue() == 1 ? new IPv4ConnectionDetailFragment() : l10.longValue() == 2 ? new IPv6ConnectionDetailFragment() : null;
        return iPv4ConnectionDetailFragment == null ? new IPv4ConnectionDetailFragment() : iPv4ConnectionDetailFragment;
    }

    public void z(int i10) {
        notifyItemChanged(i10);
    }
}
