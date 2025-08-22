package chip.devicecontroller.model;

import java.util.Objects;

public class ChipPathId {

    /* renamed from: id  reason: collision with root package name */
    private long f16487id;
    private IdType type;

    public enum IdType {
        CONCRETE,
        WILDCARD
    }

    private ChipPathId(long j10, IdType idType) {
        this.f16487id = j10;
        this.type = idType;
    }

    public static ChipPathId forId(long j10) {
        return new ChipPathId(j10, IdType.CONCRETE);
    }

    public static ChipPathId forWildcard() {
        return new ChipPathId(-1, IdType.WILDCARD);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ChipPathId)) {
            return false;
        }
        ChipPathId chipPathId = (ChipPathId) obj;
        return this.type == chipPathId.type && this.f16487id == chipPathId.f16487id;
    }

    public long getId() {
        return this.f16487id;
    }

    public IdType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.f16487id), this.type});
    }

    public String toString() {
        return this.type == IdType.WILDCARD ? "WILDCARD" : String.valueOf(this.f16487id);
    }
}
