package androidx.databinding.adapters;

import android.widget.TabHost;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.h;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class c0 {

    class a implements TabHost.OnTabChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TabHost.OnTabChangeListener f10256a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f10257b;

        a(TabHost.OnTabChangeListener onTabChangeListener, h hVar) {
            this.f10256a = onTabChangeListener;
            this.f10257b = hVar;
        }

        public void onTabChanged(String str) {
            TabHost.OnTabChangeListener onTabChangeListener = this.f10256a;
            if (onTabChangeListener != null) {
                onTabChangeListener.onTabChanged(str);
            }
            this.f10257b.a();
        }
    }

    @InverseBindingAdapter(attribute = "android:currentTab")
    public static int a(TabHost tabHost) {
        return tabHost.getCurrentTab();
    }

    @InverseBindingAdapter(attribute = "android:currentTab")
    public static String b(TabHost tabHost) {
        return tabHost.getCurrentTabTag();
    }

    @BindingAdapter({"android:currentTab"})
    public static void c(TabHost tabHost, int i10) {
        if (tabHost.getCurrentTab() != i10) {
            tabHost.setCurrentTab(i10);
        }
    }

    @BindingAdapter({"android:currentTab"})
    public static void d(TabHost tabHost, String str) {
        String currentTabTag = tabHost.getCurrentTabTag();
        if ((currentTabTag != null && !currentTabTag.equals(str)) || (currentTabTag == null && str != null)) {
            tabHost.setCurrentTabByTag(str);
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:onTabChanged", "android:currentTabAttrChanged"})
    public static void e(TabHost tabHost, TabHost.OnTabChangeListener onTabChangeListener, h hVar) {
        if (hVar == null) {
            tabHost.setOnTabChangedListener(onTabChangeListener);
        } else {
            tabHost.setOnTabChangedListener(new a(onTabChangeListener, hVar));
        }
    }
}
