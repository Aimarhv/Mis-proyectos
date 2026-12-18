package com.ikasle.androidadibideaiigo;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ErabiltzaileaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void txertatu(Erabiltzailea erabiltzailea);

    @Query("SELECT * FROM Erabiltzaileak ORDER BY kodea")
    List<Erabiltzailea> guztiak();

    @Query("DELETE FROM Erabiltzaileak")
    void ezabatuGuztiak();
}
