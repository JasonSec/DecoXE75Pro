package com.tplink.apps.feature.subscription.view;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.f;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import r9.b;
import td.a;

@AndroidEntryPoint
public class PromotionCodeActivity extends m0<b> {
    private Fragment S;

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(Fragment fragment, Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                fragment = BillingResultFragment.Y1(false, false);
            }
            n2(fragment);
        }
    }

    private void n2(Fragment fragment) {
        if (fragment != null) {
            Fragment fragment2 = this.S;
            if (fragment2 == null || !fragment2.getClass().equals(fragment.getClass())) {
                a.e("hahahahaha", "switchFragment: " + fragment.getClass().getSimpleName());
                f0 u10 = B0().u();
                Fragment fragment3 = this.S;
                if (fragment3 != null) {
                    u10.y(fragment3);
                }
                String canonicalName = fragment.getClass().getCanonicalName();
                if (fragment.isAdded()) {
                    u10.T(fragment);
                } else {
                    u10.g(c.d.billing_fragment_container_fl, fragment, canonicalName);
                }
                this.S = fragment;
                u10.q();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ((b) this.J).f51842c.f22378b.setTitle(c.g.account_promotion_code);
        PromotionCodeFragment promotionCodeFragment = new PromotionCodeFragment();
        n2(promotionCodeFragment);
        ((BillingViewModel) new w0(this).a(BillingViewModel.class)).j0().j(this, new p0(this, promotionCodeFragment));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public b t1(@Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }

    public void onBackPressed() {
        if (!f.c(this)) {
            super.onBackPressed();
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }
}
