package com.tplink.apps.feature.nat.dmz.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.dmz.view.SelectClientIpAddressSheet;
import com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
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
import sb.d;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b1\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020\u0007H\u0014R\u0018\u0010'\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/DmzSettingActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/c;", "Lkotlin/d1;", "Q2", "R2", "D2", "", "res", "L2", "(Ljava/lang/Boolean;)V", "success", "J2", "N2", "enable", "X2", "W2", "V2", "M2", "b3", "Y2", "Z2", "O2", "K2", "", "H2", "Landroid/os/Bundle;", "savedInstanceState", "C2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "O1", "S", "Landroid/view/MenuItem;", "saveMenuItem", "Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "W", "Lkotlin/p;", "I2", "()Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "viewModel", "X", "Z", "isClient", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class DmzSettingActivity extends Hilt_DmzSettingActivity<y7.c> {
    private static sb.c Y;
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(DmzSettingViewModel.class), new DmzSettingActivity$special$$inlined$viewModels$default$2(this), new DmzSettingActivity$special$$inlined$viewModels$default$1(this), new DmzSettingActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    public boolean X;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DmzSettingActivity f32492a;

        a(DmzSettingActivity dmzSettingActivity) {
            this.f32492a = dmzSettingActivity;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
            if ((r4 && com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.v2(r2.f32492a).R()) != false) goto L_0x0080;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x007e, code lost:
            if (r4 != false) goto L_0x0080;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void j(@org.jetbrains.annotations.NotNull android.widget.CompoundButton r3, boolean r4, boolean r5) {
            /*
                r2 = this;
                java.lang.String r5 = "button"
                kotlin.jvm.internal.f0.p(r3, r5)
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                android.view.MenuItem r3 = r3.S
                if (r3 != 0) goto L_0x000e
                goto L_0x0017
            L_0x000e:
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r5 = r2.f32492a
                boolean r5 = r5.V2()
                r3.setEnabled(r5)
            L_0x0017:
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r3 = r3.I2()
                boolean r3 = r3.S()
                r5 = 8
                r0 = 0
                if (r3 == 0) goto L_0x0071
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                com.tplink.design.card.TPConstraintCardView r3 = r3.f35293e
                java.lang.String r1 = "viewBinding.cvIpAddressEtCard"
                kotlin.jvm.internal.f0.o(r3, r1)
                if (r4 == 0) goto L_0x0037
                r1 = r0
                goto L_0x0038
            L_0x0037:
                r1 = r5
            L_0x0038:
                r3.setVisibility(r1)
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                com.tplink.design.card.TPConstraintCardView r3 = r3.f35292d
                java.lang.String r1 = "viewBinding.cvIpAddressClientCard"
                kotlin.jvm.internal.f0.o(r3, r1)
                if (r4 == 0) goto L_0x004c
                r1 = r0
                goto L_0x004d
            L_0x004c:
                r1 = r5
            L_0x004d:
                r3.setVisibility(r1)
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                android.widget.TextView r3 = r3.f35297i
                java.lang.String r1 = "viewBinding.tvDmzAddressReservation"
                kotlin.jvm.internal.f0.o(r3, r1)
                if (r4 == 0) goto L_0x006d
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r1 = r2.f32492a
                com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r1 = r1.I2()
                boolean r1 = r1.R()
                if (r1 == 0) goto L_0x006d
                r1 = 1
                goto L_0x006e
            L_0x006d:
                r1 = r0
            L_0x006e:
                if (r1 == 0) goto L_0x0081
                goto L_0x0080
            L_0x0071:
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                com.tplink.design.card.TPConstraintCardView r3 = r3.f35291c
                java.lang.String r1 = "viewBinding.cvIpAddressCard"
                kotlin.jvm.internal.f0.o(r3, r1)
                if (r4 == 0) goto L_0x0081
            L_0x0080:
                r5 = r0
            L_0x0081:
                r3.setVisibility(r5)
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                com.tplink.design.list.TPTwoLineItemView r3 = r3.f35295g
                com.tplink.design.switchmaterial.TPSwitch r3 = r3.getActionSwitch()
                r3.setChecked(r4)
                com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity r3 = r2.f32492a
                y7.c r3 = com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.u2(r3)
                com.tplink.design.card.TPConstraintCardView r3 = r3.f35290b
                java.lang.String r4 = "viewBinding.cvDmzSettingCard"
                kotlin.jvm.internal.f0.o(r3, r4)
                r3.setVisibility(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.a.j(android.widget.CompoundButton, boolean, boolean):void");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DmzSettingActivity f32493a;

        b(DmzSettingActivity dmzSettingActivity) {
            this.f32493a = dmzSettingActivity;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f32493a.K2();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity$c", "Lcom/tplink/apps/feature/nat/dmz/view/SelectClientIpAddressSheet$b;", "", "isClient", "isChanged", "", "ip", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SelectClientIpAddressSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DmzSettingActivity f32494a;

        c(DmzSettingActivity dmzSettingActivity) {
            this.f32494a = dmzSettingActivity;
        }

        public void a(boolean z10, boolean z11, @Nullable String str) {
            if (z11) {
                this.f32494a.X = z10;
                DmzSettingActivity.u2(this.f32494a).f35298j.setContentText(str);
            }
            MenuItem t22 = this.f32494a.S;
            if (t22 != null) {
                t22.setEnabled(this.f32494a.V2());
            }
        }
    }

    private final void D2() {
        I2().w().j(this, new g(new DmzSettingActivity$doSubScribeViewModel$1(this)));
        I2().s().j(this, new h(new DmzSettingActivity$doSubScribeViewModel$2(this)));
        I2().A().j(this, new i(new DmzSettingActivity$doSubScribeViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void E2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String H2() {
        String string;
        if (I2().z().size() < 2) {
            String string2 = getString(c.e.mp_wl_dmz_ip_range, new Object[]{I2().D(), I2().x()});
            f0.o(string2, "{\n            getString(…p\n            )\n        }");
            return string2;
        }
        if (I2().z().size() == 2) {
            string = getString(c.e.mp_wl_dmz_ip_range, new Object[]{vd.b.b(I2().z().get(0).intValue()), vd.b.b(I2().z().get(1).intValue())});
        } else if (I2().z().size() == 3) {
            string = getString(c.e.mp_wl_dmz_ip_range_with_single_value, new Object[]{vd.b.b(I2().z().get(0).intValue()), vd.b.b(I2().z().get(1).intValue()), vd.b.b(I2().z().get(2).intValue())});
        } else {
            string = getString(c.e.mp_wl_dmz_ip_dual_range, new Object[]{vd.b.b(I2().z().get(0).intValue()), vd.b.b(I2().z().get(1).intValue()), vd.b.b(I2().z().get(2).intValue()), vd.b.b(I2().z().get(3).intValue())});
        }
        f0.o(string, "{\n            getString(…)\n            )\n        }");
        return string;
    }

    /* access modifiers changed from: private */
    public final DmzSettingViewModel I2() {
        return (DmzSettingViewModel) this.W.getValue();
    }

    /* access modifiers changed from: private */
    public final void J2(Boolean bool) {
        if (bool == null) {
            X2(false);
        } else if (f0.g(bool, Boolean.TRUE)) {
            if (!I2().S()) {
                ((y7.c) J1()).f35299k.setText(I2().t());
            }
            X2(true);
            if (V2()) {
                W2();
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            if (!I2().S()) {
                ((y7.c) J1()).f35299k.setText(I2().t());
            }
            X2(false);
            TPConstraintCardView tPConstraintCardView = ((y7.c) J1()).f35291c;
            f0.o(tPConstraintCardView, "viewBinding.cvIpAddressCard");
            tPConstraintCardView.setVisibility(8);
            TPConstraintCardView tPConstraintCardView2 = ((y7.c) J1()).f35293e;
            f0.o(tPConstraintCardView2, "viewBinding.cvIpAddressEtCard");
            tPConstraintCardView2.setVisibility(8);
            TPConstraintCardView tPConstraintCardView3 = ((y7.c) J1()).f35292d;
            f0.o(tPConstraintCardView3, "viewBinding.cvIpAddressClientCard");
            tPConstraintCardView3.setVisibility(8);
            TextView textView = ((y7.c) J1()).f35297i;
            f0.o(textView, "viewBinding.tvDmzAddressReservation");
            textView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K2() {
        /*
            r6 = this;
            t1.c r0 = r6.J1()
            y7.c r0 = (y7.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f35296h
            java.lang.String r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0022
        L_0x0015:
            t1.c r0 = r6.J1()
            y7.c r0 = (y7.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f35296h
        L_0x001d:
            r0.setError((java.lang.CharSequence) r3)
            goto L_0x00bb
        L_0x0022:
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            t1.c r4 = r6.J1()
            y7.c r4 = (y7.c) r4
            com.tplink.design.text.TPTextField r4 = r4.f35296h
            java.lang.String r4 = r4.getText()
            boolean r0 = r0.p(r4)
            if (r0 != 0) goto L_0x0047
            t1.c r0 = r6.J1()
            y7.c r0 = (y7.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f35296h
            int r3 = com.tplink.apps.feature.nat.c.e.mp_wl_dmz_invalid_ip_address
            java.lang.String r3 = r6.getString(r3)
            goto L_0x001d
        L_0x0047:
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            boolean r0 = r0.U()
            if (r0 == 0) goto L_0x008d
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            t1.c r4 = r6.J1()
            y7.c r4 = (y7.c) r4
            com.tplink.design.text.TPTextField r4 = r4.f35296h
            java.lang.String r4 = r4.getText()
            boolean r0 = r0.P(r4)
            if (r0 != 0) goto L_0x008d
            t1.c r0 = r6.J1()
            y7.c r0 = (y7.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f35296h
            int r3 = com.tplink.apps.feature.nat.c.e.mp_wl_dmz_ip_address_range_notice
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r5 = r6.I2()
            java.lang.String r5 = r5.D()
            r4[r2] = r5
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r5 = r6.I2()
            java.lang.String r5 = r5.x()
            r4[r1] = r5
            java.lang.String r3 = r6.getString(r3, r4)
            goto L_0x001d
        L_0x008d:
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            boolean r0 = r0.U()
            if (r0 != 0) goto L_0x0015
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            t1.c r4 = r6.J1()
            y7.c r4 = (y7.c) r4
            com.tplink.design.text.TPTextField r4 = r4.f35296h
            java.lang.String r4 = r4.getText()
            boolean r0 = r0.Q(r4)
            if (r0 != 0) goto L_0x0015
            t1.c r0 = r6.J1()
            y7.c r0 = (y7.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f35296h
            java.lang.String r3 = r6.H2()
            goto L_0x001d
        L_0x00bb:
            android.view.MenuItem r0 = r6.S
            if (r0 != 0) goto L_0x00c0
            goto L_0x00d9
        L_0x00c0:
            boolean r3 = r6.V2()
            if (r3 == 0) goto L_0x00d5
            t1.c r3 = r6.J1()
            y7.c r3 = (y7.c) r3
            com.tplink.design.text.TPTextField r3 = r3.f35296h
            java.lang.CharSequence r3 = r3.getError()
            if (r3 != 0) goto L_0x00d5
            goto L_0x00d6
        L_0x00d5:
            r1 = r2
        L_0x00d6:
            r0.setEnabled(r1)
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.K2():void");
    }

    /* access modifiers changed from: private */
    public final void L2(Boolean bool) {
        TPSwitch tPSwitch;
        boolean z10;
        if (f0.g(bool, Boolean.TRUE)) {
            ((y7.c) J1()).f35302n.setVisibility(8);
            ((y7.c) J1()).f35303o.setVisibility(8);
            tPSwitch = ((y7.c) J1()).f35295g.getActionSwitch();
            z10 = true;
        } else {
            z10 = false;
            ((y7.c) J1()).f35302n.setVisibility(0);
            ((y7.c) J1()).f35303o.setVisibility(0);
            tPSwitch = ((y7.c) J1()).f35295g.getActionSwitch();
        }
        tPSwitch.setEnabled(z10);
        ((y7.c) J1()).f35298j.setClickable(z10);
    }

    private final void M2() {
        String text = I2().S() ? ((y7.c) J1()).f35296h.getText() : ((y7.c) J1()).f35298j.getContent().getText().toString();
        if (!I2().O(text)) {
            b3();
        } else {
            I2().X(new w5.b(((y7.c) J1()).f35295g.getActionSwitch().isChecked(), text, (String) null, (String) null, 12, (u) null));
        }
    }

    /* access modifiers changed from: private */
    public final void N2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            finish();
        } else if (f0.g(bool, Boolean.FALSE)) {
            MenuItem menuItem3 = this.S;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
            MenuItem menuItem4 = this.S;
            if (menuItem4 != null) {
                menuItem4.setEnabled(true);
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = ((y7.c) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            companion.b(b10, string, DmzSettingActivity$handleSetInfoEvent$1.f32495a);
        }
    }

    private final void O2() {
        if (I2().R()) {
            com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
            int i10 = c.e.mp_wl_dmz_address_reservation_note;
            String string = getString(c.e.mp_wl_dmz_address_reservation_span);
            f0.o(string, "getString(R.string.mp_wl…address_reservation_span)");
            ((y7.c) J1()).f35297i.setText(H.r(this, i10, string, true, C1(16842907), C1(b.c.textColorLinkVariant), new b(this)));
            ((y7.c) J1()).f35297i.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    /* access modifiers changed from: private */
    public static final void P2(DmzSettingActivity dmzSettingActivity, View view) {
        f0.p(dmzSettingActivity, "this$0");
        BaseMvvmActivity.T1(dmzSettingActivity, "tplink://modular.platform/feature/more/address_reservation", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    private final void Q2() {
        I2().F();
    }

    private final void R2() {
        int i10;
        TextView textView;
        setTitle(c.k.common_dmz);
        if (I2().v() != null) {
            W2();
        }
        TextView textView2 = ((y7.c) J1()).f35303o;
        f0.o(textView2, "viewBinding.tvNatTips2");
        g.g(textView2).g();
        ((y7.c) J1()).f35303o.setOnClickListener(new c(this));
        if (I2().S()) {
            ((y7.c) J1()).f35299k.setText(c.e.mp_wl_dmz_enable_note_directly_input_ip_1);
            textView = ((y7.c) J1()).f35300l;
            i10 = c.e.mp_wl_dmz_enable_note_directly_input_ip_2;
        } else {
            textView = ((y7.c) J1()).f35299k;
            i10 = I2().u();
        }
        textView.setText(i10);
        ((y7.c) J1()).f35295g.getActionSwitch().setOnUserCheckedChangeListener(new a(this));
        ((y7.c) J1()).f35298j.setOnClickListener(new d(this));
        ((y7.c) J1()).f35301m.setOnClickListener(new e(this));
        ((y7.c) J1()).f35296h.addTextChangedListener(new b(this));
        O2();
    }

    /* access modifiers changed from: private */
    public static final void S2(DmzSettingActivity dmzSettingActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dmzSettingActivity, "this$0");
            BaseMvvmActivity.T1(dmzSettingActivity, "tplink://modular.platform/feature/lan/nat/scaffold", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void T2(DmzSettingActivity dmzSettingActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dmzSettingActivity, "this$0");
            if (!dmzSettingActivity.I2().M()) {
                dmzSettingActivity.Y2();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U2(DmzSettingActivity dmzSettingActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/apps/feature/nat/dmz/view/DmzSettingActivity", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dmzSettingActivity, "this$0");
            dmzSettingActivity.Z2();
        }
    }

    /* access modifiers changed from: private */
    public final boolean V2() {
        return I2().N(((y7.c) J1()).f35295g.getActionSwitch().isChecked(), I2().S() ? ((y7.c) J1()).f35296h.getText() : ((y7.c) J1()).f35298j.getContent().getText().toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ee, code lost:
        if (r4 != false) goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x012e, code lost:
        if (r0.g() != false) goto L_0x0132;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void W2() {
        /*
            r6 = this;
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            w5.b r0 = r0.v()
            if (r0 == 0) goto L_0x0135
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35290b
            java.lang.String r2 = "viewBinding.cvDmzSettingCard"
            kotlin.jvm.internal.f0.o(r1, r2)
            r2 = 0
            r1.setVisibility(r2)
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r1 = r6.I2()
            boolean r1 = r1.M()
            r3 = 8
            if (r1 != 0) goto L_0x003b
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35295g
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            boolean r4 = r0.g()
            r1.setChecked(r4)
            goto L_0x0060
        L_0x003b:
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35295g
            com.tplink.design.switchmaterial.TPSwitch r1 = r1.getActionSwitch()
            r1.setVisibility(r3)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35295g
            boolean r4 = r0.g()
            if (r4 == 0) goto L_0x005b
            int r4 = com.tplink.apps.design.c.k.common_on
            goto L_0x005d
        L_0x005b:
            int r4 = com.tplink.apps.design.c.k.common_off
        L_0x005d:
            r1.setContentText((int) r4)
        L_0x0060:
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r1 = r6.I2()
            boolean r1 = r1.S()
            r4 = 1
            if (r1 == 0) goto L_0x00f1
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f35296h
            java.lang.String r5 = r0.h()
            r1.setText(r5)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35293e
            java.lang.String r5 = "viewBinding.cvIpAddressEtCard"
            kotlin.jvm.internal.f0.o(r1, r5)
            boolean r5 = r0.g()
            if (r5 == 0) goto L_0x008f
            r5 = r2
            goto L_0x0090
        L_0x008f:
            r5 = r3
        L_0x0090:
            r1.setVisibility(r5)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f35296h
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r5 = r6.I2()
            boolean r5 = r5.M()
            r5 = r5 ^ r4
            r1.setEnabled(r5)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35292d
            java.lang.String r5 = "viewBinding.cvIpAddressClientCard"
            kotlin.jvm.internal.f0.o(r1, r5)
            boolean r5 = r0.g()
            if (r5 == 0) goto L_0x00c6
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r5 = r6.I2()
            boolean r5 = r5.M()
            if (r5 != 0) goto L_0x00c6
            r5 = r4
            goto L_0x00c7
        L_0x00c6:
            r5 = r2
        L_0x00c7:
            if (r5 == 0) goto L_0x00cb
            r5 = r2
            goto L_0x00cc
        L_0x00cb:
            r5 = r3
        L_0x00cc:
            r1.setVisibility(r5)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            android.widget.TextView r1 = r1.f35297i
            java.lang.String r5 = "viewBinding.tvDmzAddressReservation"
            kotlin.jvm.internal.f0.o(r1, r5)
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x00ed
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r0 = r6.I2()
            boolean r0 = r0.R()
            if (r0 == 0) goto L_0x00ed
            goto L_0x00ee
        L_0x00ed:
            r4 = r2
        L_0x00ee:
            if (r4 == 0) goto L_0x0131
            goto L_0x0132
        L_0x00f1:
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35298j
            java.lang.String r5 = r0.h()
            r1.setContentText((java.lang.String) r5)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35298j
            android.widget.ImageView r1 = r1.getEndIcon()
            com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel r5 = r6.I2()
            boolean r5 = r5.M()
            r4 = r4 ^ r5
            if (r4 == 0) goto L_0x0119
            r4 = r2
            goto L_0x011a
        L_0x0119:
            r4 = r3
        L_0x011a:
            r1.setVisibility(r4)
            t1.c r1 = r6.J1()
            y7.c r1 = (y7.c) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f35291c
            java.lang.String r4 = "viewBinding.cvIpAddressCard"
            kotlin.jvm.internal.f0.o(r1, r4)
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x0131
            goto L_0x0132
        L_0x0131:
            r2 = r3
        L_0x0132:
            r1.setVisibility(r2)
        L_0x0135:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.dmz.view.DmzSettingActivity.W2():void");
    }

    private final void X2(boolean z10) {
        TPLoadingIndicator tPLoadingIndicator = ((y7.c) J1()).f35294f;
        f0.o(tPLoadingIndicator, "viewBinding.liLoadingIndicator");
        int i10 = 0;
        tPLoadingIndicator.setVisibility(z10 ^ true ? 0 : 8);
        TPConstraintCardView tPConstraintCardView = ((y7.c) J1()).f35290b;
        f0.o(tPConstraintCardView, "viewBinding.cvDmzSettingCard");
        tPConstraintCardView.setVisibility(z10 ? 0 : 8);
        TextView textView = ((y7.c) J1()).f35299k;
        f0.o(textView, "viewBinding.tvDmzSettingNote1");
        textView.setVisibility(z10 ? 0 : 8);
        if (I2().S()) {
            TextView textView2 = ((y7.c) J1()).f35300l;
            f0.o(textView2, "viewBinding.tvDmzSettingNote2");
            if (!z10) {
                i10 = 8;
            }
            textView2.setVisibility(i10);
            return;
        }
        TextView textView3 = ((y7.c) J1()).f35300l;
        f0.o(textView3, "viewBinding.tvDmzSettingNote2");
        textView3.setVisibility(8);
    }

    private final void Y2() {
        SelectClientIpAddressSheet a10 = SelectClientIpAddressSheet.O2.a(this.X, true, ((y7.c) J1()).f35298j.getContent().getText().toString());
        a10.a4(new c(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, SelectClientIpAddressSheet.class.getName());
    }

    private final void Z2() {
        SelectDeviceSheet a10 = SelectDeviceSheet.E3.a(((y7.c) J1()).f35296h.getText());
        a10.M3(new a(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, SelectClientIpAddressSheet.class.getName());
    }

    /* access modifiers changed from: private */
    public static final void a3(DmzSettingActivity dmzSettingActivity, String str) {
        f0.p(dmzSettingActivity, "this$0");
        ((y7.c) dmzSettingActivity.J1()).f35296h.setText(str);
        EditText editText = ((y7.c) dmzSettingActivity.J1()).f35296h.getEditText();
        if (editText != null) {
            editText.setSelection(str != null ? str.length() : 0);
        }
        EditText editText2 = ((y7.c) dmzSettingActivity.J1()).f35296h.getEditText();
        if (editText2 != null) {
            editText2.requestFocus();
        }
        MenuItem menuItem = dmzSettingActivity.S;
        if (menuItem != null) {
            menuItem.setEnabled(dmzSettingActivity.V2());
        }
    }

    private final void b3() {
        new x2.b(this).m(c.e.mp_wl_dmz_set_host_ip_tip).B(c.k.common_ok, new f()).d(false).O();
    }

    /* access modifiers changed from: private */
    public static final void c3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public static final /* synthetic */ y7.c u2(DmzSettingActivity dmzSettingActivity) {
        return (y7.c) dmzSettingActivity.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C2 */
    public y7.c t1(@Nullable Bundle bundle) {
        y7.c c10 = y7.c.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return !I2().M() && V2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Q2();
        R2();
        D2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem add = menu != null ? menu.add(c.k.common_save) : null;
        this.S = add;
        if (add != null) {
            add.setShowAsAction(2);
        }
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(V2());
        }
        MenuItem menuItem2 = this.S;
        if (menuItem2 != null) {
            menuItem2.setVisible(!I2().M());
        }
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (!f0.g(menuItem, this.S)) {
            return super.onOptionsItemSelected(menuItem);
        }
        M2();
        return true;
    }
}
