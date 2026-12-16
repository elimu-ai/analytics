package ai.elimu.analytics.task

import ai.elimu.analytics.BuildConfig
import ai.elimu.analytics.db.RoomDb
import ai.elimu.analytics.util.SharedPreferencesHelper
import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import org.apache.commons.csv.CSVFormat
import org.apache.commons.csv.CSVPrinter
import org.apache.commons.io.FileUtils
import timber.log.Timber
import java.io.File
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Exports events from the database into CSV files, that will later be uploaded to the server by
 * the [UploadEventsWorker].
 *
 * Folder structure:
 * ```
 * ├── lang-ENG
 * │    ├── letter-sound-learning-events
 * │    │    ├── e387e38700000001_4001000_letter-sound-learning-events_2025-07-27.csv
 * │    │    ├── e387e38700000001_4001000_letter-sound-learning-events_2025-07-27.csv
 * │    │    └── e387e38700000001_4001000_letter-sound-learning-events_2025-07-27.csv
 * ```
 */
class ExportEventsToCsvWorker(context: Context, workerParams: WorkerParameters) :
    Worker(context, workerParams) {

    private val eventDateFormat by lazy { SimpleDateFormat("yyyy-MM-dd", Locale.US) }

    override fun doWork(): Result {
        Timber.i("doWork")

        exportLiteracyAssessmentEvents()
        exportLiteracyLearningEvents()

        exportNumeracyAssessmentEvents()
        exportNumeracyLearningEvents()

        return Result.success()
    }

    private fun exportLiteracyAssessmentEvents() {
        Timber.i("exportLiteracyAssessmentEvents")

        // Read all the events from the database
        val roomDb = RoomDb.getDatabase(applicationContext)
        val literacyAssessmentEventDao = roomDb.literacyAssessmentEventDao()
        val events = literacyAssessmentEventDao.loadAllOrderedByTimestampAsc()
        Timber.i("events.size: ${events.size}")

        // Generate one CSV file per day of events, e.g:
        //   lang-THA/literacy-assessment-events/5b7c682a12ecbe2e_4000021_literacy-assessment-events_2025-06-29.csv
        //   lang-THA/literacy-assessment-events/5b7c682a12ecbe2e_4000021_literacy-assessment-events_2025-06-30.csv
        var stringWriter: StringWriter? = null
        var csvPrinter: CSVPrinter? = null
        var dateOfPreviousEvent: String? = null
        for (event in events) {
            // Get the event's date in ISO format, e.g. "2025-06-29"
            val date: String = eventDateFormat.format(event.timestamp.time)

            // Prepare the CSV file path
            val languageDir = File(applicationContext.filesDir, "lang-${SharedPreferencesHelper.getLanguage(applicationContext)}")
            val eventsDir = File(languageDir, "literacy-assessment-events")
            val csvFile = File(eventsDir, "${event.androidId}_${BuildConfig.VERSION_CODE}_literacy-assessment-events_${date}.csv")

            if (date != dateOfPreviousEvent) {
                // Reset file content, and prepare the headers for a new CSV file
                Timber.i("csvFile: ${csvFile}")
                stringWriter = StringWriter()
                csvPrinter = CSVPrinter(stringWriter, CSVFormat.DEFAULT.builder().setHeader(
                    "id",
                    "timestamp",
                    "package_name",
                    "package_version",
                    "mastery_score",
                    "time_spent_ms",
                    "additional_data",
                    "research_experiment",
                    "experiment_group",
                    "literacy_skill"
                ).get())
            }
            csvPrinter?.printRecord(
                event.id,
                event.timestamp.timeInMillis / 1_000,
                event.packageName,
                event.packageVersion,
                event.masteryScore,
                event.timeSpentMs,
                event.additionalData,
                event.researchExperiment.ordinal,
                event.experimentGroup.ordinal,
                event.literacySkill.ordinal
            )
            csvPrinter?.flush()

            // Write the content to the CSV file
            val csvFileContent = stringWriter.toString()
            FileUtils.writeStringToFile(csvFile, csvFileContent, "UTF-8")

            dateOfPreviousEvent = date
        }

        Timber.i("exportLiteracyAssessmentEvents complete!")
    }

    private fun exportLiteracyLearningEvents() {
        Timber.i("exportLiteracyLearningEvents")

        // Read all the events from the database
        val roomDb = RoomDb.getDatabase(applicationContext)
        val literacyLearningEventDao = roomDb.literacyLearningEventDao()
        val events = literacyLearningEventDao.loadAllOrderedByTimestampAsc()
        Timber.i("events.size: ${events.size}")

        // Generate one CSV file per day of events, e.g:
        //   lang-THA/literacy-learning-events/5b7c682a12ecbe2e_4000021_literacy-learning-events_2025-06-29.csv
        //   lang-THA/literacy-learning-events/5b7c682a12ecbe2e_4000021_literacy-learning-events_2025-06-30.csv
        var stringWriter: StringWriter? = null
        var csvPrinter: CSVPrinter? = null
        var dateOfPreviousEvent: String? = null
        for (event in events) {
            // Get the event's date in ISO format, e.g. "2025-06-29"
            val date: String = eventDateFormat.format(event.timestamp.time)

            // Prepare the CSV file path
            val languageDir = File(applicationContext.filesDir, "lang-${SharedPreferencesHelper.getLanguage(applicationContext)}")
            val eventsDir = File(languageDir, "literacy-learning-events")
            val csvFile = File(eventsDir, "${event.androidId}_${BuildConfig.VERSION_CODE}_literacy-learning-events_${date}.csv")

            if (date != dateOfPreviousEvent) {
                // Reset file content, and prepare the headers for a new CSV file
                Timber.i("csvFile: ${csvFile}")
                stringWriter = StringWriter()
                csvPrinter = CSVPrinter(stringWriter, CSVFormat.DEFAULT.builder().setHeader(
                    "id",
                    "timestamp",
                    "package_name",
                    "package_version",
                    "additional_data",
                    "research_experiment",
                    "experiment_group",
                    "literacy_skill"
                ).get())
            }
            csvPrinter?.printRecord(
                event.id,
                event.timestamp.timeInMillis / 1_000,
                event.packageName,
                event.packageVersion,
                event.additionalData,
                event.researchExperiment?.ordinal,
                event.experimentGroup?.ordinal,
                event.literacySkill.ordinal
            )
            csvPrinter?.flush()

            // Write the content to the CSV file
            val csvFileContent = stringWriter.toString()
            FileUtils.writeStringToFile(csvFile, csvFileContent, "UTF-8")

            dateOfPreviousEvent = date
        }

        Timber.i("exportLiteracyLearningEvents complete!")
    }

    private fun exportNumeracyAssessmentEvents() {
        Timber.i("exportNumeracyAssessmentEvents")

        // Read all the events from the database
        val roomDb = RoomDb.getDatabase(applicationContext)
        val numeracyAssessmentEventDao = roomDb.numeracyAssessmentEventDao()
        val events = numeracyAssessmentEventDao.loadAllOrderedByTimestampAsc()
        Timber.i("events.size: ${events.size}")

        // Generate one CSV file per day of events, e.g:
        //   lang-THA/numeracy-assessment-events/5b7c682a12ecbe2e_4000021_numeracy-assessment-events_2025-06-29.csv
        //   lang-THA/numeracy-assessment-events/5b7c682a12ecbe2e_4000021_numeracy-assessment-events_2025-06-30.csv
        var stringWriter: StringWriter? = null
        var csvPrinter: CSVPrinter? = null
        var dateOfPreviousEvent: String? = null
        for (event in events) {
            // Get the event's date in ISO format, e.g. "2025-06-29"
            val date: String = eventDateFormat.format(event.timestamp.time)

            // Prepare the CSV file path
            val languageDir = File(applicationContext.filesDir, "lang-${SharedPreferencesHelper.getLanguage(applicationContext)}")
            val eventsDir = File(languageDir, "numeracy-assessment-events")
            val csvFile = File(eventsDir, "${event.androidId}_${BuildConfig.VERSION_CODE}_numeracy-assessment-events_${date}.csv")

            if (date != dateOfPreviousEvent) {
                // Reset file content, and prepare the headers for a new CSV file
                Timber.i("csvFile: ${csvFile}")
                stringWriter = StringWriter()
                csvPrinter = CSVPrinter(stringWriter, CSVFormat.DEFAULT.builder().setHeader(
                    "id",
                    "timestamp",
                    "package_name",
                    "package_version",
                    "mastery_score",
                    "time_spent_ms",
                    "additional_data",
                    "research_experiment",
                    "experiment_group",
                    "numeracy_skill"
                ).get())
            }
            csvPrinter?.printRecord(
                event.id,
                event.timestamp.timeInMillis / 1_000,
                event.packageName,
                event.packageVersion,
                event.masteryScore,
                event.timeSpentMs,
                event.additionalData,
                event.researchExperiment.ordinal,
                event.experimentGroup.ordinal,
                event.numeracySkill.ordinal
            )
            csvPrinter?.flush()

            // Write the content to the CSV file
            val csvFileContent = stringWriter.toString()
            FileUtils.writeStringToFile(csvFile, csvFileContent, "UTF-8")

            dateOfPreviousEvent = date
        }

        Timber.i("exportNumeracyAssessmentEvents complete!")
    }

    private fun exportNumeracyLearningEvents() {
        Timber.i("exportNumeracyLearningEvents")

        // Read all the events from the database
        val roomDb = RoomDb.getDatabase(applicationContext)
        val numeracyLearningEventDao = roomDb.numeracyLearningEventDao()
        val events = numeracyLearningEventDao.loadAllOrderedByTimestampAsc()
        Timber.i("events.size: ${events.size}")

        // Generate one CSV file per day of events, e.g:
        //   lang-THA/numeracy-learning-events/5b7c682a12ecbe2e_4000021_numeracy-learning-events_2025-06-29.csv
        //   lang-THA/numeracy-learning-events/5b7c682a12ecbe2e_4000021_numeracy-learning-events_2025-06-30.csv
        var stringWriter: StringWriter? = null
        var csvPrinter: CSVPrinter? = null
        var dateOfPreviousEvent: String? = null
        for (event in events) {
            // Get the event's date in ISO format, e.g. "2025-06-29"
            val date: String = eventDateFormat.format(event.timestamp.time)

            // Prepare the CSV file path
            val languageDir = File(applicationContext.filesDir, "lang-${SharedPreferencesHelper.getLanguage(applicationContext)}")
            val eventsDir = File(languageDir, "numeracy-learning-events")
            val csvFile = File(eventsDir, "${event.androidId}_${BuildConfig.VERSION_CODE}_numeracy-learning-events_${date}.csv")

            if (date != dateOfPreviousEvent) {
                // Reset file content, and prepare the headers for a new CSV file
                Timber.i("csvFile: ${csvFile}")
                stringWriter = StringWriter()
                csvPrinter = CSVPrinter(stringWriter, CSVFormat.DEFAULT.builder().setHeader(
                    "id",
                    "timestamp",
                    "package_name",
                    "package_version",
                    "additional_data",
                    "research_experiment",
                    "experiment_group",
                    "numeracy_skill"
                ).get())
            }
            csvPrinter?.printRecord(
                event.id,
                event.timestamp.timeInMillis / 1_000,
                event.packageName,
                event.packageVersion,
                event.additionalData,
                event.researchExperiment?.ordinal,
                event.experimentGroup?.ordinal,
                event.numeracySkill.ordinal
            )
            csvPrinter?.flush()

            // Write the content to the CSV file
            val csvFileContent = stringWriter.toString()
            FileUtils.writeStringToFile(csvFile, csvFileContent, "UTF-8")

            dateOfPreviousEvent = date
        }

        Timber.i("exportNumeracyLearningEvents complete!")
    }
}
