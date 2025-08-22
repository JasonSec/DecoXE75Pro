package com.tplink.tpm5.component.onboarding.template.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.onboarding.template.g;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import t1.c;

public abstract class PagerPageFragment<T extends ParcelableViewModel> extends BaseFragment implements a<T> {

    /* renamed from: l  reason: collision with root package name */
    protected com.tplink.tpm5.component.onboarding.template.a<T> f75313l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    protected PagerPageViewModel<T> f75314m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    protected g f75315n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f75316o = false;

    class a extends com.tplink.tpm5.component.quicksetup.view.common.b {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Map.Entry f75317d;

        a(Map.Entry entry) {
            this.f75317d = entry;
        }

        public void a(View view) {
            PagerPageFragment.this.s1((PageNavigationAction) this.f75317d.getValue(), view);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f75319a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction[] r0 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f75319a = r0
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.NAVIGATE_FORWARD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f75319a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.NAVIGATE_BACKWARD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f75319a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.NAVIGATE_JUMP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f75319a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.NAVIGATE_MODAL_PAGE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f75319a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.FINISH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f75319a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction r1 = com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction.EXIT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment.b.<clinit>():void");
        }
    }

    @Nullable
    public static <T extends ParcelableViewModel> PagerPageFragment<T> r1(FragmentManager fragmentManager, @NonNull PagerPageViewModel<T> pagerPageViewModel) {
        if (pagerPageViewModel.h() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", pagerPageViewModel);
        Fragment a10 = fragmentManager.G0().a(fragmentManager.getClass().getClassLoader(), pagerPageViewModel.h());
        a10.setArguments(bundle);
        return (PagerPageFragment) a10;
    }

    /* access modifiers changed from: private */
    public void s1(PageNavigationAction pageNavigationAction, View view) {
        if (pageNavigationAction != null && pageNavigationAction.getAction() != null) {
            switch (b.f75319a[pageNavigationAction.getAction().ordinal()]) {
                case 1:
                    g gVar = this.f75315n;
                    if (gVar != null) {
                        gVar.f();
                        return;
                    }
                    return;
                case 2:
                    g gVar2 = this.f75315n;
                    if (gVar2 != null) {
                        gVar2.i();
                        return;
                    }
                    return;
                case 3:
                    if (this.f75315n != null) {
                        this.f75315n.U((PageNavigationData) pageNavigationAction.getData());
                        return;
                    }
                    return;
                case 4:
                    if (this.f75315n != null) {
                        this.f75315n.k((String) pageNavigationAction.getData());
                        return;
                    }
                    return;
                case 5:
                    g gVar3 = this.f75315n;
                    if (gVar3 != null) {
                        gVar3.j(view);
                        return;
                    }
                    return;
                case 6:
                    g gVar4 = this.f75315n;
                    if (gVar4 != null) {
                        gVar4.p();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private void t1(View view, @NonNull PagerPageViewModel<T> pagerPageViewModel) {
        if (pagerPageViewModel.j() != null) {
            for (Map.Entry next : pagerPageViewModel.j().entrySet()) {
                View findViewById = view.findViewById(((Integer) next.getKey()).intValue());
                if (findViewById != null && !findViewById.hasOnClickListeners()) {
                    if (PageAction.NAVIGATE_BACKWARD == ((PageNavigationAction) next.getValue()).getAction()) {
                        this.f75316o = true;
                    }
                    findViewById.setOnClickListener(new a(next));
                }
            }
        }
    }

    public void O(@Nullable g gVar) {
        this.f75315n = gVar;
    }

    public void a(int i10) {
        com.tplink.tpm5.component.onboarding.template.a<T> aVar = this.f75313l;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void e0(PagerPageViewModel<T> pagerPageViewModel) {
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
    }

    public boolean m() {
        g gVar;
        if (this.f75314m == null) {
            return super.m();
        }
        if (!this.f75316o || (gVar = this.f75315n) == null) {
            return super.m();
        }
        gVar.i();
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        PagerPageViewModel<T> q12 = q1(getArguments());
        this.f75314m = q12;
        return q12 == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : layoutInflater.inflate(q12.a().intValue(), viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PagerPageViewModel<T> pagerPageViewModel = this.f75314m;
        if (pagerPageViewModel != null) {
            T e10 = pagerPageViewModel.e();
            if (this.f75313l == null) {
                this.f75313l = p1(view);
                t1(view, this.f75314m);
                this.f75313l.b(e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract com.tplink.tpm5.component.onboarding.template.a<T> p1(View view);

    /* access modifiers changed from: protected */
    public c q0(@NotNull @NonNull LayoutInflater layoutInflater, @org.jetbrains.annotations.Nullable @Nullable ViewGroup viewGroup, @org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract PagerPageViewModel<T> q1(Bundle bundle);
}
