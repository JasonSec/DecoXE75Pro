package com.alibaba.android.arouter.base;

import java.util.TreeMap;

public class UniqueKeyTreeMap<K, V> extends TreeMap<K, V> {
    private String tipText;

    public UniqueKeyTreeMap(String str) {
        this.tipText = str;
    }

    public V put(K k10, V v10) {
        if (!containsKey(k10)) {
            return super.put(k10, v10);
        }
        throw new RuntimeException(String.format(this.tipText, new Object[]{k10}));
    }
}
