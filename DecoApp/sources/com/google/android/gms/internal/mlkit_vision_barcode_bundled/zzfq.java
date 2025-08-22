package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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

final class zzfq {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzfo zzfo, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzd(zzfo, sb2, 0);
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
                sb2.append(zzgw.zza(new zzcy(((String) obj).getBytes(zzem.zzb))));
                sb2.append('\"');
            } else if (obj instanceof zzdb) {
                sb2.append(": \"");
                sb2.append(zzgw.zza((zzdb) obj));
                sb2.append('\"');
            } else if (obj instanceof zzed) {
                sb2.append(" {");
                zzd((zzed) obj, sb2, i10 + 2);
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

    private static void zzd(zzfo zzfo, StringBuilder sb2, int i10) {
        int i11;
        Object obj;
        Method method;
        String substring;
        Object zzQ;
        Method method2;
        zzfo zzfo2 = zzfo;
        StringBuilder sb3 = sb2;
        int i12 = i10;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzfo.getClass().getDeclaredMethods();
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
                zzQ = zzed.zzQ(method2, zzfo2, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object zzQ2 = zzed.zzQ(method4, zzfo2, new Object[0]);
                        if (method5 == null) {
                            if (zzQ2 instanceof Boolean) {
                                if (!((Boolean) zzQ2).booleanValue()) {
                                }
                            } else if (zzQ2 instanceof Integer) {
                                if (((Integer) zzQ2).intValue() == 0) {
                                }
                            } else if (zzQ2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) zzQ2).floatValue()) == 0) {
                                }
                            } else if (!(zzQ2 instanceof Double)) {
                                if (zzQ2 instanceof String) {
                                    obj = "";
                                } else if (zzQ2 instanceof zzdb) {
                                    obj = zzdb.zzb;
                                } else if (zzQ2 instanceof zzfo) {
                                    if (zzQ2 == ((zzfo) zzQ2).zzab()) {
                                    }
                                } else if ((zzQ2 instanceof Enum) && ((Enum) zzQ2).ordinal() == 0) {
                                }
                                if (zzQ2.equals(obj)) {
                                }
                            } else if (Double.doubleToRawLongBits(((Double) zzQ2).doubleValue()) == 0) {
                            }
                        } else if (!((Boolean) zzed.zzQ(method5, zzfo2, new Object[0])).booleanValue()) {
                        }
                        zzb(sb3, i12, substring2, zzQ2);
                    }
                }
                i11 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                zzQ = zzed.zzQ(method, zzfo2, new Object[0]);
            }
            zzb(sb3, i12, substring, zzQ);
            i11 = 3;
        }
        if (zzfo2 instanceof zzdz) {
            Iterator zzf = ((zzdz) zzfo2).zza.zzf();
            while (zzf.hasNext()) {
                Map.Entry entry2 = (Map.Entry) zzf.next();
                zzb(sb3, i12, "[" + ((zzea) entry2.getKey()).zza + "]", entry2.getValue());
            }
        }
        zzgz zzgz = ((zzed) zzfo2).zzc;
        if (zzgz != null) {
            zzgz.zzi(sb3, i12);
        }
    }
}
