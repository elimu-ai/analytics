package ai.elimu.analytics.dao

import ai.elimu.analytics.entity.LiteracyAssessmentEvent
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import android.database.Cursor
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface LiteracyAssessmentEventDao {
    @Insert
    fun insert(literacyAssessmentEvent: LiteracyAssessmentEvent)

    @Query("SELECT * FROM LiteracyAssessmentEvent ORDER BY timestamp ASC")
    fun loadAllOrderedByTimestampAsc(): List<LiteracyAssessmentEvent>

    @Query("SELECT * FROM LiteracyAssessmentEvent ORDER BY timestamp DESC")
    fun loadAllOrderedByTimestampDesc(): Cursor

    @Query("SELECT * FROM LiteracyAssessmentEvent WHERE literacySkill = :literacySkill AND contentType = :contentType AND contentIds = :contentIds ORDER BY timestamp DESC")
    fun loadAllByContentIds(literacySkill: LiteracySkill, contentType: ContentType, contentIds: String): Cursor

    @Query("SELECT COUNT(*) FROM LiteracyAssessmentEvent")
    fun getCount(): Int
}
