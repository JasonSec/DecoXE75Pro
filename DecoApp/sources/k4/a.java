package k4;

import android.content.Context;
import com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H&J \u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0002j\b\u0012\u0004\u0012\u00020\u0007`\u00042\u0006\u0010\u0006\u001a\u00020\u0003H&J/\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lk4/a;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "type", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/a;", "c", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "place", "", "", "a", "(Landroid/content/Context;Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;)[[Ljava/lang/CharSequence;", "", "d", "more_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    CharSequence[][] a(@NotNull Context context, @Nullable DeviceMountPlace deviceMountPlace);

    @NotNull
    ArrayList<String> b();

    @NotNull
    ArrayList<com.tplink.apps.data.advanced.more.mountingguide.model.a> c(@NotNull String str);

    @NotNull
    int[] d(@Nullable DeviceMountPlace deviceMountPlace);
}
