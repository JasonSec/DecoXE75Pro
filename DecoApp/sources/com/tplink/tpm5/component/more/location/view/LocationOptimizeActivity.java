package com.tplink.tpm5.component.more.location.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.location.viewmodel.e;
import gk.y3;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class LocationOptimizeActivity extends BaseActivity<y3> {
    private y3 Q;
    private e S;
    private c W;

    class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f63718a;

        a(Runnable runnable) {
            this.f63718a = runnable;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            LocationOptimizeActivity.this.M.removeCallbacks(this.f63718a);
            LocationOptimizeActivity.this.M.postDelayed(this.f63718a, CoroutineLiveDataKt.f11872a);
        }
    }

    private void A2() {
        new TestSignalStrengthFragment().show(B0(), TestSignalStrengthFragment.class.getName());
    }

    private void u2() {
        View.OnClickListener onClickListener;
        View view;
        l2(R.string.advanced_location_optimize_title);
        if (this.S.q()) {
            if (this.S.p()) {
                this.Q.f86572d.getRoot().setVisibility(0);
                this.Q.f86572d.f81672b.setText(getString(R.string.manager_permission_note_tip));
            }
            this.S.j(Long.valueOf(System.currentTimeMillis()));
            this.Q.f86574f.setText(R.string.placement_test_signal_strength);
            this.Q.f86573e.setVisibility(0);
            this.Q.f86574f.setOnClickListener(new a(this));
            view = this.Q.f86573e;
            onClickListener = new b(this);
        } else {
            this.Q.f86574f.setText(R.string.common_ok);
            this.Q.f86573e.setVisibility(8);
            view = this.Q.f86574f;
            onClickListener = new c(this);
        }
        view.setOnClickListener(onClickListener);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.drawable.svg_location_optimize_first));
        arrayList.add(Integer.valueOf(R.drawable.svg_location_optimize_second));
        arrayList.add(Integer.valueOf(R.drawable.svg_location_optimize_third));
        d dVar = new d(this, arrayList);
        this.Q.f86575g.setText(this.S.o() ? R.string.location_optimize_note : R.string.location_optimize_note_lte);
        this.Q.f86571c.setAdapter(new com.tplink.tpm5.component.more.location.adapter.a(arrayList));
        y3 y3Var = this.Q;
        y3Var.f86570b.setViewPager(y3Var.f86571c);
        this.Q.f86571c.registerOnPageChangeCallback(new a(dVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/location/view/LocationOptimizeActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                A2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/location/view/LocationOptimizeActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                z2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/location/view/LocationOptimizeActivity", "lambda$initView$2", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(List list) {
        this.Q.f86571c.setCurrentItem(this.Q.f86571c.getCurrentItem() == list.size() + -1 ? 0 : this.Q.f86571c.getCurrentItem() + 1);
    }

    private void z2() {
        new SavedLocationsFragment().show(B0(), SavedLocationsFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e.class);
        u2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: t2 */
    public y3 t1(@Nullable Bundle bundle) {
        y3 c10 = y3.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
