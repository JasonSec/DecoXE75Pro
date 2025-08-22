package com.google.gson;

public enum LongSerializationPolicy {
    DEFAULT {
        public i serialize(Long l10) {
            return new m((Number) l10);
        }
    },
    STRING {
        public i serialize(Long l10) {
            return new m(String.valueOf(l10));
        }
    };

    public abstract i serialize(Long l10);
}
