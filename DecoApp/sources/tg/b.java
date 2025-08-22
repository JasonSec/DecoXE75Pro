package tg;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingAlertActivity;
import java.util.List;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f68079a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68080b;

    /* renamed from: c  reason: collision with root package name */
    private String f68081c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f68082d;

    public interface a {
        void a(View view);
    }

    public b(List<String> list) {
        this.f68079a = list;
    }

    private int f(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1038134142:
                if (str.equals(DataSettingAlertActivity.NotificationWay.SMS_NOTIFICATIONS)) {
                    c10 = 0;
                    break;
                }
                break;
            case -800874365:
                if (str.equals(DataSettingAlertActivity.NotificationWay.PUSH_NOTIFICATIONS)) {
                    c10 = 1;
                    break;
                }
                break;
            case -342418787:
                if (str.equals(DataSettingAlertActivity.NotificationWay.PUSH_SMS_NOTIFICATIONS)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return R.string.advanced_data_setting_usage_alert_sms_notifications;
            case 1:
                return R.string.alert_action_push_notifications;
            case 2:
                return R.string.advanced_data_setting_usage_alert_push_sms_notifications;
            default:
                return R.string.common_off;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f68082d == null) {
            this.f68082d = new sb.c();
        }
        if (!this.f68082d.b(d.b("com/tplink/tpm5/component/more/datasetting/adapter/PushSettingCheckAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            k((String) view.getTag());
            View.OnClickListener onClickListener = this.f68080b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int getItemCount() {
        List<String> list = this.f68079a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f68079a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68079a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(f(str));
        cVar.f13134a.setTag(str);
        cVar.f13134a.setOnClickListener(new a(this));
        cVar.T().getActionRadio().setChecked(str.equals(this.f68081c));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void j(List<String> list) {
        this.f68079a = list;
        notifyDataSetChanged();
    }

    public void k(String str) {
        this.f68081c = str;
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f68080b = onClickListener;
    }
}
