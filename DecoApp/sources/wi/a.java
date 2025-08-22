package wi;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import java.util.List;
import java.util.Map;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<EmergencyBean.EmergencyNumberBean> f87477a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f87478b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f87479c;

    public a(List<EmergencyBean.EmergencyNumberBean> list) {
        this.f87477a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        String str;
        EmergencyBean.EmergencyNumberBean emergencyNumberBean = this.f87477a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f87477a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getTitle().setText(String.valueOf(emergencyNumberBean.getNumberId()));
        if (TextUtils.isEmpty(emergencyNumberBean.getNumber())) {
            eVar.T().setContentText((int) R.string.m6_iot_space_detail_display_none);
        } else {
            Map<String, String> map = this.f87478b;
            if (map == null || map.get(emergencyNumberBean.getNumber()) == null) {
                tPTwoLineItemView = eVar.T();
                str = emergencyNumberBean.getNumber();
            } else {
                tPTwoLineItemView = eVar.T();
                str = this.f87478b.get(emergencyNumberBean.getNumber());
            }
            tPTwoLineItemView.setContentText(str);
        }
        eVar.f13134a.setTag(Integer.valueOf(i10));
        eVar.f13134a.setOnClickListener(this.f87479c);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f87479c = onClickListener;
    }

    public int getItemCount() {
        List<EmergencyBean.EmergencyNumberBean> list = this.f87477a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(Map<String, String> map) {
        this.f87478b = map;
        notifyDataSetChanged();
    }

    public void i(List<EmergencyBean.EmergencyNumberBean> list) {
        this.f87477a.clear();
        this.f87477a.addAll(list);
        notifyDataSetChanged();
    }
}
