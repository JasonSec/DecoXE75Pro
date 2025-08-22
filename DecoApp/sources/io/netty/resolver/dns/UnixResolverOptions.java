package io.netty.resolver.dns;

final class UnixResolverOptions {
    private final int attempts;
    private final int ndots;
    private final int timeout;

    static final class Builder {
        private int attempts;
        private int ndots;
        private int timeout;

        private Builder() {
            this.ndots = 1;
            this.timeout = 5;
            this.attempts = 16;
        }

        /* access modifiers changed from: package-private */
        public UnixResolverOptions build() {
            return new UnixResolverOptions(this.ndots, this.timeout, this.attempts);
        }

        /* access modifiers changed from: package-private */
        public void setAttempts(int i10) {
            this.attempts = i10;
        }

        /* access modifiers changed from: package-private */
        public void setNdots(int i10) {
            this.ndots = i10;
        }

        /* access modifiers changed from: package-private */
        public void setTimeout(int i10) {
            this.timeout = i10;
        }
    }

    UnixResolverOptions(int i10, int i11, int i12) {
        this.ndots = i10;
        this.timeout = i11;
        this.attempts = i12;
    }

    static Builder newBuilder() {
        return new Builder();
    }

    /* access modifiers changed from: package-private */
    public int attempts() {
        return this.attempts;
    }

    /* access modifiers changed from: package-private */
    public int ndots() {
        return this.ndots;
    }

    /* access modifiers changed from: package-private */
    public int timeout() {
        return this.timeout;
    }

    public String toString() {
        return UnixResolverOptions.class.getSimpleName() + "{ndots=" + this.ndots + ", timeout=" + this.timeout + ", attempts=" + this.attempts + '}';
    }
}
