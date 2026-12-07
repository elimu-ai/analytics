package ai.elimu.analytics.dao

import ai.elimu.analytics.entity.NumeracyAssessmentEvent
import android.database.Cursor
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NumeracyAssessmentEventDao {
    @Insert
    fun insert(numeracyAssessmentEvent: NumeracyAssessmentEvent)

    @Query("SELECT * FROM NumeracyAssessmentEvent ORDER BY timestamp ASC")
    fun loadAllOrderedByTimestampAsc(): List<NumeracyAssessmentEvent>

    @Query("SELECT * FROM NumeracyAssessmentEvent ORDER BY timestamp DESC")
    fun loadAllOrderedByTimestampDesc(): Cursor

    @Query("SELECT COUNT(*) FROM NumeracyAssessmentEvent")
    fun getCount(): Int
}
