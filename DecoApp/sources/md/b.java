package md;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;

@Entity(primaryKeys = {"ACCOUNT_KEY", "MODULE_TAG", "EXTRAS_TAG"}, tableName = "CLOUD_MODULE_INFO")
public class b {
    @ColumnInfo(name = "ACCOUNT_KEY")
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private String f67300a;
    @ColumnInfo(name = "MODULE_TAG")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private String f67301b;
    @ColumnInfo(name = "EXTRAS_TAG")
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private String f67302c;
    @ColumnInfo(name = "EXTRAS")

    /* renamed from: d  reason: collision with root package name */
    private String f67303d;

    public b() {
    }

    @Ignore
    public b(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
        this.f67300a = str;
        this.f67301b = str2;
        this.f67302c = str3;
        this.f67303d = str4;
    }

    @NonNull
    public String a() {
        return this.f67300a;
    }

    public String b() {
        return this.f67303d;
    }

    @NonNull
    public String c() {
        return this.f67302c;
    }

    @NonNull
    public String d() {
        return this.f67301b;
    }

    public void e(@NonNull String str) {
        this.f67300a = str;
    }

    public void f(String str) {
        this.f67303d = str;
    }

    public void g(@NonNull String str) {
        this.f67302c = str;
    }

    public void h(@NonNull String str) {
        this.f67301b = str;
    }
}
