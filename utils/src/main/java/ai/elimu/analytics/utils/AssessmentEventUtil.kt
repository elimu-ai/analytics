package ai.elimu.analytics.utils

import ai.elimu.analytics.utils.receiver.ErrorResultReceiver
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.content.LetterSoundGson
import ai.elimu.model.v2.gson.content.NumberGson
import ai.elimu.model.v2.gson.content.WordGson
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
import org.json.JSONObject

/**
 * A utility class that makes it easier for other apps to report assessments events to the receivers
 * in the `:app` module.
 */
object AssessmentEventUtil {

    /**
     * Reports an assessment of any type of literacy skill.
     *
     * @param literacySkill The literacy skill that the student is being assessed for.
     * @param masteryScore A value in the range [0.0, 1.0].
     * @param timeSpentMs The number of milliseconds passed between the student opening the assessment task and submitting a response. E.g. `15000`.
     * @param additionalData Any additional data related to the assessment event, e.g. `{'word_ids_presented':[1,2,3],'word_id_selected':[2]}`
     * @param context Needed to fetch the `packageName` of the application where the event occurred.
     * @param analyticsApplicationId The package name of the analytics application that will receive the Intent and store the event.
     */
    fun reportLiteracyAssessmentEvent(
        literacySkill: LiteracySkill,
        masteryScore: Float,
        timeSpentMs: Long,
        additionalData: JSONObject? = null,
        context: Context,
        analyticsApplicationId: String
    ) {
        Log.i(this::class.simpleName, "reportLiteracyAssessmentEvent")

        try {
            val broadcastIntent = Intent()
            broadcastIntent.setPackage(analyticsApplicationId)
            broadcastIntent.setAction("ai.elimu.intent.action.LITERACY_ASSESSMENT_EVENT")
            broadcastIntent.putExtra(BundleKeys.KEY_PACKAGE_NAME, context.packageName)
            broadcastIntent.putExtra(BundleKeys.KEY_MASTERY_SCORE, masteryScore)
            broadcastIntent.putExtra(BundleKeys.KEY_TIME_SPENT_MS, timeSpentMs)
            additionalData?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_ADDITIONAL_DATA, additionalData.toString())
            }
            broadcastIntent.putExtra(BundleKeys.KEY_LITERACY_SKILL, literacySkill.name)

