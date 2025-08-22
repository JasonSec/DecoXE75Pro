package skin.support.design.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.i;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import java.lang.reflect.Field;
import skin.support.content.res.k;
import skin.support.widget.d;

@SuppressLint({"RestrictedApi"})
public class SkinMaterialBottomNavigationItemView extends BottomNavigationItemView {
    public SkinMaterialBottomNavigationItemView(@NonNull Context context) {
        super(context);
    }

    private int B(i iVar) {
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
        int B = B(iVar);
        if (d.b(B) != 0 && (a10 = k.a(getContext(), B)) != null) {
            setIcon(a10);
        }
    }
}
