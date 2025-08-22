package com.tplink.apps.network.tapo.transport.remote.MultiRequest;

import com.tplink.apps.network.tapo.b;
import java.util.ArrayList;
import java.util.List;

public class RequestMethod {
    private static List<String> NOT_MULTI_REQUEST;
    private static List<String> NOT_REPLACE;
    private static List<String> REPLACE_COMBINE;
    private static List<String> REPLACE_DIRECT;

    public enum RequestMethodType {
        REPLACE_DIRECT_TYPE,
        REPLACE_COMBINE_TYPE,
        NOT_REPLACE_TYPE,
        NOT_MULTI_REQUEST_TYPE
    }

    public static RequestMethodType getRequestType(String str) {
        return REPLACE_DIRECT.contains(str) ? RequestMethodType.REPLACE_DIRECT_TYPE : REPLACE_COMBINE.contains(str) ? RequestMethodType.REPLACE_COMBINE_TYPE : RequestMethodType.NOT_REPLACE_TYPE;
    }

    public static void init() {
        initReplaceDirectList();
        initReplaceCombine();
        initNotReplace();
        initNotMultiRequest();
    }

    private static void initNotMultiRequest() {
        List<String> list = NOT_MULTI_REQUEST;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            NOT_MULTI_REQUEST = arrayList;
            arrayList.add(b.C0382b.O);
            NOT_MULTI_REQUEST.add(b.C0382b.f44734f);
            NOT_MULTI_REQUEST.add(b.C0382b.f44735g);
            NOT_MULTI_REQUEST.add(b.C0382b.f44737i);
            NOT_MULTI_REQUEST.add(b.C0382b.f44739k);
            NOT_MULTI_REQUEST.add(b.C0382b.f44742n);
            NOT_MULTI_REQUEST.add(b.C0382b.f44746r);
            NOT_MULTI_REQUEST.add(b.C0382b.f44749u);
        }
    }

    private static void initNotReplace() {
        List<String> list = NOT_REPLACE;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            NOT_REPLACE = arrayList;
            arrayList.add(b.C0382b.f44734f);
            NOT_REPLACE.add(b.C0382b.f44735g);
            NOT_REPLACE.add(b.C0382b.f44737i);
            NOT_REPLACE.add(b.C0382b.f44739k);
            NOT_REPLACE.add(b.C0382b.f44742n);
            NOT_REPLACE.add(b.C0382b.f44746r);
            NOT_REPLACE.add(b.C0382b.f44750v);
            NOT_REPLACE.add(b.C0382b.f44751w);
            NOT_REPLACE.add(b.C0382b.f44752x);
            NOT_REPLACE.add(b.C0382b.C);
            NOT_REPLACE.add(b.C0382b.E);
            NOT_REPLACE.add(b.C0382b.F);
            NOT_REPLACE.add(b.C0382b.G);
            NOT_REPLACE.add(b.C0382b.I);
            NOT_REPLACE.add("edit_antitheft _rule");
            NOT_REPLACE.add("remove_antitheft _rules");
        }
    }

    private static void initReplaceCombine() {
        List<String> list = REPLACE_COMBINE;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            REPLACE_COMBINE = arrayList;
            arrayList.add(b.C0382b.f44733e);
            REPLACE_COMBINE.add(b.C0382b.f44744p);
            REPLACE_COMBINE.add(b.C0382b.f44753y);
            REPLACE_COMBINE.add(b.C0382b.L);
        }
    }

    private static void initReplaceDirectList() {
        List<String> list = REPLACE_DIRECT;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            REPLACE_DIRECT = arrayList;
            arrayList.add(b.C0382b.f44730b);
            REPLACE_DIRECT.add(b.C0382b.f44731c);
            REPLACE_DIRECT.add(b.C0382b.f44736h);
            REPLACE_DIRECT.add(b.C0382b.f44738j);
            REPLACE_DIRECT.add(b.C0382b.f44740l);
            REPLACE_DIRECT.add(b.C0382b.f44741m);
            REPLACE_DIRECT.add(b.C0382b.f44743o);
            REPLACE_DIRECT.add(b.C0382b.f44745q);
            REPLACE_DIRECT.add(b.C0382b.f44749u);
            REPLACE_DIRECT.add(b.C0382b.f44754z);
            REPLACE_DIRECT.add(b.C0382b.A);
            REPLACE_DIRECT.add(b.C0382b.B);
            REPLACE_DIRECT.add(b.C0382b.D);
            REPLACE_DIRECT.add(b.C0382b.H);
        }
    }

    public static boolean isSupportMultiRequest(String str) {
        return !NOT_MULTI_REQUEST.contains(str);
    }
}
