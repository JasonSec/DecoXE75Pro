package com.tplink.apps.feature.nat.addressreservation.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.d;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.z;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/CustomMACAddressSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/z;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "Lkotlin/d1;", "I3", "C3", "", "errorRes", "H3", "(Ljava/lang/Integer;)V", "G3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "x", "Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "x2", "Lkotlin/p;", "F3", "()Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "viewModel", "<init>", "()V", "y2", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class CustomMACAddressSheet extends Hilt_CustomMACAddressSheet<z> implements TPModalBottomSheet.b, TPModalBottomSheet.c {
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f32377y2 = new a((u) null);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32378x2 = FragmentViewModelLazyKt.h(this, n0.d(AddressReservationViewModel.class), new CustomMACAddressSheet$special$$inlined$activityViewModels$default$1(this), new CustomMACAddressSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new CustomMACAddressSheet$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/CustomMACAddressSheet$a;", "", "Lcom/tplink/apps/feature/nat/addressreservation/view/CustomMACAddressSheet;", "a", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final CustomMACAddressSheet a() {
            return new CustomMACAddressSheet();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/CustomMACAddressSheet$b", "Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.apps.extensions.inputmethod.b {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ CustomMACAddressSheet f32379k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(EditText editText, CustomMACAddressSheet customMACAddressSheet) {
            super(editText);
            this.f32379k = customMACAddressSheet;
            f0.o(editText, "it");
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            super.afterTextChanged(editable);
            this.f32379k.F3().E(editable);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/CustomMACAddressSheet$c", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CustomMACAddressSheet f32380a;

        c(CustomMACAddressSheet customMACAddressSheet) {
            this.f32380a = customMACAddressSheet;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32380a.F3().F(editable);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void C3() {
        F3().K().j(this, new o(new CustomMACAddressSheet$doSubscribeViewModel$1(this)));
        F3().L().j(this, new p(new CustomMACAddressSheet$doSubscribeViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void D3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final AddressReservationViewModel F3() {
        return (AddressReservationViewModel) this.f32378x2.getValue();
    }

    /* access modifiers changed from: private */
    public final void G3(Integer num) {
        String str;
        TPTextField tPTextField = ((z) Y2()).f35493d;
        int i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
        if (num != null && num.intValue() == i10) {
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            str = d.c(requireContext, ((z) Y2()).f35493d.getText());
        } else {
            str = (num != null && num.intValue() == c.e.mp_wl_address_reservation_lease_time_error_notice) ? getString(num.intValue(), F3().M().f(), F3().M().e()) : num == null ? null : getString(num.intValue());
        }
        tPTextField.setError((CharSequence) str);
        h2(Boolean.valueOf(F3().c0(((z) Y2()).f35494e.getError(), ((z) Y2()).f35493d.getError(), ((z) Y2()).f35493d.getText(), ((z) Y2()).f35494e.getText())));
    }

    /* access modifiers changed from: private */
    public final void H3(Integer num) {
        String str;
        TPTextField tPTextField = ((z) Y2()).f35494e;
        int i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
        if (num != null && num.intValue() == i10) {
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            str = d.d(requireContext, ((z) Y2()).f35494e.getText());
        } else {
            str = num == null ? null : getString(num.intValue());
        }
        tPTextField.setError((CharSequence) str);
        h2(Boolean.valueOf(F3().c0(((z) Y2()).f35494e.getError(), ((z) Y2()).f35493d.getError(), ((z) Y2()).f35493d.getText(), ((z) Y2()).f35494e.getText())));
    }

    private final void I3() {
        EditText editText = ((z) Y2()).f35494e.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new b(editText, this));
        }
        ((z) Y2()).f35493d.addTextChangedListener(new c(this));
        ((z) Y2()).f35491b.setText(getString(c.e.mp_wl_address_reservation_ip_address_notice, F3().M().f(), F3().M().e()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B3 */
    public z G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        z a10 = z.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_custom_mac_address));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.e.mp_wl_address_reservation_custom_mac_address));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_add));
        b2(this);
        V1(this);
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        TPTopBar W0 = W0();
        if (W0 != null) {
            W0.setEndOptionLoadingIndicatorVisible(true);
        }
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        com.tplink.apps.extensions.inputmethod.a.a(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        AddressReservationViewModel F3 = F3();
        String text = ((z) Y2()).f35493d.getText();
        String upperCase = ((z) Y2()).f35494e.getText().toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        F3.A(CollectionsKt__CollectionsKt.s(new s5.c(text, upperCase, (String) null, (String) null, (Boolean) null, 28, (u) null)));
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        I3();
        C3();
    }

    public void x(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        dismiss();
    }
}
