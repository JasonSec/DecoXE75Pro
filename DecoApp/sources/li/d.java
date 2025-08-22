package li;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.systemtime.bean.SystemTimezoneBean;
import java.util.List;
import java.util.Locale;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SystemTimezoneBean.TimezoneInfo> f67290a;

    /* renamed from: b  reason: collision with root package name */
    private SystemTimezoneBean.TimezoneInfo f67291b;

    /* renamed from: c  reason: collision with root package name */
    private int f67292c;

    /* renamed from: d  reason: collision with root package name */
    private a f67293d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f67294e;

    public interface a {
        void a(SystemTimezoneBean.TimezoneInfo timezoneInfo);
    }

    public d(List<SystemTimezoneBean.TimezoneInfo> list, SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        this.f67290a = list;
        this.f67291b = timezoneInfo;
    }

    private int h(SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        for (SystemTimezoneBean.TimezoneInfo next : this.f67290a) {
            if (timezoneInfo.getName().equals(next.getName())) {
                return this.f67290a.indexOf(next);
            }
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f67294e == null) {
            this.f67294e = new sb.c();
        }
        if (!this.f67294e.b(sb.d.b("com/tplink/tpm5/component/more/systemtime/adapter/TimezoneListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67291b = (SystemTimezoneBean.TimezoneInfo) view.getTag();
            notifyDataSetChanged();
            a aVar = this.f67293d;
            if (aVar != null) {
                aVar.a(this.f67291b);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(int i10, Context context, int i11, String str) {
        String[] strArr = {String.valueOf(Math.abs(i10)), context.getString(Math.abs(i10) > 1 ? R.string.common_hours : R.string.speedtest_unit_hour)};
        Boolean bool = Boolean.TRUE;
        String t10 = g.t(strArr, bool);
        String t11 = g.t(new String[]{String.valueOf(i11), context.getString(i11 > 1 ? R.string.common_minutes : R.string.common_minute)}, bool);
        if (i11 > 0) {
            t10 = context.getString(R.string.parent_control_time_control_and, new Object[]{t10, t11});
        }
        return g.t(new String[]{"UTC", context.getString(i10 > 0 ? R.string.more_system_time_time_zone_item_plus_label : R.string.more_system_time_time_zone_item_minus_label), t10, str}, bool);
    }

    private void o(@NonNull c cVar, int i10, int i11, String str) {
        g.g(cVar.T()).r(new b(i10, cVar.T().getContext(), i11, str)).f(new c(cVar));
    }

    public int getItemCount() {
        List<SystemTimezoneBean.TimezoneInfo> list = this.f67290a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int i() {
        return this.f67292c;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        SystemTimezoneBean.TimezoneInfo timezoneInfo = this.f67290a.get(i10);
        cVar.T().K(i10 != this.f67290a.size() - 1);
        if (this.f67291b == null || !timezoneInfo.getName().equals(this.f67291b.getName())) {
            cVar.T().getActionRadio().setChecked(false);
        } else {
            cVar.T().getActionRadio().setChecked(true);
            this.f67292c = this.f67290a.indexOf(timezoneInfo);
        }
        String name = timezoneInfo.getName();
        int timezone = timezoneInfo.getTimezone() / 60;
        int timezone2 = timezoneInfo.getTimezone() % 60;
        cVar.T().setTitleText(cVar.T().getContext().getString(R.string.advanced_system_timezone_name, new Object[]{String.format(Locale.US, "%+03d:%02d", new Object[]{Integer.valueOf(timezone), Integer.valueOf(timezone2)}), name}));
        cVar.T().setTag(timezoneInfo);
        cVar.T().setOnClickListener(new a(this));
        o(cVar, timezone, timezone2, name);
    }

    @NonNull
    /* renamed from: n */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void p(a aVar) {
        this.f67293d = aVar;
    }

    public void q(List<SystemTimezoneBean.TimezoneInfo> list, SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        this.f67290a.clear();
        this.f67290a.addAll(list);
        this.f67291b = timezoneInfo;
        if (timezoneInfo != null) {
            this.f67292c = h(timezoneInfo);
        }
        notifyDataSetChanged();
    }

    public void r(SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        this.f67291b = timezoneInfo;
        notifyDataSetChanged();
    }
}
