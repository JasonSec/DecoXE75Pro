package om;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.time.DurationUnit;
import kotlin.time.ExperimentalTime;
import kotlin.time.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001a\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"Ljava/time/Duration;", "Lkotlin/time/d;", "b", "(Ljava/time/Duration;)J", "a", "(J)Ljava/time/Duration;", "kotlin-stdlib-jdk8"}, k = 2, mv = {1, 7, 1}, pn = "kotlin.time")
@JvmName(name = "DurationConversionsJDK8Kt")
public final class d {
    @SinceKotlin(version = "1.6")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalTime.class})
    private static final Duration a(long j10) {
        Duration a10 = Duration.ofSeconds(kotlin.time.d.R(j10), (long) kotlin.time.d.V(j10));
        f0.o(a10, "toJavaDuration-LRDsOJo");
        return a10;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalTime.class})
    private static final long b(Duration duration) {
        f0.p(duration, "<this>");
        return kotlin.time.d.j0(f.n0(duration.getSeconds(), DurationUnit.SECONDS), f.m0(duration.getNano(), DurationUnit.NANOSECONDS));
    }
}
