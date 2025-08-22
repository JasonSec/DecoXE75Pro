package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015B#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u001aB\u001b\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Lkotlin/d1;", "C", "", "position", "Landroidx/fragment/app/Fragment;", "g", "B", "getItemCount", "A", "", "l", "Ljava/util/List;", "fragmentList", "Landroidx/viewpager2/widget/ViewPager2;", "m", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/viewpager2/widget/ViewPager2;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Landroidx/viewpager2/widget/ViewPager2;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "(Landroidx/fragment/app/FragmentActivity;Landroidx/viewpager2/widget/ViewPager2;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public abstract class b extends FragmentStateAdapter {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final List<Fragment> f30289l = new ArrayList();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public ViewPager2 f30290m;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/adapter/b$a", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f30291a;

        a(b bVar) {
            this.f30291a = bVar;
        }

        /* access modifiers changed from: private */
        public static final void b(View view, b bVar) {
            f0.p(view, "$view");
            f0.p(bVar, "this$0");
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            ViewPager2 z10 = bVar.f30290m;
            f0.m(z10);
            if (z10.getHeight() != view.getMeasuredHeight()) {
                ViewPager2 z11 = bVar.f30290m;
                f0.m(z11);
                ViewGroup.LayoutParams layoutParams = z11.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = view.getMeasuredHeight();
                    ViewPager2 z12 = bVar.f30290m;
                    f0.m(z12);
                    z12.setLayoutParams(layoutParams);
                }
            }
        }

        public void onPageSelected(int i10) {
            Fragment fragment;
            View view;
            super.onPageSelected(i10);
            this.f30291a.A(i10);
            List y10 = this.f30291a.f30289l;
            if (i10 < y10.size() && y10.get(i10) != null && (fragment = (Fragment) this.f30291a.f30289l.get(i10)) != null && (view = fragment.getView()) != null) {
                view.post(new a(view, this.f30291a));
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull Fragment fragment, @Nullable ViewPager2 viewPager2) {
        super(fragment);
        f0.p(fragment, "fragment");
        this.f30290m = viewPager2;
        C();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull FragmentActivity fragmentActivity, @Nullable ViewPager2 viewPager2) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "activity");
        this.f30290m = viewPager2;
        C();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @Nullable ViewPager2 viewPager2) {
        super(fragmentManager, lifecycle);
        f0.p(fragmentManager, "fragmentManager");
        f0.p(lifecycle, "lifecycle");
        this.f30290m = viewPager2;
        C();
    }

    private final void C() {
        ViewPager2 viewPager2 = this.f30290m;
        if (viewPager2 != null) {
            f0.m(viewPager2);
            viewPager2.registerOnPageChangeCallback(new a(this));
        }
    }

    public void A(int i10) {
    }

    @NotNull
    public abstract Fragment B(int i10);

    @NotNull
    public Fragment g(int i10) {
        Fragment B = B(i10);
        this.f30289l.add(i10, B);
        return B;
    }

    public abstract int getItemCount();
}
