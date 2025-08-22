package io.netty.handler.codec;

import io.netty.handler.codec.Headers;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmptyHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    private T thisT() {
        return this;
    }

    public T add(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public T add(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public T add(K k10, V v10) {
        throw new UnsupportedOperationException("read only");
    }

    public T add(K k10, V... vArr) {
        throw new UnsupportedOperationException("read only");
    }

    public T addBoolean(K k10, boolean z10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addByte(K k10, byte b10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addChar(K k10, char c10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addDouble(K k10, double d10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addFloat(K k10, float f10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addInt(K k10, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addLong(K k10, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addObject(K k10, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public T addObject(K k10, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public T addObject(K k10, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    public T addShort(K k10, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public T addTimeMillis(K k10, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public T clear() {
        return thisT();
    }

    public boolean contains(K k10) {
        return false;
    }

    public boolean contains(K k10, V v10) {
        return false;
    }

    public boolean containsBoolean(K k10, boolean z10) {
        return false;
    }

    public boolean containsByte(K k10, byte b10) {
        return false;
    }

    public boolean containsChar(K k10, char c10) {
        return false;
    }

    public boolean containsDouble(K k10, double d10) {
        return false;
    }

    public boolean containsFloat(K k10, float f10) {
        return false;
    }

    public boolean containsInt(K k10, int i10) {
        return false;
    }

    public boolean containsLong(K k10, long j10) {
        return false;
    }

    public boolean containsObject(K k10, Object obj) {
        return false;
    }

    public boolean containsShort(K k10, short s10) {
        return false;
    }

    public boolean containsTimeMillis(K k10, long j10) {
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Headers)) {
            return false;
        }
        return isEmpty() && ((Headers) obj).isEmpty();
    }

    public V get(K k10) {
        return null;
    }

    public V get(K k10, V v10) {
        return v10;
    }

    public List<V> getAll(K k10) {
        return Collections.emptyList();
    }

    public List<V> getAllAndRemove(K k10) {
        return Collections.emptyList();
    }

    public V getAndRemove(K k10) {
        return null;
    }

    public V getAndRemove(K k10, V v10) {
        return v10;
    }

    public Boolean getBoolean(K k10) {
        return null;
    }

    public boolean getBoolean(K k10, boolean z10) {
        return z10;
    }

    public Boolean getBooleanAndRemove(K k10) {
        return null;
    }

    public boolean getBooleanAndRemove(K k10, boolean z10) {
        return z10;
    }

    public byte getByte(K k10, byte b10) {
        return b10;
    }

    public Byte getByte(K k10) {
        return null;
    }

    public byte getByteAndRemove(K k10, byte b10) {
        return b10;
    }

    public Byte getByteAndRemove(K k10) {
        return null;
    }

    public char getChar(K k10, char c10) {
        return c10;
    }

    public Character getChar(K k10) {
        return null;
    }

    public char getCharAndRemove(K k10, char c10) {
        return c10;
    }

    public Character getCharAndRemove(K k10) {
        return null;
    }

    public double getDouble(K k10, double d10) {
        return d10;
    }

    public Double getDouble(K k10) {
        return null;
    }

    public double getDoubleAndRemove(K k10, double d10) {
        return d10;
    }

    public Double getDoubleAndRemove(K k10) {
        return null;
    }

    public float getFloat(K k10, float f10) {
        return f10;
    }

    public Float getFloat(K k10) {
        return null;
    }

    public float getFloatAndRemove(K k10, float f10) {
        return f10;
    }

    public Float getFloatAndRemove(K k10) {
        return null;
    }

    public int getInt(K k10, int i10) {
        return i10;
    }

    public Integer getInt(K k10) {
        return null;
    }

    public int getIntAndRemove(K k10, int i10) {
        return i10;
    }

    public Integer getIntAndRemove(K k10) {
        return null;
    }

    public long getLong(K k10, long j10) {
        return j10;
    }

    public Long getLong(K k10) {
        return null;
    }

    public long getLongAndRemove(K k10, long j10) {
        return j10;
    }

    public Long getLongAndRemove(K k10) {
        return null;
    }

    public Short getShort(K k10) {
        return null;
    }

    public short getShort(K k10, short s10) {
        return s10;
    }

    public Short getShortAndRemove(K k10) {
        return null;
    }

    public short getShortAndRemove(K k10, short s10) {
        return s10;
    }

    public long getTimeMillis(K k10, long j10) {
        return j10;
    }

    public Long getTimeMillis(K k10) {
        return null;
    }

    public long getTimeMillisAndRemove(K k10, long j10) {
        return j10;
    }

    public Long getTimeMillisAndRemove(K k10) {
        return null;
    }

    public int hashCode() {
        return -1028477387;
    }

    public boolean isEmpty() {
        return true;
    }

    public Iterator<Map.Entry<K, V>> iterator() {
        return Collections.emptyList().iterator();
    }

    public Set<K> names() {
        return Collections.emptySet();
    }

    public boolean remove(K k10) {
        return false;
    }

    public T set(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public T set(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public T set(K k10, V v10) {
        throw new UnsupportedOperationException("read only");
    }

    public T set(K k10, V... vArr) {
        throw new UnsupportedOperationException("read only");
    }

    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public T setBoolean(K k10, boolean z10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setByte(K k10, byte b10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setChar(K k10, char c10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setDouble(K k10, double d10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setFloat(K k10, float f10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setInt(K k10, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setLong(K k10, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setObject(K k10, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public T setObject(K k10, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public T setObject(K k10, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    public T setShort(K k10, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public T setTimeMillis(K k10, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public int size() {
        return 0;
    }

    public String toString() {
        return getClass().getSimpleName() + '[' + ']';
    }

    public Iterator<V> valueIterator(K k10) {
        return Collections.emptyList().iterator();
    }
}
