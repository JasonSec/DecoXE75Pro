package com.tplink.base.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class q {

    /* renamed from: a  reason: collision with root package name */
    private static ObjectMapper f45409a;

    class a extends TypeReference<HashMap<String, Object>> {
        a() {
        }
    }

    private static class b extends BeanSerializerModifier {

        /* renamed from: a  reason: collision with root package name */
        private JsonSerializer<Object> f45410a;

        class a extends JsonSerializer<Object> {
            a() {
            }

            public void serialize(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
                jsonGenerator.writeString("");
            }
        }

        private b() {
            this.f45410a = new a();
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        /* access modifiers changed from: package-private */
        public JsonSerializer<Object> a() {
            return this.f45410a;
        }

        /* access modifiers changed from: package-private */
        public boolean b(BeanPropertyWriter beanPropertyWriter) {
            return beanPropertyWriter.getPropertyType().equals(String.class);
        }

        public List<BeanPropertyWriter> changeProperties(SerializationConfig serializationConfig, BeanDescription beanDescription, List<BeanPropertyWriter> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                BeanPropertyWriter beanPropertyWriter = list.get(i10);
                if (b(beanPropertyWriter)) {
                    beanPropertyWriter.assignNullSerializer(a());
                }
            }
            return list;
        }
    }

    static {
        ObjectMapper objectMapper = new ObjectMapper();
        f45409a = objectMapper;
        objectMapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
        f45409a.configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true);
        f45409a.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
        f45409a.configure(SerializationFeature.INDENT_OUTPUT, false);
        f45409a.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        f45409a.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        f45409a.configure(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS, true);
        ObjectMapper objectMapper2 = f45409a;
        objectMapper2.setSerializerFactory(objectMapper2.getSerializerFactory().withSerializerModifier(new b((a) null)));
        SimpleModule simpleModule = new SimpleModule();
        ToStringSerializer toStringSerializer = ToStringSerializer.instance;
        simpleModule.addSerializer(Long.class, toStringSerializer);
        simpleModule.addSerializer(Long.TYPE, toStringSerializer);
        f45409a.registerModule(simpleModule);
    }

    public static byte[] a(Object obj) {
        try {
            return f45409a.writeValueAsBytes(obj);
        } catch (JsonProcessingException e10) {
            td.a.h("JacksonUtil", e10, "fail to transfer bean to bytes", new Object[0]);
            return null;
        }
    }

    public static String b(Object obj) {
        try {
            return f45409a.writeValueAsString(obj);
        } catch (JsonProcessingException e10) {
            td.a.h("JacksonUtil", e10, "fail to transfer bean to Json", new Object[0]);
            return null;
        }
    }

    public static <T> T c(byte[] bArr, Class<?> cls) {
        try {
            return f45409a.readValue(bArr, cls);
        } catch (IOException e10) {
            td.a.h("JacksonUtil", e10, "Parse bytes message exception .", new Object[0]);
            return null;
        }
    }

    private static JavaType d(Class<?> cls, Class<?> cls2) {
        return f45409a.getTypeFactory().constructParametricType(cls, (Class<?>[]) new Class[]{cls2});
    }

    public static ObjectMapper e() {
        return f45409a;
    }

    public static <T> T f(String str, Class<?> cls) {
        if (str == null) {
            return null;
        }
        try {
            return f45409a.readValue(str, cls);
        } catch (IOException e10) {
            td.a.h("JacksonUtil", e10, "JASON_ERROR", new Object[0]);
            return null;
        }
    }

    public static Map<String, Object> g(String str) {
        try {
            return (Map) f45409a.readValue(str, (TypeReference) new a());
        } catch (IOException e10) {
            td.a.h("JacksonUtil", e10, "fail to transfer json to map .", new Object[0]);
            return null;
        }
    }

    public static List<? extends Object> h(String str, Class<?> cls) {
        try {
            return (List) f45409a.readValue(str, d(List.class, cls));
        } catch (IOException e10) {
            td.a.h("JacksonUtil", e10, "fail to transfer json to list .", new Object[0]);
            return null;
        }
    }

    public static <T> T i(Map map, Class<?> cls) {
        return f45409a.convertValue((Object) map, cls);
    }

    public static <T> T j(Object obj, Class<?> cls) {
        return f45409a.convertValue(obj, cls);
    }

    public static <T> T k(File file, Class<?> cls) {
        try {
            return f45409a.readValue(file, cls);
        } catch (IOException e10) {
            td.a.h("JacksonUtil", e10, "Parse json message exception .", new Object[0]);
            return null;
        }
    }

    public static void l(ObjectMapper objectMapper) {
        f45409a = objectMapper;
    }
}
