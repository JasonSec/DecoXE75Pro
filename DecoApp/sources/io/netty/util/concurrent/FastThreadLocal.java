package io.netty.util.concurrent;

import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PlatformDependent;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public class FastThreadLocal<V> {
    private final int index = InternalThreadLocalMap.nextVariableIndex();

    private static void addToVariablesToRemove(InternalThreadLocalMap internalThreadLocalMap, FastThreadLocal<?> fastThreadLocal) {
        Set set;
        int i10 = InternalThreadLocalMap.VARIABLES_TO_REMOVE_INDEX;
        Object indexedVariable = internalThreadLocalMap.indexedVariable(i10);
        if (indexedVariable == InternalThreadLocalMap.UNSET || indexedVariable == null) {
            set = Collections.newSetFromMap(new IdentityHashMap());
            internalThreadLocalMap.setIndexedVariable(i10, set);
        } else {
            set = (Set) indexedVariable;
        }
        set.add(fastThreadLocal);
    }

    public static void destroy() {
        InternalThreadLocalMap.destroy();
    }

    private V initialize(InternalThreadLocalMap internalThreadLocalMap) {
        V v10;
        try {
            v10 = initialValue();
            try {
                if (v10 != InternalThreadLocalMap.UNSET) {
                    internalThreadLocalMap.setIndexedVariable(this.index, v10);
                    addToVariablesToRemove(internalThreadLocalMap, this);
                    return v10;
                }
                throw new IllegalArgumentException("InternalThreadLocalMap.UNSET can not be initial value.");
            } catch (Exception e10) {
                e = e10;
                PlatformDependent.throwException(e);
                internalThreadLocalMap.setIndexedVariable(this.index, v10);
                addToVariablesToRemove(internalThreadLocalMap, this);
                return v10;
            }
        } catch (Exception e11) {
            e = e11;
            v10 = null;
            PlatformDependent.throwException(e);
            internalThreadLocalMap.setIndexedVariable(this.index, v10);
            addToVariablesToRemove(internalThreadLocalMap, this);
            return v10;
        }
    }

    public static void removeAll() {
        InternalThreadLocalMap ifSet = InternalThreadLocalMap.getIfSet();
        if (ifSet != null) {
            try {
                Object indexedVariable = ifSet.indexedVariable(InternalThreadLocalMap.VARIABLES_TO_REMOVE_INDEX);
                if (!(indexedVariable == null || indexedVariable == InternalThreadLocalMap.UNSET)) {
                    for (FastThreadLocal remove : (FastThreadLocal[]) ((Set) indexedVariable).toArray(new FastThreadLocal[0])) {
                        remove.remove(ifSet);
                    }
                }
            } finally {
                InternalThreadLocalMap.remove();
            }
        }
    }

    private static void removeFromVariablesToRemove(InternalThreadLocalMap internalThreadLocalMap, FastThreadLocal<?> fastThreadLocal) {
        Object indexedVariable = internalThreadLocalMap.indexedVariable(InternalThreadLocalMap.VARIABLES_TO_REMOVE_INDEX);
        if (indexedVariable != InternalThreadLocalMap.UNSET && indexedVariable != null) {
            ((Set) indexedVariable).remove(fastThreadLocal);
        }
    }

    private void setKnownNotUnset(InternalThreadLocalMap internalThreadLocalMap, V v10) {
        if (internalThreadLocalMap.setIndexedVariable(this.index, v10)) {
            addToVariablesToRemove(internalThreadLocalMap, this);
        }
    }

    public static int size() {
        InternalThreadLocalMap ifSet = InternalThreadLocalMap.getIfSet();
        if (ifSet == null) {
            return 0;
        }
        return ifSet.size();
    }

    public final V get() {
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        V indexedVariable = internalThreadLocalMap.indexedVariable(this.index);
        return indexedVariable != InternalThreadLocalMap.UNSET ? indexedVariable : initialize(internalThreadLocalMap);
    }

    public final V get(InternalThreadLocalMap internalThreadLocalMap) {
        V indexedVariable = internalThreadLocalMap.indexedVariable(this.index);
        return indexedVariable != InternalThreadLocalMap.UNSET ? indexedVariable : initialize(internalThreadLocalMap);
    }

    public final V getIfExists() {
        V indexedVariable;
        InternalThreadLocalMap ifSet = InternalThreadLocalMap.getIfSet();
        if (ifSet == null || (indexedVariable = ifSet.indexedVariable(this.index)) == InternalThreadLocalMap.UNSET) {
            return null;
        }
        return indexedVariable;
    }

    /* access modifiers changed from: protected */
    public V initialValue() throws Exception {
        return null;
    }

    public final boolean isSet() {
        return isSet(InternalThreadLocalMap.getIfSet());
    }

    public final boolean isSet(InternalThreadLocalMap internalThreadLocalMap) {
        return internalThreadLocalMap != null && internalThreadLocalMap.isIndexedVariableSet(this.index);
    }

    /* access modifiers changed from: protected */
    public void onRemoval(V v10) throws Exception {
    }

    public final void remove() {
        remove(InternalThreadLocalMap.getIfSet());
    }

    public final void remove(InternalThreadLocalMap internalThreadLocalMap) {
        Object removeIndexedVariable;
        if (internalThreadLocalMap != null && (removeIndexedVariable = internalThreadLocalMap.removeIndexedVariable(this.index)) != InternalThreadLocalMap.UNSET) {
            removeFromVariablesToRemove(internalThreadLocalMap, this);
            try {
                onRemoval(removeIndexedVariable);
            } catch (Exception e10) {
                PlatformDependent.throwException(e10);
            }
        }
    }

    public final void set(InternalThreadLocalMap internalThreadLocalMap, V v10) {
        if (v10 != InternalThreadLocalMap.UNSET) {
            setKnownNotUnset(internalThreadLocalMap, v10);
        } else {
            remove(internalThreadLocalMap);
        }
    }

    public final void set(V v10) {
        if (v10 != InternalThreadLocalMap.UNSET) {
            setKnownNotUnset(InternalThreadLocalMap.get(), v10);
        } else {
            remove();
        }
    }
}