            context.sendOrderedBroadcast(broadcastIntent, null, ErrorResultReceiver(), null, Activity.RESULT_OK, null, null)
        } catch (e: Exception) {
            Log.e(this::class.simpleName, "Error during Intent preparation", e)
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Reports an assessment of any type of numeracy skill.
     *
     * @param numeracySkill The numeracy skill that the student is being assessed for.
     * @param masteryScore A value in the range [0.0, 1.0].
     * @param timeSpentMs The number of milliseconds passed between the student opening the assessment task and submitting a response. E.g. `15000`.
     * @param additionalData Any additional data related to the assessment event, e.g. `{'number_values_presented':[10,20,30],'number_value_selected':[20]}`
     * @param context Needed to fetch the `packageName` of the application where the event occurred.
     * @param analyticsApplicationId The package name of the analytics application that will receive the Intent and store the event.
     */
    fun reportNumeracyAssessmentEvent(
        numeracySkill: NumeracySkill,
        masteryScore: Float,
        timeSpentMs: Long,
        additionalData: JSONObject? = null,
        context: Context,
        analyticsApplicationId: String
    ) {
        Log.i(this::class.simpleName, "reportNumeracyAssessmentEvent")

        try {
            val broadcastIntent = Intent()
            broadcastIntent.setPackage(analyticsApplicationId)
            broadcastIntent.setAction("ai.elimu.intent.action.NUMERACY_ASSESSMENT_EVENT")
            broadcastIntent.putExtra(BundleKeys.KEY_PACKAGE_NAME, context.packageName)
            broadcastIntent.putExtra(BundleKeys.KEY_MASTERY_SCORE, masteryScore)
            broadcastIntent.putExtra(BundleKeys.KEY_TIME_SPENT_MS, timeSpentMs)
            additionalData?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_ADDITIONAL_DATA, additionalData.toString())
            }
            broadcastIntent.putExtra(BundleKeys.KEY_NUMERACY_SKILL, numeracySkill.name)

            context.sendOrderedBroadcast(broadcastIntent, null, ErrorResultReceiver(), null, Activity.RESULT_OK, null, null)
        } catch (e: Exception) {
            Log.e(this::class.simpleName, "Error during Intent preparation", e)
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * @param letterSoundGson The letter-sound correspondence that the student is being assessed for.
     * @param masteryScore A value in the range [0.0, 1.0].
     * @param timeSpentMs The number of milliseconds passed between the student opening the assessment task and submitting a response. E.g. `15000`.
     * @param additionalData Any additional data related to the learning event, e.g. `{'is_letter_pressed':true}`
     * @param context Needed to fetch the `packageName` of the application where the event occurred.
     * @param analyticsApplicationId The package name of the analytics application that will receive the Intent and store the event.
     */
    @Deprecated("Replaced by reportLiteracyAssessmentEvent")
    fun reportLetterSoundAssessmentEvent(
        letterSoundGson: LetterSoundGson,
        masteryScore: Float,
        timeSpentMs: Long,
        additionalData: JSONObject? = null,
        context: Context,
        analyticsApplicationId: String
    ) {
        Log.i(this::class.simpleName,"reportLetterSoundAssessmentEvent")

        try {
            val broadcastIntent = Intent()
            broadcastIntent.setPackage(analyticsApplicationId)
            broadcastIntent.setAction("ai.elimu.intent.action.LETTER_SOUND_ASSESSMENT_EVENT")
            broadcastIntent.putExtra(BundleKeys.KEY_PACKAGE_NAME, context.packageName)
            broadcastIntent.putExtra(BundleKeys.KEY_MASTERY_SCORE, masteryScore)
            broadcastIntent.putExtra(BundleKeys.KEY_TIME_SPENT_MS, timeSpentMs)
            additionalData?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_ADDITIONAL_DATA, additionalData.toString())
            }

            val letterSoundLetters: ArrayList<String> = ArrayList(
                letterSoundGson.letters.map { it.text }
            )
            broadcastIntent.putStringArrayListExtra(BundleKeys.KEY_LETTER_SOUND_LETTERS, letterSoundLetters)

            val letterSoundSounds: ArrayList<String> = ArrayList(
                letterSoundGson.sounds.map { it.valueIpa }
            )
            broadcastIntent.putStringArrayListExtra(BundleKeys.KEY_LETTER_SOUND_SOUNDS, letterSoundSounds)

            letterSoundGson.id?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_LETTER_SOUND_ID, letterSoundGson.id)
            }

            context.sendOrderedBroadcast(broadcastIntent, null, ErrorResultReceiver(), null, Activity.RESULT_OK, null, null)
        } catch (e: Exception) {
            Log.e(this::class.simpleName, "Error during Intent preparation", e)
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * @param wordGson The word that the student is being assessed for.
     * @param masteryScore A value in the range [0.0, 1.0].
     * @param timeSpentMs The number of milliseconds passed between the student opening the assessment task and submitting a response. E.g. `15000`.
     * @param additionalData Any additional data related to the learning event, e.g. `{'is_word_pressed':true}`
     * @param context Needed to fetch the `packageName` of the application where the event occurred.
     * @param analyticsApplicationId The package name of the analytics application that will receive the Intent and store the event.
     */
    @Deprecated("Replaced by reportLiteracyAssessmentEvent")
    fun reportWordAssessmentEvent(
        wordGson: WordGson,
        masteryScore: Float,
        timeSpentMs: Long,
        additionalData: JSONObject? = null,
        context: Context,
        analyticsApplicationId: String
    ) {
        Log.i(this::class.simpleName, "reportWordAssessmentEvent")

        try {
            val broadcastIntent = Intent()
            broadcastIntent.setPackage(analyticsApplicationId)
            broadcastIntent.setAction("ai.elimu.intent.action.WORD_ASSESSMENT_EVENT")
            broadcastIntent.putExtra(BundleKeys.KEY_PACKAGE_NAME, context.packageName)
            broadcastIntent.putExtra(BundleKeys.KEY_MASTERY_SCORE, masteryScore)
            broadcastIntent.putExtra(BundleKeys.KEY_TIME_SPENT_MS, timeSpentMs)
            additionalData?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_ADDITIONAL_DATA, additionalData.toString())
            }
            broadcastIntent.putExtra(BundleKeys.KEY_WORD_TEXT, wordGson.text)
            wordGson.id?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_WORD_ID, wordGson.id)
            }

            context.sendOrderedBroadcast(broadcastIntent, null, ErrorResultReceiver(), null, Activity.RESULT_OK, null, null)
        } catch (e: Exception) {
            Log.e(this::class.simpleName, "Error during Intent preparation", e)
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * @param numberGson The number that the student is being assessed for.
     * @param masteryScore A value in the range [0.0, 1.0].
     * @param timeSpentMs The number of milliseconds passed between the student opening the assessment task and submitting a response. E.g. `15000`.
     * @param additionalData Any additional data related to the learning event, e.g. `{'is_number_pressed':true}`
     * @param context Needed to fetch the `packageName` of the application where the event occurred.
     * @param analyticsApplicationId The package name of the analytics application that will receive the Intent and store the event.
     */
    @Deprecated("Replaced by reportNumeracyAssessmentEvent")
    fun reportNumberAssessmentEvent(
        numberGson: NumberGson,
        masteryScore: Float,
        timeSpentMs: Long,
        additionalData: JSONObject? = null,
        context: Context,
        analyticsApplicationId: String
    ) {
        Log.i(this::class.simpleName, "reportNumberAssessmentEvent")

        try {
            val broadcastIntent = Intent()
            broadcastIntent.setPackage(analyticsApplicationId)
            broadcastIntent.setAction("ai.elimu.intent.action.NUMBER_ASSESSMENT_EVENT")
            broadcastIntent.putExtra(BundleKeys.KEY_PACKAGE_NAME, context.packageName)
            broadcastIntent.putExtra(BundleKeys.KEY_MASTERY_SCORE, masteryScore)
            broadcastIntent.putExtra(BundleKeys.KEY_TIME_SPENT_MS, timeSpentMs)
            additionalData?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_ADDITIONAL_DATA, additionalData.toString())
            }
            broadcastIntent.putExtra(BundleKeys.KEY_NUMBER_VALUE, numberGson.value)
            numberGson.symbol?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_NUMBER_SYMBOL, numberGson.symbol)
            }
            numberGson.id?.let {
                broadcastIntent.putExtra(BundleKeys.KEY_NUMBER_ID, numberGson.id)
            }

            context.sendOrderedBroadcast(broadcastIntent, null, ErrorResultReceiver(), null, Activity.RESULT_OK, null, null)
        } catch (e: Exception) {
            Log.e(this::class.simpleName, "Error during Intent preparation", e)
            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
        }
    }
}
