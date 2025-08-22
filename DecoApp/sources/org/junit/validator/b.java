package org.junit.validator;

import java.util.concurrent.ConcurrentHashMap;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentHashMap<ValidateWith, a> f103471a = new ConcurrentHashMap<>();

    public a a(ValidateWith validateWith) {
        ConcurrentHashMap<ValidateWith, a> concurrentHashMap = f103471a;
        a aVar = concurrentHashMap.get(validateWith);
        if (aVar != null) {
            return aVar;
        }
        Class<? extends a> value = validateWith.value();
        if (value != null) {
            try {
                concurrentHashMap.putIfAbsent(validateWith, (a) value.newInstance());
                return concurrentHashMap.get(validateWith);
            } catch (Exception e10) {
                throw new RuntimeException("Exception received when creating AnnotationValidator class " + value.getName(), e10);
            }
        } else {
            throw new IllegalArgumentException("Can't create validator, value is null in annotation " + validateWith.getClass().getName());
        }
    }
}
