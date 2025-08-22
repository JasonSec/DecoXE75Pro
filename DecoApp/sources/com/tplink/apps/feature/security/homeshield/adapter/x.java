package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;

public abstract class x extends FragmentStateAdapter {
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public List<Fragment> f39221l = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public ViewPager2 f39222m;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(View view) {
            ViewGroup.LayoutParams layoutParams;
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (x.this.f39222m.getHeight() != view.getMeasuredHeight() && (layoutParams = x.this.f39222m.getLayoutParams()) != null) {
                layoutParams.height = view.getMeasuredHeight();
                x.this.f39222m.setLayoutParams(layoutParams);
            }
        }

        public void onPageSelected(int i10) {
            View view;
            super.onPageSelected(i10);
            List y10 = x.this.f39221l;
            if (i10 < y10.size() && y10.get(i10) != null && (view = ((Fragment) x.this.f39221l.get(i10)).getView()) != null) {
                view.post(new w(this, view));
            }
        }
    }

    public x(@NonNull Fragment fragment, ViewPager2 viewPager2) {
        super(fragment);
        this.f39222m = viewPager2;
        B();
    }

    public x(@NonNull FragmentActivity fragmentActivity, ViewPager2 viewPager2) {
        super(fragmentActivity);
        this.f39222m = viewPager2;
        B();
    }

    public x(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle, ViewPager2 viewPager2) {
        super(fragmentManager, lifecycle);
        this.f39222m = viewPager2;
        B();
    }

    private void B() {
        this.f39222m.registerOnPageChangeCallback(new a());
    }

    public abstract Fragment A(int i10);

    @NonNull
    public Fragment g(int i10) {
        Fragment A = A(i10);
        this.f39221l.add(i10, A);
        return A;
    }

    public abstract int getItemCount();
}
