package com.tplink.lib.networktoolsbox.ui.monitor.view;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R&\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/a;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "g", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "fragmentList", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class a extends FragmentStateAdapter {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<Fragment> f54442l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        f0.p(fragmentActivity, "fragmentActivity");
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.f54442l = arrayList;
        arrayList.add(new MonitorHomeFragment());
        if (NetworkToolsBox.Companion.d()) {
            this.f54442l.add(new DiscoverFragment());
            this.f54442l.add(new MonitorSettingFragment());
        }
    }

    @NotNull
    public Fragment g(int i10) {
        Fragment fragment = this.f54442l.get(i10);
        f0.o(fragment, "fragmentList[position]");
        return fragment;
    }

    public int getItemCount() {
        return this.f54442l.size();
    }
}
