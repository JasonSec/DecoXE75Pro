package com.tplink.tpm5.component.dashboard.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import java.util.List;

public class c extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<AutomationTaskBean> f60685a;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final TextView I;

        public a(View view) {
            super(view);
            this.I = (TextView) view.findViewById(R.id.text);
        }
    }

    public c(List<AutomationTaskBean> list) {
        this.f60685a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        AutomationTaskBean automationTaskBean;
        if (i10 >= 0 && i10 < this.f60685a.size() && (automationTaskBean = this.f60685a.get(i10)) != null) {
            aVar.I.setText(automationTaskBean.getTask_name());
        }
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_message_auto_infinite_item, viewGroup, false));
    }

    public int getItemCount() {
        List<AutomationTaskBean> list = this.f60685a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
