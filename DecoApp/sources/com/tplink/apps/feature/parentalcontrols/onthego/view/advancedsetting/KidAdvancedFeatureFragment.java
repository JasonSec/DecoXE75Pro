package com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import i8.f;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class KidAdvancedFeatureFragment extends BaseMvvmFragment<f> {

    /* renamed from: j  reason: collision with root package name */
    private q f37641j;

    /* renamed from: k  reason: collision with root package name */
    private c f37642k;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return KidAdvancedFeatureCardFragment.r1(i10 != 1 ? KidAdvancedFeatureCardFragment.f37637k : KidAdvancedFeatureCardFragment.f37638l);
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void r1() {
        ((f) this.f28066b).f48022c.f22382d.setTitle(c.f.kid_shield_advanced_feature);
        ((f) this.f28066b).f48022c.f22382d.setNavigationIcon(c.f.mp_svg_nav_cross);
        ((f) this.f28066b).f48022c.f22382d.setNavigationOnClickListener(new b(this));
        ((f) this.f28066b).f48023d.setAdapter(new a(this));
        T t10 = this.f28066b;
        ((f) t10).f48024e.setViewPager(((f) t10).f48023d);
        ((f) this.f28066b).f48021b.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        if (this.f37642k == null) {
            this.f37642k = new sb.c();
        }
        if (!this.f37642k.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/KidAdvancedFeatureFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        if (this.f37642k == null) {
            this.f37642k = new sb.c();
        }
        if (!this.f37642k.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/KidAdvancedFeatureFragment", "lambda$initView$1", new Object[]{view}))) {
            q qVar = this.f37641j;
            if (qVar != null) {
                qVar.d0(ManageAppGuideFragment.f37645q);
            }
            X0("CategoryKSPManagement", KidShieldAnalysis.ACTION_KSP_INSTALL_FREE);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        r1();
    }

    public boolean m() {
        requireActivity().onBackPressed();
        return true;
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof q) {
            this.f37641j = (q) context;
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: q1 */
    public f q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return f.d(layoutInflater, viewGroup, false);
    }
}
