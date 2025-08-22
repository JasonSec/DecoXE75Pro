package com.tplink.apps.feature.security.homeshield.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.util.accessibility.g;
import java.lang.ref.WeakReference;

public class AutoSwitchViewPager2PageIndicator extends ViewPager2PageIndicator {
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public b f39298p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public long f39299q = -1;

    /* renamed from: r  reason: collision with root package name */
    private final ViewPager2.OnPageChangeCallback f39300r = new a();

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            if (AutoSwitchViewPager2PageIndicator.this.f39298p != null && AutoSwitchViewPager2PageIndicator.this.f39299q > 0) {
                AutoSwitchViewPager2PageIndicator autoSwitchViewPager2PageIndicator = AutoSwitchViewPager2PageIndicator.this;
                autoSwitchViewPager2PageIndicator.removeCallbacks(autoSwitchViewPager2PageIndicator.f39298p);
                AutoSwitchViewPager2PageIndicator autoSwitchViewPager2PageIndicator2 = AutoSwitchViewPager2PageIndicator.this;
                autoSwitchViewPager2PageIndicator2.postDelayed(autoSwitchViewPager2PageIndicator2.f39298p, AutoSwitchViewPager2PageIndicator.this.f39299q);
            }
        }
    }

    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<ViewPager2> f39302a;

        public b(ViewPager2 viewPager2) {
            this.f39302a = new WeakReference<>(viewPager2);
        }

        public void run() {
            RecyclerView.Adapter adapter;
            ViewPager2 viewPager2 = this.f39302a.get();
            if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null && adapter.getItemCount() > 1) {
                viewPager2.setCurrentItem((this.f39302a.get().getCurrentItem() + 1) % adapter.getItemCount(), true);
            }
        }
    }

    public AutoSwitchViewPager2PageIndicator(@NonNull Context context) {
        super(context);
    }

    public AutoSwitchViewPager2PageIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AutoSwitchViewPager2PageIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public AutoSwitchViewPager2PageIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(x xVar, Lifecycle.Event event) {
        if (Lifecycle.Event.ON_DESTROY.equals(event)) {
            removeCallbacks(this.f39298p);
        }
    }

    public void setViewPager(ViewPager2 viewPager2, long j10, long j11, x xVar) {
        setViewPager(viewPager2);
        if (viewPager2 != null && !g.q(getContext())) {
            this.f39298p = new b(viewPager2);
            this.f39299q = j11;
            viewPager2.unregisterOnPageChangeCallback(this.f39300r);
            viewPager2.registerOnPageChangeCallback(this.f39300r);
            xVar.getLifecycle().a(new f4(this));
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter != null && adapter.getItemCount() > 1) {
                postDelayed(this.f39298p, j10);
            }
        }
    }
}
