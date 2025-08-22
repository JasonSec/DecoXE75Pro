package com.tplink.tpm5.component.more.wan.adapter;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.tpm5.component.more.wan.view.CellularHomeFragment;
import com.tplink.tpm5.component.more.wan.view.IPv4ConnectionHomeFragment;
import com.tplink.tpm5.component.more.wan.view.IPv6ConnectionHomeFragment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class d extends FragmentStateAdapter {

    /* renamed from: l  reason: collision with root package name */
    protected final List<Long> f70342l;

    /* renamed from: m  reason: collision with root package name */
    protected final HashSet<Long> f70343m;

    /* renamed from: n  reason: collision with root package name */
    private String f70344n;

    public d(@NonNull Fragment fragment) {
        super(fragment);
        this.f70342l = new ArrayList();
        this.f70343m = new HashSet<>();
        this.f70344n = null;
    }

    public d(@NonNull Fragment fragment, String str) {
        super(fragment);
        this.f70342l = new ArrayList();
        this.f70343m = new HashSet<>();
        this.f70344n = str;
    }

    public boolean f(long j10) {
        return j10 > 0 && this.f70343m.contains(Long.valueOf(j10));
    }

    @NonNull
    public Fragment g(int i10) {
        Long l10 = this.f70342l.get(i10);
        this.f70343m.add(l10);
        Fragment iPv4ConnectionHomeFragment = l10.longValue() == 1 ? new IPv4ConnectionHomeFragment() : l10.longValue() == 2 ? new IPv6ConnectionHomeFragment() : null;
        if (iPv4ConnectionHomeFragment == null) {
            iPv4ConnectionHomeFragment = new IPv4ConnectionHomeFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putString(CellularHomeFragment.f70503p, this.f70344n);
        iPv4ConnectionHomeFragment.setArguments(bundle);
        return iPv4ConnectionHomeFragment;
    }

    public int getItemCount() {
        return this.f70342l.size();
    }

    public long getItemId(int i10) {
        return this.f70342l.get(i10).longValue();
    }

    public void y(List<Long> list) {
        if (list != null) {
            this.f70342l.clear();
            this.f70342l.addAll(list);
        }
        notifyDataSetChanged();
    }
}
