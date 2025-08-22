package skin.support.tpdesign.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.navigation.NavigationBarItemView;
import com.tplink.design.bottomnavigation.TPBottomNavigationMenuView;

@SuppressLint({"RestrictedApi"})
public class SkinTPBottomNavigationMenuView extends TPBottomNavigationMenuView {
    public SkinTPBottomNavigationMenuView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public NavigationBarItemView g(@NonNull Context context) {
        return new SkinTPBottomNavigationItemView(context);
    }
}
