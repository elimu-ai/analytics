package ai.elimu.analytics.entity

import ai.elimu.model.v2.enums.content.NumeracySkill
import androidx.room.Entity

/**
 * https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/NumeracyAssessmentEvent.java
 */
@Entity
class NumeracyAssessmentEvent : AssessmentEvent() {
    lateinit var numeracySkill: NumeracySkill

    lateinit var numberValues: List<Int>
}
