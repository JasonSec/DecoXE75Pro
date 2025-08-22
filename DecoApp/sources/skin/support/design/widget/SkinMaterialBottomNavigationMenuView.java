package skin.support.design.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.navigation.NavigationBarItemView;

@SuppressLint({"RestrictedApi"})
public class SkinMaterialBottomNavigationMenuView extends BottomNavigationMenuView {
    public SkinMaterialBottomNavigationMenuView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public NavigationBarItemView g(@NonNull Context context) {
        return new SkinMaterialBottomNavigationItemView(context);
    }
}
