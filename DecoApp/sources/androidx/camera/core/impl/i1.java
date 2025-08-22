package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public class i1 {
    private i1() {
    }

    @NonNull
    public static String a(int i10) {
        if (i10 == 0) {
            return "FRONT";
        }
        if (i10 == 1) {
            return "BACK";
        }
        throw new IllegalArgumentException("Unknown lens facing " + i10);
    }

    public static int b(@Nullable String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        } else if (str.equals("BACK")) {
            return 1;
        } else {
            if (str.equals("FRONT")) {
                return 0;
            }
            throw new IllegalArgumentException("Unknown len facing name " + str);
        }
    }

    @NonNull
    public static Integer[] c() {
        return new Integer[]{0, 1};
    }
}
