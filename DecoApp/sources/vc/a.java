package vc;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "ENCRYPT")
public class a {
    @ColumnInfo(name = "ENCRYPT_VERSION_ID")
    @NonNull
    @PrimaryKey

    /* renamed from: a  reason: collision with root package name */
    private String f68144a;
    @ColumnInfo(name = "TRANSFORMATION")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private String f68145b;
    @ColumnInfo(name = "KEY")
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private String f68146c;
    @ColumnInfo(name = "KEY_SIZE")
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private int f68147d;

    @NonNull
    public String a() {
        return this.f68144a;
    }

    @NonNull
    public String b() {
        return this.f68146c;
    }

    public int c() {
        return this.f68147d;
    }

    @NonNull
    public String d() {
        return this.f68145b;
    }

    public void e(@NonNull String str) {
        this.f68144a = str;
    }

    public void f(@NonNull String str) {
        this.f68146c = str;
    }

    public void g(int i10) {
        this.f68147d = i10;
    }

    public void h(@NonNull String str) {
        this.f68145b = str;
    }
}
