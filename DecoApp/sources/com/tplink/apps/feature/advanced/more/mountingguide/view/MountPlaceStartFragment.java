package com.tplink.apps.feature.advanced.more.mountingguide.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import k7.k;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountPlaceStartFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/k;", "Lkotlin/d1;", "u1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "s1", "l1", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "o", "Lkotlin/p;", "t1", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "<init>", "()V", "p", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class MountPlaceStartFragment extends Hilt_MountPlaceStartFragment<k> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f30125p = new a((u) null);
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f30126q = "_WHICH_PAGE_FROM";
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final String f30127r = "_FROM_ONBOARDING";
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f30128s = "_FROM_ADD_MESH";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f30129t = "_FROM_ADD_MESH_GUIDE";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f30130u = "_FROM_MORE_PAGE";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f30131v = "_FROM_BLUETOOTH_OB";
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final String f30132w = "_DEVICE_MOUNT_PLACE";
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final String f30133x = "_HAVE_BOTH_OUTDOOR_AND_POE";
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final String f30134y = "DEVICE_TYPE";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30135o = FragmentViewModelLazyKt.h(this, n0.d(MountGuideViewModel.class), new MountPlaceStartFragment$special$$inlined$activityViewModels$default$1(this), new MountPlaceStartFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new MountPlaceStartFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountPlaceStartFragment$a;", "", "", "DEVICE_MOUNT_PLACE", "Ljava/lang/String;", "DEVICE_TYPE", "FROM_ADD_MESH", "FROM_ADD_MESH_GUIDE", "FROM_BLUETOOTH_OB", "FROM_MORE_PAGE", "FROM_ONBOARDING", "HAVE_BOTH_OUTDOOR_AND_POE", "WHICH_PAGE_FROM", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final MountGuideViewModel t1() {
        return (MountGuideViewModel) this.f30135o.getValue();
    }

    private final void u1() {
        if (requireArguments().containsKey(f30134y)) {
            MountGuideViewModel t12 = t1();
            String string = requireArguments().getString(f30134y);
            if (string == null) {
                string = "OUTDOOR";
            }
            t12.s(string);
        }
        if (requireArguments().containsKey(f30133x)) {
            t1().r(requireArguments().getBoolean(f30133x, false));
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        u1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: s1 */
    public k q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k c10 = k.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
