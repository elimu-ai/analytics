package ai.elimu.analytics.entity

import ai.elimu.model.v2.enums.content.NumeracySkill
import androidx.room.Entity

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/NumeracyLearningEvent.java
 */
@Entity
class NumeracyLearningEvent : LearningEvent() {
    lateinit var numeracySkill: NumeracySkill
}
