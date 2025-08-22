package kotlin.random;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkotlin/random/a;", "Lkotlin/random/Random;", "", "bitCount", "nextBits", "nextInt", "until", "", "nextLong", "", "nextBoolean", "", "nextDouble", "", "nextFloat", "", "array", "nextBytes", "Ljava/util/Random;", "a", "()Ljava/util/Random;", "impl", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public abstract class a extends Random {
    @NotNull
    public abstract Random a();

    public int nextBits(int i10) {
        return d.j(a().nextInt(), i10);
    }

    public boolean nextBoolean() {
        return a().nextBoolean();
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr) {
        f0.p(bArr, "array");
        a().nextBytes(bArr);
        return bArr;
    }

    public double nextDouble() {
        return a().nextDouble();
    }

    public float nextFloat() {
        return a().nextFloat();
    }

    public int nextInt() {
        return a().nextInt();
    }

    public int nextInt(int i10) {
        return a().nextInt(i10);
    }

    public long nextLong() {
        return a().nextLong();
    }
}
