package ai.elimu.analytics.receiver

import ai.elimu.analytics.db.RoomDb
import ai.elimu.analytics.entity.NumeracyAssessmentEvent
import ai.elimu.analytics.util.AudioVolumeHelper
import ai.elimu.analytics.util.VersionHelper
import ai.elimu.analytics.utils.BundleKeys
import ai.elimu.analytics.utils.research.ExperimentAssignmentHelper
import ai.elimu.model.v2.enums.content.NumeracySkill
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
import org.json.JSONArray
import org.json.JSONObject
import timber.log.Timber
import java.util.Calendar

class NumeracyAssessmentEventReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        Timber.i("onReceive")

        val bundle = intent.extras
        bundle?.let {
            for (key in bundle.keySet()) {
                val value = bundle.get(key)
                Timber.i("${key}=${value}")
            }
        }

        try {
            val event = NumeracyAssessmentEvent()

            val androidId: String = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            event.androidId = androidId

            val packageName: String = intent.getStringExtra(BundleKeys.KEY_PACKAGE_NAME) ?: ""
            if (TextUtils.isEmpty(packageName)) {
                throw IllegalArgumentException("Missing packageName")
            }
            event.packageName = packageName

            val packageVersion: Int = VersionHelper.getAppVersionCode(context, packageName)
            if (packageVersion == 0) {
                throw IllegalArgumentException("Missing packageVersion for ${packageName}")
            }
            event.packageVersion = packageVersion

            val timestamp: Calendar = Calendar.getInstance()
            event.timestamp = timestamp

            val researchExperiment = ExperimentAssignmentHelper.CURRENT_EXPERIMENT
            event.researchExperiment = researchExperiment

            val experimentGroup = ExperimentAssignmentHelper.getExperimentGroup(context)
            event.experimentGroup = experimentGroup

            val additionalData: String? = AudioVolumeHelper.addAudioVolume(context, intent.getStringExtra(BundleKeys.KEY_ADDITIONAL_DATA))
            event.additionalData = additionalData

            val masteryScore: Float = intent.getFloatExtra(BundleKeys.KEY_MASTERY_SCORE, -1f)
            if ((masteryScore < 0) || (masteryScore > 1)) {
                throw IllegalArgumentException("Invalid masteryScore. Must be in the range [0.0, 1.0]")
            }
            event.masteryScore = masteryScore

            val timeSpentMs: Long = intent.getLongExtra(BundleKeys.KEY_TIME_SPENT_MS, 0)
            if (timeSpentMs <= 0) {
                throw IllegalArgumentException("Invalid timeSpentMs. Must be larger than 0")
            }
            event.timeSpentMs = timeSpentMs

            val numeracySkillName: String = intent.getStringExtra(BundleKeys.KEY_NUMERACY_SKILL) ?: ""
            if (TextUtils.isEmpty(numeracySkillName)) {
                throw IllegalArgumentException("Missing numeracySkill")
            }
            val numeracySkill: NumeracySkill = NumeracySkill.valueOf(numeracySkillName)
            event.numeracySkill = numeracySkill

            val additionalDataJSONObject = JSONObject(additionalData)
            if (!additionalDataJSONObject.has("number_values")) {
                throw IllegalArgumentException("Missing number_values")
            }
            val numberValuesArray: JSONArray = additionalDataJSONObject.getJSONArray("number_values")
            val numberValues: List<Int> = (0 until numberValuesArray.length()).map { i ->
                numberValuesArray.getInt(i)
            }
            event.numberValues = numberValues

            // Store the event in the database
            val roomDb = RoomDb.getDatabase(context)
            RoomDb.databaseWriteExecutor.execute {
                roomDb.numeracyAssessmentEventDao().insert(event)
            }
        } catch (e: Exception) {
            Timber.e(e)
            val results: Bundle = getResultExtras(true)
            val errorMessage = e.message ?: e::class.simpleName
            results.putString("errorMessage", errorMessage)
        }
    }
}
