package t6;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s6.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&J\u001a\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0002H&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lt6/a;", "", "Landroidx/lifecycle/LiveData;", "", "Ls6/a;", "d", "", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "Ls6/b;", "a", "Lkotlin/d1;", "c", "", "b", "telephony_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    LiveData<Map<TelephonyFeatureCategory, b>> a();

    boolean b();

    void c();

    @NotNull
    LiveData<List<s6.a>> d();
}
