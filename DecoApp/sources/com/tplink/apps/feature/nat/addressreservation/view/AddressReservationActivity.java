package com.tplink.apps.feature.nat.addressreservation.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.g0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0019\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/AddressReservationActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/a;", "Lkotlin/d1;", "n2", "r2", "", "result", "q2", "(Ljava/lang/Integer;)V", "Landroid/os/Bundle;", "savedInstanceState", "m2", "e2", "Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "S", "Lkotlin/p;", "p2", "()Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "viewModel", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class AddressReservationActivity extends Hilt_AddressReservationActivity<y7.a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(AddressReservationViewModel.class), new AddressReservationActivity$special$$inlined$viewModels$default$2(this), new AddressReservationActivity$special$$inlined$viewModels$default$1(this), new AddressReservationActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f32362a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum[] r0 = com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum r1 = com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum r1 = com.tplink.apps.feature.nat.addressreservation.bean.RequestResultEnum.CONFLICT_LAN_IP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f32362a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.view.AddressReservationActivity.a.<clinit>():void");
        }
    }

    private final void n2() {
        p2().T().j(this, new a(new AddressReservationActivity$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void o2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final AddressReservationViewModel p2() {
        return (AddressReservationViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void q2(Integer num) {
        RequestResultEnum requestResultEnum;
        TPSnackBar.Companion companion;
        FragmentContainerView b10;
        String string;
        l lVar;
        RequestResultEnum[] values = RequestResultEnum.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                requestResultEnum = null;
                break;
            }
            requestResultEnum = values[i10];
            if (num != null && requestResultEnum.getErrorCode() == num.intValue()) {
                break;
            }
            i10++;
        }
        int i11 = requestResultEnum == null ? -1 : a.f32362a[requestResultEnum.ordinal()];
        if (i11 != -1) {
            if (i11 == 1) {
                p2().I(p2().O().f());
                b.f46261a.d();
                companion = TPSnackBar.f46707y;
                b10 = ((y7.a) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                string = getString(c.k.common_succeeded);
                f0.o(string, "getString(com.tplink.app….string.common_succeeded)");
                lVar = AddressReservationActivity$handleShowResult$2.f32363a;
            } else if (i11 != 2) {
                b.f46261a.d();
                companion = TPSnackBar.f46707y;
                b10 = ((y7.a) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                string = getString(c.k.common_failed);
                f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
                lVar = AddressReservationActivity$handleShowResult$4.f32365a;
            } else {
                b.f46261a.d();
                companion = TPSnackBar.f46707y;
                b10 = ((y7.a) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                string = getString(c.e.mp_wl_address_address_reservation_conflict_with_lan_ip_tip);
                f0.o(string, "getString(R.string.mp_wl…conflict_with_lan_ip_tip)");
                lVar = AddressReservationActivity$handleShowResult$3.f32364a;
            }
            companion.b(b10, string, lVar);
            return;
        }
        b.f46261a.z(this, (Integer) null, (CharSequence) null, Integer.valueOf(b.m.tpds_ic_toast_loading));
    }

    private final void r2() {
        g0 M;
        Fragment r02 = B0().r0(c.b.fragment_page);
        NavHostFragment navHostFragment = r02 instanceof NavHostFragment ? (NavHostFragment) r02 : null;
        NavController g02 = navHostFragment != null ? navHostFragment.g0() : null;
        NavGraph b10 = (g02 == null || (M = g02.M()) == null) ? null : M.b(c.d.mp_wl_nav_address_reservation);
        if (b10 != null) {
            b10.u0(c.b.mpWlAddressReservationFragment);
            g02.N0(b10, (Bundle) null);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        r2();
        n2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m2 */
    public y7.a t1(@Nullable Bundle bundle) {
        y7.a c10 = y7.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
