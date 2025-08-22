package io.netty.handler.codec.compression;

import io.netty.util.internal.ObjectUtil;

public class ZstdOptions implements a {
    static final ZstdOptions DEFAULT = new ZstdOptions(ZstdConstants.DEFAULT_COMPRESSION_LEVEL, 65536, ZstdConstants.MAX_BLOCK_SIZE);
    private final int blockSize;
    private final int compressionLevel;
    private final int maxEncodeSize;

    ZstdOptions(int i10, int i11, int i12) {
        if (Zstd.isAvailable()) {
            this.compressionLevel = ObjectUtil.checkInRange(i10, ZstdConstants.MIN_COMPRESSION_LEVEL, ZstdConstants.MAX_COMPRESSION_LEVEL, "compressionLevel");
            this.blockSize = ObjectUtil.checkPositive(i11, "blockSize");
            this.maxEncodeSize = ObjectUtil.checkPositive(i12, "maxEncodeSize");
            return;
        }
        throw new IllegalStateException("zstd-jni is not available", Zstd.cause());
    }

    public int blockSize() {
        return this.blockSize;
    }

    public int compressionLevel() {
        return this.compressionLevel;
    }

    public int maxEncodeSize() {
        return this.maxEncodeSize;
    }
}
