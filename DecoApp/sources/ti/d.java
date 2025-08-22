package ti;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallType;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import java.util.Map;
import jk.a;
import kotlin.d1;
import nk.b;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CallLogBean> f87390a;

    /* renamed from: b  reason: collision with root package name */
    private Context f87391b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f87392c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f87393d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, String> f87394e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f87395f;

    public d(List<CallLogBean> list) {
        this.f87390a = list;
    }

    private int h(String str) {
        if ("incoming".equals(str)) {
            return R.mipmap.voip_call_log_income;
        }
        if ("outgoing".equals(str)) {
            return R.mipmap.voip_call_log_outgoing;
        }
        if (CallType.FORWARD.equals(str)) {
            return R.mipmap.voip_call_log_transfer;
        }
        return -1;
    }

    private String i(String str) {
        Context context;
        int i10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1073880421:
                if (str.equals(CallType.MISSED)) {
                    c10 = 0;
                    break;
                }
                break;
            case -677145915:
                if (str.equals(CallType.FORWARD)) {
                    c10 = 1;
                    break;
                }
                break;
            case 61682540:
                if (str.equals("outgoing")) {
                    c10 = 2;
                    break;
                }
                break;
            case 92796966:
                if (str.equals("incoming")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                context = this.f87391b;
                i10 = R.string.telephony_call_log_missed_call;
                break;
            case 1:
                context = this.f87391b;
                i10 = R.string.voip_call_forwarding;
                break;
            case 2:
                context = this.f87391b;
                i10 = R.string.voip_call_log_call_type_outgoing;
                break;
            case 3:
                context = this.f87391b;
                i10 = R.string.voip_call_log_call_type_incoming;
                break;
            default:
                return "";
        }
        return context.getString(i10);
    }

    private String j(String str) {
        Map<String, String> map = this.f87394e;
        return (map == null || map.get(str) == null) ? str : this.f87394e.get(str);
    }

    private SpannableString k(CallLogBean callLogBean) {
        if (h(callLogBean.getCallType()) == -1) {
            return SpannableString.valueOf(a.k(this.f87391b, Long.valueOf(callLogBean.getDate().longValue() * 1000)));
        }
        SpannableString spannableString = new SpannableString("[icon] " + a.k(this.f87391b, Long.valueOf(callLogBean.getDate().longValue() * 1000)));
        Drawable drawable = ContextCompat.getDrawable(this.f87391b, h(callLogBean.getCallType()));
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getMinimumHeight());
            spannableString.setSpan(new ImageSpan(drawable, 0), 0, 6, 17);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l() {
        return this.f87391b.getString(R.string.camera_security_activate_to_view_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m(e eVar, CallLogBean callLogBean) {
        String charSequence = eVar.T().getTitle().getText().toString();
        String i10 = i(callLogBean.getCallType());
        if (CallType.FORWARD.equals(callLogBean.getCallType())) {
            i10 = g.t(new String[]{this.f87391b.getString(R.string.voip_call_forwarding), callLogBean.getForwardNumber()}, Boolean.TRUE);
        }
        return g.s(charSequence, i10, a.k(this.f87391b, Long.valueOf(callLogBean.getDate().longValue() * 1000)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 n(e eVar) {
        View.OnClickListener onClickListener = this.f87395f;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(eVar.f13134a);
        return null;
    }

    public int getItemCount() {
        List<CallLogBean> list = this.f87390a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TextView textView;
        int i11;
        CallLogBean callLogBean = this.f87390a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f87390a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().getTitle().setText(j(callLogBean.getNumber()));
        if (CallType.MISSED.equals(callLogBean.getCallType())) {
            textView = eVar.T().getTitle();
            i11 = 2132018635;
        } else {
            textView = eVar.T().getTitle();
            i11 = 2132018650;
        }
        TextViewCompat.E(textView, i11);
        eVar.T().setContentText((CharSequence) k(callLogBean));
        eVar.f13134a.setTag(callLogBean);
        eVar.f13134a.setOnLongClickListener(this.f87393d);
        eVar.f13134a.setTag(callLogBean);
        eVar.f13134a.setOnClickListener(this.f87392c);
        g.g(eVar.T()).h(new a(this)).r(new b(this, eVar, callLogBean)).q(R.string.common_delete, this.f87391b.getString(R.string.common_delete), new c(this, eVar));
    }

    @NonNull
    /* renamed from: p */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f87391b = viewGroup.getContext();
        e S = e.S(viewGroup);
        ExtensionsKt.n0(S.T(), (Integer) null, Integer.valueOf(b.i(viewGroup.getContext())));
        S.T().setEndIcon((int) R.drawable.svg_info_ring_highlight);
        return S;
    }

    public void q(View.OnClickListener onClickListener) {
        this.f87395f = onClickListener;
    }

    public void r(View.OnClickListener onClickListener) {
        this.f87392c = onClickListener;
    }

    public void s(View.OnLongClickListener onLongClickListener) {
        this.f87393d = onLongClickListener;
    }

    public void t(List<CallLogBean> list) {
        this.f87390a.clear();
        this.f87390a.addAll(list);
        notifyDataSetChanged();
    }

    public void u(Map<String, String> map) {
        this.f87394e = map;
        notifyDataSetChanged();
    }
}
