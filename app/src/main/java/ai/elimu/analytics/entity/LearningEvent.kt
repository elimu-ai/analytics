package ai.elimu.analytics.entity

import ai.elimu.model.v2.enums.analytics.research.ExperimentGroup
import ai.elimu.model.v2.enums.analytics.research.ResearchExperiment
import androidx.room.ColumnInfo
import androidx.room.Entity
import java.util.Calendar

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/LearningEvent.java
 */
@Entity
abstract class LearningEvent : BaseEntity() {
    lateinit var androidId: String

    lateinit var packageName: String

    /**
     * The `versionCode` of the app that reported the event. Defaults to `0` for events
     * reported by apps using an older version of the utils library.
     */
    @field:ColumnInfo(name = "versionCode")
    var packageVersion: Int = 0

    lateinit var timestamp: Calendar

    /**
     * Any additional data should be stored in the format of a JSON object.
     *
     * Example:
     * ```
     * {'video_playback_position_ms':27946}
     * ```
     */
    var additionalData: String? = null

    var researchExperiment: ResearchExperiment? = null

    var experimentGroup: ExperimentGroup? = null
}
