package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.smartaction.base.bean.EnableCategoryBean;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42491a;

    /* renamed from: b  reason: collision with root package name */
    private final List<EnableCategoryBean> f42492b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f42493c = null;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f42494d;

    public d(Context context, List<EnableCategoryBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f42492b = arrayList;
        this.f42491a = context;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(EnableCategoryBean enableCategoryBean, View view) {
        if (this.f42494d == null) {
            this.f42494d = new sb.c();
        }
        if (!this.f42494d.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/base/adapter/SmartCategoryItemAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && this.f42493c != null && enableCategoryBean.isEnable()) {
            this.f42493c.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(c cVar, int i10) {
        EnableCategoryBean enableCategoryBean = this.f42492b.get(i10);
        cVar.T().getStartIcon().setVisibility(0);
        cVar.T().getStartIcon().setImageResource(b.w(enableCategoryBean.getCategory()));
        cVar.T().getTitle().setText(b.x(this.f42491a, enableCategoryBean.getCategory()));
        if (i10 == this.f42492b.size() - 1) {
            cVar.T().getDivider().setVisibility(4);
        } else {
            cVar.T().getDivider().setVisibility(0);
        }
        cVar.f13134a.setTag(enableCategoryBean.getCategory());
        cVar.f13134a.setOnClickListener(new c(this, enableCategoryBean));
    }

    public int getItemCount() {
        return this.f42492b.size();
    }

    @NotNull
    /* renamed from: h */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f42493c = onClickListener;
    }
}
