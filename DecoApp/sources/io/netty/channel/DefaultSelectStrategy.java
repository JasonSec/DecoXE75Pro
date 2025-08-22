package io.netty.channel;

import io.netty.util.IntSupplier;

final class DefaultSelectStrategy implements SelectStrategy {
    static final SelectStrategy INSTANCE = new DefaultSelectStrategy();

    private DefaultSelectStrategy() {
    }

    public int calculateStrategy(IntSupplier intSupplier, boolean z10) throws Exception {
        if (z10) {
            return intSupplier.get();
        }
        return -1;
    }
}
