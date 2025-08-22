package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.drbg.f;

public class SP800SecureRandom extends SecureRandom {
    private f drbg;
    private final b drbgProvider;
    private final d entropySource;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    SP800SecureRandom(SecureRandom secureRandom, d dVar, b bVar, boolean z10) {
        this.randomSource = secureRandom;
        this.entropySource = dVar;
        this.drbgProvider = bVar;
        this.predictionResistant = z10;
    }

    public byte[] generateSeed(int i10) {
        return f.a(this.entropySource, i10);
    }

    public String getAlgorithm() {
        return this.drbgProvider.getAlgorithm();
    }

    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            if (this.drbg == null) {
                this.drbg = this.drbgProvider.a(this.entropySource);
            }
            if (this.drbg.a(bArr, (byte[]) null, this.predictionResistant) < 0) {
                this.drbg.b((byte[]) null);
                this.drbg.a(bArr, (byte[]) null, this.predictionResistant);
            }
        }
    }

    public void reseed(byte[] bArr) {
        synchronized (this) {
            if (this.drbg == null) {
                this.drbg = this.drbgProvider.a(this.entropySource);
            }
            this.drbg.b(bArr);
        }
    }

    public void setSeed(long j10) {
        synchronized (this) {
            SecureRandom secureRandom = this.randomSource;
            if (secureRandom != null) {
                secureRandom.setSeed(j10);
            }
        }
    }

    public void setSeed(byte[] bArr) {
        synchronized (this) {
            SecureRandom secureRandom = this.randomSource;
            if (secureRandom != null) {
                secureRandom.setSeed(bArr);
            }
        }
    }
}
