package q4;

import com.tplink.apps.data.client.model.ClientSampleModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001e\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\nH&J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\nH&J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lq4/a;", "", "", "mac", "u", "ip", "e", "r", "o", "g", "", "v", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "b", "macList", "k", "m", "c", "client_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    List<ClientSampleModel> b();

    @NotNull
    List<ClientSampleModel> c(@Nullable List<String> list);

    @Nullable
    String e(@Nullable String str, @Nullable String str2);

    @Nullable
    String g(@Nullable String str, @Nullable String str2);

    @NotNull
    List<ClientSampleModel> k(@NotNull List<String> list);

    @Nullable
    ClientSampleModel m(@Nullable String str);

    @Nullable
    String o(@Nullable String str);

    @Nullable
    String r(@Nullable String str);

    @Nullable
    String u(@Nullable String str);

    @NotNull
    List<String> v();
}
