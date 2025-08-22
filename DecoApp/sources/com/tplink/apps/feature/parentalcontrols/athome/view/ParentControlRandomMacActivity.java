package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import dagger.hilt.android.AndroidEntryPoint;
import g8.h;
import org.jetbrains.annotations.NotNull;

@AndroidEntryPoint
public class ParentControlRandomMacActivity extends b0<h> {

    class a extends FragmentStateAdapter {
        a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return ParentControlRandomMacGuideDetailFragment.R1(i10 != 1 ? "Android" : "iOS");
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void m2() {
        n2();
        T t10 = this.J;
        new d(((h) t10).f47289b, ((h) t10).f47290c, new s0()).a();
    }

    private void n2() {
        ((h) this.J).f47290c.setAdapter(new a(this));
        ((h) this.J).f47290c.setCurrentItem(0, true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o2(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? c.h.parent_controls_random_mac_android : c.h.parent_controls_random_mac_ios);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public h t1(@Nullable Bundle bundle) {
        return h.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
    }
}
