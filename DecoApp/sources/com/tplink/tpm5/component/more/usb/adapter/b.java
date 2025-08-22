package com.tplink.tpm5.component.more.usb.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.usb.bean.TimeMachineDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;
import gk.xh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f65610a;

    /* renamed from: b  reason: collision with root package name */
    private final List<TimeMachineDeviceBean> f65611b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f65612c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f65613d = null;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f65614e = null;

    static class a extends RecyclerView.a0 {
        xh I;

        public a(@NonNull View view) {
            super(view);
            this.I = xh.a(view);
        }
    }

    public b(Context context) {
        this.f65610a = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g(a aVar) {
        int progress = aVar.I.f86444h.getProgress();
        if (progress < 90) {
            return g.s(this.f65610a.getString(R.string.usb_ample_space_available), this.f65610a.getString(R.string.usb_percent_used, new Object[]{Integer.valueOf(progress)}));
        }
        return g.s(this.f65610a.getString(R.string.usb_storage_space_running_out), this.f65610a.getString(R.string.usb_percent_used, new Object[]{Integer.valueOf(progress)}));
    }

    public List<TimeMachineDeviceBean> f() {
        return this.f65611b;
    }

    public int getItemCount() {
        return this.f65611b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11;
        ProgressBar progressBar;
        a aVar2 = aVar;
        TimeMachineDeviceBean timeMachineDeviceBean = this.f65611b.get(i10);
        TimeMachineUsbBean selectedUsbBean = timeMachineDeviceBean.getSelectedUsbBean();
        String str = "";
        String name = selectedUsbBean == null ? str : selectedUsbBean.getName();
        TimeMachineUsbBean.PartitionBean selectedPartition = timeMachineDeviceBean.getSelectedPartition();
        aVar2.I.f86441e.setTitleText(timeMachineDeviceBean.getMeshDevice().getDeviceNickname());
        if (timeMachineDeviceBean.isEnable()) {
            aVar2.I.f86441e.getEndIcon().setVisibility(0);
            aVar2.I.f86439c.setVisibility(0);
        } else {
            aVar2.I.f86441e.getEndIcon().setVisibility(4);
            aVar2.I.f86439c.setVisibility(8);
        }
        aVar2.I.f86441e.setContentText(name);
        long maxSpace = selectedPartition == null ? 0 : selectedPartition.getMaxSpace();
        long availableSpace = selectedPartition == null ? 0 : selectedPartition.getAvailableSpace();
        if (selectedPartition != null) {
            str = selectedPartition.getPid();
        }
        Context context = this.f65610a;
        String string = context.getString(R.string.usb_space, new Object[]{FlowUnitUtils.d(context, Long.valueOf(availableSpace)), FlowUnitUtils.d(this.f65610a, Long.valueOf(maxSpace))});
        if (maxSpace > 0) {
            progressBar = aVar2.I.f86444h;
            i11 = (int) (100 - ((availableSpace * 100) / maxSpace));
        } else {
            progressBar = aVar2.I.f86444h;
            i11 = 100;
        }
        progressBar.setProgress(i11);
        aVar2.I.f86442f.setText(string);
        if (selectedUsbBean == null || selectedUsbBean.getPartitions().size() <= 1) {
            aVar2.I.f86438b.setTagText(name);
        } else {
            TPTwoLineItemView tPTwoLineItemView = aVar2.I.f86438b;
            tPTwoLineItemView.setTagText(name + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f65610a.getString(R.string.usb_disk_pid, new Object[]{str}));
        }
        aVar2.I.f86440d.setTagText(timeMachineDeviceBean.getStorageLimit() == 0 ? this.f65610a.getString(R.string.parent_control_time_limit_no_limit) : FlowUnitUtils.d(this.f65610a, Long.valueOf(timeMachineDeviceBean.getStorageLimit() * 1024)));
        aVar2.I.f86441e.setTag(timeMachineDeviceBean);
        aVar2.I.f86441e.setOnClickListener(this.f65612c);
        aVar2.I.f86438b.setTag(timeMachineDeviceBean);
        aVar2.I.f86438b.setOnClickListener(this.f65613d);
        aVar2.I.f86440d.setTag(timeMachineDeviceBean);
        aVar2.I.f86440d.setOnClickListener(this.f65614e);
        g.g(aVar2.I.f86444h).r(new a(this, aVar2));
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(xh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void j(View.OnClickListener onClickListener) {
        this.f65613d = onClickListener;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f65612c = onClickListener;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f65614e = onClickListener;
    }

    public void m(TimeMachineDeviceBean timeMachineDeviceBean) {
        Iterator<TimeMachineDeviceBean> it2 = this.f65611b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TimeMachineDeviceBean next = it2.next();
            if (timeMachineDeviceBean.getTimeMachineBean().getDeviceId().equals(next.getTimeMachineBean().getDeviceId())) {
                next.selectUsbPartition(timeMachineDeviceBean.getSelectedId(), timeMachineDeviceBean.getSelectedUuid(), timeMachineDeviceBean.getStorageLimit());
                break;
            }
        }
        notifyDataSetChanged();
    }

    public void n(List<TimeMachineDeviceBean> list) {
        this.f65611b.clear();
        this.f65611b.addAll(list);
        notifyDataSetChanged();
    }
}
