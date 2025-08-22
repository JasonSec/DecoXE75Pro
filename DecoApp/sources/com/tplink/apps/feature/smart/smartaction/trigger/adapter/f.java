package com.tplink.apps.feature.smart.smartaction.trigger.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<b> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f42832e = 8;

    /* renamed from: f  reason: collision with root package name */
    private static final int f42833f = 9;

    /* renamed from: g  reason: collision with root package name */
    public static final int f42834g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f42835h = 1;

    /* renamed from: a  reason: collision with root package name */
    private a f42836a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f42837b = 0;

    /* renamed from: c  reason: collision with root package name */
    private final List<TempSmartBean> f42838c;

    /* renamed from: d  reason: collision with root package name */
    private c f42839d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    static class b extends RecyclerView.a0 {
        View I;
        TPTwoLineItemView J;
        TextView K;
        Button L;
        View M;

        public b(View view) {
            super(view);
            this.I = view;
            this.J = (TPTwoLineItemView) view.findViewById(c.C0358c.task_data_item_view);
            this.K = (TextView) view.findViewById(c.C0358c.smart_common_tips);
            this.L = (Button) view.findViewById(c.C0358c.smart_common_add);
            this.M = view.findViewById(c.C0358c.item_mask);
        }
    }

    public f(List<TempSmartBean> list, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f42838c = arrayList;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f42837b = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        a aVar;
        if (this.f42839d == null) {
            this.f42839d = new sb.c();
        }
        if (!this.f42839d.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/adapter/SmartTriggerAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f42836a) != null) {
            aVar.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        a aVar;
        if (this.f42839d == null) {
            this.f42839d = new sb.c();
        }
        if (!this.f42839d.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/adapter/SmartTriggerAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (aVar = this.f42836a) != null) {
            aVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        a aVar;
        if (this.f42839d == null) {
            this.f42839d = new sb.c();
        }
        if (!this.f42839d.b(d.b("com/tplink/apps/feature/smart/smartaction/trigger/adapter/SmartTriggerAdapter", "lambda$onBindViewHolder$4", new Object[]{view})) && (aVar = this.f42836a) != null) {
            aVar.a(view);
        }
    }

    public int getItemCount() {
        return this.f42837b == 1 ? this.f42838c.size() + 1 : this.f42838c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return (this.f42837b == 1 && i10 == getItemCount() - 1) ? 9 : 8;
    }

    /* renamed from: o */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        String i11;
        int i12 = 8;
        if (8 == getItemViewType(i10)) {
            AutomationTriggerBean triggerBean = this.f42838c.get(i10).getTriggerBean();
            TPTwoLineItemView tPTwoLineItemView = bVar.J;
            boolean z10 = false;
            tPTwoLineItemView.getStartIcon().setVisibility(0);
            if (this.f42838c.get(i10).getTimeBean() != null) {
                tPTwoLineItemView.getStartIcon().setImageResource(com.tplink.apps.feature.smart.smartaction.utils.b.w(EnumIotCategoryType.TIME));
                SmartTriggerTimeBean timeBean = this.f42838c.get(i10).getTimeBean();
                tPTwoLineItemView.getTitle().setText(timeBean.getTriggerName());
                i11 = timeBean.getRepeatWeek();
            } else {
                bVar.M.setVisibility(this.f42838c.get(i10).isAvailable() ? 8 : 0);
                tPTwoLineItemView.getStartIcon().setImageResource(com.tplink.apps.feature.smart.smartaction.utils.b.w(triggerBean.getCategory()));
                tPTwoLineItemView.getTitle().setText(triggerBean.getTrigger_name());
                i11 = com.tplink.apps.feature.smart.smartaction.utils.b.i(tPTwoLineItemView.getContext(), triggerBean);
            }
            tPTwoLineItemView.setContentText(i11);
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(c.f.mp_svg_cross_circle_surface);
            tPTwoLineItemView.getEndIcon().setImportantForAccessibility(2);
            tPTwoLineItemView.getEndIcon().setTag(this.f42838c.get(i10));
            tPTwoLineItemView.getEndIcon().setOnClickListener(new a(this));
            tPTwoLineItemView.setTag(Integer.valueOf(i10));
            tPTwoLineItemView.setOnClickListener(new b(this));
            TextView textView = bVar.K;
            if (i10 == this.f42838c.size() - 1 && this.f42838c.size() > 1) {
                i12 = 0;
            }
            textView.setVisibility(i12);
            TPListItemViewHelper itemViewHelper = tPTwoLineItemView.getItemViewHelper();
            if (i10 != this.f42838c.size() - 1) {
                z10 = true;
            }
            itemViewHelper.R(z10);
            com.tplink.design.util.accessibility.d r10 = g.g(tPTwoLineItemView).g().r(new c(tPTwoLineItemView));
            int i13 = c.k.common_remove;
            r10.q(i13, tPTwoLineItemView.getContext().getString(i13), new d(tPTwoLineItemView));
            return;
        }
        bVar.L.setText(c.f.mp_iot_m6_automation_add_new_task_add_trigger);
        bVar.L.setTag(Integer.valueOf(i10));
        bVar.L.setOnClickListener(new e(this));
    }

    @NonNull
    /* renamed from: p */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View view;
        LayoutInflater from;
        int i11;
        if (i10 == 8) {
            from = LayoutInflater.from(viewGroup.getContext());
            i11 = c.d.mp_iot_item_smart_task_data;
        } else if (i10 == 9) {
            from = LayoutInflater.from(viewGroup.getContext());
            i11 = c.d.mp_iot_item_smart_common_add;
        } else {
            view = null;
            return new b(view);
        }
        view = from.inflate(i11, viewGroup, false);
        return new b(view);
    }

    public void q(a aVar) {
        this.f42836a = aVar;
    }

    public void r(int i10) {
        this.f42837b = i10;
        notifyDataSetChanged();
    }

    public void s(List<TempSmartBean> list) {
        this.f42838c.clear();
        if (list != null) {
            this.f42838c.addAll(list);
        }
        notifyDataSetChanged();
    }
}
