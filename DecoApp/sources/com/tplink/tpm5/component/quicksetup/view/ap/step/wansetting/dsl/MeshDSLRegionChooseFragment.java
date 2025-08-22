package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.k0;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import com.tplink.tpm5.widget.WordIndexView;
import gk.aq;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import ub.b;

public class MeshDSLRegionChooseFragment extends BaseMvvmModalSheet<aq> {
    private static final String O2 = "extra_country_list";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f77303y2 = "extra_region";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private DslCountryBean.CountryBean f77304b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<DslCountryBean.CountryBean> f77305i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public k0 f77306v2;

    /* renamed from: w2  reason: collision with root package name */
    private ub.b<DslCountryBean.CountryBean> f77307w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f77308x2;

    class a implements b.a<DslCountryBean.CountryBean> {
        a() {
        }

        public int c(int i10) {
            return R.layout.item_search_default;
        }

        /* renamed from: d */
        public void b(DslCountryBean.CountryBean countryBean, ub.c cVar, int i10, int i11) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.T(R.id.region);
            tPSingleLineItemView.getActionRadio().setClickable(false);
            tPSingleLineItemView.getTitle().setText(countryBean.getName());
            tPSingleLineItemView.getActionRadio().setChecked(countryBean.getName().equals(MeshDSLRegionChooseFragment.this.f77306v2.i().getName()));
            tPSingleLineItemView.setTag(countryBean);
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
        void a(DslCountryBean.CountryBean countryBean);
    }

    private void A3() {
        k0 k0Var = new k0(new ArrayList(this.f77305i2), this.V1);
        this.f77306v2 = k0Var;
        k0Var.setHasStableIds(true);
        ((aq) this.Y).f80582b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((aq) this.Y).f80582b.setAdapter(this.f77306v2);
        ((aq) this.Y).f80582b.scrollToPosition(this.f77306v2.h());
        H3(getResources().getConfiguration());
        ((aq) this.Y).f80585e.setOnTouchingLetterChangedListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(TPModalBottomSheet tPModalBottomSheet) {
        c cVar = this.f77308x2;
        if (cVar != null) {
            cVar.a(this.f77306v2.i());
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(String str) {
        int g10 = this.f77306v2.g(str);
        if (g10 != -1) {
            ((aq) this.Y).f80582b.scrollToPosition(g10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view, DslCountryBean.CountryBean countryBean) {
        this.f77304b2 = countryBean;
        this.f77306v2.o(countryBean);
        ((aq) this.Y).f80582b.scrollToPosition(this.f77305i2.indexOf(this.f77304b2));
        ((aq) this.Y).f80584d.J();
    }

    private void E3() {
        ub.b<DslCountryBean.CountryBean> bVar = new ub.b<>(this.f77305i2, new a());
        this.f77307w2 = bVar;
        bVar.k(new a(this));
        ((aq) this.Y).f80584d.setTextChangeListener(new b(this));
        ((aq) this.Y).f80584d.setOnQueryTextListener(new b());
        ((aq) this.Y).f80584d.setManager(getChildFragmentManager());
        ((aq) this.Y).f80584d.setSearchViewAdapter(this.f77307w2);
    }

    @NonNull
    public static MeshDSLRegionChooseFragment F3(String str, List<DslCountryBean.CountryBean> list) {
        Bundle bundle = new Bundle();
        bundle.putString("extra_region", str);
        bundle.putParcelableArrayList(O2, (ArrayList) list);
        MeshDSLRegionChooseFragment meshDSLRegionChooseFragment = new MeshDSLRegionChooseFragment();
        meshDSLRegionChooseFragment.setArguments(bundle);
        return meshDSLRegionChooseFragment;
    }

    private void H3(@NonNull Configuration configuration) {
        WordIndexView wordIndexView;
        int i10;
        if (TextUtils.equals(configuration.locale.getLanguage(), new Locale("en").getLanguage())) {
            wordIndexView = ((aq) this.Y).f80585e;
            i10 = 0;
        } else {
            wordIndexView = ((aq) this.Y).f80585e;
            i10 = 8;
        }
        wordIndexView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void y3(@NonNull String str) {
        if (str.isEmpty()) {
            this.f77307w2.l(this.f77305i2);
        } else {
            ArrayList arrayList = new ArrayList();
            for (DslCountryBean.CountryBean next : this.f77305i2) {
                if (next.getName().toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(next);
                }
            }
            this.f77307w2.l(arrayList);
            if (arrayList.isEmpty()) {
                ((aq) this.Y).f80583c.setVisibility(0);
                return;
            }
        }
        ((aq) this.Y).f80583c.setVisibility(8);
    }

    private void z3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("extra_region")) {
                this.V1 = arguments.getString("extra_region");
            }
            if (arguments.containsKey(O2)) {
                this.f77305i2 = arguments.getParcelableArrayList(O2);
            }
        }
    }

    public void G3(c cVar) {
        this.f77308x2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.common_region));
        o2(Integer.valueOf(R.string.common_done));
        V1(new d(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_dsl_region_choose));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
        A3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public aq G2(@NonNull View view, @Nullable Bundle bundle) {
        return aq.a(view);
    }
}
