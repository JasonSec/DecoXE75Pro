package com.tplink.tpm5.component.network.message.adapter;

import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import java.util.List;

public class e0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<AutomationTaskBean> f74071a;

    /* renamed from: b  reason: collision with root package name */
    private a f74072b = null;

    public interface a {
        void a(boolean z10);
    }

    public e0(List<AutomationTaskBean> list) {
        this.f74071a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(AutomationTaskBean automationTaskBean, CompoundButton compoundButton, boolean z10, boolean z11) {
        automationTaskBean.setIs_enable(z10);
        a aVar = this.f74072b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        AutomationTaskBean automationTaskBean = this.f74071a.get(i10);
        cVar.T().setTitleText(automationTaskBean.getTask_name());
        cVar.T().setActionChecked(automationTaskBean.is_enable());
        cVar.T().setActionCheckedChangeListener(new d0(this, automationTaskBean));
    }

    public int getItemCount() {
        List<AutomationTaskBean> list = this.f74071a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(3);
        S.T().getActionSwitch().setClickable(false);
        return S;
    }

    public void i(a aVar) {
        this.f74072b = aVar;
    }
}
