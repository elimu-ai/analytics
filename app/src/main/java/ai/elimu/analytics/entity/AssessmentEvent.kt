package ai.elimu.analytics.entity

import ai.elimu.model.v2.enums.analytics.research.ExperimentGroup
import ai.elimu.model.v2.enums.analytics.research.ResearchExperiment
import androidx.room.ColumnInfo
import androidx.room.Entity
import java.util.Calendar

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/AssessmentEvent.java
 */
@Entity
abstract class AssessmentEvent : BaseEntity() {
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
     * A value in the range [0.0, 1.0].
     */
    var masteryScore: Float = -1f

    /**
     * The number of milliseconds passed between the student opening the assessment task
     * and submitting a response. E.g. `15000`.
     */
    var timeSpentMs: Long = 0L

    /**
     * Any additional data should be stored in the format of a JSON object.
     *
     * Example:
     * ```
     * {'word_ids_presented':[1,2,3],'word_id_selected':[2]}
     * ```
     */
    var additionalData: String? = null

    lateinit var researchExperiment: ResearchExperiment

    lateinit var experimentGroup: ExperimentGroup
}
