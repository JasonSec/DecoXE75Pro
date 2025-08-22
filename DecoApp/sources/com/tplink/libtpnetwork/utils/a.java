package com.tplink.libtpnetwork.utils;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import rd.b;

public class a {
    public static <T> T a(Context context, String str, Class<T> cls) {
        if (context == null) {
            return null;
        }
        try {
            return b.a().l(new BufferedReader(new InputStreamReader(context.getAssets().open(str))), cls);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
