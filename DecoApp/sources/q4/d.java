package q4;

import com.tplink.apps.data.client.model.ClientSampleModel;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\r\u001a\u00020\fH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000f\u001a\u00020\fH&J,\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lq4/d;", "Lq4/a;", "", "ownerId", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "d", "h", "t", "Lio/reactivex/z;", "", "a", "Lkotlin/d1;", "n", "s", "p", "newClientMacList", "oldClientMacList", "Lio/reactivex/a;", "q", "client_release"}, k = 1, mv = {1, 7, 1})
public interface d extends a {
    @NotNull
    z<Boolean> a();

    @NotNull
    List<ClientSampleModel> d(@NotNull String str);

    @NotNull
    List<ClientSampleModel> h();

    void n();

    void p();

    @NotNull
    a q(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2);

    @NotNull
    z<Boolean> s();

    @NotNull
    List<ClientSampleModel> t();
}
