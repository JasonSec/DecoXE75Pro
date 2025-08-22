package sj;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.onboarding.template.g;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.util.List;

public abstract class a<T extends PagerPageViewModel<R>, R extends ParcelableViewModel> extends FragmentStateAdapter {

    /* renamed from: l  reason: collision with root package name */
    private final SparseArray<Fragment> f87354l = new SparseArray<>();

    /* renamed from: m  reason: collision with root package name */
    private final FragmentManager f87355m;

    /* renamed from: n  reason: collision with root package name */
    private final c<T, R> f87356n;

    /* renamed from: o  reason: collision with root package name */
    private final List<T> f87357o;

    /* renamed from: p  reason: collision with root package name */
    private final g f87358p;

    public a(Fragment fragment, FragmentManager fragmentManager, c<T, R> cVar, g gVar) {
        super(fragment);
        this.f87355m = fragmentManager;
        this.f87356n = cVar;
        this.f87358p = gVar;
        this.f87357o = cVar.a(fragment.getContext());
    }

    @NonNull
    public Fragment g(int i10) {
        PagerPageViewModel pagerPageViewModel = (PagerPageViewModel) this.f87357o.get(i10);
        PagerPageFragment<R> d10 = this.f87356n.d(this.f87355m, pagerPageViewModel);
        d10.O(this.f87358p);
        d10.e0(pagerPageViewModel);
        this.f87354l.put(i10, d10);
        return d10;
    }

    public int getItemCount() {
        List<T> list = this.f87357o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Fragment y(int i10) {
        return this.f87354l.get(i10);
    }
}
