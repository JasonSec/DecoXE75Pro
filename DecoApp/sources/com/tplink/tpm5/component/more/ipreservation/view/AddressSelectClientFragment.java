package com.tplink.tpm5.component.more.ipreservation.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.ipreservation.adapter.i;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import gk.bn;
import java.util.ArrayList;
import java.util.List;
import jh.f0;

public class AddressSelectClientFragment extends BaseMvvmModalSheet<bn> {
    private bn V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public f0 f63473b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public i f63474i2;

    /* renamed from: v2  reason: collision with root package name */
    private final List<IpReservationItem> f63475v2 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public final List<IpReservationItem> f63476w2 = new ArrayList();

    class a implements i.b {
        a() {
        }

        public void a(View view) {
        }

        public void b(View view) {
            IpReservationItem ipReservationItem = (IpReservationItem) view.getTag();
            if (((TPThreeLineItemView) view).getActionCheckbox().isChecked()) {
                AddressSelectClientFragment.this.f63476w2.add(ipReservationItem);
            } else {
                AddressSelectClientFragment.this.f63476w2.remove(ipReservationItem);
            }
            AddressSelectClientFragment.this.f63474i2.B(AddressSelectClientFragment.this.f63476w2.size() < AddressSelectClientFragment.this.f63473b2.o());
            AddressSelectClientFragment.this.G3();
        }
    }

    private void A3() {
        this.f63473b2.j(this.f63476w2);
    }

    private void B3() {
        this.V1.f80806e.setLoading(true);
        i iVar = new i(requireContext(), this.f63475v2, 1);
        this.f63474i2 = iVar;
        iVar.y(new a());
        this.f63474i2.setHasStableIds(true);
        this.V1.f80804c.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.V1.f80804c.setAdapter(this.f63474i2);
        H3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        A3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(List list) {
        this.f63475v2.clear();
        this.V1.f80806e.setLoading(false);
        if (list != null) {
            this.f63475v2.addAll(list);
        }
        this.f63474i2.notifyDataSetChanged();
        H3();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0049, code lost:
        if (W0() != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005b, code lost:
        if (W0() != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007c, code lost:
        if (W0() != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008e, code lost:
        if (W0() != null) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (W0() != null) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void E3(java.lang.Integer r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0013
            android.content.Context r4 = r3.requireContext()
            r0 = 2131690472(0x7f0f03e8, float:1.9009989E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 0
            com.tplink.design.dialog.b.o(r4, r1, r1, r0)
            goto L_0x0091
        L_0x0013:
            com.tplink.design.dialog.b.d()
            int r4 = r4.intValue()
            r0 = -2402(0xfffffffffffff69e, float:NaN)
            r1 = 0
            if (r4 == r0) goto L_0x007f
            r0 = -2401(0xfffffffffffff69f, float:NaN)
            if (r4 == r0) goto L_0x006d
            if (r4 == 0) goto L_0x0069
            switch(r4) {
                case -2406: goto L_0x004c;
                case -2405: goto L_0x003a;
                case -2404: goto L_0x0091;
                default: goto L_0x0028;
            }
        L_0x0028:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0065
            goto L_0x005d
        L_0x003a:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131958749(0x7f131bdd, float:1.9554119E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0065
            goto L_0x005d
        L_0x004c:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131951810(0x7f1300c2, float:1.9540045E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0065
        L_0x005d:
            com.tplink.design.topbar.TPTopBar r1 = r3.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x0065:
            nk.b.B(r4, r0, r1)
            goto L_0x0091
        L_0x0069:
            r3.dismiss()
            goto L_0x0091
        L_0x006d:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131951804(0x7f1300bc, float:1.9540033E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0065
            goto L_0x005d
        L_0x007f:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131958385(0x7f131a71, float:1.955338E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x0065
            goto L_0x005d
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ipreservation.view.AddressSelectClientFragment.E3(java.lang.Integer):void");
    }

    private void F3() {
        this.f63473b2.p().j(getViewLifecycleOwner(), new o0(this));
        this.f63473b2.n().j(getViewLifecycleOwner(), new p0(this));
    }

    /* access modifiers changed from: private */
    public void G3() {
        String str;
        int size = this.f63476w2.size();
        if (this.f63476w2.isEmpty()) {
            h2(Boolean.FALSE);
            str = getString(R.string.common_save);
        } else {
            h2(Boolean.TRUE);
            str = getString(R.string.common_save) + getString(R.string.common_num_with_parenthesis, Integer.valueOf(size));
        }
        n2(str);
        if (size == 1) {
            this.V1.getRoot().announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
            return;
        }
        this.V1.getRoot().announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(size)));
    }

    private void H3() {
        View view;
        if (this.f63475v2.isEmpty()) {
            this.V1.f80804c.setVisibility(8);
            view = this.V1.f80805d;
        } else {
            this.V1.f80805d.setVisibility(8);
            view = this.V1.f80804c;
        }
        view.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.advanced_mac_clone_select_client));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new n0(this));
        S1(Integer.valueOf(R.layout.sheet_client_address_select));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63473b2 = (f0) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(f0.class);
        B3();
        F3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public bn G2(@NonNull View view, @Nullable Bundle bundle) {
        bn a10 = bn.a(view);
        this.V1 = a10;
        return a10;
    }
}
