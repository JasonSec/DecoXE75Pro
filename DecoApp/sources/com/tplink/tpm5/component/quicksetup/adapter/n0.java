package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import ld.b;
import sb.c;
import sb.d;

public class n0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<GenericDevice> f76406a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<GenericDevice> f76407b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f76408c;

    /* renamed from: d  reason: collision with root package name */
    private c f76409d;

    public interface a {
        void a(int i10);
    }

    public n0(@NonNull List<GenericDevice> list, String str) {
        for (GenericDevice next : list) {
            if (!str.equals(next.getDeviceId())) {
                this.f76407b.add(next);
            }
        }
    }

    private void h(GenericDevice genericDevice, int i10) {
        if (this.f76406a.contains(genericDevice)) {
            this.f76406a.remove(genericDevice);
        } else {
            this.f76406a.add(genericDevice);
        }
        this.f76408c.a(this.f76406a.size());
        notifyItemChanged(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(GenericDevice genericDevice, int i10, View view) {
        if (this.f76409d == null) {
            this.f76409d = new c();
        }
        if (!this.f76409d.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshRemoveDeviceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            h(genericDevice, i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(GenericDevice genericDevice, int i10, View view) {
        if (this.f76409d == null) {
            this.f76409d = new c();
        }
        if (!this.f76409d.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshRemoveDeviceAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            h(genericDevice, i10);
        }
    }

    public List<String> g() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice deviceId : this.f76406a) {
            arrayList.add(deviceId.getDeviceId());
        }
        return arrayList;
    }

    public int getItemCount() {
        return this.f76407b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        GenericDevice genericDevice = this.f76407b.get(i10);
        eVar.T().setTag(genericDevice);
        boolean z10 = true;
        eVar.T().setActionMode(1);
        eVar.T().setActionChecked(this.f76406a.contains(genericDevice));
        eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).getCategoryImageResource(b.d(genericDevice)));
        eVar.T().setTitleText(genericDevice.getDeviceNickname());
        eVar.T().setContentText(genericDevice.getDeviceMac());
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getActionRadio().setOnClickListener(new l0(this, genericDevice, i10));
        eVar.T().setOnClickListener(new m0(this, genericDevice, i10));
    }

    @NonNull
    /* renamed from: l */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void m(a aVar) {
        this.f76408c = aVar;
    }
}
