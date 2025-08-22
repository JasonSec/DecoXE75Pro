package com.tplink.tpm5.component.quicksetup.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VoiceSupportFirmwareInfo {
    @SerializedName("support_models")
    private List<a> supportFirmwares;

    public static class a {
        @SerializedName("device_model")

        /* renamed from: a  reason: collision with root package name */
        private String f76457a;
        @SerializedName("hw_id")

        /* renamed from: b  reason: collision with root package name */
        private String f76458b;
        @SerializedName("min_ver")

        /* renamed from: c  reason: collision with root package name */
        private String f76459c;
        @SerializedName("oem_id")

        /* renamed from: d  reason: collision with root package name */
        private String f76460d;

        public String a() {
            return this.f76458b;
        }

        public String b() {
            return this.f76459c;
        }

        public String c() {
            return this.f76457a;
        }

        public String d() {
            return this.f76460d;
        }

        public void e(String str) {
            this.f76458b = str;
        }

        public void f(String str) {
            this.f76459c = str;
        }

        public void g(String str) {
            this.f76457a = str;
        }

        public void h(String str) {
            this.f76460d = str;
        }
    }

    public List<a> getSupportModels() {
        return this.supportFirmwares;
    }

    public void setSupportModels(List<a> list) {
        this.supportFirmwares = list;
    }
}
