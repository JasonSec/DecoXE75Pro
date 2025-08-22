package com.tplink.apps.feature.subscription.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import r9.e;

public class BillingResultIntroduceFragment extends BaseMvvmFragment<e> {

    /* renamed from: j  reason: collision with root package name */
    private static final String f43039j = "img";

    /* renamed from: k  reason: collision with root package name */
    private static final String f43040k = "title";

    /* renamed from: l  reason: collision with root package name */
    private static final String f43041l = "content";

    private void p1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((e) this.f28066b).f51872c.setImageResource(arguments.getInt(f43039j));
            ((e) this.f28066b).f51873d.setText(arguments.getInt("title"));
            ((e) this.f28066b).f51871b.setText(arguments.getInt(f43041l));
        }
    }

    public static BillingResultIntroduceFragment q1(int i10, int i11, int i12) {
        BillingResultIntroduceFragment billingResultIntroduceFragment = new BillingResultIntroduceFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f43039j, i10);
        bundle.putInt("title", i11);
        bundle.putInt(f43041l, i12);
        billingResultIntroduceFragment.setArguments(bundle);
        return billingResultIntroduceFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public e q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return e.d(layoutInflater, viewGroup, false);
    }
}
