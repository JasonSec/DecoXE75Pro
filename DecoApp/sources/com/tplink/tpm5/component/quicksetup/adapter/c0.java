package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class c0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DslIspProfileBean> f76329a;

    /* renamed from: b  reason: collision with root package name */
    private DslIspProfileBean f76330b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76331c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f76332d;

    public c0(List<DslIspProfileBean> list, DslIspProfileBean dslIspProfileBean) {
        this.f76329a = list;
        this.f76330b = dslIspProfileBean;
    }

    private boolean f(DslIspProfileBean dslIspProfileBean) {
        if (dslIspProfileBean == null || this.f76330b == null) {
            return false;
        }
        if (!"custom".equals(dslIspProfileBean.getType()) || !"custom".equals(this.f76330b.getType())) {
            return "isp".equals(dslIspProfileBean.getType()) && dslIspProfileBean.getIspName().equals(this.f76330b.getIspName());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f76332d == null) {
            this.f76332d = new sb.c();
        }
        if (!this.f76332d.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshIspProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f76331c.onClick(view);
        }
    }

    public int getItemCount() {
        List<DslIspProfileBean> list = this.f76329a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        DslIspProfileBean dslIspProfileBean = this.f76329a.get(i10);
        Context context = cVar.T().getContext();
        if (dslIspProfileBean != null) {
            boolean z10 = true;
            cVar.T().setActionMode(1);
            cVar.T().getActionRadio().setClickable(false);
            cVar.T().getActionRadio().setChecked(f(dslIspProfileBean));
            cVar.T().setTitleText("isp".equals(dslIspProfileBean.getType()) ? dslIspProfileBean.getIspName() : context.getString(R.string.location_custom));
            if (this.f76331c != null) {
                cVar.T().setTag(dslIspProfileBean);
                cVar.T().setOnClickListener(new b0(this));
            }
            ExtensionsKt.U(cVar, i10, getItemCount(), 0);
            TPSingleLineItemView T = cVar.T();
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
        }
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void j(DslIspProfileBean dslIspProfileBean) {
        this.f76330b = dslIspProfileBean;
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f76331c = onClickListener;
    }
}
