package com.tplink.tpm5.component.more.scaffold.repository.bo;

import androidx.appsearch.app.AppSearchSchema;
import androidx.appsearch.app.e;
import androidx.appsearch.app.g;
import androidx.appsearch.exceptions.AppSearchException;

/* renamed from: com.tplink.tpm5.component.more.scaffold.repository.bo.$$__AppSearch__SearchModule  reason: invalid class name */
public class C$$__AppSearch__SearchModule implements e<SearchModule> {
    public static final String SCHEMA_NAME = "SearchModule";

    public SearchModule fromGenericDocument(g gVar) throws AppSearchException {
        String g10 = gVar.g();
        String i10 = gVar.i();
        int z10 = gVar.z();
        String[] w10 = gVar.w("module");
        String str = (w10 == null || w10.length == 0) ? null : w10[0];
        String[] w11 = gVar.w("moduleName");
        String str2 = (w11 == null || w11.length == 0) ? null : w11[0];
        String[] w12 = gVar.w("moduleDes");
        String str3 = (w12 == null || w12.length == 0) ? null : w12[0];
        String[] w13 = gVar.w("fatherModule");
        return new SearchModule(i10, g10, z10, str, str2, str3, (w13 == null || w13.length == 0) ? null : w13[0], gVar.k("isClick"));
    }

    public AppSearchSchema getSchema() throws AppSearchException {
        return new AppSearchSchema.b(SCHEMA_NAME).a(new AppSearchSchema.StringPropertyConfig.a("module").b(2).d(0).c(0).a()).a(new AppSearchSchema.StringPropertyConfig.a("moduleName").b(2).d(1).c(2).a()).a(new AppSearchSchema.StringPropertyConfig.a("moduleDes").b(2).d(0).c(0).a()).a(new AppSearchSchema.StringPropertyConfig.a("fatherModule").b(2).d(0).c(0).a()).a(new AppSearchSchema.a.C0015a("isClick").b(2).a()).b();
    }

    public String getSchemaName() {
        return SCHEMA_NAME;
    }

    public g toGenericDocument(SearchModule searchModule) throws AppSearchException {
        g.a aVar = new g.a(searchModule.getNamespace(), searchModule.getId(), SCHEMA_NAME);
        aVar.t(searchModule.getScore());
        String module = searchModule.getModule();
        if (module != null) {
            aVar.r("module", module);
        }
        String moduleName = searchModule.getModuleName();
        if (moduleName != null) {
            aVar.r("moduleName", moduleName);
        }
        String moduleDes = searchModule.getModuleDes();
        if (moduleDes != null) {
            aVar.r("moduleDes", moduleDes);
        }
        String fatherModule = searchModule.getFatherModule();
        if (fatherModule != null) {
            aVar.r("fatherModule", fatherModule);
        }
        aVar.m("isClick", searchModule.isClick());
        return aVar.a();
    }
}
