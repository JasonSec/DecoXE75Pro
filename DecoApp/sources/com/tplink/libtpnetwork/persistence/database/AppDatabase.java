package com.tplink.libtpnetwork.persistence.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.tplink.libtpnetwork.persistence.database.dao.d;
import com.tplink.libtpnetwork.persistence.database.dao.f;
import md.a;
import md.b;
import md.c;

@Database(entities = {a.class, b.class, c.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    /* renamed from: q  reason: collision with root package name */
    public static AppDatabase f56747q;

    public abstract com.tplink.libtpnetwork.persistence.database.dao.b Q();

    public abstract d R();

    public abstract f S();
}
