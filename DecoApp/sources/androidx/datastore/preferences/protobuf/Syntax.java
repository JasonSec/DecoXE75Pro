package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;

public enum Syntax implements h1.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);
    
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final h1.d<Syntax> internalValueMap = null;
    private final int value;

    static class a implements h1.d<Syntax> {
        a() {
        }

        /* renamed from: b */
        public Syntax a(int i10) {
            return Syntax.forNumber(i10);
        }
    }

    private static final class b implements h1.e {

        /* renamed from: a  reason: collision with root package name */
        static final h1.e f10514a = null;

        static {
            f10514a = new b();
        }

        private b() {
        }

        public boolean a(int i10) {
            return Syntax.forNumber(i10) != null;
        }
    }

    static {
        internalValueMap = new a();
    }

    private Syntax(int i10) {
        this.value = i10;
    }

    public static Syntax forNumber(int i10) {
        if (i10 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i10 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static h1.d<Syntax> internalGetValueMap() {
        return internalValueMap;
    }

    public static h1.e internalGetVerifier() {
        return b.f10514a;
    }

    @Deprecated
    public static Syntax valueOf(int i10) {
        return forNumber(i10);
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
