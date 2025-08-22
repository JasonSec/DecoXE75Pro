package com.tplink.libtpanalytics.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface a {
    @Query("DELETE FROM ENCRYPT")
    void a();

    @Query("SELECT * FROM ENCRYPT")
    List<vc.a> c();

    @Insert(onConflict = 1)
    void d(vc.a... aVarArr);
}
