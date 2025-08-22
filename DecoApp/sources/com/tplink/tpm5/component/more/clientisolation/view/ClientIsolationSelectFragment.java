package com.tplink.tpm5.component.more.clientisolation.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.b;
import gk.u8;
import java.util.ArrayList;
import java.util.List;
import jg.h;
import kg.a;
import lg.r;
import sb.c;
import sb.d;

public class ClientIsolationSelectFragment extends BaseMvvmModalSheet<u8> {
    public static final int O2 = -1;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f61868x2 = 1;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f61869y2 = 0;
    private boolean V1 = false;

    /* renamed from: b2  reason: collision with root package name */
    private h f61870b2;

    /* renamed from: i2  reason: collision with root package name */
    private h f61871i2;

    /* renamed from: v2  reason: collision with root package name */
    private r f61872v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f61873w2;

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        if (W0() != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        if (W0() != null) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void C3(java.lang.Integer r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x000a
            androidx.fragment.app.FragmentActivity r4 = r3.requireActivity()
            com.tplink.design.dialog.b.l(r4)
            goto L_0x004d
        L_0x000a:
            com.tplink.design.dialog.b.d()
            int r0 = r4.intValue()
            if (r0 != 0) goto L_0x0017
            r3.dismiss()
            goto L_0x004d
        L_0x0017:
            int r4 = r4.intValue()
            r0 = 1
            r1 = 0
            if (r4 != r0) goto L_0x0031
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131952668(0x7f13041c, float:1.9541785E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x004a
            goto L_0x0042
        L_0x0031:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x004a
        L_0x0042:
            com.tplink.design.topbar.TPTopBar r1 = r3.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x004a:
            nk.b.B(r4, r0, r1)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.clientisolation.view.ClientIsolationSelectFragment.C3(java.lang.Integer):void");
    }

    private void D3() {
        h hVar = new h();
        this.f61870b2 = hVar;
        hVar.o(new q(this));
        ((u8) this.Y).f85656f.setAdapter(this.f61870b2);
        h hVar2 = new h();
        this.f61871i2 = hVar2;
        hVar2.o(new r(this));
        ((u8) this.Y).f85659i.setAdapter(this.f61871i2);
        ((u8) this.Y).f85657g.getAction().setOnClickListener(new s(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f61873w2 == null) {
            this.f61873w2 = new c();
        }
        if (!this.f61873w2.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationSelectFragment", "lambda$initView$3", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f61873w2 == null) {
            this.f61873w2 = new c();
        }
        if (!this.f61873w2.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationSelectFragment", "lambda$initView$4", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f61873w2 == null) {
            this.f61873w2 = new c();
        }
        if (!this.f61873w2.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientIsolationSelectFragment", "lambda$initView$5", new Object[]{view}))) {
            if (this.V1) {
                this.f61870b2.g();
                ((u8) this.Y).f85657g.getAction().setText(R.string.m6_automation_add_new_task_trigger_select_all);
                this.V1 = false;
            } else {
                this.f61870b2.m();
                ((u8) this.Y).f85657g.getAction().setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
                this.V1 = true;
            }
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J3() {
        String charSequence = ((u8) this.Y).f85660j.getTitle().getText().toString();
        return charSequence.replace(b.K, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.client_isolation_num_of_total) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replace("(", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replace(")", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private void K3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (a next : this.f61870b2.h()) {
            if (next.h() != null) {
                arrayList.add(next.h());
            } else if (next.e() != null) {
                arrayList2.add(next.e());
            }
        }
        for (a next2 : this.f61871i2.h()) {
            if (next2.h() != null) {
                arrayList.add(next2.h());
            } else if (next2.e() != null) {
                arrayList2.add(next2.e());
            }
        }
        this.f61872v2.w(arrayList, arrayList2);
    }

    private void L3() {
        this.f61872v2.k().j(getViewLifecycleOwner(), new t(this));
        this.f61872v2.l().j(getViewLifecycleOwner(), new u(this));
        this.f61872v2.m().j(getViewLifecycleOwner(), new v(this));
    }

    /* access modifiers changed from: private */
    public void M3(List<a> list) {
        int i10 = 8;
        if (list == null || list.isEmpty()) {
            ((u8) this.Y).f85655e.setVisibility(8);
            T t10 = this.Y;
            TPBlankView tPBlankView = ((u8) t10).f85654d;
            if (((u8) t10).f85658h.getVisibility() != 0) {
                i10 = 0;
            }
            tPBlankView.setVisibility(i10);
            return;
        }
        ((u8) this.Y).f85655e.setVisibility(0);
        ((u8) this.Y).f85654d.setVisibility(8);
        this.f61870b2.n(list);
        ((u8) this.Y).f85657g.getTitle().setText(getString(R.string.common_isolate_devices_num, getString(R.string.wireless_iot_network), 0, Integer.valueOf(list.size())));
    }

    private void N3() {
        ((u8) this.Y).f85657g.getTitle().setText(getString(R.string.common_isolate_devices_num, getString(R.string.wireless_iot_network), Integer.valueOf(this.f61870b2.h().size()), Integer.valueOf(this.f61870b2.getItemCount())));
        ((u8) this.Y).f85660j.getTitle().setText(getString(R.string.common_isolate_devices_num, getString(R.string.wireless_main_network), Integer.valueOf(this.f61871i2.h().size()), Integer.valueOf(this.f61871i2.getItemCount())));
        h2(Boolean.valueOf(!this.f61870b2.h().isEmpty() || !this.f61871i2.h().isEmpty()));
        int size = this.f61870b2.h().size() + this.f61871i2.h().size();
        n2(getString(R.string.common_add) + getString(R.string.common_num_with_parenthesis, Integer.valueOf(size)));
        if (size == 1) {
            ((u8) this.Y).f85659i.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
        } else {
            ((u8) this.Y).f85659i.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(size)));
        }
    }

    /* access modifiers changed from: private */
    public void O3(List<a> list) {
        int i10 = 8;
        if (list == null || list.isEmpty()) {
            ((u8) this.Y).f85658h.setVisibility(8);
            T t10 = this.Y;
            TPBlankView tPBlankView = ((u8) t10).f85654d;
            if (((u8) t10).f85655e.getVisibility() != 0) {
                i10 = 0;
            }
            tPBlankView.setVisibility(i10);
            return;
        }
        ((u8) this.Y).f85658h.setVisibility(0);
        ((u8) this.Y).f85654d.setVisibility(8);
        this.f61871i2.n(list);
        ((u8) this.Y).f85660j.getTitle().setText(getString(R.string.common_isolate_devices_num, getString(R.string.wireless_main_network), 0, Integer.valueOf(list.size())));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public u8 G2(@NonNull View view, @Nullable Bundle bundle) {
        return u8.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.address_select_title));
        o2(Integer.valueOf(R.string.common_add));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.fragment_client_isolation_select));
        b2(new x(this));
        V1(new y(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f61872v2 = (r) new w0((a1) this, (w0.b) new i((Fragment) this)).a(r.class);
        D3();
        L3();
        g.g(((u8) this.Y).f85660j.getTitle()).r(new w(this));
    }
}
