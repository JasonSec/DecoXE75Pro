package com.tplink.apps.data.iot.client.model;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import java.lang.reflect.Type;

public enum EnumLightStripType {
    RANDOM,
    SEQUENCE,
    STATIC,
    PULSE;

    public static final class TypeDeserializer implements h<EnumLightStripType> {
        /* renamed from: a */
        public EnumLightStripType deserialize(i iVar, Type type, g gVar) throws JsonParseException {
            try {
                return EnumLightStripType.valueOf(iVar.G().toUpperCase());
            } catch (Exception unused) {
                return EnumLightStripType.SEQUENCE;
            }
        }
    }
}
