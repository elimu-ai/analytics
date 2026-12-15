package ai.elimu.analytics.dao

import ai.elimu.analytics.entity.NumeracyAssessmentEvent
import ai.elimu.model.v2.enums.content.NumeracySkill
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

    @Query("SELECT * FROM NumeracyAssessmentEvent WHERE numeracySkill = :numeracySkill ORDER BY timestamp DESC")
    fun loadAllBySkill(numeracySkill: NumeracySkill): Cursor

    @Query("SELECT * FROM NumeracyAssessmentEvent WHERE numeracySkill = :numeracySkill AND numberValues = :numberValues ORDER BY timestamp DESC")
    fun loadAllByNumberValues(numeracySkill: NumeracySkill, numberValues: String): Cursor

    @Query("SELECT COUNT(*) FROM NumeracyAssessmentEvent")
    fun getCount(): Int
}
