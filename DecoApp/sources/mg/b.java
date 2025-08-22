package mg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ng.a;

public class b extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67358a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f67359b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f67360c;

    public b(Context context) {
        this.f67358a = context;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String f(String str) {
        return str;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        String str;
        a aVar = this.f67359b.get(i10);
        GenericDevice b10 = aVar.b();
        if (b10 != null) {
            dVar.T().setTitleText(b10.getDeviceNickname());
            dVar.T().setContentText((int) R.string.common_online);
            boolean z10 = true;
            dVar.T().getDetail().setText(this.f67358a.getString(R.string.message_new_device_content_mac, new Object[]{b10.getDeviceMac()}));
            if (ld.b.l0(b10)) {
                dVar.T().getLabel().setVisibility(0);
                dVar.T().getLabel().setText(R.string.common_main_deco);
                TextView label = dVar.T().getLabel();
                Context context = this.f67358a;
                label.setTextColor(ContextCompat.getColor(context, nk.b.o(context)));
                dVar.T().getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
                Context context2 = this.f67358a;
                String deviceMac = b10.getDeviceMac();
                Objects.requireNonNull(deviceMac);
                str = g.s(dVar.T().getTitle().getText().toString(), dVar.T().getLabel().getText().toString(), dVar.T().getContent().getText().toString(), context2.getString(R.string.mp_report_mac_address, new Object[]{deviceMac.replace("-", "")}));
            } else {
                dVar.T().getLabel().setVisibility(8);
                Context context3 = this.f67358a;
                String deviceMac2 = b10.getDeviceMac();
                Objects.requireNonNull(deviceMac2);
                str = g.s(dVar.T().getTitle().getText().toString(), dVar.T().getContent().getText().toString(), context3.getString(R.string.mp_report_mac_address, new Object[]{deviceMac2.replace("-", "")}));
            }
            dVar.T().setStartIcon(OnboardingDeviceModel.fromCloudModelOrDefault(b10.getDeviceModel()).getDeviceWellSmallImageResource());
            dVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
            TPThreeLineItemView T = dVar.T();
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            g.g(dVar.T()).r(new a(str));
        }
        dVar.T().setTag(aVar);
        dVar.T().setOnClickListener(this.f67360c);
    }

    public int getItemCount() {
        return this.f67359b.size();
    }

    @NonNull
    /* renamed from: h */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return d.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f67360c = onClickListener;
    }

    public void j(List<a> list) {
        this.f67359b.clear();
        this.f67359b.addAll(list);
        notifyDataSetChanged();
    }
}
