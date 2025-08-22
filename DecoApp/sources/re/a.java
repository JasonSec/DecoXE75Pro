package re;

import xd.b;

public class a {
    private a() {
    }

    public static String a(String str) {
        if (b.i(str)) {
            return "";
        }
        if (str.contains(":")) {
            return str.replace(":", "-");
        }
        if (str.contains("-") || str.length() != 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 12; i10++) {
            sb2.append(str.charAt(i10));
            if (i10 % 2 == 1 && i10 <= 9) {
                sb2.append("-");
            }
        }
        return sb2.toString();
    }

    public static byte[] b(String str) {
        try {
            byte[] bArr = new byte[6];
            String[] split = a(str).split("-");
            for (int i10 = 0; i10 < split.length; i10++) {
                bArr[i10] = (byte) Integer.parseInt(split[i10], 16);
            }
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }
}
