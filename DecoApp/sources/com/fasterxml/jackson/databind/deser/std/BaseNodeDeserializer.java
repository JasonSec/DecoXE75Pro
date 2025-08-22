package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.util.RawValue;
import java.io.IOException;
import java.math.BigDecimal;

abstract class BaseNodeDeserializer<T extends JsonNode> extends StdDeserializer<T> {
    public BaseNodeDeserializer(Class<T> cls) {
        super((Class<?>) cls);
    }

    /* access modifiers changed from: protected */
    public final JsonNode _fromEmbedded(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        Object embeddedObject = jsonParser.getEmbeddedObject();
        return embeddedObject == null ? jsonNodeFactory.nullNode() : embeddedObject.getClass() == byte[].class ? jsonNodeFactory.binaryNode((byte[]) embeddedObject) : embeddedObject instanceof RawValue ? jsonNodeFactory.rawValueNode((RawValue) embeddedObject) : embeddedObject instanceof JsonNode ? (JsonNode) embeddedObject : jsonNodeFactory.pojoNode(embeddedObject);
    }

    /* access modifiers changed from: protected */
    public final JsonNode _fromFloat(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        if (jsonParser.getNumberType() == JsonParser.NumberType.BIG_DECIMAL) {
            return jsonNodeFactory.numberNode(jsonParser.getDecimalValue());
        }
        if (!deserializationContext.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            return jsonNodeFactory.numberNode(jsonParser.getDoubleValue());
        }
        double doubleValue = jsonParser.getDoubleValue();
        return (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) ? jsonNodeFactory.numberNode(doubleValue) : jsonNodeFactory.numberNode(BigDecimal.valueOf(doubleValue));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.databind.JsonNode _fromInt(com.fasterxml.jackson.core.JsonParser r2, com.fasterxml.jackson.databind.DeserializationContext r3, com.fasterxml.jackson.databind.node.JsonNodeFactory r4) throws java.io.IOException {
        /*
            r1 = this;
            int r3 = r3.getDeserializationFeatures()
            int r0 = com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS
            r0 = r0 & r3
            if (r0 == 0) goto L_0x001f
            com.fasterxml.jackson.databind.DeserializationFeature r0 = com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS
            boolean r0 = r0.enabledIn(r3)
            if (r0 == 0) goto L_0x0014
            com.fasterxml.jackson.core.JsonParser$NumberType r3 = com.fasterxml.jackson.core.JsonParser.NumberType.BIG_INTEGER
            goto L_0x0023
        L_0x0014:
            com.fasterxml.jackson.databind.DeserializationFeature r0 = com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS
            boolean r3 = r0.enabledIn(r3)
            if (r3 == 0) goto L_0x001f
            com.fasterxml.jackson.core.JsonParser$NumberType r3 = com.fasterxml.jackson.core.JsonParser.NumberType.LONG
            goto L_0x0023
        L_0x001f:
            com.fasterxml.jackson.core.JsonParser$NumberType r3 = r2.getNumberType()
        L_0x0023:
            com.fasterxml.jackson.core.JsonParser$NumberType r0 = com.fasterxml.jackson.core.JsonParser.NumberType.INT
            if (r3 != r0) goto L_0x0030
            int r2 = r2.getIntValue()
            com.fasterxml.jackson.databind.node.NumericNode r2 = r4.numberNode((int) r2)
            return r2
        L_0x0030:
            com.fasterxml.jackson.core.JsonParser$NumberType r0 = com.fasterxml.jackson.core.JsonParser.NumberType.LONG
            if (r3 != r0) goto L_0x003d
            long r2 = r2.getLongValue()
            com.fasterxml.jackson.databind.node.NumericNode r2 = r4.numberNode((long) r2)
            return r2
        L_0x003d:
            java.math.BigInteger r2 = r2.getBigIntegerValue()
            com.fasterxml.jackson.databind.node.NumericNode r2 = r4.numberNode((java.math.BigInteger) r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer._fromInt(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.node.JsonNodeFactory):com.fasterxml.jackson.databind.JsonNode");
    }

    /* access modifiers changed from: protected */
    public void _handleDuplicateField(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, String str, ObjectNode objectNode, JsonNode jsonNode, JsonNode jsonNode2) throws JsonProcessingException {
        if (deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)) {
            deserializationContext.reportMappingException("Duplicate field '%s' for ObjectNode: not allowed when FAIL_ON_READING_DUP_TREE_KEY enabled", str);
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void _reportProblem(JsonParser jsonParser, String str) throws JsonMappingException {
        throw JsonMappingException.from(jsonParser, str);
    }

    /* access modifiers changed from: protected */
    public final JsonNode deserializeAny(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        switch (jsonParser.getCurrentTokenId()) {
            case 1:
            case 2:
            case 5:
                return deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
            case 3:
                return deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
            case 6:
                return jsonNodeFactory.textNode(jsonParser.getText());
            case 7:
                return _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            case 8:
                return _fromFloat(jsonParser, deserializationContext, jsonNodeFactory);
            case 9:
                return jsonNodeFactory.booleanNode(true);
            case 10:
                return jsonNodeFactory.booleanNode(false);
            case 11:
                return jsonNodeFactory.nullNode();
            case 12:
                return _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
            default:
                return (JsonNode) deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
        }
    }

    /* access modifiers changed from: protected */
    public final ArrayNode deserializeArray(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonNode jsonNode;
        boolean z10;
        ArrayNode arrayNode = jsonNodeFactory.arrayNode();
        while (true) {
            switch (jsonParser.nextToken().id()) {
                case 1:
                    jsonNode = deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
                    continue;
                case 3:
                    jsonNode = deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
                    continue;
                case 4:
                    return arrayNode;
                case 6:
                    jsonNode = jsonNodeFactory.textNode(jsonParser.getText());
                    continue;
                case 7:
                    jsonNode = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
                    continue;
                case 9:
                    z10 = true;
                    break;
                case 10:
                    z10 = false;
                    break;
                case 11:
                    jsonNode = jsonNodeFactory.nullNode();
                    continue;
                case 12:
                    jsonNode = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                    continue;
                default:
                    jsonNode = deserializeAny(jsonParser, deserializationContext, jsonNodeFactory);
                    continue;
            }
            jsonNode = jsonNodeFactory.booleanNode(z10);
            arrayNode.add(jsonNode);
        }
    }

    /* access modifiers changed from: protected */
    public final ObjectNode deserializeObject(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        String currentName;
        JsonNode jsonNode;
        ObjectNode objectNode = jsonNodeFactory.objectNode();
        if (jsonParser.isExpectedStartObjectToken()) {
            currentName = jsonParser.nextFieldName();
        } else {
            JsonToken currentToken = jsonParser.getCurrentToken();
            if (currentToken == JsonToken.END_OBJECT) {
                return objectNode;
            }
            if (currentToken != JsonToken.FIELD_NAME) {
                return (ObjectNode) deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
            }
            currentName = jsonParser.getCurrentName();
        }
        String str = currentName;
        while (str != null) {
            JsonToken nextToken = jsonParser.nextToken();
            if (nextToken != null) {
                int id2 = nextToken.id();
                if (id2 == 1) {
                    jsonNode = deserializeObject(jsonParser, deserializationContext, jsonNodeFactory);
                } else if (id2 == 3) {
                    jsonNode = deserializeArray(jsonParser, deserializationContext, jsonNodeFactory);
                } else if (id2 == 6) {
                    jsonNode = jsonNodeFactory.textNode(jsonParser.getText());
                } else if (id2 != 7) {
                    switch (id2) {
                        case 9:
                            jsonNode = jsonNodeFactory.booleanNode(true);
                            break;
                        case 10:
                            jsonNode = jsonNodeFactory.booleanNode(false);
                            break;
                        case 11:
                            jsonNode = jsonNodeFactory.nullNode();
                            break;
                        case 12:
                            jsonNode = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                            break;
                        default:
                            jsonNode = deserializeAny(jsonParser, deserializationContext, jsonNodeFactory);
                            break;
                    }
                } else {
                    jsonNode = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
                }
                JsonNode jsonNode2 = jsonNode;
                JsonNode replace = objectNode.replace(str, jsonNode2);
                if (replace != null) {
                    _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, str, objectNode, replace, jsonNode2);
                }
                str = jsonParser.nextFieldName();
            } else {
                throw deserializationContext.mappingException("Unexpected end-of-input when binding data into ObjectNode");
            }
        }
        return objectNode;
    }

    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) throws IOException {
        return typeDeserializer.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    public boolean isCachable() {
        return true;
    }
}
