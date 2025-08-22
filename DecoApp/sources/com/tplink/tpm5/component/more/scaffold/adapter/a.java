package com.tplink.tpm5.component.more.scaffold.adapter;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.shape.n;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.scaffold.bean.AdvancedSettingItemBean;
import gk.qi;
import java.util.Collections;
import java.util.List;

public class a extends RecyclerView.Adapter<C0484a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<AdvancedSettingItemBean> f64729a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f64730b;

    /* renamed from: c  reason: collision with root package name */
    private n f64731c;

    /* renamed from: d  reason: collision with root package name */
    private n f64732d;

    /* renamed from: e  reason: collision with root package name */
    private n f64733e;

    /* renamed from: f  reason: collision with root package name */
    private n f64734f;

    /* renamed from: com.tplink.tpm5.component.more.scaffold.adapter.a$a  reason: collision with other inner class name */
    static class C0484a extends RecyclerView.a0 {
        qi I;

        public C0484a(qi qiVar) {
            super(qiVar.getRoot());
            this.I = qiVar;
        }
    }

    public a(List<AdvancedSettingItemBean> list) {
        this.f64729a = list;
    }

    private n h(Resources resources) {
        if (this.f64731c == null) {
            this.f64731c = n.a().q(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f64731c;
    }

    private n i(Resources resources) {
        if (this.f64733e == null) {
            this.f64733e = n.a().u(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).z(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f64733e;
    }

    private n j() {
        if (this.f64734f == null) {
            this.f64734f = n.a().m();
        }
        return this.f64734f;
    }

    private n k(Resources resources) {
        if (this.f64732d == null) {
            this.f64732d = n.a().H(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).M(0, resources.getDimension(R.dimen.tpds_card_view_corner_radius)).m();
        }
        return this.f64732d;
    }

    public AdvancedSettingItemBean e(int i10) {
        return this.f64729a.get(i10);
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull C0484a aVar, int i10) {
        TPConstraintCardView tPConstraintCardView;
        n nVar;
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        AdvancedSettingItemBean advancedSettingItemBean = this.f64729a.get(i10);
        RecyclerView.m mVar = (RecyclerView.m) aVar.I.f84751b.getLayoutParams();
        if (i10 >= getItemCount() - 1 || advancedSettingItemBean.c() != this.f64729a.get(i10 + 1).c()) {
            mVar.bottomMargin = aVar.f13134a.getResources().getDimensionPixelSize(R.dimen.tpds_card_view_spacing);
            aVar.I.f84752c.K(false);
            if (i10 == 0 || ((i11 = i10 - 1) >= 0 && advancedSettingItemBean.c() != this.f64729a.get(i11).c())) {
                tPConstraintCardView = aVar.I.f84751b;
                nVar = h(aVar.f13134a.getResources());
            } else {
                tPConstraintCardView = aVar.I.f84751b;
                nVar = i(aVar.f13134a.getResources());
            }
        } else {
            mVar.bottomMargin = 0;
            aVar.I.f84752c.K(true);
            int i12 = i10 - 1;
            if (i12 < 0 || advancedSettingItemBean.c() == this.f64729a.get(i12).c()) {
                tPConstraintCardView = aVar.I.f84751b;
                nVar = j();
            } else {
                tPConstraintCardView = aVar.I.f84751b;
                nVar = k(aVar.f13134a.getResources());
            }
        }
        tPConstraintCardView.setShapeAppearanceModel(nVar);
        aVar.f13134a.setLayoutParams(mVar);
        aVar.I.f84752c.setTag(advancedSettingItemBean.e());
        aVar.I.f84752c.setOnClickListener(this.f64730b);
        aVar.I.f84752c.getTitle().setText(advancedSettingItemBean.e().getDescriptionResource());
        if (TextUtils.isEmpty(advancedSettingItemBean.g())) {
            int h10 = advancedSettingItemBean.h();
            tPTwoLineItemView = aVar.I.f84752c;
            if (h10 == -1) {
                str = null;
            } else {
                tPTwoLineItemView.setContentText(advancedSettingItemBean.h());
                return;
            }
        } else {
            tPTwoLineItemView = aVar.I.f84752c;
            str = advancedSettingItemBean.g();
        }
        tPTwoLineItemView.setContentText(str);
    }

    @NonNull
    /* renamed from: g */
    public C0484a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0484a(qi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        List<AdvancedSettingItemBean> list = this.f64729a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f64730b = onClickListener;
    }

    public void m(List<AdvancedSettingItemBean> list) {
        Collections.sort(list);
        this.f64729a.clear();
        this.f64729a.addAll(list);
        notifyDataSetChanged();
    }
}
