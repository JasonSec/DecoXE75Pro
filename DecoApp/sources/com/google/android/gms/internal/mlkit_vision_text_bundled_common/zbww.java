package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

class zbww extends AbstractMap {
    private final int zba;
    /* access modifiers changed from: private */
    public List zbb = Collections.emptyList();
    /* access modifiers changed from: private */
    public Map zbc = Collections.emptyMap();
    private boolean zbd;
    private volatile zbwu zbe;
    private Map zbf = Collections.emptyMap();

    /* synthetic */ zbww(int i10, zbwv zbwv) {
        this.zba = i10;
    }

    private final int zbk(Comparable comparable) {
        int size = this.zbb.size() - 1;
        int i10 = 0;
        if (size >= 0) {
            int compareTo = comparable.compareTo(((zbwq) this.zbb.get(size)).zba());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = comparable.compareTo(((zbwq) this.zbb.get(i11)).zba());
            if (compareTo2 < 0) {
                size = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    /* access modifiers changed from: private */
    public final Object zbl(int i10) {
        zbn();
        Object value = ((zbwq) this.zbb.remove(i10)).getValue();
        if (!this.zbc.isEmpty()) {
            Iterator it2 = zbm().entrySet().iterator();
            List list = this.zbb;
            Map.Entry entry = (Map.Entry) it2.next();
            list.add(new zbwq(this, (Comparable) entry.getKey(), entry.getValue()));
            it2.remove();
        }
        return value;
    }

    private final SortedMap zbm() {
        zbn();
        if (this.zbc.isEmpty() && !(this.zbc instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zbc = treeMap;
            this.zbf = treeMap.descendingMap();
        }
        return (SortedMap) this.zbc;
    }

    /* access modifiers changed from: private */
    public final void zbn() {
        if (this.zbd) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        zbn();
        if (!this.zbb.isEmpty()) {
            this.zbb.clear();
        }
        if (!this.zbc.isEmpty()) {
            this.zbc.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zbk(comparable) >= 0 || this.zbc.containsKey(comparable);
    }

    public final Set entrySet() {
        if (this.zbe == null) {
            this.zbe = new zbwu(this, (zbwt) null);
        }
        return this.zbe;
    }

    public final boolean equals(Object obj) {
        Object entrySet;
        Object entrySet2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbww)) {
            return super.equals(obj);
        }
        zbww zbww = (zbww) obj;
        int size = size();
        if (size != zbww.size()) {
            return false;
        }
        int zbb2 = zbb();
        if (zbb2 == zbww.zbb()) {
            for (int i10 = 0; i10 < zbb2; i10++) {
                if (!zbg(i10).equals(zbww.zbg(i10))) {
                    return false;
                }
            }
            if (zbb2 == size) {
                return true;
            }
            entrySet = this.zbc;
            entrySet2 = zbww.zbc;
        } else {
            entrySet = entrySet();
            entrySet2 = zbww.entrySet();
        }
        return entrySet.equals(entrySet2);
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int zbk = zbk(comparable);
        return zbk >= 0 ? ((zbwq) this.zbb.get(zbk)).getValue() : this.zbc.get(comparable);
    }

    public final int hashCode() {
        int zbb2 = zbb();
        int i10 = 0;
        for (int i11 = 0; i11 < zbb2; i11++) {
            i10 += ((zbwq) this.zbb.get(i11)).hashCode();
        }
        return this.zbc.size() > 0 ? i10 + this.zbc.hashCode() : i10;
    }

    public final Object remove(Object obj) {
        zbn();
        Comparable comparable = (Comparable) obj;
        int zbk = zbk(comparable);
        if (zbk >= 0) {
            return zbl(zbk);
        }
        if (this.zbc.isEmpty()) {
            return null;
        }
        return this.zbc.remove(comparable);
    }

    public final int size() {
        return this.zbb.size() + this.zbc.size();
    }

    public void zba() {
        if (!this.zbd) {
            this.zbc = this.zbc.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zbc);
            this.zbf = this.zbf.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zbf);
            this.zbd = true;
        }
    }

    public final int zbb() {
        return this.zbb.size();
    }

    public final Iterable zbc() {
        return this.zbc.isEmpty() ? zbwp.zba() : this.zbc.entrySet();
    }

    /* renamed from: zbe */
    public final Object put(Comparable comparable, Object obj) {
        zbn();
        int zbk = zbk(comparable);
        if (zbk >= 0) {
            return ((zbwq) this.zbb.get(zbk)).setValue(obj);
        }
        zbn();
        if (this.zbb.isEmpty() && !(this.zbb instanceof ArrayList)) {
            this.zbb = new ArrayList(this.zba);
        }
        int i10 = -(zbk + 1);
        if (i10 >= this.zba) {
            return zbm().put(comparable, obj);
        }
        int size = this.zbb.size();
        int i11 = this.zba;
        if (size == i11) {
            zbwq zbwq = (zbwq) this.zbb.remove(i11 - 1);
            zbm().put(zbwq.zba(), zbwq.getValue());
        }
        this.zbb.add(i10, new zbwq(this, comparable, obj));
        return null;
    }

    public final Map.Entry zbg(int i10) {
        return (Map.Entry) this.zbb.get(i10);
    }

    public final boolean zbj() {
        return this.zbd;
    }
}
