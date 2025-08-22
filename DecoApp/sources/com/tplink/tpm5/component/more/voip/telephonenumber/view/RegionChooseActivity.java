package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.quicksetup.adapter.j1;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import gk.s5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ub.b;
import ub.c;

public class RegionChooseActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f68986b1 = "extra_region";

    /* renamed from: i1  reason: collision with root package name */
    private static final String f68987i1 = "xdsl_country_timezone.json";
    private String Q;
    private DslCountryBean.CountryBean S;
    /* access modifiers changed from: private */
    public j1 W;
    private s5 X;
    private ub.b<DslCountryBean.CountryBean> Y;
    private List<DslCountryBean.CountryBean> Z = new ArrayList();

    class a implements b.a<DslCountryBean.CountryBean> {
        a() {
        }

        public int c(int i10) {
            return R.layout.item_search_default;
        }

        /* renamed from: d */
        public void b(DslCountryBean.CountryBean countryBean, c cVar, int i10, int i11) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.T(R.id.region);
            tPSingleLineItemView.getActionRadio().setClickable(false);
            tPSingleLineItemView.getTitle().setText(countryBean.getName());
            if (RegionChooseActivity.this.W.i() != null) {
                tPSingleLineItemView.getActionRadio().setChecked(countryBean.getName().equals(RegionChooseActivity.this.W.i().getName()));
            }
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

    /* access modifiers changed from: private */
    public void r2(String str) {
        if (str.isEmpty()) {
            this.Y.l(this.Z);
        } else {
            ArrayList arrayList = new ArrayList();
            for (DslCountryBean.CountryBean next : this.Z) {
                if (next.getName().toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(next);
                }
            }
            this.Y.l(arrayList);
            if (arrayList.isEmpty()) {
                this.X.f85210d.setVisibility(0);
                return;
            }
        }
        this.X.f85210d.setVisibility(8);
    }

    private Intent s2() {
        Intent intent = new Intent();
        intent.putExtra(f68986b1, this.W.i());
        setResult(-1, intent);
        return intent;
    }

    private void t2() {
        if (!(getIntent() == null || getIntent().getStringExtra(f68986b1) == null)) {
            this.Q = getIntent().getStringExtra(f68986b1);
        }
        u2();
    }

    private void u2() {
        DslCountryBean dslCountryBean = (DslCountryBean) kk.a.a(this, f68987i1, DslCountryBean.class);
        if (!(dslCountryBean == null || dslCountryBean.getRegionList() == null)) {
            this.Z = dslCountryBean.getRegionList();
        }
        Collections.sort(this.Z, new a());
    }

    private void v2() {
        l2(R.string.common_region);
        j1 j1Var = new j1(this.Z, this.Q);
        this.W = j1Var;
        j1Var.setHasStableIds(true);
        this.X.f85208b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.X.f85208b.setAdapter(this.W);
        this.X.f85208b.scrollToPosition(this.W.h());
        y2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view, DslCountryBean.CountryBean countryBean) {
        this.S = countryBean;
        this.W.o(countryBean);
        this.X.f85208b.scrollToPosition(this.Z.indexOf(this.S));
        this.X.f85211e.J();
    }

    private void y2() {
        ub.b<DslCountryBean.CountryBean> bVar = new ub.b<>(this.Z, new a());
        this.Y = bVar;
        bVar.k(new b(this));
        this.X.f85211e.setTextChangeListener(new c(this));
        this.X.f85211e.setOnQueryTextListener(new b());
        this.X.f85211e.setManager(B0());
        this.X.f85211e.setSearchViewAdapter(this.Y);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        s2();
        super.onBackPressed();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            s2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        s5 c10 = s5.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        t2();
        v2();
    }
}
