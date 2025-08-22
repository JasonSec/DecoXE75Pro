package com.amazon.identity.auth.device.env;

import android.content.Context;
import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.authorization.Service;
import com.amazon.identity.auth.device.authorization.Stage;
import com.amazon.identity.auth.device.dataobject.AppInfo;

public class c extends a {
    static {
        Service service = Service.AUTHORIZATION;
        Stage stage = Stage.PROD;
        Region region = Region.NA;
        a.a(service, stage, false, region, "https://na.account.amazon.com");
        Region region2 = Region.EU;
        a.a(service, stage, false, region2, "https://eu.account.amazon.com");
        Region region3 = Region.FE;
        a.a(service, stage, false, region3, "https://apac.account.amazon.com");
        Service service2 = Service.PANDA;
        a.a(service2, stage, true, region, "https://api.sandbox.amazon.com");
        a.a(service2, stage, true, region2, "https://api.sandbox.amazon.co.uk");
        a.a(service2, stage, true, region3, "https://api-sandbox.amazon.co.jp");
        a.a(service2, stage, false, region, "https://api.amazon.com");
        a.a(service2, stage, false, region2, "https://api.amazon.co.uk");
        a.a(service2, stage, false, region3, "https://api.amazon.co.jp");
    }

    c(Context context, AppInfo appInfo) {
        super(context, appInfo);
        this.f17869a = Stage.PROD;
    }
}
