package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.google.android.gms.actions.SearchIntents;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.d1;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o1.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\r\b\u0007\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0002@\u001aB\u0011\b\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b=\u0010>J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0000J\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u001a\u0010\u001e\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\u00020!8\u0006X\u0004¢\u0006\f\n\u0004\b\"\u0010#\u0012\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020'8\u0006X\u0004¢\u0006\f\n\u0004\b(\u0010)\u0012\u0004\b*\u0010%R\"\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030,8\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u0012\u0004\b.\u0010%R\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140,8\u0006X\u0004¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u0010%R\u001a\u00108\u001a\u0002048\u0002X\u0004¢\u0006\f\n\u0004\b5\u00106\u0012\u0004\b7\u0010%R$\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00058\u0016@RX\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0014\u0010<\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010;¨\u0006A"}, d2 = {"Landroidx/room/RoomSQLiteQuery;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Lo1/f;", "", "query", "", "initArgCount", "Lkotlin/d1;", "z", "release", "statement", "e", "index", "bindNull", "", "value", "bindLong", "", "bindDouble", "bindString", "", "bindBlob", "close", "other", "h", "clearBindings", "a", "I", "q", "()I", "capacity", "b", "Ljava/lang/String;", "", "c", "[J", "getLongBindings$annotations", "()V", "longBindings", "", "d", "[D", "getDoubleBindings$annotations", "doubleBindings", "", "[Ljava/lang/String;", "getStringBindings$annotations", "stringBindings", "f", "[[B", "getBlobBindings$annotations", "blobBindings", "", "g", "[I", "getBindingTypes$annotations", "bindingTypes", "<set-?>", "argCount", "()Ljava/lang/String;", "sql", "<init>", "(I)V", "i", "Binding", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class RoomSQLiteQuery implements SupportSQLiteQuery, f {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f13882i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f13883j = 15;

    /* renamed from: k  reason: collision with root package name */
    public static final int f13884k = 10;
    @NotNull
    @JvmField

    /* renamed from: l  reason: collision with root package name */
    public static final TreeMap<Integer, RoomSQLiteQuery> f13885l = new TreeMap<>();

    /* renamed from: m  reason: collision with root package name */
    private static final int f13886m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f13887n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f13888o = 3;

    /* renamed from: p  reason: collision with root package name */
    private static final int f13889p = 4;

    /* renamed from: q  reason: collision with root package name */
    private static final int f13890q = 5;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    private final int f13891a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private volatile String f13892b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public final long[] f13893c;
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public final double[] f13894d;
    @NotNull
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    public final String[] f13895e;
    @NotNull
    @JvmField

    /* renamed from: f  reason: collision with root package name */
    public final byte[][] f13896f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final int[] f13897g;

    /* renamed from: h  reason: collision with root package name */
    private int f13898h;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/room/RoomSQLiteQuery$Binding;", "", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface Binding {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\b8\u0006XT¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u0012\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\b8\u0006XT¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u0012\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00188\u0006X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001b\u0010\r¨\u0006\u001d"}, d2 = {"Landroidx/room/RoomSQLiteQuery$a;", "", "Landroidx/sqlite/db/SupportSQLiteQuery;", "supportSQLiteQuery", "Landroidx/room/RoomSQLiteQuery;", "b", "", "query", "", "argumentCount", "a", "Lkotlin/d1;", "f", "()V", "BLOB", "I", "DESIRED_POOL_SIZE", "getDESIRED_POOL_SIZE$annotations", "DOUBLE", "LONG", "NULL", "POOL_LIMIT", "getPOOL_LIMIT$annotations", "STRING", "Ljava/util/TreeMap;", "queryPool", "Ljava/util/TreeMap;", "getQueryPool$annotations", "<init>", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001J\u0019\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\bH\u0001J\u0019\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\nH\u0001J\u0011\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0019\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\rH\u0001J\t\u0010\u000f\u001a\u00020\u0006H\u0001J\t\u0010\u0010\u001a\u00020\u0006H\u0001¨\u0006\u0011"}, d2 = {"androidx/room/RoomSQLiteQuery$a$a", "Lo1/f;", "", "index", "", "value", "Lkotlin/d1;", "bindBlob", "", "bindDouble", "", "bindLong", "bindNull", "", "bindString", "clearBindings", "close", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: androidx.room.RoomSQLiteQuery$a$a  reason: collision with other inner class name */
        public static final class C0131a implements f {

            /* renamed from: a  reason: collision with root package name */
            private final /* synthetic */ RoomSQLiteQuery f13899a;

            C0131a(RoomSQLiteQuery roomSQLiteQuery) {
                this.f13899a = roomSQLiteQuery;
            }

            public void bindBlob(int i10, @NotNull byte[] bArr) {
                f0.p(bArr, "value");
                this.f13899a.bindBlob(i10, bArr);
            }

            public void bindDouble(int i10, double d10) {
                this.f13899a.bindDouble(i10, d10);
            }

            public void bindLong(int i10, long j10) {
                this.f13899a.bindLong(i10, j10);
            }

            public void bindNull(int i10) {
                this.f13899a.bindNull(i10);
            }

            public void bindString(int i10, @NotNull String str) {
                f0.p(str, "value");
                this.f13899a.bindString(i10, str);
            }

            public void clearBindings() {
                this.f13899a.clearBindings();
            }

            public void close() {
                this.f13899a.close();
            }
        }

        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void c() {
        }

        @VisibleForTesting
        public static /* synthetic */ void d() {
        }

        @VisibleForTesting
        public static /* synthetic */ void e() {
        }

        @JvmStatic
        @NotNull
        public final RoomSQLiteQuery a(@NotNull String str, int i10) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.f13885l;
            synchronized (treeMap) {
                Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (ceilingEntry != null) {
                    treeMap.remove(ceilingEntry.getKey());
                    RoomSQLiteQuery value = ceilingEntry.getValue();
                    value.z(str, i10);
                    f0.o(value, "sqliteQuery");
                    return value;
                }
                d1 d1Var = d1.f92397a;
                RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i10, (u) null);
                roomSQLiteQuery.z(str, i10);
                return roomSQLiteQuery;
            }
        }

        @JvmStatic
        @NotNull
        public final RoomSQLiteQuery b(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
            f0.p(supportSQLiteQuery, "supportSQLiteQuery");
            RoomSQLiteQuery a10 = a(supportSQLiteQuery.c(), supportSQLiteQuery.a());
            supportSQLiteQuery.e(new C0131a(a10));
            return a10;
        }

        public final void f() {
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.f13885l;
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it2 = treeMap.descendingKeySet().iterator();
                f0.o(it2, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i10 = size - 1;
                    if (size > 0) {
                        it2.next();
                        it2.remove();
                        size = i10;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private RoomSQLiteQuery(int i10) {
        this.f13891a = i10;
        int i11 = i10 + 1;
        this.f13897g = new int[i11];
        this.f13893c = new long[i11];
        this.f13894d = new double[i11];
        this.f13895e = new String[i11];
        this.f13896f = new byte[i11][];
    }

    public /* synthetic */ RoomSQLiteQuery(int i10, u uVar) {
        this(i10);
    }

    @JvmStatic
    @NotNull
    public static final RoomSQLiteQuery g(@NotNull String str, int i10) {
        return f13882i.a(str, i10);
    }

    @JvmStatic
    @NotNull
    public static final RoomSQLiteQuery j(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
        return f13882i.b(supportSQLiteQuery);
    }

    private static /* synthetic */ void l() {
    }

    @VisibleForTesting
    public static /* synthetic */ void m() {
    }

    @VisibleForTesting
    public static /* synthetic */ void r() {
    }

    @VisibleForTesting
    public static /* synthetic */ void x() {
    }

    @VisibleForTesting
    public static /* synthetic */ void y() {
    }

    public int a() {
        return this.f13898h;
    }

    public void bindBlob(int i10, @NotNull byte[] bArr) {
        f0.p(bArr, "value");
        this.f13897g[i10] = 5;
        this.f13896f[i10] = bArr;
    }

    public void bindDouble(int i10, double d10) {
        this.f13897g[i10] = 3;
        this.f13894d[i10] = d10;
    }

    public void bindLong(int i10, long j10) {
        this.f13897g[i10] = 2;
        this.f13893c[i10] = j10;
    }

    public void bindNull(int i10) {
        this.f13897g[i10] = 1;
    }

    public void bindString(int i10, @NotNull String str) {
        f0.p(str, "value");
        this.f13897g[i10] = 4;
        this.f13895e[i10] = str;
    }

    @NotNull
    public String c() {
        String str = this.f13892b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public void clearBindings() {
        Arrays.fill(this.f13897g, 1);
        Arrays.fill(this.f13895e, (Object) null);
        Arrays.fill(this.f13896f, (Object) null);
        this.f13892b = null;
    }

    public void close() {
    }

    public void e(@NotNull f fVar) {
        f0.p(fVar, "statement");
        int a10 = a();
        if (1 <= a10) {
            int i10 = 1;
            while (true) {
                int i11 = this.f13897g[i10];
                if (i11 == 1) {
                    fVar.bindNull(i10);
                } else if (i11 == 2) {
                    fVar.bindLong(i10, this.f13893c[i10]);
                } else if (i11 == 3) {
                    fVar.bindDouble(i10, this.f13894d[i10]);
                } else if (i11 == 4) {
                    String str = this.f13895e[i10];
                    if (str != null) {
                        fVar.bindString(i10, str);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else if (i11 == 5) {
                    byte[] bArr = this.f13896f[i10];
                    if (bArr != null) {
                        fVar.bindBlob(i10, bArr);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                if (i10 != a10) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h(@NotNull RoomSQLiteQuery roomSQLiteQuery) {
        f0.p(roomSQLiteQuery, "other");
        int a10 = roomSQLiteQuery.a() + 1;
        System.arraycopy(roomSQLiteQuery.f13897g, 0, this.f13897g, 0, a10);
        System.arraycopy(roomSQLiteQuery.f13893c, 0, this.f13893c, 0, a10);
        System.arraycopy(roomSQLiteQuery.f13895e, 0, this.f13895e, 0, a10);
        System.arraycopy(roomSQLiteQuery.f13896f, 0, this.f13896f, 0, a10);
        System.arraycopy(roomSQLiteQuery.f13894d, 0, this.f13894d, 0, a10);
    }

    public final int q() {
        return this.f13891a;
    }

    public final void release() {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = f13885l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f13891a), this);
            f13882i.f();
            d1 d1Var = d1.f92397a;
        }
    }

    public final void z(@NotNull String str, int i10) {
        f0.p(str, SearchIntents.EXTRA_QUERY);
        this.f13892b = str;
        this.f13898h = i10;
    }
}
