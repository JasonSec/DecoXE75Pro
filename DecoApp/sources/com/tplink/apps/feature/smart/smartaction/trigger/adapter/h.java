package com.tplink.apps.feature.smart.smartaction.trigger.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SelectSensorBean;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.c;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<SelectSensorBean> f42841a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f42842b = null;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f42843c;

    public h(List<SelectSensorBean> list) {
        this.f42841a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (this.f42843c == null) {
            this.f42843c = new sb.c();
        }
        if (!this.f42843c.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/adapter/SmartTriggerSensorAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f42842b) != null) {
            onClickListener.onClick(view);
        }
    }

    public SelectSensorBean f() {
        List<SelectSensorBean> list = this.f42841a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (int i10 = 0; i10 < this.f42841a.size(); i10++) {
            if (this.f42841a.get(i10).isSelect()) {
                return this.f42841a.get(i10);
            }
        }
        return null;
    }

    public int getItemCount() {
        List<SelectSensorBean> list = this.f42841a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        SelectSensorBean selectSensorBean = this.f42841a.get(i10);
        if (selectSensorBean != null) {
            cVar.T().getTitle().setText(selectSensorBean.getSensorState());
            cVar.T().getActionRadio().setChecked(selectSensorBean.isSelect());
            boolean z10 = false;
            cVar.T().getActionRadio().setClickable(false);
            cVar.T().setTag(selectSensorBean);
            cVar.T().setOnClickListener(new g(this));
            TPListItemViewHelper itemViewHelper = cVar.T().getItemViewHelper();
            if (i10 != this.f42841a.size() - 1) {
                z10 = true;
            }
            itemViewHelper.R(z10);
        }
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(View.OnClickListener onClickListener) {
        this.f42842b = onClickListener;
    }
}
