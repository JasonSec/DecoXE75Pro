package d7;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import java.util.List;

public abstract class a<T extends PagerPageViewModel<R>, R extends ParcelableViewModel> extends FragmentStateAdapter {

    /* renamed from: l  reason: collision with root package name */
    private final SparseArray<Fragment> f33075l = new SparseArray<>();

    /* renamed from: m  reason: collision with root package name */
    private final FragmentManager f33076m;

    /* renamed from: n  reason: collision with root package name */
    private final d<T, R> f33077n;

    /* renamed from: o  reason: collision with root package name */
    private final List<T> f33078o;

    /* renamed from: p  reason: collision with root package name */
    private final h f33079p;

    public a(Fragment fragment, FragmentManager fragmentManager, d<T, R> dVar, h hVar) {
        super(fragment);
        this.f33076m = fragmentManager;
        this.f33077n = dVar;
        this.f33079p = hVar;
        this.f33078o = dVar.a(fragment.getContext());
    }

    @NonNull
    public Fragment g(int i10) {
        PagerPageViewModel pagerPageViewModel = (PagerPageViewModel) this.f33078o.get(i10);
        PagerPageFragment<R> e10 = this.f33077n.e(this.f33076m, pagerPageViewModel);
        e10.Y(this.f33079p);
        e10.D(pagerPageViewModel);
        this.f33075l.put(i10, e10);
        return e10;
    }

    public int getItemCount() {
        List<T> list = this.f33078o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Fragment y(int i10) {
        return this.f33075l.get(i10);
    }
}
