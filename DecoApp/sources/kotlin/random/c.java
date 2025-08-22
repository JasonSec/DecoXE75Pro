package kotlin.random;

import java.util.Random;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.internal.b;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u001a\f\u0010\u0003\u001a\u00020\u0000*\u00020\u0001H\u0007\u001a\t\u0010\u0004\u001a\u00020\u0000H\b\u001a\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¨\u0006\n"}, d2 = {"Lkotlin/random/Random;", "Ljava/util/Random;", "a", "b", "c", "", "hi26", "low27", "", "d", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class c {
    @NotNull
    @SinceKotlin(version = "1.3")
    public static final Random a(@NotNull Random random) {
        Random a10;
        f0.p(random, "<this>");
        a aVar = random instanceof a ? (a) random : null;
        return (aVar == null || (a10 = aVar.a()) == null) ? new KotlinRandom(random) : a10;
    }

    @NotNull
    @SinceKotlin(version = "1.3")
    public static final Random b(@NotNull Random random) {
        Random a10;
        f0.p(random, "<this>");
        KotlinRandom kotlinRandom = random instanceof KotlinRandom ? (KotlinRandom) random : null;
        return (kotlinRandom == null || (a10 = kotlinRandom.a()) == null) ? new PlatformRandom(random) : a10;
    }

    @InlineOnly
    private static final Random c() {
        return b.f92413a.b();
    }

    public static final double d(int i10, int i11) {
        return ((double) ((((long) i10) << 27) + ((long) i11))) / 9.007199254740992E15d;
    }
}
