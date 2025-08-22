package com.tplink.apps.feature.lan.ip.lanip.view;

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
import android.view.ViewStub;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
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
import s7.j;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0005H\u0002J\f\u0010\u0007\u001a\u00020\u0003*\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\f\u0010\u000e\u001a\u00020\u0003*\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\f\u0010\u0012\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0013\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0014\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0015\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0016\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0017\u001a\u00020\u0003*\u00020\rH\u0002J\f\u0010\u0018\u001a\u00020\u0003*\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J$\u0010\"\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\u0012\u0010#\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\b\u0010$\u001a\u00020\u0003H\u0014J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020'H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0010H\u0014R\u001b\u00101\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApEditFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/j;", "Lkotlin/d1;", "f2", "Landroid/view/MenuItem;", "g2", "h2", "a2", "", "T1", "W1", "V1", "Lcom/tplink/design/text/TPTextField;", "I1", "S1", "", "O1", "R1", "Q1", "K1", "L1", "M1", "d2", "N1", "P1", "Y1", "b2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "J1", "l1", "g1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "Q0", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "o", "Lkotlin/p;", "U1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "saveMenu", "Ls7/p;", "q", "Ls7/p;", "staticIpBinding", "<init>", "()V", "r", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanSettingsApEditFragment extends Hilt_LanSettingsApEditFragment<j> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f32145r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static c f32146s;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32147o = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanSettingsApEditFragment$special$$inlined$activityViewModels$default$1(this), new LanSettingsApEditFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanSettingsApEditFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f32148p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public s7.p f32149q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApEditFragment$a;", "", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApEditFragment;", "a", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final LanSettingsApEditFragment a() {
            return new LanSettingsApEditFragment();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApEditFragment$b", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "s", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanSettingsApEditFragment f32150a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f32151b;

        b(LanSettingsApEditFragment lanSettingsApEditFragment, TPTextField tPTextField) {
            this.f32150a = lanSettingsApEditFragment;
            this.f32151b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            s7.p C1 = this.f32150a.f32149q;
            if (C1 != null) {
                TPTextField tPTextField = this.f32151b;
                LanSettingsApEditFragment lanSettingsApEditFragment = this.f32150a;
                if (f0.g(tPTextField, C1.f34944c)) {
                    if (lanSettingsApEditFragment.U1().l(String.valueOf(editable)) && !lanSettingsApEditFragment.U1().M(String.valueOf(editable))) {
                        C1.f34944c.setError((CharSequence) null);
                    }
                    lanSettingsApEditFragment.U1().R(String.valueOf(editable));
                } else {
                    boolean z10 = false;
                    if (f0.g(tPTextField, C1.f34947f)) {
                        if (lanSettingsApEditFragment.U1().t(String.valueOf(editable)) && !lanSettingsApEditFragment.U1().O(String.valueOf(editable)) && !lanSettingsApEditFragment.O1()) {
                            C1.f34947f.setError((CharSequence) null);
                        }
                        lanSettingsApEditFragment.U1().b0(String.valueOf(editable));
                        String text = C1.f34944c.getText();
                        if (lanSettingsApEditFragment.U1().l(text) && !lanSettingsApEditFragment.U1().M(text)) {
                            C1.f34944c.setError((CharSequence) null);
                        }
                        String text2 = C1.f34943b.getText();
                        if (lanSettingsApEditFragment.U1().l(text2) && !lanSettingsApEditFragment.U1().M(text2)) {
                            C1.f34943b.setError((CharSequence) null);
                        }
                        String text3 = C1.f34945d.getText();
                        if (lanSettingsApEditFragment.U1().l(text3) && !lanSettingsApEditFragment.U1().M(text3)) {
                            C1.f34945d.setError((CharSequence) null);
                        }
                        String text4 = C1.f34946e.getText();
                        if (text4.length() > 0) {
                            z10 = true;
                        }
                        if (z10 && lanSettingsApEditFragment.U1().l(text4) && !lanSettingsApEditFragment.U1().M(text4)) {
                            C1.f34945d.setError((CharSequence) null);
                        }
                    } else if (f0.g(tPTextField, C1.f34943b)) {
                        if (lanSettingsApEditFragment.U1().l(String.valueOf(editable)) && !lanSettingsApEditFragment.U1().M(String.valueOf(editable))) {
                            C1.f34943b.setError((CharSequence) null);
                        }
                        lanSettingsApEditFragment.U1().setGateway(String.valueOf(editable));
                    } else if (f0.g(tPTextField, C1.f34945d)) {
                        if (lanSettingsApEditFragment.U1().l(String.valueOf(editable)) && !lanSettingsApEditFragment.U1().M(String.valueOf(editable))) {
                            C1.f34945d.setError((CharSequence) null);
                        }
                        lanSettingsApEditFragment.U1().Z(String.valueOf(editable));
                    } else if (f0.g(tPTextField, C1.f34946e)) {
                        if (editable == null || editable.length() == 0) {
                            z10 = true;
                        }
                        if (z10) {
                            C1.f34946e.setError((CharSequence) null);
                            lanSettingsApEditFragment.U1().a0(String.valueOf(editable));
                            return;
                        }
                        if (lanSettingsApEditFragment.U1().l(editable.toString()) && !lanSettingsApEditFragment.U1().M(editable.toString())) {
                            C1.f34946e.setError((CharSequence) null);
                        }
                        lanSettingsApEditFragment.U1().a0(editable.toString());
                    }
                }
                lanSettingsApEditFragment.S1();
            }
            this.f32150a.P1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void I1(TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new b(this, tPTextField));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r1 = r1.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K1(com.tplink.design.text.TPTextField r3) {
        /*
            r2 = this;
            android.widget.EditText r0 = r3.getEditText()
            if (r0 == 0) goto L_0x002e
            android.content.Context r0 = r2.requireContext()
            java.lang.String r1 = "requireContext()"
            kotlin.jvm.internal.f0.o(r0, r1)
            android.widget.EditText r1 = r3.getEditText()
            if (r1 == 0) goto L_0x0020
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L_0x0020
            java.lang.String r1 = r1.toString()
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            java.lang.String r0 = com.tplink.apps.extensions.talkback.d.a(r0, r1)
            if (r0 == 0) goto L_0x002b
            r3.setError((java.lang.CharSequence) r0)
            goto L_0x002e
        L_0x002b:
            r2.N1(r3)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.K1(com.tplink.design.text.TPTextField):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r1 = r1.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L1(com.tplink.design.text.TPTextField r3) {
        /*
            r2 = this;
            android.widget.EditText r0 = r3.getEditText()
            if (r0 == 0) goto L_0x002e
            android.content.Context r0 = r2.requireContext()
            java.lang.String r1 = "requireContext()"
            kotlin.jvm.internal.f0.o(r0, r1)
            android.widget.EditText r1 = r3.getEditText()
            if (r1 == 0) goto L_0x0020
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L_0x0020
            java.lang.String r1 = r1.toString()
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            java.lang.String r0 = com.tplink.apps.extensions.talkback.d.b(r0, r1)
            if (r0 == 0) goto L_0x002b
            r3.setError((java.lang.CharSequence) r0)
            goto L_0x002e
        L_0x002b:
            r2.N1(r3)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.L1(com.tplink.design.text.TPTextField):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r2 = r2.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M1(com.tplink.design.text.TPTextField r4) {
        /*
            r3 = this;
            android.widget.EditText r0 = r4.getEditText()
            if (r0 == 0) goto L_0x0046
            android.content.Context r1 = r3.requireContext()
            java.lang.String r2 = "requireContext()"
            kotlin.jvm.internal.f0.o(r1, r2)
            android.widget.EditText r2 = r4.getEditText()
            if (r2 == 0) goto L_0x0020
            android.text.Editable r2 = r2.getText()
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = r2.toString()
            goto L_0x0021
        L_0x0020:
            r2 = 0
        L_0x0021:
            java.lang.String r1 = com.tplink.apps.extensions.talkback.d.c(r1, r2)
            if (r1 == 0) goto L_0x002b
            r4.setError((java.lang.CharSequence) r1)
            goto L_0x0046
        L_0x002b:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r1 = r3.U1()
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = r1.l(r0)
            if (r0 != 0) goto L_0x0046
            int r0 = com.tplink.apps.design.c.k.common_invalid_format
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.M1(com.tplink.design.text.TPTextField):void");
    }

    private final void N1(TPTextField tPTextField) {
        if (U1().l(tPTextField.getText())) {
            LanSettingsViewModel U1 = U1();
            EditText editText = tPTextField.getEditText();
            if (!U1.M(String.valueOf(editText != null ? editText.getText() : null))) {
                return;
            }
        }
        tPTextField.setError((CharSequence) getString(c.k.common_invalid_format));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.f34944c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean O1() {
        /*
            r5 = this;
            s7.p r0 = r5.f32149q
            r1 = 0
            if (r0 == 0) goto L_0x000e
            com.tplink.design.text.TPTextField r0 = r0.f34944c
            if (r0 == 0) goto L_0x000e
            java.lang.String r0 = r0.getText()
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            s7.p r2 = r5.f32149q
            if (r2 == 0) goto L_0x001c
            com.tplink.design.text.TPTextField r2 = r2.f34943b
            if (r2 == 0) goto L_0x001c
            java.lang.String r2 = r2.getText()
            goto L_0x001d
        L_0x001c:
            r2 = r1
        L_0x001d:
            s7.p r3 = r5.f32149q
            if (r3 == 0) goto L_0x002a
            com.tplink.design.text.TPTextField r3 = r3.f34945d
            if (r3 == 0) goto L_0x002a
            java.lang.String r3 = r3.getText()
            goto L_0x002b
        L_0x002a:
            r3 = r1
        L_0x002b:
            s7.p r4 = r5.f32149q
            if (r4 == 0) goto L_0x0037
            com.tplink.design.text.TPTextField r4 = r4.f34946e
            if (r4 == 0) goto L_0x0037
            java.lang.String r1 = r4.getText()
        L_0x0037:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r4 = r5.U1()
            boolean r0 = r4.M(r0)
            if (r0 != 0) goto L_0x0062
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r0 = r5.U1()
            boolean r0 = r0.M(r2)
            if (r0 != 0) goto L_0x0062
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r0 = r5.U1()
            boolean r0 = r0.M(r3)
            if (r0 != 0) goto L_0x0062
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r0 = r5.U1()
            boolean r0 = r0.M(r1)
            if (r0 == 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r0 = 0
            goto L_0x0063
        L_0x0062:
            r0 = 1
        L_0x0063:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.O1():boolean");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r1 = r10.f32149q;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P1() {
        /*
            r10 = this;
            android.view.MenuItem r0 = r10.f32148p
            if (r0 != 0) goto L_0x0005
            goto L_0x0057
        L_0x0005:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r1 = r10.U1()
            boolean r1 = r1.q()
            r2 = 0
            if (r1 == 0) goto L_0x0054
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r1 = r10.U1()
            java.lang.String r1 = r1.A()
            java.lang.String r3 = "static"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            r3 = 1
            if (r1 == 0) goto L_0x0050
            s7.p r1 = r10.f32149q
            if (r1 == 0) goto L_0x004e
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r4 = r10.U1()
            com.tplink.design.text.TPTextField r5 = r1.f34944c
            java.lang.String r5 = r5.getText()
            com.tplink.design.text.TPTextField r6 = r1.f34947f
            java.lang.String r6 = r6.getText()
            com.tplink.design.text.TPTextField r7 = r1.f34943b
            java.lang.String r7 = r7.getText()
            com.tplink.design.text.TPTextField r8 = r1.f34945d
            java.lang.String r8 = r8.getText()
            com.tplink.design.text.TPTextField r1 = r1.f34946e
            java.lang.String r9 = r1.getText()
            boolean r1 = r4.k(r5, r6, r7, r8, r9)
            if (r1 != r3) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r1 = r2
            goto L_0x0051
        L_0x0050:
            r1 = r3
        L_0x0051:
            if (r1 == 0) goto L_0x0054
            r2 = r3
        L_0x0054:
            r0.setEnabled(r2)
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.P1():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        r1 = r1.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q1(com.tplink.design.text.TPTextField r3) {
        /*
            r2 = this;
            android.widget.EditText r0 = r3.getEditText()
            if (r0 == 0) goto L_0x002e
            android.content.Context r0 = r2.requireContext()
            java.lang.String r1 = "requireContext()"
            kotlin.jvm.internal.f0.o(r0, r1)
            android.widget.EditText r1 = r3.getEditText()
            if (r1 == 0) goto L_0x0020
            android.text.Editable r1 = r1.getText()
            if (r1 == 0) goto L_0x0020
            java.lang.String r1 = r1.toString()
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            java.lang.String r0 = com.tplink.apps.extensions.talkback.d.c(r0, r1)
            if (r0 == 0) goto L_0x002b
            r3.setError((java.lang.CharSequence) r0)
            goto L_0x002e
        L_0x002b:
            r2.N1(r3)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.Q1(com.tplink.design.text.TPTextField):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        r2 = (r2 = (r2 = r2.f34947f).getEditText()).getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void R1(com.tplink.design.text.TPTextField r4) {
        /*
            r3 = this;
            android.widget.EditText r0 = r4.getEditText()
            if (r0 == 0) goto L_0x006a
            android.content.Context r1 = r3.requireContext()
            java.lang.String r2 = "requireContext()"
            kotlin.jvm.internal.f0.o(r1, r2)
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x0028
            com.tplink.design.text.TPTextField r2 = r2.f34947f
            if (r2 == 0) goto L_0x0028
            android.widget.EditText r2 = r2.getEditText()
            if (r2 == 0) goto L_0x0028
            android.text.Editable r2 = r2.getText()
            if (r2 == 0) goto L_0x0028
            java.lang.String r2 = r2.toString()
            goto L_0x0029
        L_0x0028:
            r2 = 0
        L_0x0029:
            java.lang.String r1 = com.tplink.apps.extensions.talkback.d.e(r1, r2)
            if (r1 == 0) goto L_0x0033
            r4.setError((java.lang.CharSequence) r1)
            goto L_0x006a
        L_0x0033:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r1 = r3.U1()
            android.text.Editable r2 = r0.getText()
            java.lang.String r2 = r2.toString()
            boolean r1 = r1.t(r2)
            if (r1 == 0) goto L_0x0061
            boolean r1 = r3.O1()
            if (r1 == 0) goto L_0x004c
            goto L_0x0061
        L_0x004c:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r1 = r3.U1()
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = r1.O(r0)
            if (r0 == 0) goto L_0x006a
            int r0 = com.tplink.apps.feature.ip.c.e.mp_wl_subnetmask_single_host_error
            goto L_0x0063
        L_0x0061:
            int r0 = com.tplink.apps.design.c.k.common_invalid_format
        L_0x0063:
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.R1(com.tplink.design.text.TPTextField):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.f34947f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S1() {
        /*
            r3 = this;
            s7.p r0 = r3.f32149q
            r1 = 0
            if (r0 == 0) goto L_0x000e
            com.tplink.design.text.TPTextField r0 = r0.f34947f
            if (r0 == 0) goto L_0x000e
            java.lang.String r0 = r0.getText()
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r2 = r3.U1()
            boolean r2 = r2.t(r0)
            if (r2 == 0) goto L_0x0037
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel r2 = r3.U1()
            boolean r0 = r2.O(r0)
            if (r0 != 0) goto L_0x0037
            boolean r0 = r3.O1()
            if (r0 != 0) goto L_0x0037
            s7.p r0 = r3.f32149q
            if (r0 == 0) goto L_0x0030
            com.tplink.design.text.TPTextField r0 = r0.f34947f
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            if (r0 != 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            r0.setError((java.lang.CharSequence) r1)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.S1():void");
    }

    private final int T1() {
        return f0.g(U1().A(), "dynamic") ? c.e.mp_wl_dynamic_ip : c.e.mp_wl_static_ip;
    }

    /* access modifiers changed from: private */
    public final LanSettingsViewModel U1() {
        return (LanSettingsViewModel) this.f32147o.getValue();
    }

    private final void V1() {
        s7.p pVar = this.f32149q;
        if (pVar != null) {
            TPTextField tPTextField = pVar.f34944c;
            f0.o(tPTextField, "tfStaticIp");
            d2(tPTextField);
            TPTextField tPTextField2 = pVar.f34947f;
            f0.o(tPTextField2, "tfStaticSubnetMask");
            d2(tPTextField2);
            TPTextField tPTextField3 = pVar.f34943b;
            f0.o(tPTextField3, "tfStaticDefaultGateway");
            d2(tPTextField3);
            TPTextField tPTextField4 = pVar.f34945d;
            f0.o(tPTextField4, "tfStaticPrimaryDns");
            d2(tPTextField4);
            TPTextField tPTextField5 = pVar.f34946e;
            f0.o(tPTextField5, "tfStaticSecondDns");
            d2(tPTextField5);
            TPTextField tPTextField6 = pVar.f34944c;
            f0.o(tPTextField6, "tfStaticIp");
            I1(tPTextField6);
            TPTextField tPTextField7 = pVar.f34947f;
            f0.o(tPTextField7, "tfStaticSubnetMask");
            I1(tPTextField7);
            TPTextField tPTextField8 = pVar.f34943b;
            f0.o(tPTextField8, "tfStaticDefaultGateway");
            I1(tPTextField8);
            TPTextField tPTextField9 = pVar.f34945d;
            f0.o(tPTextField9, "tfStaticPrimaryDns");
            I1(tPTextField9);
            TPTextField tPTextField10 = pVar.f34946e;
            f0.o(tPTextField10, "tfStaticSecondDns");
            I1(tPTextField10);
        }
    }

    private final void W1() {
        Y1();
        V1();
        a2();
        ((j) N0()).f34911d.f22378b.setTitle(getString(c.e.mp_wl_lan_settings));
        boolean z10 = true;
        setHasOptionsMenu(true);
        ((j) N0()).f34909b.setOnClickListener(new u0(this));
        s7.p pVar = this.f32149q;
        if (pVar != null) {
            String x10 = U1().x();
            if (x10 != null) {
                if (x10.length() > 0) {
                    pVar.f34944c.setText(x10);
                }
            }
            String H = U1().H();
            if (H != null) {
                if (H.length() > 0) {
                    pVar.f34947f.setText(H);
                }
            }
            String w10 = U1().w();
            if (w10 != null) {
                if (w10.length() > 0) {
                    pVar.f34943b.setText(w10);
                }
            }
            String C = U1().C();
            if (C != null) {
                if (C.length() > 0) {
                    pVar.f34945d.setText(C);
                }
            }
            String G = U1().G();
            if (G != null) {
                if (G.length() <= 0) {
                    z10 = false;
                }
                if (z10) {
                    pVar.f34946e.setText(G);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X1(LanSettingsApEditFragment lanSettingsApEditFragment, View view) {
        if (f32146s == null) {
            f32146s = new sb.c();
        }
        if (!f32146s.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApEditFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(lanSettingsApEditFragment, "this$0");
            lanSettingsApEditFragment.U1().u().n(LanSettingsViewModel.f32288x);
        }
    }

    private final void Y1() {
        j jVar = (j) N0();
        jVar.f34912e.setOnInflateListener(new s0(this));
        jVar.f34912e.inflate();
        ViewStub viewStub = jVar.f34912e;
        f0.o(viewStub, "viewstubStaticip");
        viewStub.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void Z1(LanSettingsApEditFragment lanSettingsApEditFragment, ViewStub viewStub, View view) {
        f0.p(lanSettingsApEditFragment, "this$0");
        lanSettingsApEditFragment.f32149q = s7.p.a(view);
    }

    /* access modifiers changed from: private */
    public final void a2() {
        ((j) N0()).f34909b.setContentText(T1());
        ViewStub viewStub = ((j) N0()).f34912e;
        f0.o(viewStub, "viewBinding.viewstubStaticip");
        viewStub.setVisibility(f0.g(U1().A(), "dynamic") ^ true ? 0 : 8);
    }

    private final void b2() {
        new x2.b(requireContext()).n(getString(c.e.mp_wl_reboot_network_note)).B(c.k.common_continue, new t0(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void c2(LanSettingsApEditFragment lanSettingsApEditFragment, DialogInterface dialogInterface, int i10) {
        f0.p(lanSettingsApEditFragment, "this$0");
        lanSettingsApEditFragment.U1().S();
    }

    private final void d2(TPTextField tPTextField) {
        EditText editText = tPTextField.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new r0(this, tPTextField));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0098, code lost:
        if (r5.equals(r6) == true) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        r2 = r2.f34947f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e2(com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment r3, com.tplink.design.text.TPTextField r4, android.view.View r5, boolean r6) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "$this_setFocusChangeListener"
            kotlin.jvm.internal.f0.p(r4, r0)
            if (r6 != 0) goto L_0x00a9
            r6 = 0
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x0027
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x001e
            com.tplink.design.text.TPTextField r2 = r2.f34947f
            if (r2 == 0) goto L_0x001e
            android.widget.EditText r2 = r2.getEditText()
            goto L_0x001f
        L_0x001e:
            r2 = r6
        L_0x001f:
            boolean r2 = r5.equals(r2)
            if (r2 != r0) goto L_0x0027
            r2 = r0
            goto L_0x0028
        L_0x0027:
            r2 = r1
        L_0x0028:
            if (r2 == 0) goto L_0x002f
            r3.R1(r4)
            goto L_0x00a9
        L_0x002f:
            if (r5 == 0) goto L_0x0047
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x003e
            com.tplink.design.text.TPTextField r2 = r2.f34944c
            if (r2 == 0) goto L_0x003e
            android.widget.EditText r2 = r2.getEditText()
            goto L_0x003f
        L_0x003e:
            r2 = r6
        L_0x003f:
            boolean r2 = r5.equals(r2)
            if (r2 != r0) goto L_0x0047
            r2 = r0
            goto L_0x0048
        L_0x0047:
            r2 = r1
        L_0x0048:
            if (r2 == 0) goto L_0x004f
            r3.Q1(r4)
            goto L_0x00a9
        L_0x004f:
            if (r5 == 0) goto L_0x0067
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x005e
            com.tplink.design.text.TPTextField r2 = r2.f34945d
            if (r2 == 0) goto L_0x005e
            android.widget.EditText r2 = r2.getEditText()
            goto L_0x005f
        L_0x005e:
            r2 = r6
        L_0x005f:
            boolean r2 = r5.equals(r2)
            if (r2 != r0) goto L_0x0067
            r2 = r0
            goto L_0x0068
        L_0x0067:
            r2 = r1
        L_0x0068:
            if (r2 != 0) goto L_0x00a6
            if (r5 == 0) goto L_0x0082
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x0079
            com.tplink.design.text.TPTextField r2 = r2.f34946e
            if (r2 == 0) goto L_0x0079
            android.widget.EditText r2 = r2.getEditText()
            goto L_0x007a
        L_0x0079:
            r2 = r6
        L_0x007a:
            boolean r2 = r5.equals(r2)
            if (r2 != r0) goto L_0x0082
            r2 = r0
            goto L_0x0083
        L_0x0082:
            r2 = r1
        L_0x0083:
            if (r2 == 0) goto L_0x0086
            goto L_0x00a6
        L_0x0086:
            if (r5 == 0) goto L_0x009b
            s7.p r2 = r3.f32149q
            if (r2 == 0) goto L_0x0094
            com.tplink.design.text.TPTextField r2 = r2.f34943b
            if (r2 == 0) goto L_0x0094
            android.widget.EditText r6 = r2.getEditText()
        L_0x0094:
            boolean r5 = r5.equals(r6)
            if (r5 != r0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r0 = r1
        L_0x009c:
            if (r0 == 0) goto L_0x00a2
            r3.L1(r4)
            goto L_0x00a9
        L_0x00a2:
            r3.M1(r4)
            goto L_0x00a9
        L_0x00a6:
            r3.K1(r4)
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment.e2(com.tplink.apps.feature.lan.ip.lanip.view.LanSettingsApEditFragment, com.tplink.design.text.TPTextField, android.view.View, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void f2() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((j) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.save_fail_note, getString(c.e.mp_wl_lan_settings));
        f0.o(string, "getString(\n             …n_settings)\n            )");
        companion.b(b10, string, LanSettingsApEditFragment$showSaveFail$1.f32152a);
    }

    /* access modifiers changed from: private */
    public final void g2(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32148p;
        if (menuItem2 != null) {
            menuItem2.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
    }

    /* access modifiers changed from: private */
    public final void h2(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32148p;
        if (menuItem2 != null) {
            menuItem2.setActionView((View) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j c10 = j.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return U1().q();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((j) N0()).f34911d.f22378b);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        W1();
        SingleLiveEvent<Boolean> D = U1().D();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        D.j(viewLifecycleOwner, new p0(new LanSettingsApEditFragment$subscribeViewModel$1(this)));
        SingleLiveEvent2<Boolean> F = U1().F();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        F.j(viewLifecycleOwner2, new q0(new LanSettingsApEditFragment$subscribeViewModel$2(this)));
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_save, menu);
        this.f32148p = menu.findItem(c.g.common_save);
        P1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            com.tplink.apps.extensions.inputmethod.a.c(requireContext(), requireView().getWindowToken());
            if (U1().o()) {
                b2();
            } else {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                String string = getString(c.e.mp_wl_ip_gateway_not_in_same_segment_note);
                f0.o(string, "getString(R.string.mp_wl…not_in_same_segment_note)");
                ConstraintLayout b10 = ((j) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                companion.h(string, b10);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
