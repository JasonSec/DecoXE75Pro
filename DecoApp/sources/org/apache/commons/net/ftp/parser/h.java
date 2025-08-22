package org.apache.commons.net.ftp.parser;

import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.g;

public class h extends g {

    /* renamed from: c  reason: collision with root package name */
    private static final h f94944c = new h();

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, Integer> f94945d;

    /* renamed from: e  reason: collision with root package name */
    private static int[] f94946e = {0, 1, 2};

    /* renamed from: f  reason: collision with root package name */
    private static int[][] f94947f = {new int[0], new int[]{2}, new int[]{1}, new int[]{2, 1}, new int[]{0}, new int[]{0, 2}, new int[]{0, 1}, new int[]{0, 1, 2}};

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        f94945d = hashMap;
        hashMap.put("file", 0);
        hashMap.put("cdir", 1);
        hashMap.put("pdir", 1);
        hashMap.put("dir", 1);
    }

    private void e(FTPFile fTPFile, String str) {
        for (char c10 : str.toCharArray()) {
            if (!(c10 == 'a' || c10 == 'p')) {
                if (c10 != 'r') {
                    if (c10 != 'w') {
                        if (c10 != 'l') {
                            if (c10 != 'm') {
                                switch (c10) {
                                    case 'c':
                                    case 'd':
                                        break;
                                    case 'e':
                                        break;
                                }
                            }
                        } else {
                            fTPFile.setPermission(0, 2, true);
                        }
                    }
                }
                fTPFile.setPermission(0, 0, true);
            }
            fTPFile.setPermission(0, 1, true);
        }
    }

    public static h f() {
        return f94944c;
    }

    public static FTPFile g(String str) {
        return f94944c.b(str);
    }

    public static Calendar h(String str) {
        boolean z10;
        SimpleDateFormat simpleDateFormat;
        if (str.contains(b.f17338h)) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSS");
            z10 = true;
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            z10 = false;
        }
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        simpleDateFormat.setTimeZone(timeZone);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        ParsePosition parsePosition = new ParsePosition(0);
        simpleDateFormat.setLenient(false);
        Date parse = simpleDateFormat.parse(str, parsePosition);
        if (parsePosition.getIndex() != str.length()) {
            return null;
        }
        gregorianCalendar.setTime(parse);
        if (!z10) {
            gregorianCalendar.clear(14);
        }
        return gregorianCalendar;
    }

    public FTPFile b(String str) {
        String str2 = str;
        if (!str2.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            int i10 = 2;
            String[] split = str2.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, 2);
            if (split.length != 2 || split[1].length() == 0) {
                return null;
            }
            int i11 = 0;
            String str3 = split[0];
            if (!str3.endsWith(";")) {
                return null;
            }
            FTPFile fTPFile = new FTPFile();
            fTPFile.setRawListing(str2);
            fTPFile.setName(split[1]);
            String[] split2 = str3.split(";");
            boolean contains = split[0].toLowerCase(Locale.ENGLISH).contains("unix.mode=");
            int length = split2.length;
            int i12 = 0;
            while (i12 < length) {
                String[] split3 = split2[i12].split("=", -1);
                if (split3.length != i10) {
                    return null;
                }
                String str4 = split3[i11];
                Locale locale = Locale.ENGLISH;
                String lowerCase = str4.toLowerCase(locale);
                String str5 = split3[1];
                if (str5.length() != 0) {
                    String lowerCase2 = str5.toLowerCase(locale);
                    if ("size".equals(lowerCase) || "sizd".equals(lowerCase)) {
                        fTPFile.setSize(Long.parseLong(str5));
                    } else if (ContactFragment.O2.equals(lowerCase)) {
                        Calendar h10 = h(str5);
                        if (h10 == null) {
                            return null;
                        }
                        fTPFile.setTimestamp(h10);
                    } else if ("type".equals(lowerCase)) {
                        Integer num = f94945d.get(lowerCase2);
                        if (num == null) {
                            fTPFile.setType(3);
                        } else {
                            fTPFile.setType(num.intValue());
                        }
                    } else if (lowerCase.startsWith("unix.")) {
                        String lowerCase3 = lowerCase.substring(5).toLowerCase(locale);
                        if ("group".equals(lowerCase3)) {
                            fTPFile.setGroup(str5);
                        } else if ("owner".equals(lowerCase3)) {
                            fTPFile.setUser(str5);
                        } else if ("mode".equals(lowerCase3)) {
                            int length2 = str5.length() - 3;
                            int i13 = i11;
                            while (i13 < 3) {
                                int charAt = str5.charAt(length2 + i13) - '0';
                                if (charAt >= 0 && charAt <= 7) {
                                    int[] iArr = f94947f[charAt];
                                    int length3 = iArr.length;
                                    for (int i14 = i11; i14 < length3; i14++) {
                                        fTPFile.setPermission(f94946e[i13], iArr[i14], true);
                                    }
                                }
                                i13++;
                                i11 = 0;
                            }
                        }
                    } else if (!contains && "perm".equals(lowerCase)) {
                        e(fTPFile, lowerCase2);
                        i12++;
                        i10 = 2;
                        i11 = 0;
                    }
                }
                i12++;
                i10 = 2;
                i11 = 0;
            }
            return fTPFile;
        } else if (str.length() <= 1) {
            return null;
        } else {
            FTPFile fTPFile2 = new FTPFile();
            fTPFile2.setRawListing(str2);
            fTPFile2.setName(str2.substring(1));
            return fTPFile2;
        }
    }
}
