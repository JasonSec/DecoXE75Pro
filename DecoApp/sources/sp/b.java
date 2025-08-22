package sp;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H&J\u0012\u0010\t\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005J\u0012\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005J\u0012\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lsp/b;", "", "Lorg/koin/core/logger/Level;", "level", "", "Lorg/koin/core/logger/MESSAGE;", "msg", "Lkotlin/d1;", "f", "a", "d", "b", "lvl", "", "e", "Lorg/koin/core/logger/Level;", "c", "()Lorg/koin/core/logger/Level;", "g", "(Lorg/koin/core/logger/Level;)V", "<init>", "koin-core"}, k = 1, mv = {1, 4, 0})
public abstract class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Level f104379a;

    public b() {
        this((Level) null, 1, (u) null);
    }

    public b(@NotNull Level level) {
        f0.q(level, "level");
        this.f104379a = level;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Level level, int i10, u uVar) {
        this((i10 & 1) != 0 ? Level.INFO : level);
    }

    public final void a(@NotNull String str) {
        f0.q(str, NotificationCompat.f8188s0);
        f(Level.DEBUG, str);
    }

    public final void b(@NotNull String str) {
        f0.q(str, NotificationCompat.f8188s0);
        f(Level.ERROR, str);
    }

    @NotNull
    public final Level c() {
        return this.f104379a;
    }

    public final void d(@NotNull String str) {
        f0.q(str, NotificationCompat.f8188s0);
        f(Level.INFO, str);
    }

    public final boolean e(@NotNull Level level) {
        f0.q(level, "lvl");
        return this.f104379a.compareTo(level) <= 0;
    }

    public abstract void f(@NotNull Level level, @NotNull String str);

    public final void g(@NotNull Level level) {
        f0.q(level, "<set-?>");
        this.f104379a = level;
    }
}
