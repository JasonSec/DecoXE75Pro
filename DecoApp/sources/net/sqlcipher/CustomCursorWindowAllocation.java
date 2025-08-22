package net.sqlcipher;

public class CustomCursorWindowAllocation implements CursorWindowAllocation {
    private long growthPaddingSize;
    private long initialAllocationSize;
    private long maxAllocationSize;

    public CustomCursorWindowAllocation(long j10, long j11, long j12) {
        this.initialAllocationSize = j10;
        this.growthPaddingSize = j11;
        this.maxAllocationSize = j12;
    }

    public long getGrowthPaddingSize() {
        return this.growthPaddingSize;
    }

    public long getInitialAllocationSize() {
        return this.initialAllocationSize;
    }

    public long getMaxAllocationSize() {
        return this.maxAllocationSize;
    }
}
