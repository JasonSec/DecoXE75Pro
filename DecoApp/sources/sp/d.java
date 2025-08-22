package sp;

import androidx.core.app.NotificationCompat;
import java.io.PrintStream;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lsp/d;", "Lsp/b;", "Lorg/koin/core/logger/Level;", "level", "", "Lorg/koin/core/logger/MESSAGE;", "msg", "Lkotlin/d1;", "f", "<init>", "(Lorg/koin/core/logger/Level;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class d extends b {
    public d() {
        this((Level) null, 1, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(@NotNull Level level) {
        super(level);
        f0.q(level, "level");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Level level, int i10, u uVar) {
        this((i10 & 1) != 0 ? Level.INFO : level);
    }

    public void f(@NotNull Level level, @NotNull String str) {
        f0.q(level, "level");
        f0.q(str, NotificationCompat.f8188s0);
        PrintStream printStream = level.compareTo(Level.ERROR) >= 0 ? System.err : System.out;
        if (c().compareTo(level) <= 0) {
            printStream.println('[' + level + "] [Koin] " + str);
        }
    }
}
