package io.netty.handler.codec.compression;

import com.github.luben.zstd.Zstd;

final class ZstdConstants {
    static final int DEFAULT_BLOCK_SIZE = 65536;
    static final int DEFAULT_COMPRESSION_LEVEL;
    static final int MAX_BLOCK_SIZE;
    static final int MAX_COMPRESSION_LEVEL = Zstd.maxCompressionLevel();
    static final int MIN_COMPRESSION_LEVEL = Zstd.minCompressionLevel();

    static {
        int defaultCompressionLevel = Zstd.defaultCompressionLevel();
        DEFAULT_COMPRESSION_LEVEL = defaultCompressionLevel;
        MAX_BLOCK_SIZE = 1 << ((defaultCompressionLevel + 7) + 15);
    }

    private ZstdConstants() {
    }
}
