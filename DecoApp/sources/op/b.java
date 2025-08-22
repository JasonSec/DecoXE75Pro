package op;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;
import sp.c;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0002J\u001c\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\f"}, d2 = {"Lop/b;", "Lsp/b;", "", "Lorg/koin/core/logger/MESSAGE;", "msg", "Lkotlin/d1;", "h", "Lorg/koin/core/logger/Level;", "level", "f", "<init>", "(Lorg/koin/core/logger/Level;)V", "koin-android_release"}, k = 1, mv = {1, 4, 0})
public final class b extends sp.b {
    public b() {
        this((Level) null, 1, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull Level level) {
        super(level);
        f0.q(level, "level");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Level level, int i10, u uVar) {
        this((i10 & 1) != 0 ? Level.INFO : level);
    }

    private final void h(String str) {
        int i10 = a.f98795a[c().ordinal()];
        if (i10 == 1) {
            Log.d(c.f104380a, str);
        } else if (i10 == 2) {
            Log.i(c.f104380a, str);
        } else if (i10 == 3) {
            Log.e(c.f104380a, str);
        }
    }

    public void f(@NotNull Level level, @NotNull String str) {
        f0.q(level, "level");
        f0.q(str, NotificationCompat.f8188s0);
        if (c().compareTo(level) <= 0) {
            h(str);
        }
    }
}
