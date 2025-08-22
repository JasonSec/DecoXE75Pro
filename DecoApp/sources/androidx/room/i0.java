package androidx.room;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import o1.f;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016R\"\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00148\u0000X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/room/i0;", "Lo1/f;", "", "bindIndex", "", "value", "Lkotlin/d1;", "c", "index", "bindNull", "", "bindLong", "", "bindDouble", "", "bindString", "", "bindBlob", "clearBindings", "close", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "bindArgsCache", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class i0 implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Object> f13968a = new ArrayList();

    private final void c(int i10, Object obj) {
        int size;
        int i11 = i10 - 1;
        if (i11 >= this.f13968a.size() && (size = this.f13968a.size()) <= i11) {
            while (true) {
                this.f13968a.add((Object) null);
                if (size == i11) {
                    break;
                }
                size++;
            }
        }
        this.f13968a.set(i11, obj);
    }

    @NotNull
    public final List<Object> a() {
        return this.f13968a;
    }

    public void bindBlob(int i10, @NotNull byte[] bArr) {
        f0.p(bArr, "value");
        c(i10, bArr);
    }

    public void bindDouble(int i10, double d10) {
        c(i10, Double.valueOf(d10));
    }

    public void bindLong(int i10, long j10) {
        c(i10, Long.valueOf(j10));
    }

    public void bindNull(int i10) {
        c(i10, (Object) null);
    }

    public void bindString(int i10, @NotNull String str) {
        f0.p(str, "value");
        c(i10, str);
    }

    public void clearBindings() {
        this.f13968a.clear();
    }

    public void close() {
    }
}
