package com.tplink.tpm5.component.more.usb.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.component.more.usb.bean.TimeMachineDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;
import gk.wh;
import java.util.Objects;

public class d extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f65617a;

    /* renamed from: b  reason: collision with root package name */
    private TimeMachineDeviceBean f65618b;

    /* renamed from: c  reason: collision with root package name */
    private a f65619c = null;

    public interface a {
        void a(View view, String str, String str2);
    }

    static class b extends RecyclerView.a0 {
        wh I;

        public b(@NonNull View view) {
            super(view);
            this.I = wh.a(view);
        }
    }

    public d(Context context, TimeMachineDeviceBean timeMachineDeviceBean) {
        this.f65617a = context;
        this.f65618b = timeMachineDeviceBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(TimeMachineUsbBean timeMachineUsbBean, View view, String str) {
        TimeMachineDeviceBean timeMachineDeviceBean = this.f65618b;
        timeMachineDeviceBean.selectUsbPartition((String) null, str, timeMachineDeviceBean.getStorageLimit());
        a aVar = this.f65619c;
        if (aVar != null) {
            aVar.a(view, timeMachineUsbBean.getId(), this.f65618b.getSelectedUuid());
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        TimeMachineUsbBean timeMachineUsbBean = this.f65618b.getTimeMachineBean().getUsbList().get(i10);
        f fVar = Objects.equals(timeMachineUsbBean.getId(), this.f65618b.getSelectedId()) ? new f(this.f65617a, this.f65618b.getSelectedUuid(), true, timeMachineUsbBean) : new f(this.f65617a, this.f65618b.getSelectedUuid(), false, timeMachineUsbBean);
        fVar.i(new c(this, timeMachineUsbBean));
        bVar.I.f86180b.setAdapter(fVar);
    }

    public int getItemCount() {
        TimeMachineDeviceBean timeMachineDeviceBean = this.f65618b;
        if (timeMachineDeviceBean == null || timeMachineDeviceBean.getTimeMachineBean().getUsbList() == null) {
            return 0;
        }
        return this.f65618b.getTimeMachineBean().getUsbList().size();
    }

    @NonNull
    /* renamed from: h */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(wh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void i(a aVar) {
        this.f65619c = aVar;
    }

    public void j(TimeMachineDeviceBean timeMachineDeviceBean) {
        this.f65618b = timeMachineDeviceBean;
        notifyDataSetChanged();
    }
}
