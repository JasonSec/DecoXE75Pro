package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.b;
import com.tplink.tpm5.component.more.cpe.repository.bo.BandBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.BandSearchResult;
import com.tplink.tpm5.component.more.cpe.viewmodel.m;
import gk.fm;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class BandSearchFragment extends BaseMvvmModalSheet<fm> {
    private final List<String> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private final List<BandSearchResult.SearchedBean> f62037b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    private b f62038i2;

    /* renamed from: v2  reason: collision with root package name */
    private m f62039v2;

    /* renamed from: w2  reason: collision with root package name */
    private DialogInterface.OnDismissListener f62040w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f62041x2;

    /* access modifiers changed from: private */
    public void B3(View view) {
        if (this.f62041x2 == null) {
            this.f62041x2 = new c();
        }
        if (!this.f62041x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/BandSearchFragment", "addOrRemoveBand", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.V1.contains(str)) {
                this.V1.remove(str);
            } else {
                this.V1.add(str);
            }
            this.f62038i2.l(this.V1);
            h2(Boolean.valueOf(!this.V1.isEmpty()));
        }
    }

    private void D3() {
        if (O3()) {
            new x2.b(requireContext(), 2132017852).B(R.string.common_apply, new i(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).m(R.string.band_select_not_support_to_isp).O();
        } else {
            P3();
        }
    }

    /* access modifiers changed from: private */
    public void F3(Pair<Integer, Integer> pair) {
        if (pair == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else if (((Integer) pair.first).intValue() == 1) {
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.common_failed), getView());
            h2(Boolean.TRUE);
        } else if (((Integer) pair.first).intValue() == 0) {
            com.tplink.design.dialog.b.d();
            h2(Boolean.FALSE);
            Integer num = (Integer) pair.second;
            if (num == null) {
                dismiss();
                return;
            }
            switch (num.intValue()) {
                case 1:
                    R3(R.string.band_conflict_with_cell_lock_lte_tip, false);
                    return;
                case 2:
                    R3(R.string.band_conflict_with_cell_lock_nr_tip, false);
                    return;
                case 3:
                    R3(R.string.band_conflict_with_cell_lock_tip, false);
                    return;
                case 4:
                    R3(R.string.band_no_scope_with_cell_lock_tip, false);
                    return;
                case 5:
                    R3(R.string.band_conflict_with_cell_lock_lte_tip, true);
                    return;
                case 6:
                    R3(R.string.band_conflict_with_cell_lock_nr_tip, true);
                    return;
                case 7:
                    R3(R.string.band_conflict_with_cell_lock_tip, true);
                    return;
                default:
                    dismiss();
                    return;
            }
        }
    }

    private void G3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_band_search));
        C2(Integer.valueOf(R.string.common_band));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_done));
        h2(bool);
        V1(new j(this));
    }

    private void H3() {
        b bVar = new b();
        this.f62038i2 = bVar;
        bVar.k(new g(this));
        ((fm) this.Y).f81914e.setAdapter(this.f62038i2);
        ((fm) this.Y).f81913d.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(DialogInterface dialogInterface, int i10) {
        P3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        D3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f62041x2 == null) {
            this.f62041x2 = new c();
        }
        if (!this.f62041x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/BandSearchFragment", "lambda$initView$2", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(boolean z10, DialogInterface dialogInterface, int i10) {
        if (z10) {
            R3(R.string.band_no_scope_with_cell_lock_tip, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f62041x2 == null) {
            this.f62041x2 = new c();
        }
        if (!this.f62041x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/BandSearchFragment", "lambda$updateBandSearchResultEmptyView$3", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.f62041x2 == null) {
            this.f62041x2 = new c();
        }
        if (!this.f62041x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/BandSearchFragment", "lambda$updateBandSearchResultFailedView$4", new Object[]{view}))) {
            S3();
        }
    }

    private boolean O3() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f62037b2.size(); i11++) {
            if (this.V1.contains(this.f62037b2.get(i11).getBand())) {
                i10++;
                if (this.f62037b2.get(i11).isBelongToIsp()) {
                    return false;
                }
                if (i10 >= this.V1.size()) {
                    return true;
                }
            }
        }
        return true;
    }

    private void P3() {
        BandBean bandBean = new BandBean();
        bandBean.setAuto(Boolean.FALSE);
        bandBean.setSelectedList(new ArrayList(this.V1));
        this.f62039v2.G(bandBean);
    }

    private void R3(int i10, boolean z10) {
        new x2.b(requireContext()).B(R.string.common_ok, new l(this, z10)).m(i10).O();
    }

    private void S3() {
        this.V1.clear();
        this.f62038i2.j(this.V1);
        Y3();
        this.f62039v2.H();
        if (g.q(requireContext())) {
            ((fm) this.Y).getRoot().announceForAccessibility(getString(R.string.cpe_band_search));
        }
    }

    private void T3() {
        this.f62039v2.q().j(this, new m(this));
        this.f62039v2.t().j(this, new n(this));
    }

    private void U3() {
        h2(Boolean.FALSE);
        ((fm) this.Y).f81917h.setVisibility(0);
        ((fm) this.Y).f81917h.setLoading(false);
        ((fm) this.Y).f81917h.setBlankLabelVisibility(true);
        ((fm) this.Y).f81917h.setBlankLabel((int) R.string.internet_searching_bands_result_empty_tips);
        ((fm) this.Y).f81917h.setBlankActionTextVisibility(true);
        ((fm) this.Y).f81917h.setBlankActionClickListener(new f(this));
        ((fm) this.Y).f81915f.setVisibility(8);
        ((fm) this.Y).f81911b.setVisibility(8);
        ((fm) this.Y).f81916g.setVisibility(8);
        ((fm) this.Y).f81912c.setVisibility(8);
    }

    private void V3() {
        h2(Boolean.FALSE);
        ((fm) this.Y).f81917h.setVisibility(0);
        ((fm) this.Y).f81917h.setLoading(false);
        ((fm) this.Y).f81917h.setBlankLabelVisibility(true);
        ((fm) this.Y).f81917h.setBlankLabel((int) R.string.advanced_internet_network_search_failed_tips);
        ((fm) this.Y).f81917h.setBlankActionTextVisibility(true);
        ((fm) this.Y).f81917h.setBlankActionClickListener(new k(this));
        ((fm) this.Y).f81915f.setVisibility(8);
        ((fm) this.Y).f81911b.setVisibility(8);
        ((fm) this.Y).f81916g.setVisibility(8);
        ((fm) this.Y).f81912c.setVisibility(8);
    }

    private void W3() {
        h2(Boolean.TRUE);
        ((fm) this.Y).f81917h.setVisibility(8);
        ((fm) this.Y).f81915f.setVisibility(0);
        ((fm) this.Y).f81911b.setVisibility(0);
        ((fm) this.Y).f81916g.setVisibility(0);
        ((fm) this.Y).f81912c.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void X3(BandSearchResult bandSearchResult) {
        ConstraintLayout constraintLayout;
        int i10;
        if (bandSearchResult != null) {
            if ("completed".equals(bandSearchResult.getStatus())) {
                this.V1.clear();
                this.f62037b2.clear();
                if (!(this.f62039v2.r().f() == null || this.f62039v2.r().f().c() == null)) {
                    this.f62037b2.addAll(this.f62039v2.o(bandSearchResult.getSearchedList(), (CpeInternetInfoBean) this.f62039v2.r().f().c()));
                }
                if (!this.f62037b2.isEmpty()) {
                    this.V1.add(this.f62037b2.get(0).getBand());
                }
                this.f62038i2.i(bandSearchResult.getIsp(), this.f62037b2, this.V1);
                if (!this.V1.isEmpty()) {
                    W3();
                } else {
                    U3();
                }
                if (g.q(requireContext())) {
                    constraintLayout = ((fm) this.Y).getRoot();
                    i10 = R.string.cpe_band_search_done;
                } else {
                    return;
                }
            } else if ("failed".equals(bandSearchResult.getStatus())) {
                V3();
                if (g.q(requireContext())) {
                    constraintLayout = ((fm) this.Y).getRoot();
                    i10 = R.string.cpe_band_search_fail;
                } else {
                    return;
                }
            } else {
                return;
            }
            constraintLayout.announceForAccessibility(getString(i10));
        }
    }

    private void Y3() {
        h2(Boolean.FALSE);
        ((fm) this.Y).f81917h.setVisibility(0);
        ((fm) this.Y).f81917h.setLoading(true);
        ((fm) this.Y).f81917h.setLoadingLabel((int) R.string.internet_searching_bands);
        ((fm) this.Y).f81917h.setBlankLabelVisibility(false);
        ((fm) this.Y).f81917h.setBlankActionTextVisibility(false);
        ((fm) this.Y).f81915f.setVisibility(8);
        ((fm) this.Y).f81911b.setVisibility(8);
        ((fm) this.Y).f81916g.setVisibility(8);
        ((fm) this.Y).f81912c.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public fm G2(@NonNull View view, @Nullable Bundle bundle) {
        return fm.a(view);
    }

    /* access modifiers changed from: protected */
    public Class<? extends m> E3() {
        return m.class;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        G3();
    }

    public void Q3(DialogInterface.OnDismissListener onDismissListener) {
        this.f62040w2 = onDismissListener;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f62040w2;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f62039v2 = (m) new w0((a1) this, (w0.b) new i((Fragment) this)).a(E3());
        H3();
        T3();
        S3();
    }
}
