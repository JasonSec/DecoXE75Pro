package n9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class g extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f48930a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AutomationTaskBean> f48931b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f48932c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f48933d = null;

    /* renamed from: e  reason: collision with root package name */
    private a f48934e = null;

    /* renamed from: f  reason: collision with root package name */
    private c f48935f;

    public interface a {
        void a(AutomationTaskBean automationTaskBean);

        void b(AutomationTaskBean automationTaskBean);

        void c(AutomationTaskBean automationTaskBean);
    }

    public g(Context context, List<AutomationTaskBean> list) {
        this.f48930a = context;
        this.f48931b = list;
    }

    private List<Integer> l(AutomationTaskBean automationTaskBean) {
        ArrayList arrayList = new ArrayList();
        if (!"all_day".equals(automationTaskBean.getTask_mode())) {
            arrayList.add(Integer.valueOf(b.v(EnumIotCategoryType.TIME)));
        }
        for (AutomationTriggerBean category : automationTaskBean.getTrigger_list()) {
            arrayList.add(Integer.valueOf(b.v(category.getCategory())));
        }
        arrayList.add(Integer.valueOf(c.f.mp_svg_arrow_line_end));
        for (ShortcutActionBean category2 : automationTaskBean.getAction_list()) {
            arrayList.add(Integer.valueOf(b.v(category2.getCategory())));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        View.OnClickListener onClickListener;
        if (this.f48935f == null) {
            this.f48935f = new sb.c();
        }
        if (!this.f48935f.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/adapter/SmartAutomationMainAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f48932c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean n(View view) {
        View.OnLongClickListener onLongClickListener = this.f48933d;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o(AutomationTaskBean automationTaskBean, e eVar) {
        Context context;
        int i10;
        if (automationTaskBean.is_enable()) {
            context = this.f48930a;
            i10 = c.k.common_enabled;
        } else {
            context = this.f48930a;
            i10 = c.k.common_disabled;
        }
        return com.tplink.design.util.accessibility.g.s(eVar.T().getTitle().getText().toString(), context.getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 p(e eVar) {
        if (this.f48934e == null) {
            return null;
        }
        this.f48934e.c((AutomationTaskBean) eVar.T().getTag());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 q(e eVar) {
        if (this.f48934e == null) {
            return null;
        }
        this.f48934e.b((AutomationTaskBean) eVar.T().getTag());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 r(e eVar) {
        if (this.f48934e == null) {
            return null;
        }
        this.f48934e.a((AutomationTaskBean) eVar.T().getTag());
        return null;
    }

    public int getItemCount() {
        List<AutomationTaskBean> list = this.f48931b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void k(a aVar) {
        this.f48934e = aVar;
    }

    /* renamed from: s */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        gm.a aVar;
        String str;
        int i11;
        AutomationTaskBean automationTaskBean = this.f48931b.get(i10);
        eVar.T().getTitle().setText(automationTaskBean.getTask_name());
        eVar.T().getTag().setText(automationTaskBean.is_enable() ? "" : this.f48930a.getString(c.k.common_disabled));
        eVar.T().getTag().setVisibility(automationTaskBean.is_enable() ? 8 : 0);
        eVar.T().setContentText((CharSequence) com.tplink.apps.extensions.spannable.a.H().E(this.f48930a, l(automationTaskBean), 24, 24));
        eVar.T().setTag(automationTaskBean);
        eVar.T().setOnClickListener(new a(this));
        eVar.T().setOnLongClickListener(new b(this));
        com.tplink.design.util.accessibility.d r10 = com.tplink.design.util.accessibility.g.g(eVar.T()).r(new c(this, automationTaskBean, eVar));
        int i12 = c.k.common_delete;
        com.tplink.design.util.accessibility.d q10 = r10.q(i12, this.f48930a.getString(i12), new d(this, eVar));
        if (automationTaskBean.is_enable()) {
            i11 = c.k.advanced_notify_disable;
            str = this.f48930a.getString(i11);
            aVar = new e(this, eVar);
        } else {
            i11 = c.k.advanced_notify_enable;
            str = this.f48930a.getString(i11);
            aVar = new f(this, eVar);
        }
        q10.q(i11, str, aVar);
        int size = this.f48931b.size() - 1;
        MaterialDivider divider = eVar.T().getDivider();
        if (i10 == size) {
            divider.setVisibility(8);
        } else {
            divider.setVisibility(0);
        }
    }

    @NonNull
    /* renamed from: t */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void u(View.OnClickListener onClickListener) {
        this.f48932c = onClickListener;
    }

    public void v(View.OnLongClickListener onLongClickListener) {
        this.f48933d = onLongClickListener;
    }
}
