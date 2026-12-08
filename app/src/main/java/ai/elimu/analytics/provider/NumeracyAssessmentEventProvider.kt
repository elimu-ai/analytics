package ai.elimu.analytics.provider

import ai.elimu.analytics.BuildConfig
import ai.elimu.analytics.db.RoomDb
import ai.elimu.analytics.entity.NumeracyAssessmentEvent
import ai.elimu.analytics.utils.BundleKeys
import ai.elimu.model.v2.enums.content.NumeracySkill
import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import timber.log.Timber
import androidx.core.net.toUri

class NumeracyAssessmentEventProvider : ContentProvider() {
    companion object {
        private const val AUTHORITY = BuildConfig.APPLICATION_ID + ".provider.numeracy_assessment_event_provider"
        private const val TABLE = "events"
        private const val CODE_EVENTS = 1
        private const val CODE_SKILL = 2
        private const val CODE_EVENTS_BY_NUMBER_VALUES = 3

        private val MATCHER = UriMatcher(UriMatcher.NO_MATCH)

        init {
            MATCHER.addURI(AUTHORITY, TABLE, CODE_EVENTS)
            MATCHER.addURI(AUTHORITY, "${TABLE}/*", CODE_SKILL) // E.g. "/ORAL_COUNTING"
            MATCHER.addURI(AUTHORITY, "${TABLE}/*/*", CODE_EVENTS_BY_NUMBER_VALUES) // E.g. "/ORAL_COUNTING/1,2,3"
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
            val numeracyAssessmentEventDao = roomDb.numeracyAssessmentEventDao()
            val cursor = numeracyAssessmentEventDao.loadAllOrderedByTimestampDesc()
            Timber.i("cursor: $cursor")
            cursor.setNotificationUri(context.contentResolver, uri)
            cursor.extras = prepareBundle()
            return cursor
        } else if (code == CODE_SKILL) {
            // Extract the numeracy skill from the URI
            val pathSegments = uri.pathSegments
            Timber.i("pathSegments: ${pathSegments}")
            val numeracySkillAsString = pathSegments[1]
            val numeracySkill = NumeracySkill.valueOf(numeracySkillAsString)
            Timber.i("numeracySkill: ${numeracySkill}")

            // Get the Room Cursor
            val roomDb = RoomDb.getDatabase(context)
            val numeracyAssessmentEventDao = roomDb.numeracyAssessmentEventDao()
            val cursor = numeracyAssessmentEventDao.loadAllBySkill(numeracySkill)
            Timber.i("cursor: ${cursor}")
            cursor.setNotificationUri(context.contentResolver, uri)
            cursor.extras = prepareBundle()
            return cursor
        } else if (code == CODE_EVENTS_BY_NUMBER_VALUES) {
            val pathSegments = uri.pathSegments
            Timber.i("pathSegments: ${pathSegments}")

            // Segment 1: NumeracySkill (e.g., "ORAL_COUNTING")
            val numeracySkill = NumeracySkill.valueOf(pathSegments[1])

            // Segment 2: Number values (e.g., "1,2,3")
            val numberValuesAsString = pathSegments[2]

            // Get the Room Cursor
            val roomDb = RoomDb.getDatabase(context)
            val numeracyAssessmentEventDao = roomDb.numeracyAssessmentEventDao()
            val cursor = numeracyAssessmentEventDao.loadAllByNumberValues(numeracySkill, numberValuesAsString)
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
            putString(BundleKeys.KEY_ID, NumeracyAssessmentEvent::id.name)
            putString(BundleKeys.KEY_ANDROID_ID, NumeracyAssessmentEvent::androidId.name)
            putString(BundleKeys.KEY_PACKAGE_NAME, NumeracyAssessmentEvent::packageName.name)
            putString(BundleKeys.KEY_TIMESTAMP, NumeracyAssessmentEvent::timestamp.name)
            putString(BundleKeys.KEY_MASTERY_SCORE, NumeracyAssessmentEvent::masteryScore.name)
            putString(BundleKeys.KEY_TIME_SPENT_MS, NumeracyAssessmentEvent::timeSpentMs.name)
            putString(BundleKeys.KEY_ADDITIONAL_DATA, NumeracyAssessmentEvent::additionalData.name)
            putString(BundleKeys.KEY_NUMERACY_SKILL, NumeracyAssessmentEvent::numeracySkill.name)
            putString(BundleKeys.KEY_NUMBER_VALUES, NumeracyAssessmentEvent::numberValues.name)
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
