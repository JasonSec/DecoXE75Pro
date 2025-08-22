package pf;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.List;
import sb.c;
import sb.d;

public class b extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<DeviceSelectBean> f67849a;

    /* renamed from: b  reason: collision with root package name */
    private a f67850b;

    /* renamed from: c  reason: collision with root package name */
    private c f67851c;

    public interface a {
        void a();
    }

    public b(List<DeviceSelectBean> list) {
        this.f67849a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(e eVar, DeviceSelectBean deviceSelectBean, View view) {
        if (this.f67851c == null) {
            this.f67851c = new c();
        }
        if (!this.f67851c.b(d.b("com/tplink/tpm5/component/account/notify/adapter/NotifyDeviceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().getActionCheckbox().toggle();
            deviceSelectBean.setSelected(eVar.T().I());
            a aVar = this.f67850b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public List<DeviceSelectBean> f() {
        return this.f67849a;
    }

    public int getItemCount() {
        List<DeviceSelectBean> list = this.f67849a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DeviceSelectBean deviceSelectBean = this.f67849a.get(i10);
        GenericDevice meshDevice = deviceSelectBean.getMeshDevice();
        if (meshDevice != null) {
            OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(meshDevice.getDeviceModel());
            eVar.T().setTitleText(deviceSelectBean.getNetworkName());
            eVar.T().setContentText(meshDevice.getDeviceMac());
            eVar.T().setStartIcon(fromCloudModelOrDefault.getCategoryImageResource());
            eVar.T().getActionCheckbox().setClickable(false);
            eVar.T().setOnClickListener(new a(this, eVar, deviceSelectBean));
        }
        eVar.T().setActionChecked(deviceSelectBean.isSelected());
    }

    @NonNull
    /* renamed from: i */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        return S;
    }

    public void j(List<DeviceSelectBean> list) {
        this.f67849a = list;
        notifyDataSetChanged();
    }

    public void k(a aVar) {
        this.f67850b = aVar;
    }
}
