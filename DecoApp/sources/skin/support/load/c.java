package skin.support.load;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import skin.support.content.res.e;

public class c extends a {
    public c(e eVar) {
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
        return context.getResources().getResourceEntryName(i10) + "_" + str;
    }

    public ColorStateList e(Context context, String str, int i10) {
        return null;
    }

    public ColorStateList f(Context context, String str, int i10) {
        return null;
    }

    public int getType() {
        return 1;
    }
}
