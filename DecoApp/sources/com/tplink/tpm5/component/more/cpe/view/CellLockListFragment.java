package com.tplink.tpm5.component.more.cpe.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.d;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockNrBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import gk.r8;
import java.util.ArrayList;
import java.util.List;
import sb.c;

public class CellLockListFragment extends BaseFragment<r8> {

    /* renamed from: p  reason: collision with root package name */
    private static final String f62069p = "cellLockParamType";

    /* renamed from: l  reason: collision with root package name */
    private d f62070l;

    /* renamed from: m  reason: collision with root package name */
    private r f62071m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f62072n = false;

    /* renamed from: o  reason: collision with root package name */
    private c f62073o;

    private void s1() {
        u1(this.f62071m.i() != null);
        List arrayList = new ArrayList();
        CellLockNrBean k10 = this.f62071m.k();
        if (k10 != null) {
            arrayList = k10.getSortedBandList();
        }
        d dVar = new d(arrayList, this.f62071m.i());
        this.f62070l = dVar;
        dVar.setHasStableIds(true);
        this.f62070l.j(new m0(this));
        ((r8) this.f21616j).f84955b.setAdapter(this.f62070l);
        ((r8) this.f21616j).f84955b.setLayoutManager(new LinearLayoutManager(requireContext()));
    }

    private void t1() {
        u1(this.f62071m.r() != null);
        ArrayList arrayList = new ArrayList();
        CellLockNrBean k10 = this.f62071m.k();
        if (!(k10 == null || this.f62071m.i() == null)) {
            for (Integer num : k10.getSortedScsList(this.f62071m.i())) {
                arrayList.add(num.toString() + getString(R.string.cell_lock_scs_unit_suffix));
            }
        }
        d dVar = new d(arrayList, this.f62071m.r() + getString(R.string.cell_lock_scs_unit_suffix));
        this.f62070l = dVar;
        dVar.setHasStableIds(true);
        this.f62070l.j(new l0(this));
        ((r8) this.f21616j).f84955b.setAdapter(this.f62070l);
        ((r8) this.f21616j).f84955b.setLayoutManager(new LinearLayoutManager(requireContext()));
    }

    private void u1(boolean z10) {
        if ((getParentFragment() instanceof CellLockContainerFragment) && getParentFragment().isAdded()) {
            CellLockContainerFragment cellLockContainerFragment = (CellLockContainerFragment) getParentFragment();
            cellLockContainerFragment.J3(this.f62072n ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start);
            cellLockContainerFragment.I3(this.f62072n ? R.string.talkback_close : R.string.talkback_back);
            cellLockContainerFragment.H3(R.string.common_next);
            cellLockContainerFragment.G3(z10);
        }
    }

    private void v1() {
        if (getArguments() != null) {
            this.f62072n = getArguments().getBoolean(f62069p);
        }
        ((r8) this.f21616j).f84956c.setText(this.f62072n ? R.string.cell_lock_list_title_band : R.string.cell_lock_list_title_scs);
        if (this.f62072n) {
            s1();
        } else {
            t1();
        }
        g.g(((r8) this.f21616j).f84956c).m(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(View view) {
        if (this.f62073o == null) {
            this.f62073o = new c();
        }
        if (!this.f62073o.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/CellLockListFragment", "lambda$initBandListView$0", new Object[]{view}))) {
            this.f62071m.E((String) view.getTag());
            this.f62071m.L((String) null);
            this.f62071m.I(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(View view) {
        if (this.f62073o == null) {
            this.f62073o = new c();
        }
        if (!this.f62073o.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/CellLockListFragment", "lambda$initScsListView$1", new Object[]{view}))) {
            this.f62071m.L(((String) view.getTag()).replace(getString(R.string.cell_lock_scs_unit_suffix), ""));
            this.f62071m.J((String) null);
            this.f62071m.K((String) null);
            this.f62071m.I(true);
        }
    }

    public static CellLockListFragment y1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f62069p, z10);
        CellLockListFragment cellLockListFragment = new CellLockListFragment();
        cellLockListFragment.setArguments(bundle);
        return cellLockListFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f62071m = (r) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(r1());
        v1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q1 */
    public r8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return r8.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> r1() {
        return r.class;
    }
}
