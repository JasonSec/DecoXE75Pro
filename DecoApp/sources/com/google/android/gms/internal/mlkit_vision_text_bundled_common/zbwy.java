package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbwy {
    static String zba(zbth zbth) {
        String str;
        StringBuilder sb2 = new StringBuilder(zbth.zbd());
        for (int i10 = 0; i10 < zbth.zbd(); i10++) {
            int zba = zbth.zba(i10);
            if (zba == 34) {
                str = "\\\"";
            } else if (zba == 39) {
                str = "\\'";
            } else if (zba != 92) {
                switch (zba) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (zba < 32 || zba > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((zba >>> 6) & 3) + 48));
                            sb2.append((char) (((zba >>> 3) & 7) + 48));
                            zba = (zba & 7) + 48;
                        }
                        sb2.append((char) zba);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }
}
