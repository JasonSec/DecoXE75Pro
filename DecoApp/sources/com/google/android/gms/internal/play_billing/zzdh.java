package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kl.a;

final class zzdh {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzdf zzdf, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzd(zzdf, sb2, 0);
        return sb2.toString();
    }

    static void zzb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            for (Object zzb : (List) obj) {
                zzb(sb2, i10, str, zzb);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry zzb2 : ((Map) obj).entrySet()) {
                zzb(sb2, i10, str, zzb2);
            }
        } else {
            sb2.append(10);
            zzc(i10, sb2);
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
                sb2.append(zzee.zza(new zzax(((String) obj).getBytes(zzcg.zzb))));
                sb2.append('\"');
            } else if (obj instanceof zzba) {
                sb2.append(": \"");
                sb2.append(zzee.zza((zzba) obj));
                sb2.append('\"');
            } else if (obj instanceof zzcb) {
                sb2.append(" {");
                zzd((zzcb) obj, sb2, i10 + 2);
                sb2.append("\n");
                zzc(i10, sb2);
                sb2.append("}");
            } else if (obj instanceof Map.Entry) {
                sb2.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i12 = i10 + 2;
                zzb(sb2, i12, "key", entry.getKey());
                zzb(sb2, i12, "value", entry.getValue());
                sb2.append("\n");
                zzc(i10, sb2);
                sb2.append("}");
            } else {
                sb2.append(a.f87086c);
                sb2.append(obj);
            }
        }
    }

    private static void zzc(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(zza, 0, i11);
            i10 -= i11;
        }
    }

    private static void zzd(zzdf zzdf, StringBuilder sb2, int i10) {
        int i11;
        Object obj;
        Method method;
        String substring;
        Object zzl;
        Method method2;
        zzdf zzdf2 = zzdf;
        StringBuilder sb3 = sb2;
        int i12 = i10;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzdf.getClass().getDeclaredMethods();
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
                zzl = zzcb.zzl(method2, zzdf2, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object zzl2 = zzcb.zzl(method4, zzdf2, new Object[0]);
                        if (method5 == null) {
                            if (zzl2 instanceof Boolean) {
                                if (!((Boolean) zzl2).booleanValue()) {
                                }
                            } else if (zzl2 instanceof Integer) {
                                if (((Integer) zzl2).intValue() == 0) {
                                }
                            } else if (zzl2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) zzl2).floatValue()) == 0) {
                                }
                            } else if (!(zzl2 instanceof Double)) {
                                if (zzl2 instanceof String) {
                                    obj = "";
                                } else if (zzl2 instanceof zzba) {
                                    obj = zzba.zzb;
                                } else if (zzl2 instanceof zzdf) {
                                    if (zzl2 == ((zzdf) zzl2).zzf()) {
                                    }
                                } else if ((zzl2 instanceof Enum) && ((Enum) zzl2).ordinal() == 0) {
                                }
                                if (zzl2.equals(obj)) {
                                }
                            } else if (Double.doubleToRawLongBits(((Double) zzl2).doubleValue()) == 0) {
                            }
                        } else if (!((Boolean) zzcb.zzl(method5, zzdf2, new Object[0])).booleanValue()) {
                        }
                        zzb(sb3, i12, substring2, zzl2);
                    }
                }
                i11 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                zzl = zzcb.zzl(method, zzdf2, new Object[0]);
            }
            zzb(sb3, i12, substring, zzl);
            i11 = 3;
        }
        if (!(zzdf2 instanceof zzby)) {
            zzeh zzeh = ((zzcb) zzdf2).zzc;
            if (zzeh != null) {
                zzeh.zzi(sb3, i12);
                return;
            }
            return;
        }
        zzby zzby = (zzby) zzdf2;
        throw null;
    }
}
