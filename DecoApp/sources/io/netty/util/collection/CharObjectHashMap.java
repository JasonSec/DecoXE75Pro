package io.netty.util.collection;

import io.netty.util.collection.CharObjectMap;
import io.netty.util.internal.MathUtil;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class CharObjectHashMap<V> implements CharObjectMap<V> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int DEFAULT_CAPACITY = 8;
    public static final float DEFAULT_LOAD_FACTOR = 0.5f;
    private static final Object NULL_VALUE = new Object();
    private final Iterable<CharObjectMap.PrimitiveEntry<V>> entries;
    /* access modifiers changed from: private */
    public final Set<Map.Entry<Character, V>> entrySet;
    private final Set<Character> keySet;
    /* access modifiers changed from: private */
    public char[] keys;
    private final float loadFactor;
    private int mask;
    private int maxSize;
    /* access modifiers changed from: private */
    public int size;
    /* access modifiers changed from: private */
    public V[] values;

    private final class EntrySet extends AbstractSet<Map.Entry<Character, V>> {
        private EntrySet() {
        }

        public Iterator<Map.Entry<Character, V>> iterator() {
            return new MapIterator();
        }

        public int size() {
            return CharObjectHashMap.this.size();
        }
    }

    private final class KeySet extends AbstractSet<Character> {
        private KeySet() {
        }

        public void clear() {
            CharObjectHashMap.this.clear();
        }

        public boolean contains(Object obj) {
            return CharObjectHashMap.this.containsKey(obj);
        }

        public Iterator<Character> iterator() {
            return new Iterator<Character>() {
                private final Iterator<Map.Entry<Character, V>> iter;

                {
                    this.iter = CharObjectHashMap.this.entrySet.iterator();
                }

                public boolean hasNext() {
                    return this.iter.hasNext();
                }

                public Character next() {
                    return (Character) this.iter.next().getKey();
                }

                public void remove() {
                    this.iter.remove();
                }
            };
        }

        public boolean remove(Object obj) {
            return CharObjectHashMap.this.remove(obj) != null;
        }

        public boolean retainAll(Collection<?> collection) {
            Iterator it2 = CharObjectHashMap.this.entries().iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                if (!collection.contains(Character.valueOf(((CharObjectMap.PrimitiveEntry) it2.next()).key()))) {
                    it2.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        public int size() {
            return CharObjectHashMap.this.size();
        }
    }

    final class MapEntry implements Map.Entry<Character, V> {
        private final int entryIndex;

        MapEntry(int i10) {
            this.entryIndex = i10;
        }

        private void verifyExists() {
            if (CharObjectHashMap.this.values[this.entryIndex] == null) {
                throw new IllegalStateException("The map entry has been removed");
            }
        }

        public Character getKey() {
            verifyExists();
            return Character.valueOf(CharObjectHashMap.this.keys[this.entryIndex]);
        }

        public V getValue() {
            verifyExists();
            return CharObjectHashMap.toExternal(CharObjectHashMap.this.values[this.entryIndex]);
        }

        public V setValue(V v10) {
            verifyExists();
            V access$900 = CharObjectHashMap.toExternal(CharObjectHashMap.this.values[this.entryIndex]);
            CharObjectHashMap.this.values[this.entryIndex] = CharObjectHashMap.toInternal(v10);
            return access$900;
        }
    }

    private final class MapIterator implements Iterator<Map.Entry<Character, V>> {
        private final CharObjectHashMap<V>.PrimitiveIterator iter;

        private MapIterator() {
            this.iter = new PrimitiveIterator();
        }

        public boolean hasNext() {
            return this.iter.hasNext();
        }

        public Map.Entry<Character, V> next() {
            if (hasNext()) {
                this.iter.next();
                return new MapEntry(this.iter.entryIndex);
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            this.iter.remove();
        }
    }

    private final class PrimitiveIterator implements Iterator<CharObjectMap.PrimitiveEntry<V>>, CharObjectMap.PrimitiveEntry<V> {
        /* access modifiers changed from: private */
        public int entryIndex;
        private int nextIndex;
        private int prevIndex;

        private PrimitiveIterator() {
            this.prevIndex = -1;
            this.nextIndex = -1;
            this.entryIndex = -1;
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void scanNext() {
            /*
                r2 = this;
            L_0x0000:
                int r0 = r2.nextIndex
                int r0 = r0 + 1
                r2.nextIndex = r0
                io.netty.util.collection.CharObjectHashMap r1 = io.netty.util.collection.CharObjectHashMap.this
                java.lang.Object[] r1 = r1.values
                int r1 = r1.length
                if (r0 == r1) goto L_0x001c
                io.netty.util.collection.CharObjectHashMap r0 = io.netty.util.collection.CharObjectHashMap.this
                java.lang.Object[] r0 = r0.values
                int r1 = r2.nextIndex
                r0 = r0[r1]
                if (r0 != 0) goto L_0x001c
                goto L_0x0000
            L_0x001c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.util.collection.CharObjectHashMap.PrimitiveIterator.scanNext():void");
        }

        public boolean hasNext() {
            if (this.nextIndex == -1) {
                scanNext();
            }
            return this.nextIndex != CharObjectHashMap.this.values.length;
        }

        public char key() {
            return CharObjectHashMap.this.keys[this.entryIndex];
        }

        public CharObjectMap.PrimitiveEntry<V> next() {
            if (hasNext()) {
                this.prevIndex = this.nextIndex;
                scanNext();
                this.entryIndex = this.prevIndex;
                return this;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            int i10 = this.prevIndex;
            if (i10 != -1) {
                if (CharObjectHashMap.this.removeAt(i10)) {
                    this.nextIndex = this.prevIndex;
                }
                this.prevIndex = -1;
                return;
            }
            throw new IllegalStateException("next must be called before each remove.");
        }

        public void setValue(V v10) {
            CharObjectHashMap.this.values[this.entryIndex] = CharObjectHashMap.toInternal(v10);
        }

        public V value() {
            return CharObjectHashMap.toExternal(CharObjectHashMap.this.values[this.entryIndex]);
        }
    }

    public CharObjectHashMap() {
        this(8, 0.5f);
    }

    public CharObjectHashMap(int i10) {
        this(i10, 0.5f);
    }

    public CharObjectHashMap(int i10, float f10) {
        this.keySet = new KeySet();
        this.entrySet = new EntrySet();
        this.entries = new Iterable<CharObjectMap.PrimitiveEntry<V>>() {
            public Iterator<CharObjectMap.PrimitiveEntry<V>> iterator() {
                return new PrimitiveIterator();
            }
        };
        if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and <= 1");
        }
        this.loadFactor = f10;
        int safeFindNextPositivePowerOfTwo = MathUtil.safeFindNextPositivePowerOfTwo(i10);
        this.mask = safeFindNextPositivePowerOfTwo - 1;
        this.keys = new char[safeFindNextPositivePowerOfTwo];
        this.values = new Object[safeFindNextPositivePowerOfTwo];
        this.maxSize = calcMaxSize(safeFindNextPositivePowerOfTwo);
    }

    private int calcMaxSize(int i10) {
        return Math.min(i10 - 1, (int) (((float) i10) * this.loadFactor));
    }

    private void growSize() {
        int i10 = this.size + 1;
        this.size = i10;
        if (i10 > this.maxSize) {
            char[] cArr = this.keys;
            if (cArr.length != Integer.MAX_VALUE) {
                rehash(cArr.length << 1);
                return;
            }
            throw new IllegalStateException("Max capacity reached at size=" + this.size);
        }
    }

    private static int hashCode(char c10) {
        return c10;
    }

    private int hashIndex(char c10) {
        return hashCode(c10) & this.mask;
    }

    private int indexOf(char c10) {
        int hashIndex = hashIndex(c10);
        int i10 = hashIndex;
        while (this.values[i10] != null) {
            if (c10 == this.keys[i10]) {
                return i10;
            }
            i10 = probeNext(i10);
            if (i10 == hashIndex) {
                return -1;
            }
        }
        return -1;
    }

    private char objectToKey(Object obj) {
        return ((Character) obj).charValue();
    }

    private int probeNext(int i10) {
        return (i10 + 1) & this.mask;
    }

    private void rehash(int i10) {
        V[] vArr;
        char[] cArr = this.keys;
        V[] vArr2 = this.values;
        this.keys = new char[i10];
        this.values = new Object[i10];
        this.maxSize = calcMaxSize(i10);
        this.mask = i10 - 1;
        for (int i11 = 0; i11 < vArr2.length; i11++) {
            V v10 = vArr2[i11];
            if (v10 != null) {
                char c10 = cArr[i11];
                int hashIndex = hashIndex(c10);
                while (true) {
                    vArr = this.values;
                    if (vArr[hashIndex] == null) {
                        break;
                    }
                    hashIndex = probeNext(hashIndex);
                }
                this.keys[hashIndex] = c10;
                vArr[hashIndex] = v10;
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean removeAt(int i10) {
        this.size--;
        this.keys[i10] = 0;
        this.values[i10] = null;
        int probeNext = probeNext(i10);
        V v10 = this.values[probeNext];
        int i11 = i10;
        while (v10 != null) {
            char c10 = this.keys[probeNext];
            int hashIndex = hashIndex(c10);
            if ((probeNext < hashIndex && (hashIndex <= i11 || i11 <= probeNext)) || (hashIndex <= i11 && i11 <= probeNext)) {
                char[] cArr = this.keys;
                cArr[i11] = c10;
                V[] vArr = this.values;
                vArr[i11] = v10;
                cArr[probeNext] = 0;
                vArr[probeNext] = null;
                i11 = probeNext;
            }
            V[] vArr2 = this.values;
            probeNext = probeNext(probeNext);
            v10 = vArr2[probeNext];
        }
        return i11 != i10;
    }

    /* access modifiers changed from: private */
    public static <T> T toExternal(T t10) {
        if (t10 == NULL_VALUE) {
            return null;
        }
        return t10;
    }

    /* access modifiers changed from: private */
    public static <T> T toInternal(T t10) {
        return t10 == null ? NULL_VALUE : t10;
    }

    public void clear() {
        Arrays.fill(this.keys, 0);
        Arrays.fill(this.values, (Object) null);
        this.size = 0;
    }

    public boolean containsKey(char c10) {
        return indexOf(c10) >= 0;
    }

    public boolean containsKey(Object obj) {
        return containsKey(objectToKey(obj));
    }

    public boolean containsValue(Object obj) {
        Object internal = toInternal(obj);
        for (V v10 : this.values) {
            if (v10 != null && v10.equals(internal)) {
                return true;
            }
        }
        return false;
    }

    public Iterable<CharObjectMap.PrimitiveEntry<V>> entries() {
        return this.entries;
    }

    public Set<Map.Entry<Character, V>> entrySet() {
        return this.entrySet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CharObjectMap)) {
            return false;
        }
        CharObjectMap charObjectMap = (CharObjectMap) obj;
        if (this.size != charObjectMap.size()) {
            return false;
        }
        int i10 = 0;
        while (true) {
            V[] vArr = this.values;
            if (i10 >= vArr.length) {
                return true;
            }
            V v10 = vArr[i10];
            if (v10 != null) {
                Object obj2 = charObjectMap.get(this.keys[i10]);
                if (v10 == NULL_VALUE) {
                    if (obj2 != null) {
                        return false;
                    }
                } else if (!v10.equals(obj2)) {
                    return false;
                }
            }
            i10++;
        }
    }

    public V get(char c10) {
        int indexOf = indexOf(c10);
        if (indexOf == -1) {
            return null;
        }
        return toExternal(this.values[indexOf]);
    }

    public V get(Object obj) {
        return get(objectToKey(obj));
    }

    public int hashCode() {
        int i10 = this.size;
        for (char hashCode : this.keys) {
            i10 ^= hashCode(hashCode);
        }
        return i10;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public Set<Character> keySet() {
        return this.keySet;
    }

    /* access modifiers changed from: protected */
    public String keyToString(char c10) {
        return Character.toString(c10);
    }

    public V put(char c10, V v10) {
        int hashIndex = hashIndex(c10);
        int i10 = hashIndex;
        do {
            V[] vArr = this.values;
            V v11 = vArr[i10];
            if (v11 == null) {
                this.keys[i10] = c10;
                vArr[i10] = toInternal(v10);
                growSize();
                return null;
            } else if (this.keys[i10] == c10) {
                vArr[i10] = toInternal(v10);
                return toExternal(v11);
            } else {
                i10 = probeNext(i10);
            }
        } while (i10 != hashIndex);
        throw new IllegalStateException("Unable to insert");
    }

    public V put(Character ch2, V v10) {
        return put(objectToKey(ch2), v10);
    }

    public void putAll(Map<? extends Character, ? extends V> map) {
        if (map instanceof CharObjectHashMap) {
            CharObjectHashMap charObjectHashMap = (CharObjectHashMap) map;
            int i10 = 0;
            while (true) {
                V[] vArr = charObjectHashMap.values;
                if (i10 < vArr.length) {
                    V v10 = vArr[i10];
                    if (v10 != null) {
                        put(charObjectHashMap.keys[i10], v10);
                    }
                    i10++;
                } else {
                    return;
                }
            }
        } else {
            for (Map.Entry next : map.entrySet()) {
                put((Character) next.getKey(), next.getValue());
            }
        }
    }

    public V remove(char c10) {
        int indexOf = indexOf(c10);
        if (indexOf == -1) {
            return null;
        }
        V v10 = this.values[indexOf];
        removeAt(indexOf);
        return toExternal(v10);
    }

    public V remove(Object obj) {
        return remove(objectToKey(obj));
    }

    public int size() {
        return this.size;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 4);
        sb2.append('{');
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            V[] vArr = this.values;
            if (i10 < vArr.length) {
                V v10 = vArr[i10];
                if (v10 != null) {
                    if (!z10) {
                        sb2.append(", ");
                    }
                    sb2.append(keyToString(this.keys[i10]));
                    sb2.append('=');
                    sb2.append(v10 == this ? "(this Map)" : toExternal(v10));
                    z10 = false;
                }
                i10++;
            } else {
                sb2.append('}');
                return sb2.toString();
            }
        }
    }

    public Collection<V> values() {
        return new AbstractCollection<V>() {
            public Iterator<V> iterator() {
                return new Iterator<V>() {
                    final CharObjectHashMap<V>.PrimitiveIterator iter;

                    {
                        this.iter = new PrimitiveIterator();
                    }

                    public boolean hasNext() {
                        return this.iter.hasNext();
                    }

                    public V next() {
                        return this.iter.next().value();
                    }

                    public void remove() {
                        this.iter.remove();
                    }
                };
            }

            public int size() {
                return CharObjectHashMap.this.size;
            }
        };
    }
}
