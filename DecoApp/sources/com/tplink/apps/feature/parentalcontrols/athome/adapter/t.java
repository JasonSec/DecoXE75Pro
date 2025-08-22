package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;

public class t extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    protected final List<CategoryAndAppBean> f36029a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    protected final ProfileDpiAppLimitRule f36030b;

    public t(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36030b = new ProfileDpiAppLimitRule(profileDpiAppLimitRule.getAppList(), profileDpiAppLimitRule.getCategoryList());
    }

    private String f(Context context, int i10, int i11) {
        if (i10 == i11) {
            return context.getString(c.k.parent_control_all_apps);
        }
        if (i10 > 1) {
            return context.getString(c.k.parent_control_multi_apps, new Object[]{Integer.valueOf(i10)});
        } else if (i10 != 1) {
            return context.getString(c.k.m6_iot_space_detail_display_none);
        } else {
            return context.getString(c.k.parent_control_1_app, new Object[]{1});
        }
    }

    /* access modifiers changed from: protected */
    public int g(CategoryAndAppBean categoryAndAppBean) {
        if (this.f36030b == null) {
            return 0;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f36030b.getCategoryList() != null && this.f36030b.getCategoryList().contains(categoryId)) {
            return categoryAndAppBean.getAppIdList().size();
        }
        if (this.f36030b.getAppList() == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f36030b.getAppList());
        arrayList.retainAll(categoryAndAppBean.getAppIdList());
        return arrayList.size();
    }

    public int getItemCount() {
        return this.f36029a.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        CategoryAndAppBean categoryAndAppBean = this.f36029a.get(i10);
        k(categoryAndAppBean, eVar.T());
        eVar.T().setContentText(f(eVar.T().getContext(), g(categoryAndAppBean), categoryAndAppBean.getAppIdList().size()));
        boolean z10 = true;
        eVar.T().K(true);
        eVar.T().setClickable(false);
        TPTwoLineItemView T = eVar.T();
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        g.g(eVar.T()).r(new s(eVar, categoryAndAppBean));
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    /* access modifiers changed from: protected */
    public void k(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(categoryAndAppBean.getCategoryName());
    }

    public void l(List<CategoryAndAppBean> list, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36029a.clear();
        this.f36029a.addAll(list);
        this.f36030b.setCategoryList(profileDpiAppLimitRule.getCategoryList());
        this.f36030b.setAppList(profileDpiAppLimitRule.getAppList());
        notifyDataSetChanged();
    }
}
