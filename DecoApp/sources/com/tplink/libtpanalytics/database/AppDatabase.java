package com.tplink.libtpanalytics.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.tplink.libtpanalytics.database.dao.e;
import vc.a;
import vc.b;
import vc.c;

@Database(entities = {b.class, c.class, a.class}, version = 4)
public abstract class AppDatabase extends RoomDatabase {
    public abstract com.tplink.libtpanalytics.database.dao.a Q();

    public abstract com.tplink.libtpanalytics.database.dao.c R();

    public abstract e S();
}
