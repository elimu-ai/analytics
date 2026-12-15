package ai.elimu.analytics.provider

import ai.elimu.analytics.BuildConfig
import ai.elimu.analytics.db.RoomDb
import ai.elimu.analytics.entity.LiteracyAssessmentEvent
import ai.elimu.analytics.utils.BundleKeys
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import timber.log.Timber
import androidx.core.net.toUri

class LiteracyAssessmentEventProvider : ContentProvider() {
    companion object {
        private const val AUTHORITY = BuildConfig.APPLICATION_ID + ".provider.literacy_assessment_event_provider"
        private const val TABLE = "events"
        private const val CODE_EVENTS = 1
        private const val CODE_EVENTS_BY_CONTENT_IDS = 2

        private val MATCHER = UriMatcher(UriMatcher.NO_MATCH)

        init {
            MATCHER.addURI(AUTHORITY, TABLE, CODE_EVENTS)
            MATCHER.addURI(AUTHORITY, "${TABLE}/*/*/*", CODE_EVENTS_BY_CONTENT_IDS) // E.g. "/LETTER_IDENTIFICATION/3,8,7/LETTER_SOUND"
        }
    }

    override fun onCreate(): Boolean {
        Timber.i("onCreate")

        val eventsUri = ("content://$AUTHORITY/$TABLE").toUri()
        Timber.i("eventsUri: $eventsUri")

        return true
    }

    override fun query(uri: Uri, projection: Array<String>?, selection: String?, selectionArgs: Array<String>?, sortOrder: String?): Cursor? {
        Timber.i("query")

        Timber.i("uri: $uri")

        val context = context
        Timber.i("context: $context")
        if (context == null) {
            return null
        }

        val code = MATCHER.match(uri)
        Timber.i("code: $code")
        if (code == CODE_EVENTS) {
            // Get the Room Cursor
            val roomDb = RoomDb.getDatabase(context)
            val literacyAssessmentEventDao = roomDb.literacyAssessmentEventDao()
            val cursor = literacyAssessmentEventDao.loadAllOrderedByTimestampDesc()
            Timber.i("cursor: $cursor")
            cursor.setNotificationUri(context.contentResolver, uri)
            cursor.extras = prepareBundle()
            return cursor
        } else if (code == CODE_EVENTS_BY_CONTENT_IDS) {
            val pathSegments = uri.pathSegments
            Timber.i("pathSegments: ${pathSegments}")

            // Segment 1: LiteracySkill (e.g., "LETTER_IDENTIFICATION")
            val literacySkill = LiteracySkill.valueOf(pathSegments[1])

            // Segment 2: Content IDs (e.g., "3,8,7")
            val contentIdsAsString = pathSegments[2]

            // Segment 3: ContentType (e.g., "LETTER_SOUND")
            val contentType = ContentType.valueOf(pathSegments[3])

            // Get the Room Cursor
            val roomDb = RoomDb.getDatabase(context)
            val literacyAssessmentEventDao = roomDb.literacyAssessmentEventDao()
            val cursor = literacyAssessmentEventDao.loadAllByContentIds(literacySkill, contentType, contentIdsAsString)
            Timber.i("cursor: ${cursor}")
            cursor.setNotificationUri(context.contentResolver, uri)
            cursor.extras = prepareBundle()
            return cursor
        } else {
            throw IllegalArgumentException("Unknown URI: $uri")
        }
    }

    /**
     * Prepare database column names needed by the Cursor-to-Gson converter in the `:utils` module.
     */
    private fun prepareBundle(): Bundle {
        Timber.i("prepareBundle")
        val bundle = Bundle().apply {
            putInt("version_code", BuildConfig.VERSION_CODE)
            putString(BundleKeys.KEY_ID, LiteracyAssessmentEvent::id.name)
            putString(BundleKeys.KEY_ANDROID_ID, LiteracyAssessmentEvent::androidId.name)
            putString(BundleKeys.KEY_PACKAGE_NAME, LiteracyAssessmentEvent::packageName.name)
            putString(BundleKeys.KEY_TIMESTAMP, LiteracyAssessmentEvent::timestamp.name)
            putString(BundleKeys.KEY_MASTERY_SCORE, LiteracyAssessmentEvent::masteryScore.name)
            putString(BundleKeys.KEY_TIME_SPENT_MS, LiteracyAssessmentEvent::timeSpentMs.name)
            putString(BundleKeys.KEY_ADDITIONAL_DATA, LiteracyAssessmentEvent::additionalData.name)
            putString(BundleKeys.KEY_LITERACY_SKILL, LiteracyAssessmentEvent::literacySkill.name)
            putString(BundleKeys.KEY_CONTENT_IDS, LiteracyAssessmentEvent::contentIds.name)
            putString(BundleKeys.KEY_CONTENT_TYPE, LiteracyAssessmentEvent::contentType.name)
        }
        return bundle
    }

    override fun getType(uri: Uri): String? {
        Timber.i("getType")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        Timber.i("insert")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        Timber.i("delete")

        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<String>?): Int {
        Timber.i("update")

        throw UnsupportedOperationException("Not yet implemented")
    }
}
