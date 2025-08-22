package oi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import java.util.List;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67521a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f67522b;

    /* renamed from: c  reason: collision with root package name */
    private List<DevicePortItem> f67523c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f67524d = null;

    public e(Context context, List<DevicePortItem> list, boolean z10) {
        this.f67521a = context;
        this.f67523c = list;
        this.f67522b = z10;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        DevicePortItem devicePortItem = this.f67523c.get(i10);
        eVar.f13134a.setTag(devicePortItem);
        eVar.f13134a.setEnabled(devicePortItem != null || !this.f67522b);
        eVar.T().K(i10 + 1 != getItemCount());
        eVar.T().getTitle().setText(this.f67521a.getString(R.string.common_port));
        if (devicePortItem == null || devicePortItem.isEmpty()) {
            if (this.f67522b) {
                tPTwoLineItemView = eVar.T();
                i11 = R.string.port_unavailable;
            } else {
                tPTwoLineItemView = eVar.T();
                i11 = R.string.port_selectable;
            }
            tPTwoLineItemView.setContentText(i11);
        } else {
            TPTwoLineItemView T = eVar.T();
            Context context = this.f67521a;
            T.setContentText(context.getString(R.string.port_name, new Object[]{devicePortItem.getDeviceMultiPortString(context), devicePortItem.getDeviceName()}));
        }
        eVar.f13134a.setTag(devicePortItem);
        eVar.f13134a.setOnClickListener(this.f67524d);
    }

    @NonNull
    /* renamed from: f */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f67524d = onClickListener;
    }

    public int getItemCount() {
        List<DevicePortItem> list = this.f67523c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void h(List<DevicePortItem> list, boolean z10) {
        this.f67523c = list;
        this.f67522b = z10;
        notifyDataSetChanged();
    }
}
