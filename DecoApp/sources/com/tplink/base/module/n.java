package com.tplink.base.module;

import android.content.Context;
import android.text.TextUtils;
import bb.e;
import com.tplink.base.entity.roaming.RoamingParameter;
import com.tplink.base.entity.storage.StorageCommandMessage;
import com.tplink.base.entity.storage.StorageImageMessage;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.entity.storage.StorageSPMessage;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.q;
import com.tplink.base.util.z;
import java.util.List;

public class n {

    /* renamed from: c  reason: collision with root package name */
    private static final String f45217c = "tools_app_share";

    /* renamed from: a  reason: collision with root package name */
    private Context f45218a;

    /* renamed from: b  reason: collision with root package name */
    private e f45219b;

    public n(Context context) {
        this.f45218a = context;
        this.f45219b = new e(context, f45217c);
    }

    public n(Context context, String str) {
        this.f45218a = context;
        this.f45219b = new e(context, str);
    }

    public boolean A(String str) {
        StorageSPMessage storageSPMessage = (StorageSPMessage) q.f(str, StorageSPMessage.class);
        if (storageSPMessage == null) {
            return false;
        }
        z.L(this.f45219b, storageSPMessage.key, storageSPMessage.stringValue);
        return true;
    }

    public boolean B(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        if (storageRecordMessage == null) {
            return false;
        }
        z.S(this.f45218a, storageRecordMessage.f45012id, storageRecordMessage.record);
        return true;
    }

    public boolean a(String str) {
        StorageCommandMessage storageCommandMessage = (StorageCommandMessage) q.f(str, StorageCommandMessage.class);
        return storageCommandMessage != null && z.a(this.f45218a, storageCommandMessage.cmdName, storageCommandMessage.cmdContent);
    }

    public boolean b(String str) {
        StorageImageMessage storageImageMessage = (StorageImageMessage) q.f(str, StorageImageMessage.class);
        if (storageImageMessage == null) {
            return false;
        }
        z.g(this.f45218a, storageImageMessage.overdueIds);
        return true;
    }

    public boolean c(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        if (storageRecordMessage == null) {
            return false;
        }
        z.i(this.f45218a, storageRecordMessage.moduleName, storageRecordMessage.toolName, storageRecordMessage.recordType);
        return true;
    }

    public boolean d(String str) {
        StorageCommandMessage storageCommandMessage = (StorageCommandMessage) q.f(str, StorageCommandMessage.class);
        if (storageCommandMessage == null) {
            return false;
        }
        z.l(this.f45218a, storageCommandMessage.f45010id);
        return true;
    }

    public boolean e(String str) {
        StorageImageMessage storageImageMessage = (StorageImageMessage) q.f(str, StorageImageMessage.class);
        if (storageImageMessage == null) {
            return false;
        }
        z.m(this.f45218a, storageImageMessage.f45011id);
        return true;
    }

    public boolean f(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        if (storageRecordMessage == null) {
            return false;
        }
        z.n(this.f45218a, storageRecordMessage.f45012id);
        return true;
    }

    public boolean g(String str) {
        StorageCommandMessage storageCommandMessage = (StorageCommandMessage) q.f(str, StorageCommandMessage.class);
        return storageCommandMessage != null && z.o(this.f45218a, storageCommandMessage.f45010id, storageCommandMessage.cmdName, storageCommandMessage.cmdContent);
    }

    public List<StorageCommandMessage> h() {
        return z.s(this.f45218a);
    }

    public List<StorageImageMessage> i() {
        return z.q(this.f45218a);
    }

    public boolean j(String str) {
        StorageSPMessage storageSPMessage = (StorageSPMessage) q.f(str, StorageSPMessage.class);
        if (storageSPMessage != null) {
            return z.y(this.f45219b, storageSPMessage.key, storageSPMessage.boolValue.booleanValue());
        }
        return false;
    }

    public String k() {
        return z.C(this.f45219b, cb.e.f35638d);
    }

    public String l(Context context) {
        return z.u(context);
    }

    public List<StorageRecordMessage> m(StorageRecordMessage storageRecordMessage) {
        if (storageRecordMessage != null) {
            return z.w(this.f45218a, storageRecordMessage.moduleName, storageRecordMessage.toolName, storageRecordMessage.recordType);
        }
        return null;
    }

    public List<StorageRecordMessage> n(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        if (storageRecordMessage != null) {
            return z.w(this.f45218a, storageRecordMessage.moduleName, storageRecordMessage.toolName, storageRecordMessage.recordType);
        }
        return null;
    }

    public String o(Context context) {
        String C = z.C(this.f45219b, cb.e.f35640f);
        return TextUtils.isEmpty(C) ? q.b(new RoamingParameter(WifiUtil.w(context), 1, "32")) : C;
    }

    public String p(String str) {
        StorageSPMessage storageSPMessage = (StorageSPMessage) q.f(str, StorageSPMessage.class);
        return storageSPMessage != null ? z.C(this.f45219b, storageSPMessage.key) : "";
    }

    public String q(String str) {
        StorageImageMessage storageImageMessage = (StorageImageMessage) q.f(str, StorageImageMessage.class);
        return storageImageMessage != null ? q.b(z.D(this.f45218a, storageImageMessage.url)) : "";
    }

    public String r(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        return storageRecordMessage != null ? z.E(this.f45218a, storageRecordMessage.f45012id) : "";
    }

    public boolean s(String str) {
        StorageImageMessage storageImageMessage = (StorageImageMessage) q.f(str, StorageImageMessage.class);
        if (storageImageMessage == null) {
            return false;
        }
        z.F(this.f45218a, storageImageMessage.url, storageImageMessage.path);
        return true;
    }

    public boolean t(Context context, String str) {
        return z.G(context, str);
    }

    public boolean u(StorageRecordMessage storageRecordMessage) {
        if (storageRecordMessage == null) {
            return false;
        }
        z.H(this.f45218a, storageRecordMessage.moduleName, storageRecordMessage.toolName, storageRecordMessage.recordType, storageRecordMessage.record);
        return true;
    }

    public boolean v(String str) {
        StorageRecordMessage storageRecordMessage = (StorageRecordMessage) q.f(str, StorageRecordMessage.class);
        if (storageRecordMessage == null) {
            return false;
        }
        z.H(this.f45218a, storageRecordMessage.moduleName, storageRecordMessage.toolName, storageRecordMessage.recordType, storageRecordMessage.record);
        return true;
    }

    public boolean w(String str) {
        StorageSPMessage storageSPMessage = (StorageSPMessage) q.f(str, StorageSPMessage.class);
        if (storageSPMessage == null) {
            return false;
        }
        z.I(this.f45219b, storageSPMessage.key, storageSPMessage.boolValue.booleanValue());
        return true;
    }

    public void x(String str) {
        z.L(this.f45219b, cb.e.f35638d, str);
    }

    public void y(String str) {
        z.L(this.f45219b, cb.e.f35640f, str);
    }

    public void z(String str) {
        z.L(this.f45219b, cb.e.f35641g, str);
    }
}
