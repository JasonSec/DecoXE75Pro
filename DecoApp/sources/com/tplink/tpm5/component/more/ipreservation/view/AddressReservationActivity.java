package com.tplink.tpm5.component.more.ipreservation.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.design.extentions.f;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.ipreservation.adapter.i;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import ej.b;
import gk.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jh.w;
import kotlin.d1;
import sb.c;
import sb.d;

public class AddressReservationActivity extends BaseActivity<k> {

    /* renamed from: i1  reason: collision with root package name */
    private static final int f63469i1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f63470v1 = 1;
    private final List<IpReservationItem> Q = new ArrayList();
    private i S = null;
    private IpReservationItem W = null;
    private boolean X = false;
    /* access modifiers changed from: private */
    public k Y;
    /* access modifiers changed from: private */
    public w Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private c f63471b1;

    class a implements i.b {
        a() {
        }

        public void a(View view) {
            if (AddressReservationActivity.this.Z.t()) {
                AddressReservationActivity addressReservationActivity = AddressReservationActivity.this;
                addressReservationActivity.onPageReadOnly(addressReservationActivity.Y.getRoot());
            } else if (AddressReservationActivity.this.Z.u()) {
                Intent intent = new Intent(AddressReservationActivity.this, AddressCustomDetailActivity.class);
                intent.putExtra(AddressReservationFragment.f32367t, (Parcelable) view.getTag());
                AddressReservationActivity.this.startActivity(intent);
            }
        }

        public void b(View view) {
            if (AddressReservationActivity.this.Z.t()) {
                AddressReservationActivity addressReservationActivity = AddressReservationActivity.this;
                addressReservationActivity.onPageReadOnly(addressReservationActivity.Y.getRoot());
                return;
            }
            Intent intent = new Intent(AddressReservationActivity.this, AddressDetailActivity.class);
            intent.putExtra(AddressReservationFragment.f32367t, (Parcelable) view.getTag());
            AddressReservationActivity.this.startActivity(intent);
        }
    }

    private void F2(@NonNull List<IpReservationItem> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (IpReservationItem next : list) {
            if (next.m() != null) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        this.Q.addAll(arrayList);
        if (!arrayList2.isEmpty()) {
            this.Q.add(new IpReservationItem());
            this.Q.addAll(arrayList2);
        }
    }

    private void H2() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59242x0, a.c.T2);
        new AddressSelectClientFragment().show(B0(), AddressSelectClientFragment.class.getName());
    }

    private void I2() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59242x0, a.c.T2);
        new AddressAddCustomFragment().show(B0(), AddressAddCustomFragment.class.getName());
    }

    private void J2(int i10) {
        if (i10 == 0) {
            H2();
        } else if (i10 == 1) {
            I2();
        }
    }

    private void K2() {
        l2(R.string.address_reservation_title);
        this.Y.f83069e.f81672b.setGravity(17);
        i iVar = new i(this, this.Q, 0);
        this.S = iVar;
        iVar.y(new a());
        this.S.A(new m0(this));
        this.S.z(new a0(this));
        this.Y.f83067c.setAdapter(this.S);
        this.Y.f83066b.setBlankActionClickListener(new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L2(View view) {
        if (this.Z.t()) {
            onPageReadOnly(this.Y.getRoot());
            return true;
        }
        Z2((IpReservationItem) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.f63471b1 == null) {
            this.f63471b1 = new c();
        }
        if (!this.f63471b1.b(d.b("com/tplink/tpm5/component/more/ipreservation/view/AddressReservationActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Z.t()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                Z2((IpReservationItem) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f63471b1 == null) {
            this.f63471b1 = new c();
        }
        if (!this.f63471b1.b(d.b("com/tplink/tpm5/component/more/ipreservation/view/AddressReservationActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.Z.t()) {
                onPageReadOnly(this.Y.getRoot());
            } else {
                W2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(List list, List list2, androidx.appcompat.app.c cVar) {
        RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
        b bVar = new b(list, list2);
        bVar.i(new k0(this, cVar));
        if (recyclerView != null) {
            recyclerView.setAdapter(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(androidx.appcompat.app.c cVar, int i10) {
        J2(i10);
        cVar.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(IpReservationItem ipReservationItem, DialogInterface dialogInterface, int i10) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59242x0, a.c.U2);
        this.W = ipReservationItem;
        this.Z.H(ipReservationItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 T2() {
        this.Z.m(this.W);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 U2(TPSnackBar.a aVar) {
        aVar.F(getResources().getString(R.string.common_undo));
        aVar.T(new c0(this));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(List list) {
        this.Q.clear();
        if (list != null) {
            F2(list);
        }
        if (this.S != null) {
            d3();
        }
    }

    private void W2() {
        f.o(new x2.b(this).L(R.layout.layout_vpn_type_select), new j0(this, Arrays.asList(new String[]{getString(R.string.address_reservation_select_from_client), getString(R.string.location_custom)}), Arrays.asList(new Integer[]{0, 1}))).show();
    }

    /* access modifiers changed from: private */
    public void X2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (!booleanValue) {
            nk.b.D(getString(R.string.common_failed), this.Y.getRoot());
        }
    }

    private void Y2() {
        new x2.b(this).n(getString(R.string.parent_control_reach_limit, new Object[]{Integer.valueOf(this.Z.s())})).B(R.string.common_ok, new l0()).O();
    }

    private void Z2(IpReservationItem ipReservationItem) {
        new x2.b(this).m(R.string.address_reservation_delete_item).B(R.string.common_delete, new z(this, ipReservationItem)).r(R.string.common_cancel, new e0()).O();
    }

    /* access modifiers changed from: private */
    public void a3(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            b3();
        } else {
            nk.b.D(getString(R.string.common_failed), this.Y.getRoot());
        }
    }

    private void b3() {
        TPSnackBar.p(this.Y.getRoot(), getString(R.string.common_unbound), new d0(this));
    }

    private void c3() {
        this.Z.q().j(this, new f0(this));
        this.Z.r().j(this, new g0(this));
        this.Z.n().j(this, new h0(this));
        this.Z.o().j(this, new i0(this));
    }

    private void d3() {
        if (this.X) {
            this.Y.f83066b.setLoading(false);
        }
        i iVar = this.S;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
        if (this.Q.isEmpty()) {
            this.Y.f83066b.setVisibility(0);
            if (this.Z.t()) {
                this.Y.f83069e.getRoot().setVisibility(0);
            }
            this.Y.f83068d.setVisibility(8);
            this.Y.f83070f.getRoot().setVisibility(8);
            return;
        }
        this.Y.f83066b.setVisibility(8);
        this.Y.f83069e.getRoot().setVisibility(8);
        this.Y.f83068d.setVisibility(0);
        if (this.Z.t()) {
            this.Y.f83070f.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void e3(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            this.X = true;
            d3();
            return;
        }
        this.Y.f83066b.setVisibility(0);
        this.Y.f83066b.setLoading(true);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.M;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G2 */
    public k t1(@Nullable Bundle bundle) {
        k c10 = k.c(getLayoutInflater());
        this.Y = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.Z = (w) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(w.class);
        K2();
        c3();
        this.Z.p();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.Z.t()) {
            onPageReadOnly(this.Y.getRoot());
            return true;
        } else if (this.Z.v()) {
            Y2();
            return true;
        } else {
            W2();
            return true;
        }
    }
}
