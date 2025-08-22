package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import java.io.IOException;

public class AsPropertyTypeSerializer extends AsArrayTypeSerializer {
    protected final String _typePropertyName;

    public AsPropertyTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String str) {
        super(typeIdResolver, beanProperty);
        this._typePropertyName = str;
    }

    public AsPropertyTypeSerializer forProperty(BeanProperty beanProperty) {
        return this._property == beanProperty ? this : new AsPropertyTypeSerializer(this._idResolver, beanProperty, this._typePropertyName);
    }

    public String getPropertyName() {
        return this._typePropertyName;
    }

    public JsonTypeInfo.As getTypeInclusion() {
        return JsonTypeInfo.As.PROPERTY;
    }

    public void writeCustomTypePrefixForObject(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        if (str != null) {
            if (jsonGenerator.canWriteTypeId()) {
                jsonGenerator.writeTypeId(str);
            } else {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(this._typePropertyName, str);
                return;
            }
        }
        jsonGenerator.writeStartObject();
    }

    public void writeCustomTypeSuffixForObject(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        jsonGenerator.writeEndObject();
    }

    public void writeTypePrefixForObject(Object obj, JsonGenerator jsonGenerator) throws IOException {
        String idFromValue = idFromValue(obj);
        if (idFromValue != null) {
            if (jsonGenerator.canWriteTypeId()) {
                jsonGenerator.writeTypeId(idFromValue);
            } else {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(this._typePropertyName, idFromValue);
                return;
            }
        }
        jsonGenerator.writeStartObject();
    }

    public void writeTypePrefixForObject(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
        String idFromValueAndType = idFromValueAndType(obj, cls);
        if (idFromValueAndType != null) {
            if (jsonGenerator.canWriteTypeId()) {
                jsonGenerator.writeTypeId(idFromValueAndType);
            } else {
                jsonGenerator.writeStartObject();
                jsonGenerator.writeStringField(this._typePropertyName, idFromValueAndType);
                return;
            }
        }
        jsonGenerator.writeStartObject();
    }

    public void writeTypeSuffixForObject(Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeEndObject();
    }
}
