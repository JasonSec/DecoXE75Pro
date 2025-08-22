package u7;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv4Fragment;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVConnectionIPv6Fragment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0016\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0014j\b\u0012\u0004\u0012\u00020\u0004`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lu7/a;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "position", "", "getItemId", "Landroidx/fragment/app/Fragment;", "g", "getItemCount", "itemId", "", "f", "", "connectionList", "Lkotlin/d1;", "y", "", "l", "Ljava/util/List;", "mIPTVConnectionList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "m", "Ljava/util/HashSet;", "createdIds", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class a extends FragmentStateAdapter {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final List<Long> f35091l = new ArrayList();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final HashSet<Long> f35092m = new HashSet<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull Fragment fragment) {
        super(fragment);
        f0.p(fragment, "fragment");
    }

    public boolean f(long j10) {
        return j10 > 0 && this.f35092m.contains(Long.valueOf(j10));
    }

    @NotNull
    public Fragment g(int i10) {
        long longValue = this.f35091l.get(i10).longValue();
        this.f35092m.add(Long.valueOf(longValue));
        return longValue == 1 ? new IPTVConnectionIPv4Fragment() : longValue == 2 ? new IPTVConnectionIPv6Fragment() : new IPTVConnectionIPv4Fragment();
    }

    public int getItemCount() {
        return this.f35091l.size();
    }

    public long getItemId(int i10) {
        return this.f35091l.get(i10).longValue();
    }

    public final void y(@Nullable List<Long> list) {
        if (list != null) {
            this.f35091l.clear();
            this.f35091l.addAll(list);
        }
        notifyDataSetChanged();
    }
}
