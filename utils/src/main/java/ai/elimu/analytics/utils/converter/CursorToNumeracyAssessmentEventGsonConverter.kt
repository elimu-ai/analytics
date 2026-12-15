package ai.elimu.analytics.utils.converter

import ai.elimu.analytics.utils.BundleKeys
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.analytics.NumeracyAssessmentEventGson
import android.database.Cursor
import android.util.Log
import java.util.Calendar

/**
 * Converts from [Cursor] to [NumeracyAssessmentEventGson] to make it easier for 3rd-party apps 
 * to interact with the database `Cursor` in the `:app` module.
 */
object CursorToNumeracyAssessmentEventGsonConverter {

    private val TAG = CursorToNumeracyAssessmentEventGsonConverter::class.java.name

    @JvmStatic
    fun getNumeracyAssessmentEventGson(cursor: Cursor): NumeracyAssessmentEventGson {
        Log.i(TAG, "getNumeracyAssessmentEventGson")

        Log.i(TAG,"cursor.columnNames.contentToString(): " + cursor.columnNames.contentToString())

        val bundle = cursor.extras
        Log.i(TAG, "bundle: ${bundle}")
        Log.i(TAG, "bundle version_code: ${bundle.getInt("version_code")}")

        val numeracyAssessmentEventGson = NumeracyAssessmentEventGson()

        val columnNameId = bundle.getString(BundleKeys.KEY_ID);
        val columnId: Int = cursor.getColumnIndexOrThrow(columnNameId)
        val id: Long = cursor.getLong(columnId)
        Log.i(TAG, "id: ${id}")
        numeracyAssessmentEventGson.id = id

        val columnNameAndroidId = bundle.getString(BundleKeys.KEY_ANDROID_ID)
        val columnAndroidId: Int = cursor.getColumnIndexOrThrow(columnNameAndroidId)
        val androidId: String = cursor.getString(columnAndroidId)
        Log.i(TAG, "androidId: \"${androidId}\"")
        numeracyAssessmentEventGson.androidId = androidId

        val columnNamePackageName = bundle.getString(BundleKeys.KEY_PACKAGE_NAME)
        val columnPackageName = cursor.getColumnIndexOrThrow(columnNamePackageName)
        val packageName: String = cursor.getString(columnPackageName)
        Log.i(TAG, "packageName: \"${packageName}\"")
        numeracyAssessmentEventGson.packageName = packageName

        val columnNameTimestamp = bundle.getString(BundleKeys.KEY_TIMESTAMP)
        val columnTimestamp = cursor.getColumnIndexOrThrow(columnNameTimestamp)
        val timestampAsLong = cursor.getLong(columnTimestamp)
        Log.i(TAG, "timestampAsLong: ${timestampAsLong}")
        val timestamp: Calendar = Calendar.getInstance()
        timestamp.timeInMillis = timestampAsLong
        Log.i(TAG, "timestamp.time: " + timestamp.time)
        numeracyAssessmentEventGson.timestamp = timestamp

        val columnNameMasteryScore = bundle.getString(BundleKeys.KEY_MASTERY_SCORE)
        val columnMasteryScore = cursor.getColumnIndexOrThrow(columnNameMasteryScore)
        val masteryScore: Float = cursor.getFloat(columnMasteryScore)
        Log.i(TAG, "masteryScore: ${masteryScore}")
        numeracyAssessmentEventGson.masteryScore = masteryScore

        val columnNameTimeSpentMs = bundle.getString(BundleKeys.KEY_TIME_SPENT_MS)
        val columnTimeSpentMs = cursor.getColumnIndexOrThrow(columnNameTimeSpentMs)
        val timeSpentMs: Long = cursor.getLong(columnTimeSpentMs)
        Log.i(TAG, "timeSpentMs: ${timeSpentMs}")
        numeracyAssessmentEventGson.timeSpentMs = timeSpentMs

        val columnNameAdditionalData = bundle.getString(BundleKeys.KEY_ADDITIONAL_DATA)
        val columnAdditionalData: Int = cursor.getColumnIndex(columnNameAdditionalData)
        if (columnAdditionalData != -1) {
            val additionalData: String? = cursor.getString(columnAdditionalData)
            Log.i(TAG, "additionalData: \"${additionalData}\"")
            numeracyAssessmentEventGson.additionalData = additionalData
        }

        val columnNameNumeracySkill = bundle.getString(BundleKeys.KEY_NUMERACY_SKILL)
        val columnNumeracySkill: Int = cursor.getColumnIndex(columnNameNumeracySkill)
        val numeracySkill: NumeracySkill = NumeracySkill.valueOf(cursor.getString(columnNumeracySkill))
        Log.i(TAG, "numeracySkill: ${numeracySkill}")
        numeracyAssessmentEventGson.numeracySkill = numeracySkill

        val columnNameNumberValues = bundle.getString(BundleKeys.KEY_NUMBER_VALUES)
        val columnNumberValues: Int = cursor.getColumnIndex(columnNameNumberValues)
        // Convert from String to List<Int> (see IntListConverter.kt)
        val numberValuesAsString: String = cursor.getString(columnNumberValues)
        Log.i(TAG, "numberValuesAsString: ${numberValuesAsString}")
        val numberValues: List<Int> = numberValuesAsString.split(",").map { it.toInt() }
        Log.i(TAG, "numberValues: ${numberValues}")
        numeracyAssessmentEventGson.numberValues = numberValues

        return numeracyAssessmentEventGson
    }
}
