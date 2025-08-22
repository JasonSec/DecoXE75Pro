package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import androidx.annotation.RequiresApi;
import java.util.Map;

@RequiresApi(api = 30)
final class q {
    private q() {
    }

    static boolean a(Context context, Map<Integer, Integer> map) {
        ResourcesLoader a10 = d.a(context, map);
        if (a10 == null) {
            return false;
        }
        context.getResources().addLoaders(new ResourcesLoader[]{a10});
        return true;
    }

    static boolean b(int i10) {
        return 28 <= i10 && i10 <= 31;
    }
}
