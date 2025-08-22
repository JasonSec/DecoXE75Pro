package uj;

import android.content.Context;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.List;

public class b {
    private static boolean a(int i10) {
        return f(i10) <= 2;
    }

    private static String b(Context context, int i10) {
        List<String> g10 = g(context, i10);
        if (g10.size() > 2) {
            if (!j(i10) || (i10 & 1) == 0) {
                return context.getString(R.string.parent_control_time_control_to, new Object[]{g10.get(0), g10.get(g10.size() - 1)});
            }
            return context.getString(R.string.parent_control_time_control_to, new Object[]{i(context, d(i10)), i(context, e(i10))});
        } else if (g10.size() != 2) {
            return g10.size() == 1 ? g10.get(0) : "";
        } else {
            return context.getString(R.string.parent_control_time_control_and, new Object[]{g10.get(0), g10.get(1)});
        }
    }

    private static String c(Context context, int i10) {
        List<String> g10 = g(context, i10);
        if (g10.size() <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g10.get(0));
        for (int i11 = 1; i11 < g10.size(); i11++) {
            sb2.append(", ");
            sb2.append(g10.get(i11));
        }
        return sb2.toString();
    }

    private static int d(int i10) {
        int i11 = 6;
        int i12 = 5;
        while (i12 >= 0 && ((1 << i12) & i10) != 0) {
            i11--;
            i12--;
        }
        return i11;
    }

    private static int e(int i10) {
        int i11 = 0;
        int i12 = 1;
        while (i12 < 6 && ((1 << i12) & i10) != 0) {
            i11++;
            i12++;
        }
        return i11;
    }

    private static int f(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < 6) {
            int i13 = ((1 << i11) & i10) >> i11;
            i11++;
            if (i13 != (((1 << i11) & i10) >> i11)) {
                i12++;
            }
        }
        return i12;
    }

    public static List<String> g(Context context, int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 7; i11++) {
            if (((1 << i11) & i10) > 0) {
                arrayList.add(i(context, i11));
            }
        }
        return arrayList;
    }

    public static String h(Context context, int i10) {
        return !a(i10) ? c(context, i10) : b(context, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        return r1.getString(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String i(android.content.Context r1, int r2) {
        /*
            if (r2 < 0) goto L_0x0029
            r0 = 7
            if (r2 >= r0) goto L_0x0029
            switch(r2) {
                case 0: goto L_0x0021;
                case 1: goto L_0x001d;
                case 2: goto L_0x0019;
                case 3: goto L_0x0015;
                case 4: goto L_0x0011;
                case 5: goto L_0x000d;
                case 6: goto L_0x0009;
                default: goto L_0x0008;
            }
        L_0x0008:
            goto L_0x0029
        L_0x0009:
            r2 = 2131958608(0x7f131b50, float:1.9553833E38)
            goto L_0x0024
        L_0x000d:
            r2 = 2131958607(0x7f131b4f, float:1.955383E38)
            goto L_0x0024
        L_0x0011:
            r2 = 2131958605(0x7f131b4d, float:1.9553827E38)
            goto L_0x0024
        L_0x0015:
            r2 = 2131958609(0x7f131b51, float:1.9553835E38)
            goto L_0x0024
        L_0x0019:
            r2 = 2131958612(0x7f131b54, float:1.9553841E38)
            goto L_0x0024
        L_0x001d:
            r2 = 2131958611(0x7f131b53, float:1.955384E38)
            goto L_0x0024
        L_0x0021:
            r2 = 2131958606(0x7f131b4e, float:1.9553829E38)
        L_0x0024:
            java.lang.String r1 = r1.getString(r2)
            goto L_0x002b
        L_0x0029:
            java.lang.String r1 = ""
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uj.b.i(android.content.Context, int):java.lang.String");
    }

    private static boolean j(int i10) {
        return f(i10) == 2;
    }
}
