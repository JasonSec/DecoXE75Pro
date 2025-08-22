package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.LinkedHashMap;
import java.util.Map;

public class DomainWildcardMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    private static final class ImmutableDomainWildcardMapping<V> implements Mapping<String, V> {
        private static final String REPR_HEADER = "ImmutableDomainWildcardMapping(default: ";
        private static final String REPR_MAP_CLOSING = ")";
        private static final String REPR_MAP_OPENING = ", map: ";
        private final V defaultValue;
        private final Map<String, V> map;

        ImmutableDomainWildcardMapping(V v10, Map<String, V> map2) {
            this.defaultValue = v10;
            this.map = new LinkedHashMap(map2);
        }

        static String normalize(String str) {
            return DomainNameMapping.normalizeHostname(str);
        }

        public V map(String str) {
            V v10;
            if (str != null) {
                String normalize = normalize(str);
                V v11 = this.map.get(normalize);
                if (v11 != null) {
                    return v11;
                }
                int indexOf = normalize.indexOf(46);
                if (!(indexOf == -1 || (v10 = this.map.get(normalize.substring(indexOf))) == null)) {
                    return v10;
                }
            }
            return this.defaultValue;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(REPR_HEADER);
            sb2.append(this.defaultValue);
            sb2.append(REPR_MAP_OPENING);
            sb2.append('{');
            for (Map.Entry next : this.map.entrySet()) {
                String str = (String) next.getKey();
                if (str.charAt(0) == '.') {
                    str = '*' + str;
                }
                sb2.append(str);
                sb2.append('=');
                sb2.append(next.getValue());
                sb2.append(", ");
            }
            sb2.setLength(sb2.length() - 2);
            sb2.append('}');
            sb2.append(REPR_MAP_CLOSING);
            return sb2.toString();
        }
    }

    public DomainWildcardMappingBuilder(int i10, V v10) {
        this.defaultValue = ObjectUtil.checkNotNull(v10, "defaultValue");
        this.map = new LinkedHashMap(i10);
    }

    public DomainWildcardMappingBuilder(V v10) {
        this(4, v10);
    }

    private String normalizeHostName(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        if (str.isEmpty() || str.charAt(0) == '.') {
            throw new IllegalArgumentException("Hostname '" + str + "' not valid");
        }
        String normalize = ImmutableDomainWildcardMapping.normalize((String) ObjectUtil.checkNotNull(str, "hostname"));
        if (normalize.charAt(0) != '*') {
            return normalize;
        }
        if (normalize.length() >= 3 && normalize.charAt(1) == '.') {
            return normalize.substring(1);
        }
        throw new IllegalArgumentException("Wildcard Hostname '" + normalize + "'not valid");
    }

    public DomainWildcardMappingBuilder<V> add(String str, V v10) {
        this.map.put(normalizeHostName(str), ObjectUtil.checkNotNull(v10, "output"));
        return this;
    }

    public Mapping<String, V> build() {
        return new ImmutableDomainWildcardMapping(this.defaultValue, this.map);
    }
}
