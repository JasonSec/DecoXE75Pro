package skin.support.load;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

public class e extends a {
    public e(skin.support.content.res.e eVar) {
        super(eVar);
    }

    public Drawable a(Context context, String str, int i10) {
        return null;
    }

    public String b(Context context, String str) {
        this.f104099a.C(context, context.getResources(), context.getPackageName(), str, this);
        return str;
    }

    public String c(Context context, String str, int i10) {
        return str + "_" + context.getResources().getResourceEntryName(i10);
    }

    public ColorStateList e(Context context, String str, int i10) {
        return null;
    }

    public ColorStateList f(Context context, String str, int i10) {
        return null;
    }

    public int getType() {
        return 2;
    }
}
