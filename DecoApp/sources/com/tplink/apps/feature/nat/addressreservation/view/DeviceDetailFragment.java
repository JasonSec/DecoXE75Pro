package com.tplink.apps.feature.nat.addressreservation.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.d;
import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPMaterialToolBar;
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
import sb.c;
import y7.n;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u0018\u0010 \u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/DeviceDetailFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ly7/n;", "Lkotlin/d1;", "F1", "", "errorRes", "I1", "(Ljava/lang/Integer;)V", "K1", "J1", "", "O1", "N1", "P1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "l1", "o", "Landroid/view/MenuItem;", "menuDoneItem", "Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "p", "Lkotlin/p;", "H1", "()Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "viewModel", "Landroidx/appcompat/app/c;", "q", "Landroidx/appcompat/app/c;", "deleteDialog", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "r", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "deviceDetailItem", "s", "Ljava/lang/Integer;", "deviceType", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class DeviceDetailFragment extends Hilt_DeviceDetailFragment<n> {

    /* renamed from: t  reason: collision with root package name */
    private static c f32381t;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public MenuItem f32382o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f32383p = FragmentViewModelLazyKt.h(this, n0.d(AddressReservationViewModel.class), new DeviceDetailFragment$special$$inlined$activityViewModels$default$1(this), new DeviceDetailFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DeviceDetailFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private androidx.appcompat.app.c f32384q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public IpReservationItem f32385r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private Integer f32386s;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/DeviceDetailFragment$a", "Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.apps.extensions.inputmethod.b {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ DeviceDetailFragment f32387k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(EditText editText, DeviceDetailFragment deviceDetailFragment) {
            super(editText);
            this.f32387k = deviceDetailFragment;
            f0.o(editText, "it");
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0034  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x008b  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00b3  */
        /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.NotNull android.text.Editable r6) {
            /*
                r5 = this;
                java.lang.String r0 = "s"
                kotlin.jvm.internal.f0.p(r6, r0)
                super.afterTextChanged(r6)
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = r6.toString()
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.d(r0, r1)
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L_0x002c
                int r3 = r0.length()
                if (r3 != 0) goto L_0x0027
                r3 = r2
                goto L_0x0028
            L_0x0027:
                r3 = r1
            L_0x0028:
                if (r3 != r2) goto L_0x002c
                r3 = r2
                goto L_0x002d
            L_0x002c:
                r3 = r1
            L_0x002d:
                r4 = 0
                java.lang.String r6 = r6.toString()
                if (r3 == 0) goto L_0x008b
                java.util.Locale r0 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toUpperCase(r0)
                java.lang.String r0 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
                kotlin.jvm.internal.f0.o(r6, r0)
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r0 = r0.f32385r
                if (r0 == 0) goto L_0x004c
                java.lang.String r0 = r0.V()
                goto L_0x004d
            L_0x004c:
                r0 = r4
            L_0x004d:
                boolean r0 = kotlin.jvm.internal.f0.g(r0, r6)
                if (r0 != 0) goto L_0x0073
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r0 = r0.H1()
                boolean r6 = r0.b0(r6)
                if (r6 == 0) goto L_0x0073
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                y7.n r6 = com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment.z1(r6)
                com.tplink.design.text.TPTextField r6 = r6.f35434b
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                int r3 = com.tplink.apps.feature.nat.c.e.mp_wl_address_reservation_mac_exists_notice
                java.lang.String r0 = r0.getString(r3)
                r6.setError((java.lang.CharSequence) r0)
                goto L_0x007e
            L_0x0073:
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                y7.n r6 = com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment.z1(r6)
                com.tplink.design.text.TPTextField r6 = r6.f35434b
                r6.setError((java.lang.CharSequence) r4)
            L_0x007e:
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                android.view.MenuItem r6 = r6.f32382o
                if (r6 != 0) goto L_0x0087
                goto L_0x00aa
            L_0x0087:
                r6.setEnabled(r2)
                goto L_0x00aa
            L_0x008b:
                java.lang.String r3 = ""
                boolean r6 = kotlin.jvm.internal.f0.g(r6, r3)
                if (r6 == 0) goto L_0x009f
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                y7.n r6 = com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment.z1(r6)
                com.tplink.design.text.TPTextField r6 = r6.f35434b
                r6.setError((java.lang.CharSequence) r4)
                goto L_0x00aa
            L_0x009f:
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                y7.n r6 = com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment.z1(r6)
                com.tplink.design.text.TPTextField r6 = r6.f35434b
                r6.setError((java.lang.CharSequence) r0)
            L_0x00aa:
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r6 = r5.f32387k
                android.view.MenuItem r6 = r6.f32382o
                if (r6 != 0) goto L_0x00b3
                goto L_0x00c7
            L_0x00b3:
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                boolean r0 = r0.N1()
                if (r0 == 0) goto L_0x00c4
                com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment r0 = r5.f32387k
                boolean r0 = r0.O1()
                if (r0 == 0) goto L_0x00c4
                r1 = r2
            L_0x00c4:
                r6.setEnabled(r1)
            L_0x00c7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.view.DeviceDetailFragment.a.afterTextChanged(android.text.Editable):void");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/DeviceDetailFragment$b", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DeviceDetailFragment f32388a;

        b(DeviceDetailFragment deviceDetailFragment) {
            this.f32388a = deviceDetailFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            AddressReservationViewModel A1 = this.f32388a.H1();
            IpReservationItem x12 = this.f32388a.f32385r;
            A1.G(editable, x12 != null ? x12.S() : null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void F1() {
        H1().N().j(this, new t(new DeviceDetailFragment$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void G1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final AddressReservationViewModel H1() {
        return (AddressReservationViewModel) this.f32383p.getValue();
    }

    /* access modifiers changed from: private */
    public final void I1(Integer num) {
        String str;
        TPTextField tPTextField = ((n) N0()).f35441i;
        int i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
        boolean z10 = true;
        if (num != null && num.intValue() == i10) {
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            str = d.c(requireContext, ((n) N0()).f35441i.getText());
        } else {
            str = (num != null && num.intValue() == c.e.mp_wl_address_reservation_lease_time_error_notice) ? getString(num.intValue(), H1().M().f(), H1().M().e()) : num == null ? null : getString(num.intValue());
        }
        tPTextField.setError((CharSequence) str);
        MenuItem menuItem = this.f32382o;
        if (menuItem != null) {
            if (!N1() || !O1()) {
                z10 = false;
            }
            menuItem.setEnabled(z10);
        }
    }

    private final void J1() {
        EditText editText = ((n) N0()).f35434b.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new a(editText, this));
        }
        ((n) N0()).f35441i.addTextChangedListener(new b(this));
    }

    private final void K1() {
        setHasOptionsMenu(true);
        Toolbar toolbar = (Toolbar) ((n) N0()).getRoot().findViewById(c.g.toolbar);
        Bundle arguments = getArguments();
        String str = null;
        this.f32385r = arguments != null ? (IpReservationItem) arguments.getParcelable(AddressReservationFragment.f32367t) : null;
        Bundle arguments2 = getArguments();
        this.f32386s = arguments2 != null ? Integer.valueOf(arguments2.getInt(AddressReservationFragment.f32368u)) : 1;
        j1(toolbar);
        toolbar.setNavigationOnClickListener(new r(this));
        Integer num = this.f32386s;
        if (num != null && num.intValue() == 1) {
            TPTwoLineItemView tPTwoLineItemView = ((n) N0()).f35437e;
            IpReservationItem ipReservationItem = this.f32385r;
            tPTwoLineItemView.setContentText(ipReservationItem != null ? ipReservationItem.K() : null);
            TPTwoLineItemView tPTwoLineItemView2 = ((n) N0()).f35443k;
            IpReservationItem ipReservationItem2 = this.f32385r;
            tPTwoLineItemView2.setContentText(ipReservationItem2 != null ? ipReservationItem2.V() : null);
            ((n) N0()).f35437e.setClickable(false);
            ((n) N0()).f35443k.setClickable(false);
            TPMaterialToolBar tPMaterialToolBar = ((n) N0()).f35445m.f22378b;
            IpReservationItem ipReservationItem3 = this.f32385r;
            tPMaterialToolBar.setTitle(ipReservationItem3 != null ? ipReservationItem3.K() : null);
            if (H1().W()) {
                ((n) N0()).f35441i.setVisibility(8);
                ((n) N0()).f35440h.setVisibility(0);
                TPTwoLineItemView tPTwoLineItemView3 = ((n) N0()).f35440h;
                IpReservationItem ipReservationItem4 = this.f32385r;
                tPTwoLineItemView3.setContentText(ipReservationItem4 != null ? ipReservationItem4.S() : null);
            }
        } else {
            ((n) N0()).f35444l.setVisibility(8);
            if (H1().W()) {
                ((n) N0()).f35441i.setVisibility(8);
                TPTwoLineItemView tPTwoLineItemView4 = ((n) N0()).f35440h;
                IpReservationItem ipReservationItem5 = this.f32385r;
                tPTwoLineItemView4.setContentText(ipReservationItem5 != null ? ipReservationItem5.S() : null);
                ((n) N0()).f35440h.setVisibility(0);
                ((n) N0()).f35442j.setVisibility(0);
                TPTwoLineItemView tPTwoLineItemView5 = ((n) N0()).f35442j;
                IpReservationItem ipReservationItem6 = this.f32385r;
                tPTwoLineItemView5.setContentText(ipReservationItem6 != null ? ipReservationItem6.V() : null);
            } else {
                ((n) N0()).f35434b.setVisibility(0);
                TPTextField tPTextField = ((n) N0()).f35434b;
                IpReservationItem ipReservationItem7 = this.f32385r;
                tPTextField.setText(ipReservationItem7 != null ? ipReservationItem7.V() : null);
            }
            ((n) N0()).f35445m.f22378b.setTitle(getString(c.e.mp_wl_address_reservation_edit_address_reservation));
        }
        TPTextField tPTextField2 = ((n) N0()).f35441i;
        IpReservationItem ipReservationItem8 = this.f32385r;
        if (ipReservationItem8 != null) {
            str = ipReservationItem8.S();
        }
        tPTextField2.setText(str);
        ((n) N0()).f35438f.setVisibility(8);
        if (H1().W()) {
            ((n) N0()).f35435c.setVisibility(8);
            return;
        }
        ((n) N0()).f35436d.setOnClickListener(new s(this));
        J1();
    }

    /* access modifiers changed from: private */
    public static final void L1(DeviceDetailFragment deviceDetailFragment, View view) {
        if (f32381t == null) {
            f32381t = new sb.c();
        }
        if (!f32381t.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/view/DeviceDetailFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(deviceDetailFragment, "this$0");
            f.a(deviceDetailFragment).q0();
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(DeviceDetailFragment deviceDetailFragment, View view) {
        if (f32381t == null) {
            f32381t = new sb.c();
        }
        if (!f32381t.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/view/DeviceDetailFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(deviceDetailFragment, "this$0");
            deviceDetailFragment.P1();
        }
    }

    /* access modifiers changed from: private */
    public final boolean N1() {
        Integer num = this.f32386s;
        String str = null;
        if (num != null && num.intValue() == 1) {
            String text = ((n) N0()).f35441i.getText();
            IpReservationItem ipReservationItem = this.f32385r;
            if (ipReservationItem != null) {
                str = ipReservationItem.S();
            }
            if (f0.g(text, str)) {
                return false;
            }
        } else {
            String text2 = ((n) N0()).f35441i.getText();
            IpReservationItem ipReservationItem2 = this.f32385r;
            if (f0.g(text2, ipReservationItem2 != null ? ipReservationItem2.S() : null)) {
                String text3 = ((n) N0()).f35434b.getText();
                IpReservationItem ipReservationItem3 = this.f32385r;
                if (ipReservationItem3 != null) {
                    str = ipReservationItem3.V();
                }
                if (f0.g(text3, str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean O1() {
        return H1().Z(this.f32386s, ((n) N0()).f35441i.getText(), ((n) N0()).f35441i.getError(), ((n) N0()).f35434b.getText(), ((n) N0()).f35434b.getError());
    }

    private final void P1() {
        if (this.f32384q == null) {
            this.f32384q = new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_address_reservation_delete_reservation_rule_notice).r(c.k.common_cancel, new u()).B(c.k.common_delete, new v(this)).a();
        }
        androidx.appcompat.app.c cVar = this.f32384q;
        if (cVar != null) {
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(DialogInterface dialogInterface, int i10) {
    }

    /* access modifiers changed from: private */
    public static final void R1(DeviceDetailFragment deviceDetailFragment, DialogInterface dialogInterface, int i10) {
        f0.p(deviceDetailFragment, "this$0");
        AddressReservationViewModel H1 = deviceDetailFragment.H1();
        IpReservationItem ipReservationItem = deviceDetailFragment.f32385r;
        String S = ipReservationItem != null ? ipReservationItem.S() : null;
        IpReservationItem ipReservationItem2 = deviceDetailFragment.f32385r;
        String V = ipReservationItem2 != null ? ipReservationItem2.V() : null;
        IpReservationItem ipReservationItem3 = deviceDetailFragment.f32385r;
        H1.i0(new s5.c(S, V, ipReservationItem3 != null ? ipReservationItem3.T() : null, (String) null, (Boolean) null, 24, (u) null));
        f.a(deviceDetailFragment).q0();
    }

    public static final /* synthetic */ n z1(DeviceDetailFragment deviceDetailFragment) {
        return (n) deviceDetailFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n c10 = n.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        K1();
        F1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f32382o = findItem;
        if (findItem != null) {
            findItem.setEnabled(false);
        }
        MenuItem menuItem = this.f32382o;
        if (menuItem != null) {
            menuItem.setVisible(!H1().W());
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        s5.c cVar;
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        AddressReservationViewModel H1 = H1();
        IpReservationItem ipReservationItem = this.f32385r;
        String str = null;
        String S = ipReservationItem != null ? ipReservationItem.S() : null;
        IpReservationItem ipReservationItem2 = this.f32385r;
        String V = ipReservationItem2 != null ? ipReservationItem2.V() : null;
        IpReservationItem ipReservationItem3 = this.f32385r;
        String T = ipReservationItem3 != null ? ipReservationItem3.T() : null;
        IpReservationItem ipReservationItem4 = this.f32385r;
        s5.c cVar2 = new s5.c(S, V, T, ipReservationItem4 != null ? ipReservationItem4.K() : null, (Boolean) null, 16, (u) null);
        Integer num = this.f32386s;
        if (num != null && num.intValue() == 1) {
            String text = ((n) N0()).f35441i.getText();
            IpReservationItem ipReservationItem5 = this.f32385r;
            String V2 = ipReservationItem5 != null ? ipReservationItem5.V() : null;
            IpReservationItem ipReservationItem6 = this.f32385r;
            String T2 = ipReservationItem6 != null ? ipReservationItem6.T() : null;
            IpReservationItem ipReservationItem7 = this.f32385r;
            if (ipReservationItem7 != null) {
                str = ipReservationItem7.K();
            }
            cVar = new s5.c(text, V2, T2, str, (Boolean) null, 16, (u) null);
        } else {
            String text2 = ((n) N0()).f35441i.getText();
            String upperCase = ((n) N0()).f35434b.getText().toUpperCase(Locale.ROOT);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            IpReservationItem ipReservationItem8 = this.f32385r;
            String T3 = ipReservationItem8 != null ? ipReservationItem8.T() : null;
            IpReservationItem ipReservationItem9 = this.f32385r;
            if (ipReservationItem9 != null) {
                str = ipReservationItem9.K();
            }
            cVar = new s5.c(text2, upperCase, T3, str, (Boolean) null, 16, (u) null);
        }
        H1.e0(cVar2, cVar);
        f.a(this).q0();
        return true;
    }
}
