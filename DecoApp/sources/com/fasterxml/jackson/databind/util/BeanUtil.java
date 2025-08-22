package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;

public class BeanUtil {
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r2 = com.fasterxml.jackson.databind.util.ClassUtil.getPackageName(r2.getComponentType());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static boolean isCglibGetCallbacks(com.fasterxml.jackson.databind.introspect.AnnotatedMethod r2) {
        /*
            java.lang.Class r2 = r2.getRawType()
            r0 = 0
            if (r2 == 0) goto L_0x003a
            boolean r1 = r2.isArray()
            if (r1 != 0) goto L_0x000e
            goto L_0x003a
        L_0x000e:
            java.lang.Class r2 = r2.getComponentType()
            java.lang.String r2 = com.fasterxml.jackson.databind.util.ClassUtil.getPackageName(r2)
            if (r2 == 0) goto L_0x003a
            java.lang.String r1 = ".cglib"
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L_0x003a
            java.lang.String r1 = "net.sf.cglib"
            boolean r1 = r2.startsWith(r1)
            if (r1 != 0) goto L_0x0038
            java.lang.String r1 = "org.hibernate.repackage.cglib"
            boolean r1 = r2.startsWith(r1)
            if (r1 != 0) goto L_0x0038
            java.lang.String r1 = "org.springframework.cglib"
            boolean r2 = r2.startsWith(r1)
            if (r2 == 0) goto L_0x003a
        L_0x0038:
            r2 = 1
            return r2
        L_0x003a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.BeanUtil.isCglibGetCallbacks(com.fasterxml.jackson.databind.introspect.AnnotatedMethod):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r2 = com.fasterxml.jackson.databind.util.ClassUtil.getPackageName(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static boolean isGroovyMetaClassGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod r2) {
        /*
            java.lang.Class r2 = r2.getRawType()
            r0 = 0
            if (r2 == 0) goto L_0x001e
            boolean r1 = r2.isArray()
            if (r1 == 0) goto L_0x000e
            goto L_0x001e
        L_0x000e:
            java.lang.String r2 = com.fasterxml.jackson.databind.util.ClassUtil.getPackageName(r2)
            if (r2 == 0) goto L_0x001e
            java.lang.String r1 = "groovy.lang"
            boolean r2 = r2.startsWith(r1)
            if (r2 == 0) goto L_0x001e
            r2 = 1
            return r2
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.BeanUtil.isGroovyMetaClassGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod):boolean");
    }

    protected static boolean isGroovyMetaClassSetter(AnnotatedMethod annotatedMethod) {
        String packageName = ClassUtil.getPackageName(annotatedMethod.getRawParameterType(0));
        return packageName != null && packageName.startsWith("groovy.lang");
    }

    protected static String legacyManglePropertyName(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char charAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        while (true) {
            i10++;
            if (i10 >= length) {
                break;
            }
            char charAt2 = str.charAt(i10);
            char lowerCase2 = Character.toLowerCase(charAt2);
            if (charAt2 == lowerCase2) {
                sb2.append(str, i10, length);
                break;
            }
            sb2.append(lowerCase2);
        }
        return sb2.toString();
    }

    @Deprecated
    public static String okNameForGetter(AnnotatedMethod annotatedMethod) {
        return okNameForGetter(annotatedMethod, false);
    }

    public static String okNameForGetter(AnnotatedMethod annotatedMethod, boolean z10) {
        String name = annotatedMethod.getName();
        String okNameForIsGetter = okNameForIsGetter(annotatedMethod, name, z10);
        return okNameForIsGetter == null ? okNameForRegularGetter(annotatedMethod, name, z10) : okNameForIsGetter;
    }

    @Deprecated
    public static String okNameForIsGetter(AnnotatedMethod annotatedMethod, String str) {
        return okNameForIsGetter(annotatedMethod, str, false);
    }

    public static String okNameForIsGetter(AnnotatedMethod annotatedMethod, String str, boolean z10) {
        if (!str.startsWith("is")) {
            return null;
        }
        Class<?> rawType = annotatedMethod.getRawType();
        if (rawType == Boolean.class || rawType == Boolean.TYPE) {
            return z10 ? stdManglePropertyName(str, 2) : legacyManglePropertyName(str, 2);
        }
        return null;
    }

    @Deprecated
    public static String okNameForMutator(AnnotatedMethod annotatedMethod, String str) {
        return okNameForMutator(annotatedMethod, str, false);
    }

    public static String okNameForMutator(AnnotatedMethod annotatedMethod, String str, boolean z10) {
        String name = annotatedMethod.getName();
        if (!name.startsWith(str)) {
            return null;
        }
        int length = str.length();
        return z10 ? stdManglePropertyName(name, length) : legacyManglePropertyName(name, length);
    }

    @Deprecated
    public static String okNameForRegularGetter(AnnotatedMethod annotatedMethod, String str) {
        return okNameForRegularGetter(annotatedMethod, str, false);
    }

    public static String okNameForRegularGetter(AnnotatedMethod annotatedMethod, String str, boolean z10) {
        if (!str.startsWith("get")) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (isCglibGetCallbacks(annotatedMethod)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && isGroovyMetaClassGetter(annotatedMethod)) {
            return null;
        }
        return z10 ? stdManglePropertyName(str, 3) : legacyManglePropertyName(str, 3);
    }

    @Deprecated
    public static String okNameForSetter(AnnotatedMethod annotatedMethod) {
        return okNameForSetter(annotatedMethod, false);
    }

    public static String okNameForSetter(AnnotatedMethod annotatedMethod, boolean z10) {
        String okNameForMutator = okNameForMutator(annotatedMethod, "set", z10);
        if (okNameForMutator == null) {
            return null;
        }
        if (!"metaClass".equals(okNameForMutator) || !isGroovyMetaClassSetter(annotatedMethod)) {
            return okNameForMutator;
        }
        return null;
    }

    protected static String stdManglePropertyName(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char charAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i10);
        }
        int i11 = i10 + 1;
        if (i11 < length && Character.isUpperCase(str.charAt(i11))) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        sb2.append(str, i11, length);
        return sb2.toString();
    }
}
