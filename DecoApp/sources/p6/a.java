package p6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.extensions.resource.k;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\f\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u000eH&J\u001e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH&J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000eH&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\nH&J\u001e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\nH&J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\u0006\u0010\u0006\u001a\u00020\u001eH&J\u001e\u0010 \u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001e0\nH&J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u001eH&J\b\u0010#\u001a\u00020\"H&J\b\u0010$\u001a\u00020\"H&J\u001a\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0&0%H&¨\u0006(À\u0006\u0003"}, d2 = {"Lp6/a;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationListBean;", "i", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTaskBean;", "bean", "n", "Lio/reactivex/a;", "h", "", "list", "k", "o", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutActionBean;", "l", "", "taskId", "actionList", "f", "actionBean", "m", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryListBean;", "g", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryBean;", "p", "", "removeAll", "historyList", "j", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTriggerBean;", "q", "d", "c", "", "a", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "e", "smartaction_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    int a();

    int b();

    @NotNull
    io.reactivex.a c(@NotNull AutomationTriggerBean automationTriggerBean);

    @NotNull
    io.reactivex.a d(@NotNull String str, @NotNull List<? extends AutomationTriggerBean> list);

    @NotNull
    LiveData<k<List<AutomationTaskBean>>> e();

    @NotNull
    io.reactivex.a f(@NotNull String str, @NotNull List<? extends ShortcutActionBean> list);

    @NotNull
    z<AutomationHistoryListBean> g();

    @NotNull
    io.reactivex.a h(@NotNull AutomationTaskBean automationTaskBean);

    @NotNull
    z<AutomationListBean> i();

    @NotNull
    io.reactivex.a j(boolean z10, @NotNull List<? extends AutomationHistoryBean> list);

    @NotNull
    io.reactivex.a k(@NotNull List<? extends AutomationTaskBean> list);

    @NotNull
    io.reactivex.a l(@NotNull ShortcutActionBean shortcutActionBean);

    @NotNull
    io.reactivex.a m(@NotNull ShortcutActionBean shortcutActionBean);

    @NotNull
    z<AutomationTaskBean> n(@NotNull AutomationTaskBean automationTaskBean);

    @NotNull
    List<AutomationTaskBean> o();

    @NotNull
    List<AutomationHistoryBean> p();

    @NotNull
    z<AutomationTriggerBean> q(@NotNull AutomationTriggerBean automationTriggerBean);
}
