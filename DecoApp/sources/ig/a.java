package ig;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f67033a;
    @JsonAdapter(Base64TypeAdapter.class)

    /* renamed from: b  reason: collision with root package name */
    private String f67034b;
    @SerializedName("client_type")

    /* renamed from: c  reason: collision with root package name */
    private String f67035c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67036d;

    /* renamed from: e  reason: collision with root package name */
    private EnumIotCategoryType f67037e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f67038f;

    /* renamed from: g  reason: collision with root package name */
    private String f67039g;

    /* renamed from: h  reason: collision with root package name */
    private ClientSampleModel f67040h;

    public a() {
    }

    public a(String str, String str2, String str3, boolean z10, EnumIotCategoryType enumIotCategoryType, Integer num) {
        this.f67033a = str;
        this.f67034b = str2;
        this.f67035c = str3;
        this.f67036d = z10;
        this.f67037e = enumIotCategoryType;
        this.f67038f = num;
    }

    public a(String str, String str2, String str3, boolean z10, String str4) {
        this.f67033a = str;
        this.f67034b = str2;
        this.f67035c = str3;
        this.f67036d = z10;
        this.f67039g = str4;
    }

    public EnumIotCategoryType a() {
        return this.f67037e;
    }

    public ClientSampleModel b() {
        return this.f67040h;
    }

    public String c() {
        return this.f67035c;
    }

    public String d() {
        return this.f67039g;
    }

    public String e() {
        return this.f67033a;
    }

    public String f() {
        return this.f67034b;
    }

    public Integer g() {
        return this.f67038f;
    }

    public boolean h() {
        return this.f67036d;
    }

    public void i(EnumIotCategoryType enumIotCategoryType) {
        this.f67037e = enumIotCategoryType;
    }

    public void j(ClientSampleModel clientSampleModel) {
        this.f67040h = clientSampleModel;
    }

    public void k(String str) {
        this.f67035c = str;
    }

    public void l(String str) {
        this.f67039g = str;
    }

    public void m(String str) {
        this.f67033a = str;
    }

    public void n(String str) {
        this.f67034b = str;
    }

    public void o(boolean z10) {
        this.f67036d = z10;
    }

    public void p(Integer num) {
        this.f67038f = num;
    }
}
