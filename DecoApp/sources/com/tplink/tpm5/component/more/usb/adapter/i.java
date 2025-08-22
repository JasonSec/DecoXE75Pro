package com.tplink.tpm5.component.more.usb.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import gk.bi;
import java.util.List;

public class i extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<UsbDeviceBean> f65631a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f65632b = null;

    static class a extends RecyclerView.a0 {
        bi I;

        public a(@NonNull View view) {
            super(view);
            this.I = bi.a(view);
        }
    }

    public i(List<UsbDeviceBean> list) {
        this.f65631a = list;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(a aVar, Context context) {
        int progress = aVar.I.f80786e.getProgress();
        if (progress < 90) {
            return g.s(context.getString(R.string.usb_ample_space_available), context.getString(R.string.usb_percent_used, new Object[]{Integer.valueOf(progress)}));
        }
        return g.s(context.getString(R.string.usb_storage_space_running_out), context.getString(R.string.usb_percent_used, new Object[]{Integer.valueOf(progress)}));
    }

    public int getItemCount() {
        List<UsbDeviceBean> list = this.f65631a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        UsbDeviceBean usbDeviceBean = this.f65631a.get(i10);
        aVar.I.f80783b.setTitleText(usbDeviceBean.getName());
        Context context = aVar.f13134a.getContext();
        aVar.I.f80784c.setText(context.getString(R.string.usb_space, new Object[]{FlowUnitUtils.d(context, Long.valueOf(usbDeviceBean.getAvailableSpace())), FlowUnitUtils.d(context, Long.valueOf(usbDeviceBean.getMaxSpace()))}));
        aVar.I.f80786e.setProgress((int) (100 - ((usbDeviceBean.getAvailableSpace() * 100) / usbDeviceBean.getMaxSpace())));
        aVar.I.f80783b.getEndIcon().setTag(usbDeviceBean);
        (g.q(context) ? aVar.I.f80783b : aVar.I.f80783b.getEndIcon()).setOnClickListener(this.f65632b);
        List<UsbDeviceBean.PartitionBean> partitions = usbDeviceBean.getPartitions();
        if (partitions == null || partitions.size() <= 1) {
            aVar.I.f80785d.setVisibility(8);
        } else {
            aVar.I.f80785d.setVisibility(0);
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < partitions.size(); i11++) {
                UsbDeviceBean.PartitionBean partitionBean = partitions.get(i11);
                sb2.append(String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{context.getString(R.string.usb_disk_pid, new Object[]{partitionBean.getPid()}), context.getString(R.string.usb_space, new Object[]{FlowUnitUtils.d(context, Long.valueOf(partitionBean.getAvailableSpace())), FlowUnitUtils.d(context, Long.valueOf(partitionBean.getMaxSpace()))})}));
                if (i11 < partitions.size() - 1) {
                    sb2.append("\n");
                }
            }
            aVar.I.f80785d.setText(sb2);
        }
        g.g(aVar.I.f80783b).h(new g(context));
        g.g(aVar.I.f80786e).r(new h(aVar, context));
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(bi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void k(View.OnClickListener onClickListener) {
        this.f65632b = onClickListener;
    }
}
