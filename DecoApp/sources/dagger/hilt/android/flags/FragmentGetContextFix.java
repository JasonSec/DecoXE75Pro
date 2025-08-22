package dagger.hilt.android.flags;

import android.content.Context;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.c;
import dagger.multibindings.Multibinds;
import dl.d;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.util.Set;
import javax.inject.Qualifier;

public final class FragmentGetContextFix {

    @Qualifier
    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    public @interface DisableFragmentGetContextFix {
    }

    @EntryPoint
    @InstallIn({cl.a.class})
    public interface a {
        @DisableFragmentGetContextFix
        Set<Boolean> d();
    }

    @Module
    @InstallIn({cl.a.class})
    static abstract class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        @Multibinds
        @DisableFragmentGetContextFix
        public abstract Set<Boolean> a();
    }

    private FragmentGetContextFix() {
    }

    public static boolean a(Context context) {
        Set<Boolean> d10 = ((a) c.d(context, a.class)).d();
        d.d(d10.size() <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (d10.isEmpty()) {
            return true;
        }
        return d10.iterator().next().booleanValue();
    }
}
