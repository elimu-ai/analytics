package ai.elimu.analytics.utils

import ai.elimu.analytics.utils.converter.CursorToLiteracyAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumberLearningEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumeracyAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToVideoLearningEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToWordLearningEventGsonConverter
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.analytics.LiteracyAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.NumberLearningEventGson
import ai.elimu.model.v2.gson.analytics.NumeracyAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.VideoLearningEventGson
import ai.elimu.model.v2.gson.analytics.WordLearningEventGson
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.core.net.toUri

object EventProviderUtil {
    
    private const val TAG = "EventProviderUtil"

    fun getLiteracyAssessmentEventGsons(literacySkill: LiteracySkill, contentIds: List<Long>, contentType: ContentType, context: Context, analyticsApplicationId: String): List<LiteracyAssessmentEventGson> {
        Log.i(TAG, "getLiteracyAssessmentEventGsons")

        val contentIdsAsString = contentIds.joinToString(",")
        Log.i(TAG, "contentIdsAsString: ${contentIdsAsString}")

        val assessmentEventGsons: MutableList<LiteracyAssessmentEventGson> = ArrayList()

        val assessmentEventsUri = ("content://${analyticsApplicationId}.provider.literacy_assessment_event_provider/events/${literacySkill}/${contentIdsAsString}/${contentType}").toUri()
        Log.i(TAG, "assessmentEventsUri: ${assessmentEventsUri}")

        val assessmentEventsCursor = context.contentResolver.query(assessmentEventsUri, null, null, null, null)
        Log.i(TAG, "assessmentEventsCursor: ${assessmentEventsCursor}")
        if (assessmentEventsCursor == null) {
            Log.e(TAG, "assessmentEventsCursor == null")
            Toast.makeText(context, "assessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "assessmentEventsCursor.count: " + assessmentEventsCursor.count)
            if (assessmentEventsCursor.count == 0) {
                Log.e(TAG, "assessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    assessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val assessmentEventGson = CursorToLiteracyAssessmentEventGsonConverter.getLiteracyAssessmentEventGson(assessmentEventsCursor)

                    assessmentEventGsons.add(assessmentEventGson)

                    isLast = assessmentEventsCursor.isLast
                }

                assessmentEventsCursor.close()
                Log.i(TAG, "assessmentEventsCursor.isClosed: " + assessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "assessmentEventGsons.size: " + assessmentEventGsons.size)

        return assessmentEventGsons
    }

    fun getNumeracyAssessmentEventGsons(numeracySkill: NumeracySkill, numberValues: List<Int>, context: Context, analyticsApplicationId: String): List<NumeracyAssessmentEventGson> {
        Log.i(TAG, "getNumeracyAssessmentEventGsons")

        val numberValuesAsString = numberValues.joinToString(",")
        Log.i(TAG, "numberValuesAsString: ${numberValuesAsString}")

        val assessmentEventGsons: MutableList<NumeracyAssessmentEventGson> = ArrayList()

        val assessmentEventsUri = ("content://${analyticsApplicationId}.provider.numeracy_assessment_event_provider/events/${numeracySkill}/${numberValuesAsString}").toUri()
        Log.i(TAG, "assessmentEventsUri: ${assessmentEventsUri}")

        val assessmentEventsCursor = context.contentResolver.query(assessmentEventsUri, null, null, null, null)
        Log.i(TAG, "assessmentEventsCursor: ${assessmentEventsCursor}")
        if (assessmentEventsCursor == null) {
            Log.e(TAG, "assessmentEventsCursor == null")
            Toast.makeText(context, "assessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "assessmentEventsCursor.count: " + assessmentEventsCursor.count)
            if (assessmentEventsCursor.count == 0) {
                Log.e(TAG, "assessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    assessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val assessmentEventGson = CursorToNumeracyAssessmentEventGsonConverter.getNumeracyAssessmentEventGson(assessmentEventsCursor)

                    assessmentEventGsons.add(assessmentEventGson)

                    isLast = assessmentEventsCursor.isLast
                }

                assessmentEventsCursor.close()
                Log.i(TAG, "assessmentEventsCursor.isClosed: " + assessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "assessmentEventGsons.size: " + assessmentEventGsons.size)

        return assessmentEventGsons
    }

    fun getWordLearningEventGsons(context: Context, analyticsApplicationId: String): List<WordLearningEventGson> {
        Log.i(TAG, "getWordLearningEventGsons")

        val wordLearningEventGsons: MutableList<WordLearningEventGson> = ArrayList()

        val wordLearningEventsUri =
            "content://$analyticsApplicationId.provider.word_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "wordLearningEventsUri: $wordLearningEventsUri"
        )
        val wordLearningEventsCursor =
            context.contentResolver.query(wordLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordLearningEventsCursor: $wordLearningEventsCursor"
        )
        if (wordLearningEventsCursor == null) {
            Log.e(TAG, "wordLearningEventsCursor == null")
            Toast.makeText(context, "wordLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordLearningEventsCursor.getCount(): " + wordLearningEventsCursor.count
            )
            if (wordLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordLearningEventGson =
                        CursorToWordLearningEventGsonConverter.getWordLearningEventGson(
                            wordLearningEventsCursor
                        )

                    wordLearningEventGsons.add(wordLearningEventGson)

                    isLast = wordLearningEventsCursor.isLast
                }

                wordLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "wordLearningEventsCursor.isClosed(): " + wordLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "wordLearningEventGsons.size(): " + wordLearningEventGsons.size
        )

        return wordLearningEventGsons
    }

    fun getIdsOfWordsInWordLearningEvents(context: Context, analyticsApplicationId: String): Set<Long> {
        Log.i(TAG, "getIdsOfWordsInWordLearningEvents")

        val wordIdsSet: MutableSet<Long> = HashSet()

        val wordLearningEventsUri =
            "content://$analyticsApplicationId.provider.word_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "wordLearningEventsUri: $wordLearningEventsUri"
        )
        val wordLearningEventsCursor =
            context.contentResolver.query(wordLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordLearningEventsCursor: $wordLearningEventsCursor"
        )
        if (wordLearningEventsCursor == null) {
            Log.e(TAG, "wordLearningEventsCursor == null")
            Toast.makeText(context, "wordLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordLearningEventsCursor.getCount(): " + wordLearningEventsCursor.count
            )
            if (wordLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordLearningEventGson =
                        CursorToWordLearningEventGsonConverter.getWordLearningEventGson(
                            wordLearningEventsCursor
                        )

                    wordIdsSet.add(wordLearningEventGson.wordId)

                    isLast = wordLearningEventsCursor.isLast
                }

                wordLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "wordLearningEventsCursor.isClosed(): " + wordLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(TAG, "wordIdsSet.size(): " + wordIdsSet.size)

        return wordIdsSet
    }

    fun getVideoLearningEventGSONs(context: Context, analyticsApplicationId: String): List<VideoLearningEventGson> {
        Log.i(TAG, "getVideoLearningEventGSONs")

        val videoLearningEventGSONs: MutableList<VideoLearningEventGson> = ArrayList()

        val videoLearningEventsUri =
            "content://$analyticsApplicationId.provider.video_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "videoLearningEventsUri: $videoLearningEventsUri"
        )
        val videoLearningEventsCursor =
            context.contentResolver.query(videoLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "videoLearningEventsCursor: $videoLearningEventsCursor"
        )
        if (videoLearningEventsCursor == null) {
            Log.e(TAG, "videoLearningEventsCursor == null")
            Toast.makeText(context, "videoLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "videoLearningEventsCursor.getCount(): " + videoLearningEventsCursor.count
            )
            if (videoLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "videoLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    videoLearningEventsCursor.moveToNext()

                    // Convert from Room to GSON
                    val videoLearningEventGSON =
                        CursorToVideoLearningEventGsonConverter.getVideoLearningEventGSON(
                            videoLearningEventsCursor
                        )

                    videoLearningEventGSONs.add(videoLearningEventGSON)

                    isLast = videoLearningEventsCursor.isLast
                }

                videoLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "videoLearningEventsCursor.isClosed(): " + videoLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "videoLearningEventGSONs.size(): " + videoLearningEventGSONs.size
        )

        return videoLearningEventGSONs
    }

    fun getNumberLearningEventGSONs(context: Context, analyticsApplicationId: String): List<NumberLearningEventGson> {
        Log.i(TAG, "getNumberLearningEventGSONs")

        val numberLearningEventGSONs: MutableList<NumberLearningEventGson> = ArrayList()

        val numberLearningEventsUri =
            "content://$analyticsApplicationId.provider.number_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "numberLearningEventsUri: $numberLearningEventsUri"
        )
        val numberLearningEventsCursor =
            context.contentResolver.query(numberLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "numberLearningEventsCursor: $numberLearningEventsCursor"
        )
        if (numberLearningEventsCursor == null) {
            Log.e(TAG, "numberLearningEventsCursor == null")
            Toast.makeText(context, "numberLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "numberLearningEventsCursor.getCount(): " + numberLearningEventsCursor.count
            )
            if (numberLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "numberLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    numberLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val numberLearningEventGson =
                        CursorToNumberLearningEventGsonConverter.getNumberLearningEventGson(
                            numberLearningEventsCursor
                        )

                    numberLearningEventGSONs.add(numberLearningEventGson)

                    isLast = numberLearningEventsCursor.isLast
                }

                numberLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "numberLearningEventsCursor.isClosed(): " + numberLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "numberLearningEventsCursor.size(): " + numberLearningEventGSONs.size
        )

        return numberLearningEventGSONs
    }
}
