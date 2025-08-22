package uf;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusWhiteListBean;

public class b {
    @SerializedName("white_list")

    /* renamed from: a  reason: collision with root package name */
    private AntivirusWhiteListBean f68131a;

    public b() {
    }

    public b(AntivirusWhiteListBean antivirusWhiteListBean) {
        this.f68131a = antivirusWhiteListBean;
    }

    public AntivirusWhiteListBean a() {
        return this.f68131a;
    }

    public void b(AntivirusWhiteListBean antivirusWhiteListBean) {
        this.f68131a = antivirusWhiteListBean;
    }
}
