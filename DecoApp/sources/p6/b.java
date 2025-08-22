package p6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H&J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0014H&J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\u0006\u0010\u001a\u001a\u00020\u0019H&J\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\tH&J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0019H&J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\tH&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"H&¨\u0006$À\u0006\u0003"}, d2 = {"Lp6/b;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutListBean;", "c", "", "sceneId", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSetBean;", "e", "", "sceneList", "Lio/reactivex/a;", "k", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryListBean;", "m", "", "removeAll", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryBean;", "historyList", "d", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSceneBean;", "shortcutBean", "j", "sceneBean", "b", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutActionBean;", "bean", "l", "actionList", "i", "shortcutActionBean", "f", "h", "g", "Landroidx/lifecycle/LiveData;", "a", "smartaction_release"}, k = 1, mv = {1, 7, 1})
public interface b {
    @NotNull
    LiveData<Boolean> a();

    @NotNull
    a b(@NotNull ShortcutSceneBean shortcutSceneBean);

    @NotNull
    z<ShortcutListBean> c();

    @NotNull
    a d(boolean z10, @NotNull List<? extends ShortcutHistoryBean> list);

    @NotNull
    z<ShortcutSetBean> e(@NotNull String str);

    @NotNull
    a f(@NotNull ShortcutActionBean shortcutActionBean);

    @NotNull
    List<ShortcutHistoryBean> g();

    @NotNull
    List<ShortcutSceneBean> h();

    @NotNull
    a i(@NotNull String str, @NotNull List<? extends ShortcutActionBean> list);

    @NotNull
    z<ShortcutSceneBean> j(@NotNull ShortcutSceneBean shortcutSceneBean);

    @NotNull
    a k(@NotNull List<String> list);

    @NotNull
    z<ShortcutActionBean> l(@NotNull ShortcutActionBean shortcutActionBean);

    @NotNull
    z<ShortcutHistoryListBean> m();
}
