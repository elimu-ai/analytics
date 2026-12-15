package ai.elimu.analytics.entity

import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import androidx.room.Entity

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/LiteracyAssessmentEvent.java
 */
@Entity
class LiteracyAssessmentEvent : AssessmentEvent() {
    lateinit var literacySkill: LiteracySkill

    /**
     * The sequence of content IDs. E.g. `[22]` for representing one Word, and `[22,26,19]` for
     * representing three Words.
     *
     * This field might not be included, e.g. if the event occurred in a 3rd-party app that did not
     * load the content from the elimu.ai Content Provider. In that case, this field will be {@code null}.
     */
    var contentIds: List<Long>? = null

    /**
     * If the [contentIds] field has been set, its content type also needs to be stored. This is
     * because we want to be able to query assessment events for a specific content type.
     */
    var contentType: ContentType? = null
}
