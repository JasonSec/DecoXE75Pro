package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;

public enum NullValue implements h1.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);
    
    public static final int NULL_VALUE_VALUE = 0;
    private static final h1.d<NullValue> internalValueMap = null;
    private final int value;

    static class a implements h1.d<NullValue> {
        a() {
        }

        /* renamed from: b */
        public NullValue a(int i10) {
            return NullValue.forNumber(i10);
        }
    }

    private static final class b implements h1.e {

        /* renamed from: a  reason: collision with root package name */
        static final h1.e f10499a = null;

        static {
            f10499a = new b();
        }

        private b() {
        }

        public boolean a(int i10) {
            return NullValue.forNumber(i10) != null;
        }
    }

    static {
        internalValueMap = new a();
    }

    private NullValue(int i10) {
        this.value = i10;
    }

    public static NullValue forNumber(int i10) {
        if (i10 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static h1.d<NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public static h1.e internalGetVerifier() {
        return b.f10499a;
    }

    @Deprecated
    public static NullValue valueOf(int i10) {
        return forNumber(i10);
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
