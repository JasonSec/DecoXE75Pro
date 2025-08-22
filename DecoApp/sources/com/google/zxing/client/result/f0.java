package com.google.zxing.client.result;

import androidx.core.net.b;
import java.util.List;

public final class f0 extends t {
    private static String q(CharSequence charSequence, String str, boolean z10) {
        List<String> t10 = e0.t(charSequence, str, z10, false);
        if (t10 == null || t10.isEmpty()) {
            return null;
        }
        return t10.get(0);
    }

    private static String[] r(CharSequence charSequence, String str, boolean z10) {
        List<List<String>> u10 = e0.u(charSequence, str, z10, false);
        if (u10 == null || u10.isEmpty()) {
            return null;
        }
        int size = u10.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) u10.get(i10).get(0);
        }
        return strArr;
    }

    private static String t(String str) {
        return str != null ? (str.startsWith(b.f9145b) || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* renamed from: s */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.client.result.g k(com.google.zxing.k r18) {
        /*
            r17 = this;
            java.lang.String r0 = com.google.zxing.client.result.t.c(r18)
            java.lang.String r1 = "BEGIN:VEVENT"
            int r1 = r0.indexOf(r1)
            r2 = 0
            if (r1 >= 0) goto L_0x000e
            return r2
        L_0x000e:
            java.lang.String r1 = "SUMMARY"
            r3 = 1
            java.lang.String r5 = q(r1, r0, r3)
            java.lang.String r1 = "DTSTART"
            java.lang.String r6 = q(r1, r0, r3)
            if (r6 != 0) goto L_0x001e
            return r2
        L_0x001e:
            java.lang.String r1 = "DTEND"
            java.lang.String r7 = q(r1, r0, r3)
            java.lang.String r1 = "DURATION"
            java.lang.String r8 = q(r1, r0, r3)
            java.lang.String r1 = "LOCATION"
            java.lang.String r9 = q(r1, r0, r3)
            java.lang.String r1 = "ORGANIZER"
            java.lang.String r1 = q(r1, r0, r3)
            java.lang.String r10 = t(r1)
            java.lang.String r1 = "ATTENDEE"
            java.lang.String[] r11 = r(r1, r0, r3)
            r1 = 0
            if (r11 == 0) goto L_0x0052
            r4 = r1
        L_0x0044:
            int r12 = r11.length
            if (r4 >= r12) goto L_0x0052
            r12 = r11[r4]
            java.lang.String r12 = t(r12)
            r11[r4] = r12
            int r4 = r4 + 1
            goto L_0x0044
        L_0x0052:
            java.lang.String r4 = "DESCRIPTION"
            java.lang.String r12 = q(r4, r0, r3)
            java.lang.String r4 = "GEO"
            java.lang.String r0 = q(r4, r0, r3)
            if (r0 != 0) goto L_0x0065
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            r13 = r0
            r15 = r13
            goto L_0x0080
        L_0x0065:
            r4 = 59
            int r4 = r0.indexOf(r4)
            if (r4 >= 0) goto L_0x006e
            return r2
        L_0x006e:
            java.lang.String r1 = r0.substring(r1, r4)     // Catch:{ NumberFormatException -> 0x0087 }
            double r13 = java.lang.Double.parseDouble(r1)     // Catch:{ NumberFormatException -> 0x0087 }
            int r4 = r4 + r3
            java.lang.String r0 = r0.substring(r4)     // Catch:{ NumberFormatException -> 0x0087 }
            double r0 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x0087 }
            r15 = r0
        L_0x0080:
            com.google.zxing.client.result.g r0 = new com.google.zxing.client.result.g     // Catch:{  }
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)     // Catch:{  }
            return r0
        L_0x0087:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.f0.k(com.google.zxing.k):com.google.zxing.client.result.g");
    }
}
