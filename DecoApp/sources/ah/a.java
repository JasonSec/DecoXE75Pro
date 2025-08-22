package ah;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<GenericDevice> f53565a = new ArrayList();

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        GenericDevice genericDevice = this.f53565a.get(i10);
        eVar.T().setTitleText(genericDevice.getDeviceNickname());
        eVar.T().setContentText(genericDevice.getDeviceMac());
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(List<GenericDevice> list) {
        if (list != null) {
            this.f53565a.clear();
            this.f53565a.addAll(list);
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f53565a.size();
    }
}
