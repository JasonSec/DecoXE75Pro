package androidx.room;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006¨\u0006\u0016"}, d2 = {"Landroidx/room/r0;", "", "", "hash", "a", "b", "Ljava/lang/String;", "TABLE_NAME", "c", "NAME", "d", "COLUMN_ID", "e", "COLUMN_IDENTITY_HASH", "f", "DEFAULT_ID", "g", "CREATE_QUERY", "h", "READ_QUERY", "<init>", "()V", "room-common"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class r0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r0 f14061a = new r0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f14062b = "room_master_table";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f14063c = "room_master_table";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f14064d = "id";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f14065e = "identity_hash";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f14066f = "42";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f14067g = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f14068h = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    private r0() {
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String str) {
        f0.p(str, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
