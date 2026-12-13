package ai.elimu.analytics.utils

import ai.elimu.analytics.utils.converter.CursorToLiteracyAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumeracyAssessmentEventGsonConverter
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.analytics.LiteracyAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.NumeracyAssessmentEventGson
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
}
