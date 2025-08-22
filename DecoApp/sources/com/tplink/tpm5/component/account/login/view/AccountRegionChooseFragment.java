package com.tplink.tpm5.component.account.login.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.cs;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ub.b;

public class AccountRegionChooseFragment extends BaseMvvmModalSheet<cs> {
    private final List<RegionCode> V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public RegionCode f58545b2;

    /* renamed from: i2  reason: collision with root package name */
    private ub.b<RegionCode> f58546i2;

    /* renamed from: v2  reason: collision with root package name */
    private com.tplink.tpm5.component.account.login.adapter.c f58547v2;

    /* renamed from: w2  reason: collision with root package name */
    private d f58548w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f58549x2;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f58550y2;

    class a implements b.a<RegionCode> {
        a() {
        }

        public int c(int i10) {
            return R.layout.item_search_default;
        }

        /* renamed from: d */
        public void b(RegionCode regionCode, ub.c cVar, int i10, int i11) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.T(R.id.region);
            if (regionCode != null) {
                tPSingleLineItemView.setTitleText(regionCode.getResId());
                tPSingleLineItemView.getActionRadio().setChecked(regionCode.getRegionCode().equals(AccountRegionChooseFragment.this.f58545b2 == null ? null : AccountRegionChooseFragment.this.f58545b2.getRegionCode()));
                tPSingleLineItemView.setTag(regionCode);
            }
            tPSingleLineItemView.getActionRadio().setClickable(false);
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    public interface c {
        void onDismiss();
    }

    public interface d {
        void a(RegionCode regionCode);
    }

    public AccountRegionChooseFragment() {
        this.V1 = Arrays.asList(RegionCode.values());
        this.f58550y2 = true;
    }

    public AccountRegionChooseFragment(RegionCode regionCode) {
        this.V1 = Arrays.asList(RegionCode.values());
        this.f58550y2 = true;
        this.f58545b2 = regionCode;
    }

    public AccountRegionChooseFragment(RegionCode regionCode, boolean z10) {
        this.V1 = Arrays.asList(RegionCode.values());
        this.f58545b2 = regionCode;
        this.f58550y2 = z10;
    }

    /* access modifiers changed from: private */
    public void A3(String str) {
        List arrayList;
        ub.b<RegionCode> bVar;
        if (str.isEmpty()) {
            bVar = this.f58546i2;
            arrayList = this.V1;
        } else {
            arrayList = new ArrayList();
            for (RegionCode next : this.V1) {
                if (getString(next.getResId()).toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(next);
                }
            }
            bVar = this.f58546i2;
        }
        bVar.l(arrayList);
    }

    private void B3() {
        if (this.f58545b2 == null) {
            RegionCode l10 = ExtensionsKt.l(getContext());
            if (l10 == null && this.f58550y2) {
                l10 = RegionCode.US;
            }
            this.f58545b2 = l10;
        }
        Collator instance = Collator.getInstance(getResources().getConfiguration().locale);
        instance.setStrength(0);
        Collections.sort(this.V1, new a0(this, instance));
        com.tplink.tpm5.component.account.login.adapter.c cVar = new com.tplink.tpm5.component.account.login.adapter.c(requireContext(), this.V1, this.f58545b2);
        this.f58547v2 = cVar;
        cVar.setHasStableIds(true);
        ((cs) this.Y).f81120b.setAdapter(this.f58547v2);
        ((cs) this.Y).f81120b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((cs) this.Y).f81120b.scrollToPosition(this.f58547v2.f());
        this.f58547v2.k(new b0(this));
        F3();
        z3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        d dVar = this.f58548w2;
        if (dVar != null) {
            dVar.a(this.f58547v2.g());
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int D3(Collator collator, RegionCode regionCode, RegionCode regionCode2) {
        return collator.compare(getString(regionCode.getResId()), getString(regionCode2.getResId()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view, RegionCode regionCode) {
        this.f58547v2.l(regionCode);
        ((cs) this.Y).f81120b.scrollToPosition(this.f58547v2.f());
        ((cs) this.Y).f81122d.J();
        z3();
    }

    private void F3() {
        ub.b<RegionCode> bVar = new ub.b<>(this.V1, new a());
        this.f58546i2 = bVar;
        bVar.k(new c0(this));
        ((cs) this.Y).f81122d.setTextChangeListener(new d0(this));
        ((cs) this.Y).f81122d.setOnQueryTextListener(new b());
        ((cs) this.Y).f81122d.setManager(getChildFragmentManager());
        ((cs) this.Y).f81122d.setSearchViewAdapter(this.f58546i2);
    }

    /* access modifiers changed from: private */
    public void z3() {
        h2(Boolean.valueOf(this.f58547v2.g() != null));
    }

    public void G3(c cVar) {
        this.f58549x2 = cVar;
    }

    public void H3(d dVar) {
        this.f58548w2 = dVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.common_region));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        h2(bool);
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_region_choose));
        V1(new e0(this));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        c cVar = this.f58549x2;
        if (cVar != null) {
            cVar.onDismiss();
        }
    }

    public void onResume() {
        super.onResume();
        if (com.tplink.tpm5.util.talkback.b.a(requireContext()) && W0() != null) {
            W0().getTitleView().requestFocus();
            W0().getTitleView().sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        B3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public cs G2(@NonNull View view, @Nullable Bundle bundle) {
        return cs.a(view);
    }
}
