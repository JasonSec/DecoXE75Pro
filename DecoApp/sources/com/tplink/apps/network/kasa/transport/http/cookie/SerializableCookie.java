package com.tplink.apps.network.kasa.transport.http.cookie;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.m;

public class SerializableCookie implements Serializable {
    private static final long serialVersionUID = 6374381828722046732L;
    private transient m clientCookie;
    private final transient m cookie;

    public SerializableCookie(m mVar) {
        this.cookie = mVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        long readLong = objectInputStream.readLong();
        String str = (String) objectInputStream.readObject();
        boolean readBoolean = objectInputStream.readBoolean();
        boolean readBoolean2 = objectInputStream.readBoolean();
        boolean readBoolean3 = objectInputStream.readBoolean();
        objectInputStream.readBoolean();
        m.a h10 = new m.a().g((String) objectInputStream.readObject()).j((String) objectInputStream.readObject()).d(readLong).h((String) objectInputStream.readObject());
        if (readBoolean3) {
            h10.e(str);
        } else {
            h10.b(str);
        }
        if (readBoolean) {
            h10.i();
        }
        if (readBoolean2) {
            h10.f();
        }
        this.clientCookie = h10.a();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookie.h());
        objectOutputStream.writeObject(this.cookie.t());
        objectOutputStream.writeLong(this.cookie.d());
        objectOutputStream.writeObject(this.cookie.b());
        objectOutputStream.writeObject(this.cookie.o());
        objectOutputStream.writeBoolean(this.cookie.r());
        objectOutputStream.writeBoolean(this.cookie.f());
        objectOutputStream.writeBoolean(this.cookie.e());
        objectOutputStream.writeBoolean(this.cookie.q());
    }

    public m getCookie() {
        m mVar = this.cookie;
        m mVar2 = this.clientCookie;
        return mVar2 != null ? mVar2 : mVar;
    }
}
