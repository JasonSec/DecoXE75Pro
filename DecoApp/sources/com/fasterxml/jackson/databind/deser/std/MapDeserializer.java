package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@JacksonStdImpl
public class MapDeserializer extends ContainerDeserializerBase<Map<Object, Object>> implements ContextualDeserializer, ResolvableDeserializer {
    private static final long serialVersionUID = 1;
    protected JsonDeserializer<Object> _delegateDeserializer;
    protected final boolean _hasDefaultCreator;
    protected Set<String> _ignorableProperties;
    protected final KeyDeserializer _keyDeserializer;
    protected final JavaType _mapType;
    protected PropertyBasedCreator _propertyBasedCreator;
    protected boolean _standardStringKey;
    protected final JsonDeserializer<Object> _valueDeserializer;
    protected final ValueInstantiator _valueInstantiator;
    protected final TypeDeserializer _valueTypeDeserializer;

    static class MapReferring extends ReadableObjectId.Referring {
        private final MapReferringAccumulator _parent;
        public final Object key;
        public final Map<Object, Object> next = new LinkedHashMap();

        MapReferring(MapReferringAccumulator mapReferringAccumulator, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this._parent = mapReferringAccumulator;
            this.key = obj;
        }

        public void handleResolvedForwardReference(Object obj, Object obj2) throws IOException {
            this._parent.resolveForwardReference(obj, obj2);
        }
    }

    private static final class MapReferringAccumulator {
        private List<MapReferring> _accumulator = new ArrayList();
        private Map<Object, Object> _result;
        private final Class<?> _valueType;

        public MapReferringAccumulator(Class<?> cls, Map<Object, Object> map) {
            this._valueType = cls;
            this._result = map;
        }

        public ReadableObjectId.Referring handleUnresolvedReference(UnresolvedForwardReference unresolvedForwardReference, Object obj) {
            MapReferring mapReferring = new MapReferring(this, unresolvedForwardReference, this._valueType, obj);
            this._accumulator.add(mapReferring);
            return mapReferring;
        }

        public void put(Object obj, Object obj2) {
            Map<Object, Object> map;
            if (this._accumulator.isEmpty()) {
                map = this._result;
            } else {
                List<MapReferring> list = this._accumulator;
                map = list.get(list.size() - 1).next;
            }
            map.put(obj, obj2);
        }

