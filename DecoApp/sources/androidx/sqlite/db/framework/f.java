package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/sqlite/db/framework/f;", "Lo1/f;", "", "index", "Lkotlin/d1;", "bindNull", "", "value", "bindLong", "", "bindDouble", "", "bindString", "", "bindBlob", "clearBindings", "close", "Landroid/database/sqlite/SQLiteProgram;", "a", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public class f implements o1.f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteProgram f14305a;

    public f(@NotNull SQLiteProgram sQLiteProgram) {
        f0.p(sQLiteProgram, "delegate");
        this.f14305a = sQLiteProgram;
    }

    public void bindBlob(int i10, @NotNull byte[] bArr) {
        f0.p(bArr, "value");
        this.f14305a.bindBlob(i10, bArr);
    }

    public void bindDouble(int i10, double d10) {
        this.f14305a.bindDouble(i10, d10);
    }

    public void bindLong(int i10, long j10) {
        this.f14305a.bindLong(i10, j10);
    }

    public void bindNull(int i10) {
        this.f14305a.bindNull(i10);
    }

    public void bindString(int i10, @NotNull String str) {
        f0.p(str, "value");
        this.f14305a.bindString(i10, str);
    }

    public void clearBindings() {
        this.f14305a.clearBindings();
    }

    public void close() {
        this.f14305a.close();
    }
}
