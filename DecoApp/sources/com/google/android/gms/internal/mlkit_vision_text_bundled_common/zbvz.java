package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kl.a;

final class zbvz {
    private static final char[] zba;

    static {
        char[] cArr = new char[80];
        zba = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zba(zbvx zbvx, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zbd(zbvx, sb2, 0);
        return sb2.toString();
    }

    static void zbb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            for (Object zbb : (List) obj) {
                zbb(sb2, i10, str, zbb);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry zbb2 : ((Map) obj).entrySet()) {
                zbb(sb2, i10, str, zbb2);
            }
        } else {
            sb2.append(10);
            zbc(i10, sb2);
            if (!str.isEmpty()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Character.toLowerCase(str.charAt(0)));
                for (int i11 = 1; i11 < str.length(); i11++) {
                    char charAt = str.charAt(i11);
                    if (Character.isUpperCase(charAt)) {
                        sb3.append("_");
                    }
                    sb3.append(Character.toLowerCase(charAt));
                }
                str = sb3.toString();
            }
            sb2.append(str);
            if (obj instanceof String) {
                sb2.append(": \"");
                sb2.append(zbwy.zba(new zbte(((String) obj).getBytes(zbuu.zbb))));
                sb2.append('\"');
            } else if (obj instanceof zbth) {
                sb2.append(": \"");
                sb2.append(zbwy.zba((zbth) obj));
                sb2.append('\"');
            } else if (obj instanceof zbuk) {
                sb2.append(" {");
                zbd((zbuk) obj, sb2, i10 + 2);
                sb2.append("\n");
                zbc(i10, sb2);
                sb2.append("}");
            } else if (obj instanceof Map.Entry) {
                sb2.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i12 = i10 + 2;
                zbb(sb2, i12, "key", entry.getKey());
                zbb(sb2, i12, "value", entry.getValue());
                sb2.append("\n");
                zbc(i10, sb2);
                sb2.append("}");
            } else {
                sb2.append(a.f87086c);
                sb2.append(obj);
            }
        }
    }

    private static void zbc(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(zba, 0, i11);
            i10 -= i11;
        }
    }

    private static void zbd(zbvx zbvx, StringBuilder sb2, int i10) {
        int i11;
        Object obj;
        Method method;
        String substring;
        Object zbz;
        Method method2;
        zbvx zbvx2 = zbvx;
        StringBuilder sb3 = sb2;
        int i12 = i10;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zbvx.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method3 = declaredMethods[i13];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring2 = ((String) entry.getKey()).substring(i11);
            if (substring2.endsWith("List") && !substring2.endsWith("OrBuilderList") && !substring2.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                substring = substring2.substring(0, substring2.length() - 4);
                zbz = zbuk.zbz(method2, zbvx2, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object zbz2 = zbuk.zbz(method4, zbvx2, new Object[0]);
                        if (method5 == null) {
                            if (zbz2 instanceof Boolean) {
                                if (!((Boolean) zbz2).booleanValue()) {
                                }
                            } else if (zbz2 instanceof Integer) {
                                if (((Integer) zbz2).intValue() == 0) {
                                }
                            } else if (zbz2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) zbz2).floatValue()) == 0) {
                                }
                            } else if (!(zbz2 instanceof Double)) {
                                if (zbz2 instanceof String) {
                                    obj = "";
                                } else if (zbz2 instanceof zbth) {
                                    obj = zbth.zbb;
                                } else if (zbz2 instanceof zbvx) {
                                    if (zbz2 == ((zbvx) zbz2).zbm()) {
                                    }
                                } else if ((zbz2 instanceof Enum) && ((Enum) zbz2).ordinal() == 0) {
                                }
                                if (zbz2.equals(obj)) {
                                }
                            } else if (Double.doubleToRawLongBits(((Double) zbz2).doubleValue()) == 0) {
                            }
                        } else if (!((Boolean) zbuk.zbz(method5, zbvx2, new Object[0])).booleanValue()) {
                        }
                        zbb(sb3, i12, substring2, zbz2);
                    }
                }
                i11 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                zbz = zbuk.zbz(method, zbvx2, new Object[0]);
            }
            zbb(sb3, i12, substring, zbz);
            i11 = 3;
        }
        if (zbvx2 instanceof zbug) {
            Iterator zbg = ((zbug) zbvx2).zbb.zbg();
            while (zbg.hasNext()) {
                Map.Entry entry2 = (Map.Entry) zbg.next();
                zbuh zbuh = (zbuh) entry2.getKey();
                zbb(sb3, i12, "[32149011]", entry2.getValue());
            }
        }
        zbxb zbxb = ((zbuk) zbvx2).zbc;
        if (zbxb != null) {
            zbxb.zbi(sb3, i12);
        }
    }
}
