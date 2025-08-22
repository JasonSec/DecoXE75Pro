package com.tplink.tpm5.component.more.usb.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;
import java.util.Objects;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f65622a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f65623b;

    /* renamed from: c  reason: collision with root package name */
    private final TimeMachineUsbBean f65624c;

    /* renamed from: d  reason: collision with root package name */
    private String f65625d;

    /* renamed from: e  reason: collision with root package name */
    private a f65626e = null;

    /* renamed from: f  reason: collision with root package name */
    private c f65627f;

    public interface a {
        void a(View view, String str);
    }

    public f(Context context, String str, boolean z10, TimeMachineUsbBean timeMachineUsbBean) {
        this.f65622a = context;
        this.f65624c = timeMachineUsbBean;
        this.f65623b = z10;
        this.f65625d = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(TimeMachineUsbBean.PartitionBean partitionBean, View view) {
        a aVar;
        if (this.f65627f == null) {
            this.f65627f = new c();
        }
        if (!this.f65627f.b(d.b("com/tplink/tpm5/component/more/usb/adapter/TimeMachineDiskDetailAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f65626e) != null) {
            aVar.a(view, partitionBean.getUuid());
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        TimeMachineUsbBean.PartitionBean partitionBean = this.f65624c.getPartitions().get(i10);
        if (getItemCount() > 1) {
            tPTwoLineItemView = eVar.T();
            str = partitionBean.getName() + "(" + partitionBean.getPid() + ":)";
        } else {
            tPTwoLineItemView = eVar.T();
            str = this.f65624c.getName();
        }
        tPTwoLineItemView.setTitleText(str);
        eVar.T().setContentText(eVar.T().getContent().getContext().getString(R.string.usb_space, new Object[]{FlowUnitUtils.d(this.f65622a, Long.valueOf(partitionBean.getAvailableSpace())), FlowUnitUtils.d(this.f65622a, Long.valueOf(partitionBean.getMaxSpace()))}));
        if (!this.f65623b || !Objects.equals(this.f65625d, partitionBean.getUuid())) {
            eVar.T().getEndIcon().setVisibility(8);
        } else {
            eVar.T().setEndIcon((int) R.drawable.svg_hook);
        }
        eVar.T().setOnClickListener(new e(this, partitionBean));
        eVar.T().setTag(partitionBean);
    }

    public int getItemCount() {
        TimeMachineUsbBean timeMachineUsbBean = this.f65624c;
        if (timeMachineUsbBean == null) {
            return 0;
        }
        return timeMachineUsbBean.getPartitions().size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i(a aVar) {
        this.f65626e = aVar;
    }
}
