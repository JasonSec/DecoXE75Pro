package com.tplink.tpm5.component.quicksetup.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

public class i0 extends FragmentStateAdapter {

    /* renamed from: l  reason: collision with root package name */
    private List<Fragment> f76370l;

    public i0(@NonNull Fragment fragment, List<Fragment> list) {
        super(fragment);
        this.f76370l = list;
    }

    @NonNull
    public Fragment g(int i10) {
        return this.f76370l.get(i10);
    }

    public int getItemCount() {
        return this.f76370l.size();
    }
}
