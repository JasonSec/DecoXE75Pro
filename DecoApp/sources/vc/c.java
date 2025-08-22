package vc;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TEMP_EVENT")
public class c {
    @ColumnInfo(name = "EVENT_ID")
    @NonNull
    @PrimaryKey

    /* renamed from: a  reason: collision with root package name */
    private String f68162a;
    @ColumnInfo(name = "LEN")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private int f68163b;

    @NonNull
    public String a() {
        return this.f68162a;
    }

    public int b() {
        return this.f68163b;
    }

    public void c(@NonNull String str) {
        this.f68162a = str;
    }

    public void d(int i10) {
        this.f68163b = i10;
    }

    public String toString() {
        return "TempEvent{eventId='" + this.f68162a + '\'' + '}';
    }
}
