package com.tplink.tpm5.component.smart.client.repository.bo;

import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorModeFunction;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import td.a;

public class IotReflexObjectUtil {
    private static Object createObject(Object obj) {
        try {
            return obj.getClass().newInstance();
        } catch (IllegalAccessException | InstantiationException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static Object factory(Object obj, Object obj2) {
        String str;
        Object createObject = createObject(obj);
        if (obj == null || obj2 == null || createObject == null) {
            str = "null";
        } else if (obj.getClass() != obj2.getClass()) {
            str = "different type";
        } else {
            factoryBase(obj, obj2, createObject);
            factoryDetail(obj, obj2, createObject);
            return createObject;
        }
        a.e("IotReflexObjectUtil", str);
        return null;
    }

    private static boolean factoryBase(Object obj, Object obj2, Object obj3) {
        String str;
        boolean z10 = false;
        if (obj == null || obj2 == null || obj3 == null) {
            str = "null";
        } else if (obj.getClass() != obj2.getClass()) {
            str = "different type";
        } else {
            Map<String, Field> declaredFieldDist = getDeclaredFieldDist(obj);
            Map<String, Object> declaredValueDist = getDeclaredValueDist(obj);
            Map<String, Object> declaredValueDist2 = getDeclaredValueDist(obj2);
            for (String next : declaredValueDist.keySet()) {
                Object obj4 = declaredValueDist.get(next);
                Field field = declaredFieldDist.get(next);
                Object obj5 = declaredValueDist2.get(next);
                if (obj4 != null && !obj4.equals(obj5) && !filterField(field, d5.a.class)) {
                    setFieldValue(obj3, next, obj4);
                    z10 = true;
                }
            }
            return z10;
        }
        a.e("IotReflexObjectUtil", str);
        return false;
    }

    private static void factoryDetail(Object obj, Object obj2, Object obj3) {
        String str;
        if (obj == null || obj2 == null || obj3 == null) {
            str = "null";
        } else if (obj.getClass() != obj2.getClass()) {
            str = "different type";
        } else {
            Class<d5.a> cls = d5.a.class;
            Object declaredValueByType = getDeclaredValueByType(obj, cls);
            Object declaredValueByType2 = getDeclaredValueByType(obj2, cls);
            Field declaredFieldByType = getDeclaredFieldByType(obj, cls);
            Field declaredFieldByType2 = getDeclaredFieldByType(obj3, cls);
            if (declaredFieldByType != null && declaredFieldByType2 != null && declaredValueByType != null) {
                if (declaredValueByType2 == null) {
                    setFieldValue(obj3, declaredFieldByType2.getName(), declaredValueByType);
                    return;
                }
                Object createObject = createObject(declaredValueByType);
                boolean factoryBase = factoryBase(declaredValueByType, declaredValueByType2, createObject);
                factoryThermostatDetail(declaredValueByType, createObject);
                if (createObject != null && factoryBase) {
                    factoryLightDetail(declaredValueByType, declaredValueByType2, createObject);
                    setFieldValue(obj3, declaredFieldByType2.getName(), createObject);
                    return;
                }
                return;
            }
            return;
        }
        a.e("IotReflexObjectUtil", str);
    }

    private static void factoryLightDetail(Object obj, Object obj2, Object obj3) {
        String str;
        if ((obj instanceof LightDetail) && (obj2 instanceof LightDetail) && (obj3 instanceof LightDetail)) {
            Object fieldValue = getFieldValue(obj, "colorModeFunction");
            boolean factoryBase = factoryBase(fieldValue, getFieldValue(obj2, "colorModeFunction"), createObject(obj));
            if ((fieldValue instanceof ColorModeFunction) && factoryBase) {
                ColorModeFunction colorModeFunction = (ColorModeFunction) fieldValue;
                if (Objects.equals(colorModeFunction.getColor_mode(), EnumIotLightColorMode.COLOR.getName())) {
                    str = "colorFunction";
                } else if (Objects.equals(colorModeFunction.getColor_mode(), EnumIotLightColorMode.TEMPERATURE.getName())) {
                    str = "colorTemperatureFunction";
                } else if (Objects.equals(colorModeFunction.getColor_mode(), EnumIotLightColorMode.EFFECT.getName())) {
                    str = "lightingEffectFunction";
                } else {
                    return;
                }
                setFieldValue(obj3, str, getFieldValue(obj, str));
            }
        }
    }

    private static void factoryThermostatDetail(Object obj, Object obj2) {
        if ((obj instanceof ThermostatDetail) && (obj2 instanceof ThermostatDetail)) {
            setFieldValue(obj2, "hvacModeFunctionDetail", getFieldValue(obj, "hvacModeFunctionDetail"));
            setFieldValue(obj2, "tempScaleFunctionDetail", getFieldValue(obj, "tempScaleFunctionDetail"));
        }
    }

    private static boolean filterField(Field field, Class<?> cls) {
        Class<?>[] interfaces = field.getType().getInterfaces();
        for (Class<?> cls2 : interfaces) {
            if (cls2 == cls) {
                return true;
            }
        }
        return false;
    }

    private static List<Field> getAllDeclaredFields(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Class cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
        }
        return arrayList;
    }

    private static List<String> getAllDeclaredNames(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Field name : getAllDeclaredFields(obj)) {
            arrayList.add(name.getName());
        }
        return arrayList;
    }

    private static Field getClassField(Class cls, String str) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.getName().equals(str)) {
                return field;
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            return getClassField(superclass, str);
        }
        return null;
    }

    private static Field getDeclaredFieldByType(Object obj, Class<?> cls) {
        for (Field next : getAllDeclaredFields(obj)) {
            if (filterField(next, cls)) {
                return next;
            }
        }
        return null;
    }

    private static Map<String, Field> getDeclaredFieldDist(Object obj) {
        HashMap hashMap = new HashMap();
        for (Field next : getAllDeclaredFields(obj)) {
            hashMap.put(next.getName(), next);
        }
        return hashMap;
    }

    private static Object getDeclaredValueByType(Object obj, Class<?> cls) {
        Object obj2 = null;
        for (Field next : getAllDeclaredFields(obj)) {
            if (filterField(next, cls)) {
                obj2 = getFieldValue(obj, next.getName());
            }
        }
        return obj2;
    }

    private static Map<String, Object> getDeclaredValueDist(Object obj) {
        HashMap hashMap = new HashMap();
        for (String next : getAllDeclaredNames(obj)) {
            Object fieldValue = getFieldValue(obj, next);
            if (fieldValue != null) {
                hashMap.put(next, fieldValue);
            }
        }
        return hashMap;
    }

    private static Object getFieldValue(Object obj, String str) {
        Field classField = getClassField(obj.getClass(), str);
        if (classField != null) {
            classField.setAccessible(true);
            try {
                return classField.get(obj);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static boolean isIotModifyParamsValid(Object obj) {
        Map<String, Object> declaredValueDist = getDeclaredValueDist(obj);
        for (String next : declaredValueDist.keySet()) {
            Object obj2 = declaredValueDist.get(next);
            if (!"iot_client_id".equals(next) && !"module".equals(next) && !"category".equals(next) && obj2 != null) {
                return true;
            }
        }
        return false;
    }

    private static void setFieldValue(Object obj, String str, Object obj2) {
        Field classField = getClassField(obj.getClass(), str);
        if (classField != null) {
            classField.setAccessible(true);
            try {
                classField.set(obj, obj2);
            } catch (Exception e10) {
                e10.printStackTrace();
                a.e("IotReflexObjectUtil", "getFields---assign: " + e10.toString());
            }
        }
    }
}
