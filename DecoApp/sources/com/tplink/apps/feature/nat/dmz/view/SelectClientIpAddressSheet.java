package com.tplink.apps.feature.nat.dmz.view;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.content.res.h;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import y7.i0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u000212B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u001a\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u000e\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0012J\u0010\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/i0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "Lkotlin/d1;", "Q3", "W3", "R3", "V3", "P3", "I3", "H3", "", "G3", "X3", "Z3", "N3", "", "L3", "M3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "F3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "x", "string", "Landroid/text/SpannableString;", "K3", "Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$b;", "listener", "a4", "Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "x2", "Lkotlin/p;", "O3", "()Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "viewModel", "y2", "Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$b;", "<init>", "()V", "O2", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class SelectClientIpAddressSheet extends Hilt_SelectClientIpAddressSheet<i0> implements TPModalBottomSheet.b, TPModalBottomSheet.c {
    @NotNull
    public static final String E3 = "extra_internal_ip";
    private static sb.c M3 = null;
    @NotNull
    public static final a O2 = new a((u) null);
    @NotNull
    public static final String V2 = "extra_is_client";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final String f32505w3 = "extra_is_changed";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32506x2 = FragmentViewModelLazyKt.h(this, n0.d(DmzSettingViewModel.class), new SelectClientIpAddressSheet$special$$inlined$activityViewModels$default$1(this), new SelectClientIpAddressSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new SelectClientIpAddressSheet$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private b f32507y2;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\t\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$a;", "", "", "isClient", "isChanged", "", "internalIp", "Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet;", "a", "EXTRA_INTERNAL_IP", "Ljava/lang/String;", "EXTRA_IS_CHANGED", "EXTRA_IS_CLIENT", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SelectClientIpAddressSheet a(boolean z10, boolean z11, @Nullable String str) {
            SelectClientIpAddressSheet selectClientIpAddressSheet = new SelectClientIpAddressSheet();
            Bundle bundle = new Bundle();
            bundle.putBoolean("extra_is_client", z10);
            bundle.putBoolean("extra_is_changed", z11);
            bundle.putString("extra_internal_ip", str);
            selectClientIpAddressSheet.setArguments(bundle);
            return selectClientIpAddressSheet;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$b;", "", "", "isClient", "isChanged", "", "ip", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10, boolean z11, @Nullable String str);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectClientIpAddressSheet f32508a;

        c(SelectClientIpAddressSheet selectClientIpAddressSheet) {
            this.f32508a = selectClientIpAddressSheet;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            SelectClientIpAddressSheet.D3(this.f32508a).f35391f.setActionChecked(!z10);
            int i10 = 0;
            SelectClientIpAddressSheet.D3(this.f32508a).f35389d.setVisibility(z10 ? 0 : 8);
            TPTextField tPTextField = SelectClientIpAddressSheet.D3(this.f32508a).f35392g;
            if (z10) {
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            this.f32508a.H3();
            if (z10) {
                SelectClientIpAddressSheet.D3(this.f32508a).f35390e.requestFocus();
                com.tplink.libtputility.platform.a.m(this.f32508a.requireActivity());
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectClientIpAddressSheet f32509a;

        d(SelectClientIpAddressSheet selectClientIpAddressSheet) {
            this.f32509a = selectClientIpAddressSheet;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            SelectClientIpAddressSheet.D3(this.f32509a).f35390e.setActionChecked(!z10);
            int i10 = 0;
            SelectClientIpAddressSheet.D3(this.f32509a).f35389d.setVisibility(!z10 ? 0 : 8);
            TPTextField tPTextField = SelectClientIpAddressSheet.D3(this.f32509a).f35392g;
            if (!z10) {
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            this.f32509a.H3();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectClientIpAddressSheet f32510a;

        e(SelectClientIpAddressSheet selectClientIpAddressSheet) {
            this.f32510a = selectClientIpAddressSheet;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            SelectClientIpAddressSheet.D3(this.f32510a).f35392g.setError((CharSequence) "");
            SelectClientIpAddressSheet.D3(this.f32510a).f35392g.setHelperText(this.f32510a.L3());
            this.f32510a.H3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ i0 D3(SelectClientIpAddressSheet selectClientIpAddressSheet) {
        return (i0) selectClientIpAddressSheet.Y2();
    }

    private final boolean G3() {
        if (((i0) Y2()).f35390e.I()) {
            if (!f0.g(((i0) Y2()).f35389d.getContent().getText().toString(), getString(c.e.mp_wl_dmz_select_from_clients))) {
                return true;
            }
        } else if (!TextUtils.isEmpty(((i0) Y2()).f35392g.getText()) && TextUtils.isEmpty(((i0) Y2()).f35392g.getError())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void H3() {
        h2(Boolean.valueOf(G3() && X3()));
    }

    private final void I3() {
        O3().C().j(this, new k(new SelectClientIpAddressSheet$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void J3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final String L3() {
        if (!O3().U()) {
            return M3();
        }
        String string = getString(c.e.mp_wl_dmz_ip_address_range_notice, O3().D(), O3().x());
        f0.o(string, "{\n            getString(…p\n            )\n        }");
        return string;
    }

    private final String M3() {
        String string;
        if (O3().z().size() < 2) {
            String string2 = getString(c.e.mp_wl_dmz_ip_range, O3().D(), O3().x());
            f0.o(string2, "{\n            getString(…p\n            )\n        }");
            return string2;
        }
        if (O3().z().size() == 2) {
            string = getString(c.e.mp_wl_dmz_ip_range, vd.b.b(O3().z().get(0).intValue()), vd.b.b(O3().z().get(1).intValue()));
        } else if (O3().z().size() == 3) {
            string = getString(c.e.mp_wl_dmz_ip_range_with_single_value, vd.b.b(O3().z().get(0).intValue()), vd.b.b(O3().z().get(1).intValue()), vd.b.b(O3().z().get(2).intValue()));
        } else {
            string = getString(c.e.mp_wl_dmz_ip_dual_range, vd.b.b(O3().z().get(0).intValue()), vd.b.b(O3().z().get(1).intValue()), vd.b.b(O3().z().get(2).intValue()), vd.b.b(O3().z().get(3).intValue()));
        }
        f0.o(string, "{\n            getString(…)\n            )\n        }");
        return string;
    }

    private final void N3() {
        DmzSettingViewModel O3;
        boolean z10;
        if (((i0) Y2()).f35391f.I()) {
            O3().d0(((i0) Y2()).f35392g.getText());
            O3 = O3();
            z10 = O3().p(O3().y());
        } else {
            O3().d0(((i0) Y2()).f35389d.getContent().getText().toString());
            O3 = O3();
            z10 = !f0.g(O3().y(), getString(c.e.mp_wl_dmz_select_from_clients));
        }
        O3.V(z10);
    }

    /* access modifiers changed from: private */
    public final DmzSettingViewModel O3() {
        return (DmzSettingViewModel) this.f32506x2.getValue();
    }

    private final void P3() {
        ((i0) Y2()).f35390e.setActionCheckedChangeListener(new c(this));
        ((i0) Y2()).f35391f.setActionCheckedChangeListener(new d(this));
    }

    private final void Q3() {
        if (getArguments() != null) {
            O3().W(requireArguments().getBoolean("extra_is_client", false));
            O3().V(requireArguments().getBoolean("extra_is_changed", false));
            O3().d0(requireArguments().getString("extra_internal_ip", ""));
            O3().e0(O3().y());
            C2(Integer.valueOf(c.e.mp_wl_dmz_ip_address_tip));
        }
    }

    private final void R3() {
        ((i0) Y2()).f35391f.setOnClickListener(new l(this));
        ((i0) Y2()).f35390e.setOnClickListener(new m(this));
        ((i0) Y2()).f35389d.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: private */
    public static final void S3(SelectClientIpAddressSheet selectClientIpAddressSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet", "initItemsClickListener$lambda$1", new Object[]{view}))) {
            f0.p(selectClientIpAddressSheet, "this$0");
            ((i0) selectClientIpAddressSheet.Y2()).f35391f.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void T3(SelectClientIpAddressSheet selectClientIpAddressSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet", "initItemsClickListener$lambda$2", new Object[]{view}))) {
            f0.p(selectClientIpAddressSheet, "this$0");
            ((i0) selectClientIpAddressSheet.Y2()).f35390e.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void U3(SelectClientIpAddressSheet selectClientIpAddressSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet", "initItemsClickListener$lambda$3", new Object[]{view}))) {
            f0.p(selectClientIpAddressSheet, "this$0");
            SelectDeviceSheet a10 = SelectDeviceSheet.E3.a(((i0) selectClientIpAddressSheet.Y2()).f35389d.getContent().getText().toString());
            FragmentManager childFragmentManager = selectClientIpAddressSheet.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, SelectClientIpAddressSheet.class.getName());
        }
    }

    private final void V3() {
        ((i0) Y2()).f35392g.addTextChangedListener(new e(this));
    }

    private final void W3() {
        String y10;
        R3();
        P3();
        V3();
        ((i0) Y2()).f35392g.setHelperText(L3());
        if (O3().L()) {
            ((i0) Y2()).f35390e.setActionChecked(true);
            if (O3().K() && !TextUtils.isEmpty(O3().y())) {
                ((i0) Y2()).f35389d.setContentText(O3().y());
                return;
            }
            return;
        }
        ((i0) Y2()).f35391f.setActionChecked(true);
        if (O3().p(O3().y()) && (y10 = O3().y()) != null) {
            ((i0) Y2()).f35392g.setText(y10);
        }
    }

    private final boolean X3() {
        if (O3().L() != ((i0) Y2()).f35390e.I()) {
            return true;
        }
        if (((i0) Y2()).f35390e.I()) {
            if (f0.g(((i0) Y2()).f35389d.getContent().getText(), getString(c.e.mp_wl_dmz_select_from_clients))) {
                String B = O3().B();
                if (!(B == null || B.length() == 0)) {
                    return true;
                }
            } else if (!f0.g(O3().B(), ((i0) Y2()).f35389d.getContent().getText())) {
                return true;
            }
        } else if (!f0.g(O3().B(), ((i0) Y2()).f35392g.getText())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void Y3(SelectClientIpAddressSheet selectClientIpAddressSheet, DialogInterface dialogInterface, int i10) {
        f0.p(selectClientIpAddressSheet, "this$0");
        selectClientIpAddressSheet.dismiss();
    }

    private final void Z3() {
        boolean z10;
        if (((i0) Y2()).f35391f.I()) {
            String text = ((i0) Y2()).f35392g.getText();
            boolean z11 = true;
            if (!O3().p(text)) {
                ((i0) Y2()).f35392g.setHelperText("");
                ((i0) Y2()).f35392g.setError((CharSequence) getString(c.e.mp_wl_dmz_invalid_ip_address));
                ((i0) Y2()).f35392g.requestAccessibilityFocus();
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && O3().U() && !O3().P(text)) {
                ((i0) Y2()).f35392g.setHelperText("");
                ((i0) Y2()).f35392g.setError((CharSequence) getString(c.e.mp_wl_dmz_ip_address_range_notice, O3().D(), O3().x()));
                ((i0) Y2()).f35392g.requestAccessibilityFocus();
                z10 = true;
            }
            if (z10 || O3().U() || O3().Q(text)) {
                z11 = z10;
            } else {
                ((i0) Y2()).f35392g.setHelperText("");
                ((i0) Y2()).f35392g.setError((CharSequence) M3());
                ((i0) Y2()).f35392g.requestAccessibilityFocus();
            }
            if (z11) {
                h2(Boolean.FALSE);
                return;
            }
        }
        N3();
        b bVar = this.f32507y2;
        if (bVar != null) {
            bVar.a(((i0) Y2()).f35390e.I(), O3().K(), O3().y());
        }
        dismiss();
        O3().W(((i0) Y2()).f35390e.I());
        dismiss();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: F3 */
    public i0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        i0 a10 = i0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    @NotNull
    public final SpannableString K3(@NotNull String str) {
        f0.p(str, v.b.f6153e);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(h.e(requireContext().getResources(), b.e.tpds_color_error, (Resources.Theme) null)), 0, str.length(), 33);
        return spannableString;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        b2(this);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_select_client_ip_address));
    }

    public final void a4(@Nullable b bVar) {
        this.f32507y2 = bVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        Z3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Q3();
        W3();
        I3();
    }

    public void x(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        if (!X3()) {
            dismiss();
            return;
        }
        x2.b bVar = new x2.b(requireContext());
        String string = getString(c.e.mp_wl_dmz_discard);
        f0.o(string, "getString(R.string.mp_wl_dmz_discard)");
        bVar.s(K3(string), new o(this)).B(c.e.mp_wl_dmz_keep_editing, (DialogInterface.OnClickListener) null).m(c.e.mp_wl_dmz_discard_changes).O();
    }
}
