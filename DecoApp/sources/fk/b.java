package fk;

import android.text.TextUtils;

public class b {
    private b() {
    }

    public static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.equals("certain_time")) {
            return 3;
        }
        return str.equals("period") ? 2 : 1;
    }
}