        public void resolveForwardReference(Object obj, Object obj2) throws IOException {
            Iterator<MapReferring> it2 = this._accumulator.iterator();
            Map<Object, Object> map = this._result;
            while (it2.hasNext()) {
                MapReferring next = it2.next();
                if (next.hasId(obj)) {
                    it2.remove();
                    map.put(next.key, obj2);
                    map.putAll(next.next);
                    return;
                }
                map = next.next;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public MapDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, KeyDeserializer keyDeserializer, JsonDeserializer<Object> jsonDeserializer, TypeDeserializer typeDeserializer) {
        super(javaType);
        this._mapType = javaType;
        this._keyDeserializer = keyDeserializer;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = typeDeserializer;
        this._valueInstantiator = valueInstantiator;
        this._hasDefaultCreator = valueInstantiator.canCreateUsingDefault();
        this._delegateDeserializer = null;
        this._propertyBasedCreator = null;
        this._standardStringKey = _isStdKeyDeser(javaType, keyDeserializer);
    }

    protected MapDeserializer(MapDeserializer mapDeserializer) {
        super(mapDeserializer._mapType);
        this._mapType = mapDeserializer._mapType;
        this._keyDeserializer = mapDeserializer._keyDeserializer;
        this._valueDeserializer = mapDeserializer._valueDeserializer;
        this._valueTypeDeserializer = mapDeserializer._valueTypeDeserializer;
        this._valueInstantiator = mapDeserializer._valueInstantiator;
        this._propertyBasedCreator = mapDeserializer._propertyBasedCreator;
        this._delegateDeserializer = mapDeserializer._delegateDeserializer;
        this._hasDefaultCreator = mapDeserializer._hasDefaultCreator;
        this._ignorableProperties = mapDeserializer._ignorableProperties;
        this._standardStringKey = mapDeserializer._standardStringKey;
    }

    protected MapDeserializer(MapDeserializer mapDeserializer, KeyDeserializer keyDeserializer, JsonDeserializer<Object> jsonDeserializer, TypeDeserializer typeDeserializer, Set<String> set) {
        super(mapDeserializer._mapType);
        JavaType javaType = mapDeserializer._mapType;
        this._mapType = javaType;
        this._keyDeserializer = keyDeserializer;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = typeDeserializer;
        this._valueInstantiator = mapDeserializer._valueInstantiator;
        this._propertyBasedCreator = mapDeserializer._propertyBasedCreator;
        this._delegateDeserializer = mapDeserializer._delegateDeserializer;
        this._hasDefaultCreator = mapDeserializer._hasDefaultCreator;
        this._ignorableProperties = set;
        this._standardStringKey = _isStdKeyDeser(javaType, keyDeserializer);
    }

    private void handleUnresolvedReference(JsonParser jsonParser, MapReferringAccumulator mapReferringAccumulator, Object obj, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        if (mapReferringAccumulator != null) {
            unresolvedForwardReference.getRoid().appendReferring(mapReferringAccumulator.handleUnresolvedReference(unresolvedForwardReference, obj));
            return;
        }
        throw JsonMappingException.from(jsonParser, "Unresolved forward reference but no identity info.", (Throwable) unresolvedForwardReference);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007e A[SYNTHETIC, Splitter:B:34:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Map<java.lang.Object, java.lang.Object> _deserializeUsingCreator(com.fasterxml.jackson.core.JsonParser r10, com.fasterxml.jackson.databind.DeserializationContext r11) throws java.io.IOException {
        /*
            r9 = this;
            com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator r0 = r9._propertyBasedCreator
            r1 = 0
            com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer r2 = r0.startBuilding(r10, r11, r1)
            com.fasterxml.jackson.databind.JsonDeserializer<java.lang.Object> r3 = r9._valueDeserializer
            com.fasterxml.jackson.databind.jsontype.TypeDeserializer r4 = r9._valueTypeDeserializer
            boolean r5 = r10.isExpectedStartObjectToken()
            if (r5 == 0) goto L_0x0016
        L_0x0011:
            java.lang.String r5 = r10.nextFieldName()
            goto L_0x0024
        L_0x0016:
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            boolean r5 = r10.hasToken(r5)
            if (r5 == 0) goto L_0x0023
            java.lang.String r5 = r10.getCurrentName()
            goto L_0x0024
        L_0x0023:
            r5 = r1
        L_0x0024:
            if (r5 == 0) goto L_0x007e
            com.fasterxml.jackson.core.JsonToken r6 = r10.nextToken()
            java.util.Set<java.lang.String> r7 = r9._ignorableProperties
            if (r7 == 0) goto L_0x0038
            boolean r7 = r7.contains(r5)
            if (r7 == 0) goto L_0x0038
            r10.skipChildren()
            goto L_0x0011
        L_0x0038:
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r7 = r0.findCreatorProperty((java.lang.String) r5)
            if (r7 == 0) goto L_0x0060
            java.lang.Object r6 = r7.deserialize(r10, r11)
            boolean r6 = r2.assignParameter(r7, r6)
            if (r6 == 0) goto L_0x0011
            r10.nextToken()
            java.lang.Object r0 = r0.build(r11, r2)     // Catch:{ Exception -> 0x0055 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ Exception -> 0x0055 }
            r9._readAndBind(r10, r11, r0)
            return r0
        L_0x0055:
            r10 = move-exception
            com.fasterxml.jackson.databind.JavaType r11 = r9._mapType
            java.lang.Class r11 = r11.getRawClass()
            r9.wrapAndThrow(r10, r11, r5)
            return r1
        L_0x0060:
            com.fasterxml.jackson.databind.KeyDeserializer r7 = r9._keyDeserializer
            java.lang.Object r7 = r7.deserializeKey(r5, r11)
            com.fasterxml.jackson.core.JsonToken r8 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL     // Catch:{ Exception -> 0x0055 }
            if (r6 != r8) goto L_0x006f
            java.lang.Object r5 = r3.getNullValue(r11)     // Catch:{ Exception -> 0x0055 }
            goto L_0x007a
        L_0x006f:
            if (r4 != 0) goto L_0x0076
            java.lang.Object r5 = r3.deserialize(r10, r11)     // Catch:{ Exception -> 0x0055 }
            goto L_0x007a
        L_0x0076:
            java.lang.Object r5 = r3.deserializeWithType(r10, r11, r4)     // Catch:{ Exception -> 0x0055 }
        L_0x007a:
            r2.bufferMapProperty(r7, r5)
            goto L_0x0011
        L_0x007e:
            java.lang.Object r10 = r0.build(r11, r2)     // Catch:{ Exception -> 0x0055 }
            java.util.Map r10 = (java.util.Map) r10     // Catch:{ Exception -> 0x0055 }
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.MapDeserializer._deserializeUsingCreator(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext):java.util.Map");
    }

    /* access modifiers changed from: protected */
    public final boolean _isStdKeyDeser(JavaType javaType, KeyDeserializer keyDeserializer) {
        JavaType keyType;
        if (keyDeserializer == null || (keyType = javaType.getKeyType()) == null) {
            return true;
        }
        Class<?> rawClass = keyType.getRawClass();
        return (rawClass == String.class || rawClass == Object.class) && isDefaultKeyDeserializer(keyDeserializer);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:19|(4:24|25|(1:(1:29)(1:30))(1:27)|(1:32)(1:33))(1:23)|21|24|25|(0)(0)|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007b, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007c, code lost:
        wrapAndThrow(r5, r12, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0080, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0081, code lost:
        handleUnresolvedReference(r10, r6, r5, r4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0061 A[Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0066 A[Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0073 A[Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0077 A[Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void _readAndBind(com.fasterxml.jackson.core.JsonParser r10, com.fasterxml.jackson.databind.DeserializationContext r11, java.util.Map<java.lang.Object, java.lang.Object> r12) throws java.io.IOException {
        /*
            r9 = this;
            com.fasterxml.jackson.databind.KeyDeserializer r0 = r9._keyDeserializer
            com.fasterxml.jackson.databind.JsonDeserializer<java.lang.Object> r1 = r9._valueDeserializer
            com.fasterxml.jackson.databind.jsontype.TypeDeserializer r2 = r9._valueTypeDeserializer
            com.fasterxml.jackson.databind.deser.impl.ObjectIdReader r3 = r1.getObjectIdReader()
            r4 = 0
            if (r3 == 0) goto L_0x000f
            r3 = 1
            goto L_0x0010
        L_0x000f:
            r3 = r4
        L_0x0010:
            r5 = 0
            if (r3 == 0) goto L_0x0023
            com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator r6 = new com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator
            com.fasterxml.jackson.databind.JavaType r7 = r9._mapType
            com.fasterxml.jackson.databind.JavaType r7 = r7.getContentType()
            java.lang.Class r7 = r7.getRawClass()
            r6.<init>(r7, r12)
            goto L_0x0024
        L_0x0023:
            r6 = r5
        L_0x0024:
            boolean r7 = r10.isExpectedStartObjectToken()
            if (r7 == 0) goto L_0x002f
        L_0x002a:
            java.lang.String r4 = r10.nextFieldName()
            goto L_0x0045
        L_0x002f:
            com.fasterxml.jackson.core.JsonToken r7 = r10.getCurrentToken()
            com.fasterxml.jackson.core.JsonToken r8 = com.fasterxml.jackson.core.JsonToken.END_OBJECT
            if (r7 != r8) goto L_0x0038
            return
        L_0x0038:
            com.fasterxml.jackson.core.JsonToken r8 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r7 == r8) goto L_0x0041
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r11.reportWrongTokenException(r10, r8, r5, r4)
        L_0x0041:
            java.lang.String r4 = r10.getCurrentName()
        L_0x0045:
            if (r4 == 0) goto L_0x0085
            java.lang.Object r5 = r0.deserializeKey(r4, r11)
            com.fasterxml.jackson.core.JsonToken r7 = r10.nextToken()
            java.util.Set<java.lang.String> r8 = r9._ignorableProperties
            if (r8 == 0) goto L_0x005d
            boolean r8 = r8.contains(r4)
            if (r8 == 0) goto L_0x005d
            r10.skipChildren()
            goto L_0x002a
        L_0x005d:
            com.fasterxml.jackson.core.JsonToken r8 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
            if (r7 != r8) goto L_0x0066
            java.lang.Object r7 = r1.getNullValue(r11)     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
            goto L_0x0071
        L_0x0066:
            if (r2 != 0) goto L_0x006d
            java.lang.Object r7 = r1.deserialize(r10, r11)     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
            goto L_0x0071
        L_0x006d:
            java.lang.Object r7 = r1.deserializeWithType(r10, r11, r2)     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
        L_0x0071:
            if (r3 == 0) goto L_0x0077
            r6.put(r5, r7)     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
            goto L_0x002a
        L_0x0077:
            r12.put(r5, r7)     // Catch:{ UnresolvedForwardReference -> 0x0080, Exception -> 0x007b }
            goto L_0x002a
        L_0x007b:
            r5 = move-exception
            r9.wrapAndThrow(r5, r12, r4)
            goto L_0x002a
        L_0x0080:
            r4 = move-exception
            r9.handleUnresolvedReference(r10, r6, r5, r4)
            goto L_0x002a
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.MapDeserializer._readAndBind(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.util.Map):void");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:19|(4:24|25|(1:(1:29)(1:30))(1:27)|(1:32)(1:33))(1:23)|21|24|25|(0)(0)|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0075, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0076, code lost:
        wrapAndThrow(r4, r11, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007a, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007b, code lost:
        handleUnresolvedReference(r9, r5, r3, r4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005b A[Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0060 A[Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006d A[Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0071 A[Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void _readAndBindStringKeyMap(com.fasterxml.jackson.core.JsonParser r9, com.fasterxml.jackson.databind.DeserializationContext r10, java.util.Map<java.lang.Object, java.lang.Object> r11) throws java.io.IOException {
        /*
            r8 = this;
            com.fasterxml.jackson.databind.JsonDeserializer<java.lang.Object> r0 = r8._valueDeserializer
            com.fasterxml.jackson.databind.jsontype.TypeDeserializer r1 = r8._valueTypeDeserializer
            com.fasterxml.jackson.databind.deser.impl.ObjectIdReader r2 = r0.getObjectIdReader()
            r3 = 0
            if (r2 == 0) goto L_0x000d
            r2 = 1
            goto L_0x000e
        L_0x000d:
            r2 = r3
        L_0x000e:
            r4 = 0
            if (r2 == 0) goto L_0x0021
            com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator r5 = new com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator
            com.fasterxml.jackson.databind.JavaType r6 = r8._mapType
            com.fasterxml.jackson.databind.JavaType r6 = r6.getContentType()
            java.lang.Class r6 = r6.getRawClass()
            r5.<init>(r6, r11)
            goto L_0x0022
        L_0x0021:
            r5 = r4
        L_0x0022:
            boolean r6 = r9.isExpectedStartObjectToken()
            if (r6 == 0) goto L_0x002d
        L_0x0028:
            java.lang.String r3 = r9.nextFieldName()
            goto L_0x0043
        L_0x002d:
            com.fasterxml.jackson.core.JsonToken r6 = r9.getCurrentToken()
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.END_OBJECT
            if (r6 != r7) goto L_0x0036
            return
        L_0x0036:
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r6 == r7) goto L_0x003f
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r10.reportWrongTokenException(r9, r7, r4, r3)
        L_0x003f:
            java.lang.String r3 = r9.getCurrentName()
        L_0x0043:
            if (r3 == 0) goto L_0x007f
            com.fasterxml.jackson.core.JsonToken r4 = r9.nextToken()
            java.util.Set<java.lang.String> r6 = r8._ignorableProperties
            if (r6 == 0) goto L_0x0057
            boolean r6 = r6.contains(r3)
            if (r6 == 0) goto L_0x0057
            r9.skipChildren()
            goto L_0x0028
        L_0x0057:
            com.fasterxml.jackson.core.JsonToken r6 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
            if (r4 != r6) goto L_0x0060
            java.lang.Object r4 = r0.getNullValue(r10)     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
            goto L_0x006b
        L_0x0060:
            if (r1 != 0) goto L_0x0067
            java.lang.Object r4 = r0.deserialize(r9, r10)     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
            goto L_0x006b
        L_0x0067:
            java.lang.Object r4 = r0.deserializeWithType(r9, r10, r1)     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
        L_0x006b:
            if (r2 == 0) goto L_0x0071
            r5.put(r3, r4)     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
            goto L_0x0028
        L_0x0071:
            r11.put(r3, r4)     // Catch:{ UnresolvedForwardReference -> 0x007a, Exception -> 0x0075 }
            goto L_0x0028
        L_0x0075:
            r4 = move-exception
            r8.wrapAndThrow(r4, r11, r3)
            goto L_0x0028
        L_0x007a:
            r4 = move-exception
            r8.handleUnresolvedReference(r9, r5, r3, r4)
            goto L_0x0028
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.MapDeserializer._readAndBindStringKeyMap(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.util.Map):void");
    }

    public JsonDeserializer<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AnnotatedMember member;
        JsonIgnoreProperties.Value findPropertyIgnorals;
        HashSet hashSet;
        KeyDeserializer keyDeserializer = this._keyDeserializer;
        if (keyDeserializer == null) {
            keyDeserializer = deserializationContext.findKeyDeserializer(this._mapType.getKeyType(), beanProperty);
        } else if (keyDeserializer instanceof ContextualKeyDeserializer) {
            keyDeserializer = ((ContextualKeyDeserializer) keyDeserializer).createContextual(deserializationContext, beanProperty);
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        if (beanProperty != null) {
            jsonDeserializer = findConvertingContentDeserializer(deserializationContext, beanProperty, jsonDeserializer);
        }
        JavaType contentType = this._mapType.getContentType();
        JsonDeserializer findContextualValueDeserializer = jsonDeserializer == null ? deserializationContext.findContextualValueDeserializer(contentType, beanProperty) : deserializationContext.handleSecondaryContextualization(jsonDeserializer, beanProperty, contentType);
        TypeDeserializer typeDeserializer = this._valueTypeDeserializer;
        if (typeDeserializer != null) {
            typeDeserializer = typeDeserializer.forProperty(beanProperty);
        }
        Set<String> set = this._ignorableProperties;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (!(annotationIntrospector == null || beanProperty == null || (member = beanProperty.getMember()) == null || (findPropertyIgnorals = annotationIntrospector.findPropertyIgnorals(member)) == null)) {
            Set<String> findIgnoredForDeserialization = findPropertyIgnorals.findIgnoredForDeserialization();
            if (!findIgnoredForDeserialization.isEmpty()) {
                if (set != null) {
                    hashSet = new HashSet(set);
                }
                set = hashSet;
                for (String add : findIgnoredForDeserialization) {
                    set.add(add);
                }
            }
        }
        return withResolved(keyDeserializer, typeDeserializer, findContextualValueDeserializer, set);
    }

    public Map<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object createFromString;
        if (this._propertyBasedCreator != null) {
            return _deserializeUsingCreator(jsonParser, deserializationContext);
        }
        JsonDeserializer<Object> jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer != null) {
            createFromString = this._valueInstantiator.createUsingDelegate(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        } else if (!this._hasDefaultCreator) {
            createFromString = deserializationContext.handleMissingInstantiator(getMapClass(), jsonParser, "no default constructor found", new Object[0]);
        } else {
            JsonToken currentToken = jsonParser.getCurrentToken();
            if (currentToken == JsonToken.START_OBJECT || currentToken == JsonToken.FIELD_NAME || currentToken == JsonToken.END_OBJECT) {
                Map<Object, Object> map = (Map) this._valueInstantiator.createUsingDefault(deserializationContext);
                if (this._standardStringKey) {
                    _readAndBindStringKeyMap(jsonParser, deserializationContext, map);
                    return map;
                }
                _readAndBind(jsonParser, deserializationContext, map);
                return map;
            }
            createFromString = currentToken == JsonToken.VALUE_STRING ? this._valueInstantiator.createFromString(deserializationContext, jsonParser.getText()) : _deserializeFromEmpty(jsonParser, deserializationContext);
        }
        return (Map) createFromString;
    }

    public Map<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        jsonParser.setCurrentValue(map);
        JsonToken currentToken = jsonParser.getCurrentToken();
        if (currentToken != JsonToken.START_OBJECT && currentToken != JsonToken.FIELD_NAME) {
            return (Map) deserializationContext.handleUnexpectedToken(getMapClass(), jsonParser);
        }
        if (this._standardStringKey) {
            _readAndBindStringKeyMap(jsonParser, deserializationContext, map);
            return map;
        }
        _readAndBind(jsonParser, deserializationContext, map);
        return map;
    }

    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) throws IOException, JsonProcessingException {
        return typeDeserializer.deserializeTypedFromObject(jsonParser, deserializationContext);
    }

    public JsonDeserializer<Object> getContentDeserializer() {
        return this._valueDeserializer;
    }

    public JavaType getContentType() {
        return this._mapType.getContentType();
    }

    public final Class<?> getMapClass() {
        return this._mapType.getRawClass();
    }

    public JavaType getValueType() {
        return this._mapType;
    }

    public boolean isCachable() {
        return this._valueDeserializer == null && this._keyDeserializer == null && this._valueTypeDeserializer == null && this._ignorableProperties == null;
    }

    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        if (this._valueInstantiator.canCreateUsingDelegate()) {
            JavaType delegateType = this._valueInstantiator.getDelegateType(deserializationContext.getConfig());
            if (delegateType != null) {
                this._delegateDeserializer = findDeserializer(deserializationContext, delegateType, (BeanProperty) null);
            } else {
                throw new IllegalArgumentException("Invalid delegate-creator definition for " + this._mapType + ": value instantiator (" + this._valueInstantiator.getClass().getName() + ") returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'");
            }
        }
        if (this._valueInstantiator.canCreateFromObjectWith()) {
            this._propertyBasedCreator = PropertyBasedCreator.construct(deserializationContext, this._valueInstantiator, this._valueInstantiator.getFromObjectArguments(deserializationContext.getConfig()));
        }
        this._standardStringKey = _isStdKeyDeser(this._mapType, this._keyDeserializer);
    }

    public void setIgnorableProperties(Set<String> set) {
        if (set == null || set.size() == 0) {
            set = null;
        }
        this._ignorableProperties = set;
    }

    public void setIgnorableProperties(String[] strArr) {
        this._ignorableProperties = (strArr == null || strArr.length == 0) ? null : ArrayBuilders.arrayToSet(strArr);
    }

    /* access modifiers changed from: protected */
    public MapDeserializer withResolved(KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer<?> jsonDeserializer, Set<String> set) {
        return (this._keyDeserializer == keyDeserializer && this._valueDeserializer == jsonDeserializer && this._valueTypeDeserializer == typeDeserializer && this._ignorableProperties == set) ? this : new MapDeserializer(this, keyDeserializer, (JsonDeserializer<Object>) jsonDeserializer, typeDeserializer, set);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void wrapAndThrow(Throwable th2, Object obj) throws IOException {
        wrapAndThrow(th2, obj, (String) null);
    }
}
