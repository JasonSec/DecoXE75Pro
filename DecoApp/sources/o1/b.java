package o1;

import android.annotation.SuppressLint;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B#\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0013¨\u0006\u0018"}, d2 = {"Lo1/b;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Lo1/f;", "statement", "Lkotlin/d1;", "e", "", "a", "Ljava/lang/String;", "query", "", "", "b", "[Ljava/lang/Object;", "bindArgs", "c", "()Ljava/lang/String;", "sql", "", "()I", "argCount", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
public final class b implements SupportSQLiteQuery {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f16311c = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f16312a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f16313b;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J+\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lo1/b$a;", "", "Lo1/f;", "statement", "", "index", "arg", "Lkotlin/d1;", "a", "", "bindArgs", "b", "(Lo1/f;[Ljava/lang/Object;)V", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        private final void a(f fVar, int i10, Object obj) {
            long j10;
            int byteValue;
            double doubleValue;
            if (obj == null) {
                fVar.bindNull(i10);
            } else if (obj instanceof byte[]) {
                fVar.bindBlob(i10, (byte[]) obj);
            } else {
                if (obj instanceof Float) {
                    doubleValue = (double) ((Number) obj).floatValue();
                } else if (obj instanceof Double) {
                    doubleValue = ((Number) obj).doubleValue();
                } else {
                    if (obj instanceof Long) {
                        j10 = ((Number) obj).longValue();
                    } else {
                        if (obj instanceof Integer) {
                            byteValue = ((Number) obj).intValue();
                        } else if (obj instanceof Short) {
                            byteValue = ((Number) obj).shortValue();
                        } else if (obj instanceof Byte) {
                            byteValue = ((Number) obj).byteValue();
                        } else if (obj instanceof String) {
                            fVar.bindString(i10, (String) obj);
                            return;
                        } else if (obj instanceof Boolean) {
                            j10 = ((Boolean) obj).booleanValue() ? 1 : 0;
                        } else {
                            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                        }
                        j10 = (long) byteValue;
                    }
                    fVar.bindLong(i10, j10);
                    return;
                }
                fVar.bindDouble(i10, doubleValue);
            }
        }

        @JvmStatic
        @SuppressLint({"SyntheticAccessor"})
        public final void b(@NotNull f fVar, @Nullable Object[] objArr) {
            f0.p(fVar, "statement");
            if (objArr != null) {
                int length = objArr.length;
                int i10 = 0;
                while (i10 < length) {
                    Object obj = objArr[i10];
                    i10++;
                    a(fVar, i10, obj);
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str) {
        this(str, (Object[]) null);
        f0.p(str, SearchIntents.EXTRA_QUERY);
    }

    public b(@NotNull String str, @Nullable Object[] objArr) {
        f0.p(str, SearchIntents.EXTRA_QUERY);
        this.f16312a = str;
        this.f16313b = objArr;
    }

    @JvmStatic
    @SuppressLint({"SyntheticAccessor"})
    public static final void b(@NotNull f fVar, @Nullable Object[] objArr) {
        f16311c.b(fVar, objArr);
    }

    public int a() {
        Object[] objArr = this.f16313b;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @NotNull
    public String c() {
        return this.f16312a;
    }

    public void e(@NotNull f fVar) {
        f0.p(fVar, "statement");
        f16311c.b(fVar, this.f16313b);
    }
}
