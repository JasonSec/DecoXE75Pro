package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@Deprecated
public final class DomainNameMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    private static final class ImmutableDomainNameMapping<V> extends DomainNameMapping<V> {
        private static final int REPR_CONST_PART_LENGTH = 46;
        private static final String REPR_HEADER = "ImmutableDomainNameMapping(default: ";
        private static final String REPR_MAP_CLOSING = "})";
        private static final String REPR_MAP_OPENING = ", map: {";
        private final String[] domainNamePatterns;
        private final Map<String, V> map;
        private final V[] values;

        private ImmutableDomainNameMapping(V v10, Map<String, V> map2) {
            super((Map) null, v10);
            Set<Map.Entry<String, V>> entrySet = map2.entrySet();
            int size = entrySet.size();
            this.domainNamePatterns = new String[size];
            this.values = new Object[size];
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2.size());
            int i10 = 0;
            for (Map.Entry next : entrySet) {
                String normalizeHostname = DomainNameMapping.normalizeHostname((String) next.getKey());
                V value = next.getValue();
                this.domainNamePatterns[i10] = normalizeHostname;
                this.values[i10] = value;
                linkedHashMap.put(normalizeHostname, value);
                i10++;
            }
            this.map = Collections.unmodifiableMap(linkedHashMap);
        }

        private StringBuilder appendMapping(StringBuilder sb2, int i10) {
            return appendMapping(sb2, this.domainNamePatterns[i10], this.values[i10].toString());
        }

        private static StringBuilder appendMapping(StringBuilder sb2, String str, String str2) {
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            return sb2;
        }

        private static int estimateBufferSize(int i10, int i11, int i12) {
            return REPR_CONST_PART_LENGTH + i10 + ((int) (((double) (i12 * i11)) * 1.1d));
        }

        @Deprecated
        public DomainNameMapping<V> add(String str, V v10) {
            throw new UnsupportedOperationException("Immutable DomainNameMapping does not support modification after initial creation");
        }

        public Map<String, V> asMap() {
            return this.map;
        }

        public V map(String str) {
            if (str != null) {
                String normalizeHostname = DomainNameMapping.normalizeHostname(str);
                int length = this.domainNamePatterns.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (DomainNameMapping.matches(this.domainNamePatterns[i10], normalizeHostname)) {
                        return this.values[i10];
                    }
                }
            }
            return this.defaultValue;
        }

        public String toString() {
            String obj = this.defaultValue.toString();
            String[] strArr = this.domainNamePatterns;
            int length = strArr.length;
            if (length == 0) {
                return REPR_HEADER + obj + REPR_MAP_OPENING + REPR_MAP_CLOSING;
            }
            String str = strArr[0];
            String obj2 = this.values[0].toString();
            StringBuilder sb2 = new StringBuilder(estimateBufferSize(obj.length(), length, str.length() + obj2.length() + 3));
            sb2.append(REPR_HEADER);
            sb2.append(obj);
            sb2.append(REPR_MAP_OPENING);
            appendMapping(sb2, str, obj2);
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(", ");
                appendMapping(sb2, i10);
            }
            sb2.append(REPR_MAP_CLOSING);
            return sb2.toString();
        }
    }

    public DomainNameMappingBuilder(int i10, V v10) {
        this.defaultValue = ObjectUtil.checkNotNull(v10, "defaultValue");
        this.map = new LinkedHashMap(i10);
    }

    public DomainNameMappingBuilder(V v10) {
        this(4, v10);
    }

    public DomainNameMappingBuilder<V> add(String str, V v10) {
        this.map.put(ObjectUtil.checkNotNull(str, "hostname"), ObjectUtil.checkNotNull(v10, "output"));
        return this;
    }

    public DomainNameMapping<V> build() {
        return new ImmutableDomainNameMapping(this.defaultValue, this.map);
    }
}
