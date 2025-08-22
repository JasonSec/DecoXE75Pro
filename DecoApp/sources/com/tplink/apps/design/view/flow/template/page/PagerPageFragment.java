package com.tplink.apps.design.view.flow.template.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.template.b;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public abstract class PagerPageFragment<T extends ParcelableViewModel> extends BaseMvvmFragment implements a<T> {

    /* renamed from: j  reason: collision with root package name */
    protected b<T> f29657j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    protected PagerPageViewModel<T> f29658k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    protected h f29659l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f29660m = false;

    /* renamed from: n  reason: collision with root package name */
    private c f29661n;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f29662a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction[] r0 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f29662a = r0
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.NAVIGATE_FORWARD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f29662a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.NAVIGATE_BACKWARD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f29662a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.NAVIGATE_JUMP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f29662a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.NAVIGATE_MODAL_PAGE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f29662a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.FINISH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f29662a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.design.view.flow.template.navigation.action.PageAction r1 = com.tplink.apps.design.view.flow.template.navigation.action.PageAction.EXIT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.design.view.flow.template.page.PagerPageFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(Map.Entry entry, View view, View view2) {
        if (this.f29661n == null) {
            this.f29661n = new c();
        }
        if (!this.f29661n.b(d.b("com/tplink/apps/design/view/flow/template/page/PagerPageFragment", "lambda$setupPageNavigation$0", new Object[]{view2}))) {
            t1((PageNavigationAction) entry.getValue(), view);
        }
    }

    public static <T extends ParcelableViewModel> PagerPageFragment<T> s1(FragmentManager fragmentManager, PagerPageViewModel<T> pagerPageViewModel) {
        if (pagerPageViewModel.h() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", pagerPageViewModel);
        Fragment a10 = fragmentManager.G0().a(fragmentManager.getClass().getClassLoader(), pagerPageViewModel.h());
        a10.setArguments(bundle);
        return (PagerPageFragment) a10;
    }

    private void t1(PageNavigationAction pageNavigationAction, View view) {
        if (pageNavigationAction != null && pageNavigationAction.getAction() != null) {
            switch (a.f29662a[pageNavigationAction.getAction().ordinal()]) {
                case 1:
                    h hVar = this.f29659l;
                    if (hVar != null) {
                        hVar.f();
                        return;
                    }
                    return;
                case 2:
                    h hVar2 = this.f29659l;
                    if (hVar2 != null) {
                        hVar2.i();
                        return;
                    }
                    return;
                case 3:
                    if (this.f29659l != null) {
                        this.f29659l.A((PageNavigationData) pageNavigationAction.getData());
                        return;
                    }
                    return;
                case 4:
                    if (this.f29659l != null) {
                        this.f29659l.k((String) pageNavigationAction.getData());
                        return;
                    }
                    return;
                case 5:
                    h hVar3 = this.f29659l;
                    if (hVar3 != null) {
                        hVar3.j(view);
                        return;
                    }
                    return;
                case 6:
                    h hVar4 = this.f29659l;
                    if (hVar4 != null) {
                        hVar4.p();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private void u1(View view, PagerPageViewModel<T> pagerPageViewModel) {
        if (pagerPageViewModel.j() != null) {
            for (Map.Entry next : pagerPageViewModel.j().entrySet()) {
                View findViewById = view.findViewById(((Integer) next.getKey()).intValue());
                if (findViewById != null && !findViewById.hasOnClickListeners()) {
                    if (PageAction.NAVIGATE_BACKWARD == ((PageNavigationAction) next.getValue()).getAction()) {
                        this.f29660m = true;
                    }
                    findViewById.setOnClickListener(new b(this, next, findViewById));
                }
            }
        }
    }

    public void D(PagerPageViewModel<T> pagerPageViewModel) {
    }

    public void Y(@Nullable h hVar) {
        this.f29659l = hVar;
    }

    public void a(int i10) {
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
    }

    public boolean m() {
        h hVar;
        if (this.f29658k == null) {
            return super.m();
        }
        if (!this.f29660m || (hVar = this.f29659l) == null) {
            return super.m();
        }
        hVar.i();
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        PagerPageViewModel<T> q12 = q1(getArguments());
        this.f29658k = q12;
        return q12 == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : layoutInflater.inflate(q12.a().intValue(), viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PagerPageViewModel<T> pagerPageViewModel = this.f29658k;
        if (pagerPageViewModel != null) {
            T e10 = pagerPageViewModel.e();
            if (this.f29657j == null) {
                b<T> p12 = p1(view);
                this.f29657j = p12;
                p12.c(e10);
                u1(view, this.f29658k);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract b<T> p1(View view);

    /* access modifiers changed from: protected */
    public t1.c q0(@NotNull @NonNull LayoutInflater layoutInflater, @org.jetbrains.annotations.Nullable @Nullable ViewGroup viewGroup, @org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract PagerPageViewModel<T> q1(Bundle bundle);
}
