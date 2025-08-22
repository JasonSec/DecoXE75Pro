package skin.support.tpdesign.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.i;
import com.tplink.design.bottomnavigation.TPBottomNavigationItemView;
import java.lang.reflect.Field;
import skin.support.content.res.k;
import skin.support.widget.d;

@SuppressLint({"RestrictedApi"})
public class SkinTPBottomNavigationItemView extends TPBottomNavigationItemView {
    public SkinTPBottomNavigationItemView(@NonNull Context context) {
        super(context);
    }

    private int D(i iVar) {
        try {
            Field declaredField = i.class.getDeclaredField("x");
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(iVar)).intValue();
        } catch (IllegalAccessException | NoSuchFieldException | NullPointerException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public void d(@NonNull i iVar, int i10) {
        Drawable a10;
        super.d(iVar, i10);
        int D = D(iVar);
        if (d.b(D) != 0 && (a10 = k.a(getContext(), D)) != null) {
            setIcon(a10);
        }
    }
}
