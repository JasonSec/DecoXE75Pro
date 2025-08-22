package md;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;

@Entity(primaryKeys = {"NETWORK_KEY", "MODULE_TAG", "EXTRAS_TAG"}, tableName = "NETWORK_MODULE_INFO")
public class c {
    @ColumnInfo(name = "NETWORK_KEY")
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private String f67304a;
    @ColumnInfo(name = "MODULE_TAG")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private String f67305b;
    @ColumnInfo(name = "EXTRAS_TAG")
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private String f67306c;
    @ColumnInfo(name = "EXTRAS")

    /* renamed from: d  reason: collision with root package name */
    private String f67307d;
    @ColumnInfo(name = "NETWORK_GROUP_ID")

    /* renamed from: e  reason: collision with root package name */
    private String f67308e;
    @ColumnInfo(name = "NETWORK_MASTER_DEVICE_ID")

    /* renamed from: f  reason: collision with root package name */
    private String f67309f;

    public c() {
    }

    @Ignore
    public c(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
        this.f67304a = str;
        this.f67305b = str2;
        this.f67306c = str3;
        this.f67307d = str4;
    }

    public String a() {
        return this.f67307d;
    }

    @NonNull
    public String b() {
        return this.f67306c;
    }

    @NonNull
    public String c() {
        return this.f67305b;
    }

    public String d() {
        return this.f67308e;
    }

    @NonNull
    public String e() {
        return this.f67304a;
    }

    public String f() {
        return this.f67309f;
    }

    public void g(String str) {
        this.f67307d = str;
    }

    public void h(@NonNull String str) {
        this.f67306c = str;
    }

    public void i(@NonNull String str) {
        this.f67305b = str;
    }

    public void j(String str) {
        this.f67308e = str;
    }

    public void k(@NonNull String str) {
        this.f67304a = str;
    }

    public void l(String str) {
        this.f67309f = str;
    }
}
