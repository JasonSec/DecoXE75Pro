package com.tplink.libtputility.serialize;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class a {
    public static <T extends Serializable> T a(T t10) {
        T t11;
        Exception e10;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(t10);
            objectOutputStream.close();
            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            t11 = (Serializable) objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (Exception e11) {
                e10 = e11;
            }
        } catch (Exception e12) {
            e10 = e12;
            t11 = null;
            td.a.f(e10.toString());
            return t11;
        }
        return t11;
    }
}
