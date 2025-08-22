package q4;

import com.tplink.apps.data.client.model.ClientSampleModel;
import io.reactivex.a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J0\u0010\u000e\u001a\u00020\u00072\u0016\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lq4/b;", "Lq4/a;", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "j", "l", "clientList", "Lio/reactivex/a;", "i", "", "", "", "priorityClients", "unPriorityClients", "f", "client_release"}, k = 1, mv = {1, 7, 1})
public interface b extends a {
    @NotNull
    a f(@NotNull Map<String, Integer> map, @NotNull List<String> list);

    @NotNull
    a i(@NotNull List<ClientSampleModel> list);

    @NotNull
    List<ClientSampleModel> j();

    @NotNull
    List<ClientSampleModel> l();
}
