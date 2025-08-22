package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;

public class g extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CategoryAndAppBean> f35806a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    protected final ProfileDpiAppAllow f35807b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35808c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f35809d;

    public g(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f35807b = new ProfileDpiAppAllow(profileDpiAppAllow.getCategoryList(), profileDpiAppAllow.getAppList());
    }

    private String f(Context context, int i10, int i11) {
        if (i10 == i11) {
            return context.getString(c.h.parent_control_all_apps_allowed);
        }
        if (i10 > 1) {
            return context.getString(c.h.parent_control_multi_apps_allowed, new Object[]{Integer.valueOf(i10)});
        } else if (i10 != 1) {
            return context.getString(c.k.m6_iot_space_detail_display_none);
        } else {
            return context.getString(c.h.parent_control_1_app_allowed, new Object[]{1});
        }
    }

    /* access modifiers changed from: protected */
    public int g(CategoryAndAppBean categoryAndAppBean) {
        if (this.f35807b == null) {
            return 0;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f35807b.getCategoryList() != null && this.f35807b.getCategoryList().contains(categoryId)) {
            return categoryAndAppBean.getAppIdList().size();
        }
        if (this.f35807b.getAppList() == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f35807b.getAppList());
        arrayList.retainAll(categoryAndAppBean.getAppIdList());
        return arrayList.size();
    }

    public int getItemCount() {
        return this.f35806a.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        CategoryAndAppBean categoryAndAppBean = this.f35806a.get(i10);
        k(categoryAndAppBean, eVar.T());
        eVar.T().setContentText(f(eVar.T().getContext(), g(categoryAndAppBean), categoryAndAppBean.getAppIdList().size()));
        eVar.T().setTag(categoryAndAppBean);
        eVar.T().setOnClickListener(this.f35808c);
        eVar.T().setOnLongClickListener(this.f35809d);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        com.tplink.design.util.accessibility.g.g(eVar.T()).r(new f(eVar, categoryAndAppBean));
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

    public void l(View.OnClickListener onClickListener) {
        this.f35808c = onClickListener;
    }

    public void m(View.OnLongClickListener onLongClickListener) {
        this.f35809d = onLongClickListener;
    }

    public void n(List<CategoryAndAppBean> list, ProfileDpiAppAllow profileDpiAppAllow) {
        this.f35807b.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f35807b.setAppList(profileDpiAppAllow.getAppList());
        this.f35806a.clear();
        this.f35806a.addAll(list);
        notifyDataSetChanged();
    }
}
