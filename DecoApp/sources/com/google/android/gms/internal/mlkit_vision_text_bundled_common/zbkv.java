package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import javax.annotation.CheckForNull;

public abstract class zbkv extends AbstractCollection implements Serializable {
    private static final Object[] zba = new Object[0];

    zbkv() {
    }

    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final Object[] toArray() {
        return toArray(zba);
    }

    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] zbe = zbe();
            if (zbe != null) {
                return Arrays.copyOfRange(zbe, zbc(), zbb(), objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        zba(objArr, 0);
        return objArr;
    }

    /* access modifiers changed from: package-private */
    public int zba(Object[] objArr, int i10) {
        throw null;
    }

    /* access modifiers changed from: package-private */
    public int zbb() {
        throw null;
    }

    /* access modifiers changed from: package-private */
    public int zbc() {
        throw null;
    }

    /* renamed from: zbd */
    public abstract zbli iterator();

    /* access modifiers changed from: package-private */
    @CheckForNull
    public Object[] zbe() {
        throw null;
    }
}
