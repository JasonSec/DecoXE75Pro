package zh;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.view.x4;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ld.b;
import sb.d;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<GenericDevice> f68465a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f68466b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f68467c = null;

    /* renamed from: d  reason: collision with root package name */
    private final String f68468d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f68469e;

    public interface a {
        void a();
    }

    public c(@NonNull List<GenericDevice> list) {
        this.f68468d = list.get(0).getDeviceId();
        for (GenericDevice next : list) {
            if (b.q0(next)) {
                this.f68465a.add(next);
                this.f68466b.add(next.getDeviceId());
            }
        }
    }

    public c(@NonNull List<GenericDevice> list, List<String> list2) {
        this.f68468d = list.get(0).getDeviceId();
        for (GenericDevice next : list) {
            if (list2.contains(next.getDeviceId())) {
                this.f68465a.add(next);
            }
        }
        this.f68466b.addAll(list2);
    }

    private void j(int i10) {
        GenericDevice genericDevice = this.f68465a.get(i10);
        if (this.f68466b.contains(genericDevice.getDeviceId())) {
            this.f68466b.remove(genericDevice.getDeviceId());
        } else {
            this.f68466b.add(genericDevice.getDeviceId());
        }
        notifyItemChanged(i10);
        a aVar = this.f68467c;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(int i10, View view) {
        if (this.f68469e == null) {
            this.f68469e = new sb.c();
        }
        if (!this.f68469e.b(d.b("com/tplink/tpm5/component/more/rebootschedule/adapter/RebootDeviceSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            j(i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String m(GenericDevice genericDevice, TPTwoLineItemView tPTwoLineItemView) {
        return g.s(genericDevice.getDeviceNickname(), b.l0(genericDevice) ? tPTwoLineItemView.getContext().getString(R.string.common_main_deco) : "", tPTwoLineItemView.getContext().getString(R.string.address_detail_mac_address), genericDevice.getDeviceMac(), genericDevice.getDeviceModel());
    }

    private void q(TPTwoLineItemView tPTwoLineItemView, GenericDevice genericDevice) {
        com.tplink.design.util.accessibility.d r10 = g.g(tPTwoLineItemView).r(new b(genericDevice, tPTwoLineItemView));
        Objects.requireNonNull(tPTwoLineItemView);
        r10.f(new com.tplink.apps.feature.parentalcontrols.athome.adapter.d(tPTwoLineItemView));
    }

    public void g() {
        this.f68466b.clear();
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f68465a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<String> h() {
        return this.f68466b;
    }

    public int i() {
        return this.f68466b.size();
    }

    public boolean k() {
        if (this.f68465a.isEmpty()) {
            return false;
        }
        return this.f68466b.contains(this.f68468d);
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        GenericDevice genericDevice = this.f68465a.get(i10);
        TPTwoLineItemView T = eVar.T();
        T.K(i10 + 1 < getItemCount());
        T.setActionMode(2);
        T.setActionChecked(this.f68466b.contains(genericDevice.getDeviceId()));
        T.getStartIcon().setVisibility(0);
        T.setStartIcon(x4.a(T.getContext(), new DeviceInfoItem(genericDevice)));
        T.setTitleText(genericDevice.getDeviceNickname());
        T.setContentText(genericDevice.getDeviceMac());
        T.getActionCheckbox().setClickable(false);
        T.setOnClickListener(new a(this, i10));
        if (b.l0(genericDevice)) {
            T.setLabelText((int) R.string.common_main_deco);
            T.getLabel().setTextColor(ContextCompat.getColor(T.getContext(), nk.b.o(T.getContext())));
            T.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
            T.getLabel().setVisibility(0);
        } else {
            T.getLabel().setVisibility(8);
        }
        q(T, genericDevice);
    }

    @NonNull
    /* renamed from: o */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void p() {
        this.f68466b.clear();
        for (int i10 = 0; i10 < this.f68465a.size(); i10++) {
            this.f68466b.add(this.f68465a.get(i10).getDeviceId());
        }
        notifyDataSetChanged();
    }

    public void r(@NonNull List<GenericDevice> list) {
        this.f68465a.clear();
        this.f68466b.clear();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (b.q0(list.get(i10))) {
                this.f68465a.add(list.get(i10));
                this.f68466b.add(list.get(i10).getDeviceId());
            }
        }
        notifyDataSetChanged();
    }

    public void s(a aVar) {
        this.f68467c = aVar;
    }
}
