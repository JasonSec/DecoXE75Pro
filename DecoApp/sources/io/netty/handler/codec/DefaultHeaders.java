package io.netty.handler.codec;

import com.tplink.tpresourceupdate.b;
import io.netty.handler.codec.Headers;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int HASH_CODE_SEED = -1028477387;
    /* access modifiers changed from: private */
    public final HeaderEntry<K, V>[] entries;
    private final byte hashMask;
    /* access modifiers changed from: private */
    public final HashingStrategy<K> hashingStrategy;
    protected final HeaderEntry<K, V> head;
    private final NameValidator<K> nameValidator;
    int size;
    private final ValueConverter<V> valueConverter;
    private final ValueValidator<V> valueValidator;

    protected static class HeaderEntry<K, V> implements Map.Entry<K, V> {
        protected HeaderEntry<K, V> after;
        protected HeaderEntry<K, V> before;
        protected final int hash;
        protected final K key;
        protected HeaderEntry<K, V> next;
        protected V value;

        HeaderEntry() {
            this.hash = -1;
            this.key = null;
            this.after = this;
            this.before = this;
        }

        protected HeaderEntry(int i10, K k10) {
            this.hash = i10;
            this.key = k10;
        }

        HeaderEntry(int i10, K k10, V v10, HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
            this.hash = i10;
            this.key = k10;
            this.value = v10;
            this.next = headerEntry;
            this.after = headerEntry2;
            this.before = headerEntry2.before;
            pointNeighborsToThis();
        }

        public final HeaderEntry<K, V> after() {
            return this.after;
        }

        public final HeaderEntry<K, V> before() {
            return this.before;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x003e A[ORIG_RETURN, RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 != 0) goto L_0x0006
                return r1
            L_0x0006:
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r0 = r3.getKey()
                if (r0 != 0) goto L_0x0015
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x003f
                goto L_0x0023
            L_0x0015:
                java.lang.Object r0 = r3.getKey()
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x003f
            L_0x0023:
                java.lang.Object r0 = r3.getValue()
                if (r0 != 0) goto L_0x0030
                java.lang.Object r4 = r4.getValue()
                if (r4 != 0) goto L_0x003f
                goto L_0x003e
            L_0x0030:
                java.lang.Object r0 = r3.getValue()
                java.lang.Object r4 = r4.getValue()
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x003f
            L_0x003e:
                r1 = 1
            L_0x003f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.DefaultHeaders.HeaderEntry.equals(java.lang.Object):boolean");
        }

        public final K getKey() {
            return this.key;
        }

        public final V getValue() {
            return this.value;
        }

        public int hashCode() {
            K k10 = this.key;
            int i10 = 0;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.value;
            if (v10 != null) {
                i10 = v10.hashCode();
            }
            return hashCode ^ i10;
        }

        /* access modifiers changed from: protected */
        public final void pointNeighborsToThis() {
            this.before.after = this;
            this.after.before = this;
        }

        /* access modifiers changed from: protected */
        public void remove() {
            HeaderEntry<K, V> headerEntry = this.before;
            headerEntry.after = this.after;
            this.after.before = headerEntry;
        }

        public final V setValue(V v10) {
            ObjectUtil.checkNotNull(v10, "value");
            V v11 = this.value;
            this.value = v10;
            return v11;
        }

        public final String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }
    }

    private final class HeaderIterator implements Iterator<Map.Entry<K, V>> {
        private HeaderEntry<K, V> current;

        private HeaderIterator() {
            this.current = DefaultHeaders.this.head;
        }

        public boolean hasNext() {
            return this.current.after != DefaultHeaders.this.head;
        }

        public Map.Entry<K, V> next() {
            HeaderEntry<K, V> headerEntry = this.current.after;
            this.current = headerEntry;
            if (headerEntry != DefaultHeaders.this.head) {
                return headerEntry;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    public interface NameValidator<K> {
        public static final NameValidator NOT_NULL = new NameValidator() {
            public void validateName(Object obj) {
                ObjectUtil.checkNotNull(obj, "name");
            }
        };

        void validateName(K k10);
    }

    private final class ValueIterator implements Iterator<V> {
        private final int hash;
        private final K name;
        private HeaderEntry<K, V> next;
        private HeaderEntry<K, V> previous;
        private HeaderEntry<K, V> removalPrevious;

        ValueIterator(K k10) {
            this.name = ObjectUtil.checkNotNull(k10, "name");
            int hashCode = DefaultHeaders.this.hashingStrategy.hashCode(k10);
            this.hash = hashCode;
            calculateNext(DefaultHeaders.this.entries[DefaultHeaders.this.index(hashCode)]);
        }

        private void calculateNext(HeaderEntry<K, V> headerEntry) {
            while (headerEntry != null) {
                if (headerEntry.hash != this.hash || !DefaultHeaders.this.hashingStrategy.equals(this.name, headerEntry.key)) {
                    headerEntry = headerEntry.next;
                } else {
                    this.next = headerEntry;
                    return;
                }
            }
            this.next = null;
        }

        public boolean hasNext() {
            return this.next != null;
        }

        public V next() {
            if (hasNext()) {
                HeaderEntry<K, V> headerEntry = this.previous;
                if (headerEntry != null) {
                    this.removalPrevious = headerEntry;
                }
                HeaderEntry<K, V> headerEntry2 = this.next;
                this.previous = headerEntry2;
                calculateNext(headerEntry2.next);
                return this.previous.value;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            HeaderEntry<K, V> headerEntry = this.previous;
            if (headerEntry != null) {
                this.removalPrevious = DefaultHeaders.this.remove0(headerEntry, this.removalPrevious);
                this.previous = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public interface ValueValidator<V> {
        public static final ValueValidator<?> NO_VALIDATION = new ValueValidator<Object>() {
            public void validate(Object obj) {
            }
        };

        void validate(V v10);
    }

    public DefaultHeaders(ValueConverter<V> valueConverter2) {
        this(HashingStrategy.JAVA_HASHER, valueConverter2);
    }

    public DefaultHeaders(ValueConverter<V> valueConverter2, NameValidator<K> nameValidator2) {
        this(HashingStrategy.JAVA_HASHER, valueConverter2, nameValidator2);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy2, ValueConverter<V> valueConverter2) {
        this(hashingStrategy2, valueConverter2, NameValidator.NOT_NULL);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy2, ValueConverter<V> valueConverter2, NameValidator<K> nameValidator2) {
        this(hashingStrategy2, valueConverter2, nameValidator2, 16);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy2, ValueConverter<V> valueConverter2, NameValidator<K> nameValidator2, int i10) {
        this(hashingStrategy2, valueConverter2, nameValidator2, i10, ValueValidator.NO_VALIDATION);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy2, ValueConverter<V> valueConverter2, NameValidator<K> nameValidator2, int i10, ValueValidator<V> valueValidator2) {
        this.valueConverter = (ValueConverter) ObjectUtil.checkNotNull(valueConverter2, "valueConverter");
        this.nameValidator = (NameValidator) ObjectUtil.checkNotNull(nameValidator2, "nameValidator");
        this.hashingStrategy = (HashingStrategy) ObjectUtil.checkNotNull(hashingStrategy2, "nameHashingStrategy");
        this.valueValidator = (ValueValidator) ObjectUtil.checkNotNull(valueValidator2, "valueValidator");
        HeaderEntry<K, V>[] headerEntryArr = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i10, 128)))];
        this.entries = headerEntryArr;
        this.hashMask = (byte) (headerEntryArr.length - 1);
        this.head = new HeaderEntry<>();
    }

    private void add0(int i10, int i11, K k10, V v10) {
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        headerEntryArr[i11] = newHeaderEntry(i10, k10, v10, headerEntryArr[i11]);
        this.size++;
    }

    private V fromBoolean(K k10, boolean z10) {
        try {
            return this.valueConverter.convertBoolean(z10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert boolean value for header '" + k10 + '\'', e10);
        }
    }

    private V fromByte(K k10, byte b10) {
        try {
            return this.valueConverter.convertByte(b10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert byte value for header '" + k10 + '\'', e10);
        }
    }

    private V fromChar(K k10, char c10) {
        try {
            return this.valueConverter.convertChar(c10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert char value for header '" + k10 + '\'', e10);
        }
    }

    private V fromDouble(K k10, double d10) {
        try {
            return this.valueConverter.convertDouble(d10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert double value for header '" + k10 + '\'', e10);
        }
    }

    private V fromFloat(K k10, float f10) {
        try {
            return this.valueConverter.convertFloat(f10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert float value for header '" + k10 + '\'', e10);
        }
    }

    private V fromInt(K k10, int i10) {
        try {
            return this.valueConverter.convertInt(i10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert int value for header '" + k10 + '\'', e10);
        }
    }

    private V fromLong(K k10, long j10) {
        try {
            return this.valueConverter.convertLong(j10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert long value for header '" + k10 + '\'', e10);
        }
    }

    private V fromObject(K k10, Object obj) {
        try {
            return this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value"));
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert object value for header '" + k10 + '\'', e10);
        }
    }

    private V fromShort(K k10, short s10) {
        try {
            return this.valueConverter.convertShort(s10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert short value for header '" + k10 + '\'', e10);
        }
    }

    private V fromTimeMillis(K k10, long j10) {
        try {
            return this.valueConverter.convertTimeMillis(j10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Failed to convert millsecond value for header '" + k10 + '\'', e10);
        }
    }

    /* access modifiers changed from: private */
    public int index(int i10) {
        return i10 & this.hashMask;
    }

    private V remove0(int i10, int i11, K k10) {
        HeaderEntry<K, V> headerEntry = this.entries[i11];
        V v10 = null;
        if (headerEntry == null) {
            return null;
        }
        while (true) {
            HeaderEntry<K, V> headerEntry2 = headerEntry.next;
            if (headerEntry2 == null) {
                break;
            } else if (headerEntry2.hash != i10 || !this.hashingStrategy.equals(k10, headerEntry2.key)) {
                headerEntry = headerEntry2;
            } else {
                v10 = headerEntry2.value;
                headerEntry.next = headerEntry2.next;
                headerEntry2.remove();
                this.size--;
            }
        }
        HeaderEntry<K, V> headerEntry3 = this.entries[i11];
        if (headerEntry3.hash == i10 && this.hashingStrategy.equals(k10, headerEntry3.key)) {
            if (v10 == null) {
                v10 = headerEntry3.value;
            }
            this.entries[i11] = headerEntry3.next;
            headerEntry3.remove();
            this.size--;
        }
        return v10;
    }

    private T thisT() {
        return this;
    }

    private boolean toBoolean(K k10, V v10) {
        try {
            return this.valueConverter.convertToBoolean(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to boolean for header '" + k10 + '\'');
        }
    }

    private byte toByte(K k10, V v10) {
        try {
            return this.valueConverter.convertToByte(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to byte for header '" + k10 + '\'');
        }
    }

    private char toChar(K k10, V v10) {
        try {
            return this.valueConverter.convertToChar(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to char for header '" + k10 + '\'');
        }
    }

    private double toDouble(K k10, V v10) {
        try {
            return this.valueConverter.convertToDouble(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to double for header '" + k10 + '\'');
        }
    }

    private float toFloat(K k10, V v10) {
        try {
            return this.valueConverter.convertToFloat(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to float for header '" + k10 + '\'');
        }
    }

    private int toInt(K k10, V v10) {
        try {
            return this.valueConverter.convertToInt(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to int for header '" + k10 + '\'');
        }
    }

    private long toLong(K k10, V v10) {
        try {
            return this.valueConverter.convertToLong(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to long for header '" + k10 + '\'');
        }
    }

    private short toShort(K k10, V v10) {
        try {
            return this.valueConverter.convertToShort(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to short for header '" + k10 + '\'');
        }
    }

    private long toTimeMillis(K k10, V v10) {
        try {
            return this.valueConverter.convertToTimeMillis(v10);
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Failed to convert header value to millsecond for header '" + k10 + '\'');
        }
    }

    public T add(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            addImpl(headers);
            return thisT();
        }
        throw new IllegalArgumentException("can't add to itself.");
    }

    public T add(K k10, Iterable<? extends V> iterable) {
        validateName(this.nameValidator, true, k10);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        for (Object next : iterable) {
            validateValue(this.valueValidator, k10, next);
            add0(hashCode, index, k10, next);
        }
        return thisT();
    }

    public T add(K k10, V v10) {
        validateName(this.nameValidator, true, k10);
        validateValue(this.valueValidator, k10, v10);
        ObjectUtil.checkNotNull(v10, "value");
        int hashCode = this.hashingStrategy.hashCode(k10);
        add0(hashCode, index(hashCode), k10, v10);
        return thisT();
    }

    public T add(K k10, V... vArr) {
        validateName(this.nameValidator, true, k10);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        for (V v10 : vArr) {
            validateValue(this.valueValidator, k10, v10);
            add0(hashCode, index, k10, v10);
        }
        return thisT();
    }

    public T addBoolean(K k10, boolean z10) {
        return add(k10, fromBoolean(k10, z10));
    }

    public T addByte(K k10, byte b10) {
        return add(k10, fromByte(k10, b10));
    }

    public T addChar(K k10, char c10) {
        return add(k10, fromChar(k10, c10));
    }

    public T addDouble(K k10, double d10) {
        return add(k10, fromDouble(k10, d10));
    }

    public T addFloat(K k10, float f10) {
        return add(k10, fromFloat(k10, f10));
    }

    /* access modifiers changed from: protected */
    public void addImpl(Headers<? extends K, ? extends V, ?> headers) {
        if (headers instanceof DefaultHeaders) {
            DefaultHeaders defaultHeaders = (DefaultHeaders) headers;
            HeaderEntry<K, V> headerEntry = defaultHeaders.head.after;
            if (defaultHeaders.hashingStrategy == this.hashingStrategy && defaultHeaders.nameValidator == this.nameValidator) {
                while (headerEntry != defaultHeaders.head) {
                    int i10 = headerEntry.hash;
                    add0(i10, index(i10), headerEntry.key, headerEntry.value);
                    headerEntry = headerEntry.after;
                }
                return;
            }
            while (headerEntry != defaultHeaders.head) {
                add(headerEntry.key, headerEntry.value);
                headerEntry = headerEntry.after;
            }
            return;
        }
        for (Map.Entry next : headers) {
            add(next.getKey(), next.getValue());
        }
    }

    public T addInt(K k10, int i10) {
        return add(k10, fromInt(k10, i10));
    }

    public T addLong(K k10, long j10) {
        return add(k10, fromLong(k10, j10));
    }

    public T addObject(K k10, Iterable<?> iterable) {
        for (Object addObject : iterable) {
            addObject(k10, (Object) addObject);
        }
        return thisT();
    }

    public T addObject(K k10, Object obj) {
        return add(k10, fromObject(k10, obj));
    }

    public T addObject(K k10, Object... objArr) {
        for (Object addObject : objArr) {
            addObject(k10, addObject);
        }
        return thisT();
    }

    public T addShort(K k10, short s10) {
        return add(k10, fromShort(k10, s10));
    }

    public T addTimeMillis(K k10, long j10) {
        return add(k10, fromTimeMillis(k10, j10));
    }

    public T clear() {
        Arrays.fill(this.entries, (Object) null);
        HeaderEntry<K, V> headerEntry = this.head;
        headerEntry.after = headerEntry;
        headerEntry.before = headerEntry;
        this.size = 0;
        return thisT();
    }

    public boolean contains(K k10) {
        return get(k10) != null;
    }

    public boolean contains(K k10, V v10) {
        return contains(k10, v10, HashingStrategy.JAVA_HASHER);
    }

    public final boolean contains(K k10, V v10, HashingStrategy<? super V> hashingStrategy2) {
        ObjectUtil.checkNotNull(k10, "name");
        int hashCode = this.hashingStrategy.hashCode(k10);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(hashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == hashCode && this.hashingStrategy.equals(k10, headerEntry.key) && hashingStrategy2.equals(v10, headerEntry.value)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsBoolean(K k10, boolean z10) {
        return contains(k10, fromBoolean(k10, z10));
    }

    public boolean containsByte(K k10, byte b10) {
        return contains(k10, fromByte(k10, b10));
    }

    public boolean containsChar(K k10, char c10) {
        return contains(k10, fromChar(k10, c10));
    }

    public boolean containsDouble(K k10, double d10) {
        return contains(k10, fromDouble(k10, d10));
    }

    public boolean containsFloat(K k10, float f10) {
        return contains(k10, fromFloat(k10, f10));
    }

    public boolean containsInt(K k10, int i10) {
        return contains(k10, fromInt(k10, i10));
    }

    public boolean containsLong(K k10, long j10) {
        return contains(k10, fromLong(k10, j10));
    }

    public boolean containsObject(K k10, Object obj) {
        return contains(k10, fromObject(k10, obj));
    }

    public boolean containsShort(K k10, short s10) {
        return contains(k10, fromShort(k10, s10));
    }

    public boolean containsTimeMillis(K k10, long j10) {
        return contains(k10, fromTimeMillis(k10, j10));
    }

    public DefaultHeaders<K, V, T> copy() {
        DefaultHeaders<K, V, T> defaultHeaders = new DefaultHeaders<>(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
        defaultHeaders.addImpl(this);
        return defaultHeaders;
    }

    public final boolean equals(Headers<K, V, ?> headers, HashingStrategy<V> hashingStrategy2) {
        if (headers.size() != size()) {
            return false;
        }
        if (this == headers) {
            return true;
        }
        for (Object next : names()) {
            List<V> all = headers.getAll(next);
            List all2 = getAll(next);
            if (all.size() != all2.size()) {
                return false;
            }
            int i10 = 0;
            while (true) {
                if (i10 < all.size()) {
                    if (!hashingStrategy2.equals(all.get(i10), all2.get(i10))) {
                        return false;
                    }
                    i10++;
                }
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Headers)) {
            return false;
        }
        return equals((Headers) obj, HashingStrategy.JAVA_HASHER);
    }

    public V get(K k10) {
        ObjectUtil.checkNotNull(k10, "name");
        int hashCode = this.hashingStrategy.hashCode(k10);
        V v10 = null;
        for (HeaderEntry<K, V> headerEntry = this.entries[index(hashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == hashCode && this.hashingStrategy.equals(k10, headerEntry.key)) {
                v10 = headerEntry.value;
            }
        }
        return v10;
    }

    public V get(K k10, V v10) {
        V v11 = get(k10);
        return v11 == null ? v10 : v11;
    }

    public List<V> getAll(K k10) {
        ObjectUtil.checkNotNull(k10, "name");
        LinkedList linkedList = new LinkedList();
        int hashCode = this.hashingStrategy.hashCode(k10);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(hashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == hashCode && this.hashingStrategy.equals(k10, headerEntry.key)) {
                linkedList.addFirst(headerEntry.getValue());
            }
        }
        return linkedList;
    }

    public List<V> getAllAndRemove(K k10) {
        List<V> all = getAll(k10);
        remove(k10);
        return all;
    }

    public V getAndRemove(K k10) {
        int hashCode = this.hashingStrategy.hashCode(k10);
        return remove0(hashCode, index(hashCode), ObjectUtil.checkNotNull(k10, "name"));
    }

    public V getAndRemove(K k10, V v10) {
        V andRemove = getAndRemove(k10);
        return andRemove == null ? v10 : andRemove;
    }

    public Boolean getBoolean(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Boolean.valueOf(toBoolean(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public boolean getBoolean(K k10, boolean z10) {
        Boolean bool = getBoolean(k10);
        return bool != null ? bool.booleanValue() : z10;
    }

    public Boolean getBooleanAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Boolean.valueOf(toBoolean(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public boolean getBooleanAndRemove(K k10, boolean z10) {
        Boolean booleanAndRemove = getBooleanAndRemove(k10);
        return booleanAndRemove != null ? booleanAndRemove.booleanValue() : z10;
    }

    public byte getByte(K k10, byte b10) {
        Byte b11 = getByte(k10);
        return b11 != null ? b11.byteValue() : b10;
    }

    public Byte getByte(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Byte.valueOf(toByte(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public byte getByteAndRemove(K k10, byte b10) {
        Byte byteAndRemove = getByteAndRemove(k10);
        return byteAndRemove != null ? byteAndRemove.byteValue() : b10;
    }

    public Byte getByteAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Byte.valueOf(toByte(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public char getChar(K k10, char c10) {
        Character ch2 = getChar(k10);
        return ch2 != null ? ch2.charValue() : c10;
    }

    public Character getChar(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Character.valueOf(toChar(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public char getCharAndRemove(K k10, char c10) {
        Character charAndRemove = getCharAndRemove(k10);
        return charAndRemove != null ? charAndRemove.charValue() : c10;
    }

    public Character getCharAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Character.valueOf(toChar(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public double getDouble(K k10, double d10) {
        Double d11 = getDouble(k10);
        return d11 != null ? d11.doubleValue() : d10;
    }

    public Double getDouble(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Double.valueOf(toDouble(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public double getDoubleAndRemove(K k10, double d10) {
        Double doubleAndRemove = getDoubleAndRemove(k10);
        return doubleAndRemove != null ? doubleAndRemove.doubleValue() : d10;
    }

    public Double getDoubleAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Double.valueOf(toDouble(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public float getFloat(K k10, float f10) {
        Float f11 = getFloat(k10);
        return f11 != null ? f11.floatValue() : f10;
    }

    public Float getFloat(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Float.valueOf(toFloat(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public float getFloatAndRemove(K k10, float f10) {
        Float floatAndRemove = getFloatAndRemove(k10);
        return floatAndRemove != null ? floatAndRemove.floatValue() : f10;
    }

    public Float getFloatAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Float.valueOf(toFloat(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public int getInt(K k10, int i10) {
        Integer num = getInt(k10);
        return num != null ? num.intValue() : i10;
    }

    public Integer getInt(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Integer.valueOf(toInt(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public int getIntAndRemove(K k10, int i10) {
        Integer intAndRemove = getIntAndRemove(k10);
        return intAndRemove != null ? intAndRemove.intValue() : i10;
    }

    public Integer getIntAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Integer.valueOf(toInt(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public long getLong(K k10, long j10) {
        Long l10 = getLong(k10);
        return l10 != null ? l10.longValue() : j10;
    }

    public Long getLong(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Long.valueOf(toLong(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public long getLongAndRemove(K k10, long j10) {
        Long longAndRemove = getLongAndRemove(k10);
        return longAndRemove != null ? longAndRemove.longValue() : j10;
    }

    public Long getLongAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Long.valueOf(toLong(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public Short getShort(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Short.valueOf(toShort(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public short getShort(K k10, short s10) {
        Short sh2 = getShort(k10);
        return sh2 != null ? sh2.shortValue() : s10;
    }

    public Short getShortAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Short.valueOf(toShort(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public short getShortAndRemove(K k10, short s10) {
        Short shortAndRemove = getShortAndRemove(k10);
        return shortAndRemove != null ? shortAndRemove.shortValue() : s10;
    }

    public long getTimeMillis(K k10, long j10) {
        Long timeMillis = getTimeMillis(k10);
        return timeMillis != null ? timeMillis.longValue() : j10;
    }

    public Long getTimeMillis(K k10) {
        Object obj = get(k10);
        if (obj == null) {
            return null;
        }
        try {
            return Long.valueOf(toTimeMillis(k10, obj));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public long getTimeMillisAndRemove(K k10, long j10) {
        Long timeMillisAndRemove = getTimeMillisAndRemove(k10);
        return timeMillisAndRemove != null ? timeMillisAndRemove.longValue() : j10;
    }

    public Long getTimeMillisAndRemove(K k10) {
        Object andRemove = getAndRemove(k10);
        if (andRemove == null) {
            return null;
        }
        try {
            return Long.valueOf(toTimeMillis(k10, andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public int hashCode() {
        return hashCode(HashingStrategy.JAVA_HASHER);
    }

    public final int hashCode(HashingStrategy<V> hashingStrategy2) {
        int i10 = HASH_CODE_SEED;
        for (Object next : names()) {
            i10 = (i10 * 31) + this.hashingStrategy.hashCode(next);
            List all = getAll(next);
            for (int i11 = 0; i11 < all.size(); i11++) {
                i10 = (i10 * 31) + hashingStrategy2.hashCode(all.get(i11));
            }
        }
        return i10;
    }

    public boolean isEmpty() {
        HeaderEntry<K, V> headerEntry = this.head;
        return headerEntry == headerEntry.after;
    }

    public Iterator<Map.Entry<K, V>> iterator() {
        return new HeaderIterator();
    }

    /* access modifiers changed from: protected */
    public NameValidator<K> nameValidator() {
        return this.nameValidator;
    }

    public Set<K> names() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        HeaderEntry<K, V> headerEntry = this.head;
        while (true) {
            headerEntry = headerEntry.after;
            if (headerEntry == this.head) {
                return linkedHashSet;
            }
            linkedHashSet.add(headerEntry.getKey());
        }
    }

    /* access modifiers changed from: protected */
    public HeaderEntry<K, V> newHeaderEntry(int i10, K k10, V v10, HeaderEntry<K, V> headerEntry) {
        return new HeaderEntry(i10, k10, v10, headerEntry, this.head);
    }

    public boolean remove(K k10) {
        return getAndRemove(k10) != null;
    }

    /* access modifiers changed from: package-private */
    public HeaderEntry<K, V> remove0(HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
        int index = index(headerEntry.hash);
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        HeaderEntry<K, V> headerEntry3 = headerEntryArr[index];
        if (headerEntry3 == headerEntry) {
            headerEntry2 = headerEntry.next;
            headerEntryArr[index] = headerEntry2;
        } else if (headerEntry2 == null) {
            HeaderEntry<K, V> headerEntry4 = headerEntry3.next;
            while (headerEntry4 != null && headerEntry4 != headerEntry) {
                headerEntry3 = headerEntry4;
                headerEntry4 = headerEntry4.next;
            }
            headerEntry3.next = headerEntry.next;
            headerEntry2 = headerEntry3;
        } else {
            headerEntry2.next = headerEntry.next;
        }
        headerEntry.remove();
        this.size--;
        return headerEntry2;
    }

    public T set(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            clear();
            addImpl(headers);
        }
        return thisT();
    }

    public T set(K k10, Iterable<? extends V> iterable) {
        Object next;
        validateName(this.nameValidator, false, k10);
        ObjectUtil.checkNotNull(iterable, b.f79973j);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        remove0(hashCode, index, k10);
        Iterator<? extends V> it2 = iterable.iterator();
        while (it2.hasNext() && (next = it2.next()) != null) {
            validateValue(this.valueValidator, k10, next);
            add0(hashCode, index, k10, next);
        }
        return thisT();
    }

    public T set(K k10, V v10) {
        validateName(this.nameValidator, false, k10);
        validateValue(this.valueValidator, k10, v10);
        ObjectUtil.checkNotNull(v10, "value");
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        remove0(hashCode, index, k10);
        add0(hashCode, index, k10, v10);
        return thisT();
    }

    public T set(K k10, V... vArr) {
        validateName(this.nameValidator, false, k10);
        ObjectUtil.checkNotNull(vArr, b.f79973j);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        remove0(hashCode, index, k10);
        for (V v10 : vArr) {
            if (v10 == null) {
                break;
            }
            validateValue(this.valueValidator, k10, v10);
            add0(hashCode, index, k10, v10);
        }
        return thisT();
    }

    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            for (Object remove : headers.names()) {
                remove(remove);
            }
            addImpl(headers);
        }
        return thisT();
    }

    public T setBoolean(K k10, boolean z10) {
        return set(k10, fromBoolean(k10, z10));
    }

    public T setByte(K k10, byte b10) {
        return set(k10, fromByte(k10, b10));
    }

    public T setChar(K k10, char c10) {
        return set(k10, fromChar(k10, c10));
    }

    public T setDouble(K k10, double d10) {
        return set(k10, fromDouble(k10, d10));
    }

    public T setFloat(K k10, float f10) {
        return set(k10, fromFloat(k10, f10));
    }

    public T setInt(K k10, int i10) {
        return set(k10, fromInt(k10, i10));
    }

    public T setLong(K k10, long j10) {
        return set(k10, fromLong(k10, j10));
    }

    public T setObject(K k10, Iterable<?> iterable) {
        Object next;
        validateName(this.nameValidator, false, k10);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        remove0(hashCode, index, k10);
        Iterator<?> it2 = iterable.iterator();
        while (it2.hasNext() && (next = it2.next()) != null) {
            Object fromObject = fromObject(k10, next);
            validateValue(this.valueValidator, k10, fromObject);
            add0(hashCode, index, k10, fromObject);
        }
        return thisT();
    }

    public T setObject(K k10, Object obj) {
        return set(k10, ObjectUtil.checkNotNull(fromObject(k10, obj), "convertedValue"));
    }

    public T setObject(K k10, Object... objArr) {
        validateName(this.nameValidator, false, k10);
        int hashCode = this.hashingStrategy.hashCode(k10);
        int index = index(hashCode);
        remove0(hashCode, index, k10);
        for (Object obj : objArr) {
            if (obj == null) {
                break;
            }
            Object fromObject = fromObject(k10, obj);
            validateValue(this.valueValidator, k10, fromObject);
            add0(hashCode, index, k10, fromObject);
        }
        return thisT();
    }

    public T setShort(K k10, short s10) {
        return set(k10, fromShort(k10, s10));
    }

    public T setTimeMillis(K k10, long j10) {
        return set(k10, fromTimeMillis(k10, j10));
    }

    public int size() {
        return this.size;
    }

    public String toString() {
        return HeadersUtils.toString(getClass(), iterator(), size());
    }

    /* access modifiers changed from: protected */
    public void validateName(NameValidator<K> nameValidator2, boolean z10, K k10) {
        nameValidator2.validateName(k10);
    }

    /* access modifiers changed from: protected */
    public void validateValue(ValueValidator<V> valueValidator2, K k10, V v10) {
        try {
            valueValidator2.validate(v10);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Validation failed for header '" + k10 + "'", e10);
        }
    }

    /* access modifiers changed from: protected */
    public ValueConverter<V> valueConverter() {
        return this.valueConverter;
    }

    public Iterator<V> valueIterator(K k10) {
        return new ValueIterator(k10);
    }

    /* access modifiers changed from: protected */
    public ValueValidator<V> valueValidator() {
        return this.valueValidator;
    }
}
