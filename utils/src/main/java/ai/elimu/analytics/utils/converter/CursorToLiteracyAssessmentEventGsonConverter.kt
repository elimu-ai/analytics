package ai.elimu.analytics.utils.converter

import ai.elimu.analytics.utils.BundleKeys
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.gson.analytics.LiteracyAssessmentEventGson
import android.database.Cursor
import android.util.Log
import java.util.Calendar

/**
 * Converts from [Cursor] to [LiteracyAssessmentEventGson] to make it easier for 3rd-party apps 
 * to interact with the database `Cursor` in the `:app` module.
 */
object CursorToLiteracyAssessmentEventGsonConverter {

    private val TAG = CursorToLiteracyAssessmentEventGsonConverter::class.java.name

    @JvmStatic
    fun getLiteracyAssessmentEventGson(cursor: Cursor): LiteracyAssessmentEventGson {
        Log.i(TAG, "getLiteracyAssessmentEventGson")

        Log.i(TAG,"cursor.columnNames.contentToString(): " + cursor.columnNames.contentToString())

        val bundle = cursor.extras
        Log.i(TAG, "bundle: ${bundle}")
        Log.i(TAG, "bundle version_code: ${bundle.getInt("version_code")}")

        val literacyAssessmentEventGson = LiteracyAssessmentEventGson()

        val columnNameId = bundle.getString(BundleKeys.KEY_ID);
        val columnId: Int = cursor.getColumnIndexOrThrow(columnNameId)
        val id: Long = cursor.getLong(columnId)
        Log.i(TAG, "id: ${id}")
        literacyAssessmentEventGson.id = id

        val columnNameAndroidId = bundle.getString(BundleKeys.KEY_ANDROID_ID)
        val columnAndroidId: Int = cursor.getColumnIndexOrThrow(columnNameAndroidId)
        val androidId: String = cursor.getString(columnAndroidId)
        Log.i(TAG, "androidId: \"${androidId}\"")
        literacyAssessmentEventGson.androidId = androidId

        val columnNamePackageName = bundle.getString(BundleKeys.KEY_PACKAGE_NAME)
        val columnPackageName = cursor.getColumnIndexOrThrow(columnNamePackageName)
        val packageName: String = cursor.getString(columnPackageName)
        Log.i(TAG, "packageName: \"${packageName}\"")
        literacyAssessmentEventGson.packageName = packageName

        val columnNameTimestamp = bundle.getString(BundleKeys.KEY_TIMESTAMP)
        val columnTimestamp = cursor.getColumnIndexOrThrow(columnNameTimestamp)
        val timestampAsLong = cursor.getLong(columnTimestamp)
        Log.i(TAG, "timestampAsLong: ${timestampAsLong}")
        val timestamp: Calendar = Calendar.getInstance()
        timestamp.timeInMillis = timestampAsLong
        Log.i(TAG, "timestamp.time: " + timestamp.time)
        literacyAssessmentEventGson.timestamp = timestamp

        val columnNameMasteryScore = bundle.getString(BundleKeys.KEY_MASTERY_SCORE)
        val columnMasteryScore = cursor.getColumnIndexOrThrow(columnNameMasteryScore)
        val masteryScore: Float = cursor.getFloat(columnMasteryScore)
        Log.i(TAG, "masteryScore: ${masteryScore}")
        literacyAssessmentEventGson.masteryScore = masteryScore

        val columnNameTimeSpentMs = bundle.getString(BundleKeys.KEY_TIME_SPENT_MS)
        val columnTimeSpentMs = cursor.getColumnIndexOrThrow(columnNameTimeSpentMs)
        val timeSpentMs: Long = cursor.getLong(columnTimeSpentMs)
        Log.i(TAG, "timeSpentMs: ${timeSpentMs}")
        literacyAssessmentEventGson.timeSpentMs = timeSpentMs

        val columnNameAdditionalData = bundle.getString(BundleKeys.KEY_ADDITIONAL_DATA)
        val columnAdditionalData: Int = cursor.getColumnIndex(columnNameAdditionalData)
        if (columnAdditionalData != -1) {
            val additionalData: String? = cursor.getString(columnAdditionalData)
            Log.i(TAG, "additionalData: \"${additionalData}\"")
            literacyAssessmentEventGson.additionalData = additionalData
        }

        val columnNameLiteracySkill = bundle.getString(BundleKeys.KEY_LITERACY_SKILL)
        val columnLiteracySkill: Int = cursor.getColumnIndex(columnNameLiteracySkill)
        val literacySkill: LiteracySkill = LiteracySkill.valueOf(cursor.getString(columnLiteracySkill))
        Log.i(TAG, "literacySkill: ${literacySkill}")
        literacyAssessmentEventGson.literacySkill = literacySkill

        val columnNameContentIds = bundle.getString(BundleKeys.KEY_CONTENT_IDS)
        val columnContentIds: Int = cursor.getColumnIndex(columnNameContentIds)
        if (columnContentIds != -1 && !cursor.isNull(columnContentIds)) {
            // Convert from String to List<Long> (see LongListConverter.kt)
            val contentIdsAsString: String = cursor.getString(columnContentIds)
            Log.i(TAG, "contentIdsAsString: ${contentIdsAsString}")
            val contentIds: List<Long> = contentIdsAsString.split(",").map { it.toLong() }
            Log.i(TAG, "contentIds: ${contentIds}")
            literacyAssessmentEventGson.contentIds = contentIds
        }

        val columnNameContentType = bundle.getString(BundleKeys.KEY_CONTENT_TYPE)
        val columnContentType: Int = cursor.getColumnIndex(columnNameContentType)
        if (columnContentType != -1 && !cursor.isNull(columnContentType)) {
            val contentTypeAsString: String = cursor.getString(columnContentType)
            Log.i(TAG, "contentTypeAsString: ${contentTypeAsString}")
            val contentType: ContentType = ContentType.valueOf(contentTypeAsString)
            Log.i(TAG, "contentType: ${contentType}")
            literacyAssessmentEventGson.contentType = contentType
        }

        return literacyAssessmentEventGson
    }
}
