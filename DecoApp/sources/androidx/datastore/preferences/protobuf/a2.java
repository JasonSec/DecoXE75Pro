package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kl.a;

final class a2 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10545a = "List";

    /* renamed from: b  reason: collision with root package name */
    private static final String f10546b = "OrBuilderList";

    /* renamed from: c  reason: collision with root package name */
    private static final String f10547c = "Map";

    /* renamed from: d  reason: collision with root package name */
    private static final String f10548d = "Bytes";

    a2() {
    }

    private static final String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (Character.isUpperCase(charAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(charAt));
        }
        return sb2.toString();
    }

    private static boolean b(Object obj) {
        Object obj2;
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue() == 0.0f;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() == 0.0d;
        }
        if (obj instanceof String) {
            obj2 = "";
        } else if (obj instanceof ByteString) {
            obj2 = ByteString.EMPTY;
        } else if (obj instanceof y1) {
            return obj == ((y1) obj).b1();
        } else {
            if (obj instanceof Enum) {
                return ((Enum) obj).ordinal() == 0;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    static final void c(StringBuilder sb2, int i10, String str, Object obj) {
        String a10;
        if (obj instanceof List) {
            for (Object c10 : (List) obj) {
                c(sb2, i10, str, c10);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry c11 : ((Map) obj).entrySet()) {
                c(sb2, i10, str, c11);
            }
        } else {
            sb2.append(10);
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                sb2.append(' ');
            }
            sb2.append(str);
            if (obj instanceof String) {
                sb2.append(": \"");
                a10 = j3.e((String) obj);
            } else if (obj instanceof ByteString) {
                sb2.append(": \"");
                a10 = j3.a((ByteString) obj);
            } else {
                if (obj instanceof GeneratedMessageLite) {
                    sb2.append(" {");
                    d((GeneratedMessageLite) obj, sb2, i10 + 2);
                    sb2.append("\n");
                    while (i11 < i10) {
                        sb2.append(' ');
                        i11++;
                    }
                } else if (obj instanceof Map.Entry) {
                    sb2.append(" {");
                    Map.Entry entry = (Map.Entry) obj;
                    int i13 = i10 + 2;
                    c(sb2, i13, "key", entry.getKey());
                    c(sb2, i13, "value", entry.getValue());
                    sb2.append("\n");
                    while (i11 < i10) {
                        sb2.append(' ');
                        i11++;
                    }
                } else {
                    sb2.append(a.f87086c);
                    sb2.append(obj.toString());
                    return;
                }
                sb2.append("}");
                return;
            }
            sb2.append(a10);
            sb2.append('\"');
        }
    }

    private static void d(y1 y1Var, StringBuilder sb2, int i10) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet<>();
        for (Method method : y1Var.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String replaceFirst = str.replaceFirst("get", "");
            boolean z10 = true;
            if (replaceFirst.endsWith(f10545a) && !replaceFirst.endsWith(f10546b) && !replaceFirst.equals(f10545a)) {
                String str2 = replaceFirst.substring(0, 1).toLowerCase() + replaceFirst.substring(1, replaceFirst.length() - 4);
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    c(sb2, i10, a(str2), GeneratedMessageLite.v1(method2, y1Var, new Object[0]));
                }
            }
            if (replaceFirst.endsWith(f10547c) && !replaceFirst.equals(f10547c)) {
                String str3 = replaceFirst.substring(0, 1).toLowerCase() + replaceFirst.substring(1, replaceFirst.length() - 3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    c(sb2, i10, a(str3), GeneratedMessageLite.v1(method3, y1Var, new Object[0]));
                }
            }
            if (((Method) hashMap2.get("set" + replaceFirst)) != null) {
                if (replaceFirst.endsWith(f10548d)) {
                    if (hashMap.containsKey("get" + replaceFirst.substring(0, replaceFirst.length() - 5))) {
                    }
                }
                String str4 = replaceFirst.substring(0, 1).toLowerCase() + replaceFirst.substring(1);
                Method method4 = (Method) hashMap.get("get" + replaceFirst);
                Method method5 = (Method) hashMap.get("has" + replaceFirst);
                if (method4 != null) {
                    Object v12 = GeneratedMessageLite.v1(method4, y1Var, new Object[0]);
                    if (method5 != null) {
                        z10 = ((Boolean) GeneratedMessageLite.v1(method5, y1Var, new Object[0])).booleanValue();
                    } else if (b(v12)) {
                        z10 = false;
                    }
                    if (z10) {
                        c(sb2, i10, a(str4), v12);
                    }
                }
            }
        }
        if (y1Var instanceof GeneratedMessageLite.e) {
            Iterator<Map.Entry<GeneratedMessageLite.g, Object>> H = ((GeneratedMessageLite.e) y1Var).extensions.H();
            while (H.hasNext()) {
                Map.Entry next = H.next();
                c(sb2, i10, "[" + ((GeneratedMessageLite.g) next.getKey()).getNumber() + "]", next.getValue());
            }
        }
        v3 v3Var = ((GeneratedMessageLite) y1Var).unknownFields;
        if (v3Var != null) {
            v3Var.q(sb2, i10);
        }
    }

    static String e(y1 y1Var, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        d(y1Var, sb2, 0);
        return sb2.toString();
    }
}
