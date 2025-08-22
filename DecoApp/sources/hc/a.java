package hc;

import android.content.Context;
import android.util.TypedValue;

public class a {
    public static int a(int i10, Context context) {
        return (int) TypedValue.applyDimension(1, (float) i10, context.getResources().getDisplayMetrics());
    }

    public static int b(int i10, Context context) {
        return (int) TypedValue.applyDimension(2, (float) i10, context.getResources().getDisplayMetrics());
    }
}
