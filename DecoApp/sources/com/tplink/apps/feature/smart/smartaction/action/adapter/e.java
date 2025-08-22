package com.tplink.apps.feature.smart.smartaction.action.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<b> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f42239e = 8;

    /* renamed from: f  reason: collision with root package name */
    private static final int f42240f = 9;

    /* renamed from: g  reason: collision with root package name */
    public static final int f42241g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f42242h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f42243i = 3;

    /* renamed from: a  reason: collision with root package name */
    private a f42244a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f42245b;

    /* renamed from: c  reason: collision with root package name */
    private final List<TempSmartBean> f42246c;

    /* renamed from: d  reason: collision with root package name */
    private c f42247d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    static class b extends RecyclerView.a0 {
        View I;
        TPTwoLineItemView J;
        Button K;
        View L;

        public b(View view) {
            super(view);
            this.I = view;
            this.J = (TPTwoLineItemView) view.findViewById(c.C0358c.task_data_item_view);
            this.K = (Button) view.findViewById(c.C0358c.smart_common_add);
            this.L = view.findViewById(c.C0358c.item_mask);
        }
    }

    public e(List<TempSmartBean> list, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f42246c = arrayList;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f42245b = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        a aVar;
        if (this.f42247d == null) {
            this.f42247d = new sb.c();
        }
        if (!this.f42247d.b(d.b("com/tplink/apps/feature/smart/smartaction/action/adapter/SmartActionAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f42244a) != null) {
            aVar.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        a aVar;
        if (this.f42247d == null) {
            this.f42247d = new sb.c();
        }
        if (!this.f42247d.b(d.b("com/tplink/apps/feature/smart/smartaction/action/adapter/SmartActionAdapter", "lambda$onBindViewHolder$3", new Object[]{view})) && (aVar = this.f42244a) != null) {
            aVar.a(view);
        }
    }

    public int getItemCount() {
        return this.f42245b == 3 ? this.f42246c.size() + 1 : this.f42246c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return (this.f42245b == 3 && i10 == getItemCount() + -1) ? 9 : 8;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        int i11 = 8;
        if (8 == getItemViewType(i10)) {
            ShortcutActionBean actionBean = this.f42246c.get(i10).getActionBean();
            TPTwoLineItemView tPTwoLineItemView = bVar.J;
            boolean isAvailable = this.f42246c.get(i10).isAvailable();
            View view = bVar.L;
            if (!isAvailable) {
                i11 = 0;
            }
            view.setVisibility(i11);
            tPTwoLineItemView.getStartIcon().setVisibility(0);
            tPTwoLineItemView.getStartIcon().setImageResource(com.tplink.apps.feature.smart.smartaction.utils.b.w(actionBean.getCategory()));
            tPTwoLineItemView.getTitle().setText(actionBean.getAction_name());
            tPTwoLineItemView.setContentText(com.tplink.apps.feature.smart.smartaction.utils.b.c(tPTwoLineItemView.getContext(), actionBean));
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(c.f.mp_svg_cross_circle_surface);
            tPTwoLineItemView.getEndIcon().setImportantForAccessibility(2);
            tPTwoLineItemView.getEndIcon().setTag(this.f42246c.get(i10));
            tPTwoLineItemView.getEndIcon().setOnClickListener(new a(this));
            com.tplink.design.util.accessibility.d r10 = g.g(tPTwoLineItemView).g().r(new b(tPTwoLineItemView));
            int i12 = c.k.common_remove;
            r10.q(i12, tPTwoLineItemView.getContext().getString(i12), new c(tPTwoLineItemView));
        } else {
            bVar.K.setText(c.f.mp_iot_m6_shortcut_action_add_title);
        }
        bVar.I.setTag(Integer.valueOf(i10));
        bVar.I.setOnClickListener(new d(this));
    }

    @NonNull
    /* renamed from: n */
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

    public void o(int i10) {
        this.f42245b = i10;
        notifyDataSetChanged();
    }

    public void p(a aVar) {
        this.f42244a = aVar;
    }

    public void q(List<TempSmartBean> list) {
        this.f42246c.clear();
        if (list != null) {
            this.f42246c.addAll(list);
        }
        notifyDataSetChanged();
    }
}
