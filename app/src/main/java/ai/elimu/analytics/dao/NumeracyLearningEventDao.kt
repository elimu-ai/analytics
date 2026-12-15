package ai.elimu.analytics.dao

import ai.elimu.analytics.entity.NumeracyLearningEvent
import android.database.Cursor
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NumeracyLearningEventDao {
    @Insert
    fun insert(numeracyLearningEvent: NumeracyLearningEvent)

    @Query("SELECT * FROM NumeracyLearningEvent ORDER BY timestamp ASC")
    fun loadAllOrderedByTimestampAsc(): List<NumeracyLearningEvent>

    @Query("SELECT * FROM NumeracyLearningEvent ORDER BY timestamp DESC")
    fun loadAllOrderedByTimestampDesc(): Cursor

    @Query("SELECT COUNT(*) FROM NumeracyLearningEvent")
    fun getCount(): Int
}
