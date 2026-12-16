package ai.elimu.analytics.db;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ai.elimu.analytics.dao.LiteracyAssessmentEventDao;
import ai.elimu.analytics.dao.LiteracyLearningEventDao;
import ai.elimu.analytics.dao.NumeracyAssessmentEventDao;
import ai.elimu.analytics.dao.NumeracyLearningEventDao;
import ai.elimu.analytics.db.converter.IntListConverter;
import ai.elimu.analytics.db.converter.LongCalendarConverter;
import ai.elimu.analytics.db.converter.LongListConverter;
import ai.elimu.analytics.db.converter.StringArrayConverter;
import ai.elimu.analytics.db.converter.StringListConverter;
import ai.elimu.analytics.entity.LiteracyAssessmentEvent;
import ai.elimu.analytics.entity.LiteracyLearningEvent;
import ai.elimu.analytics.entity.NumeracyAssessmentEvent;
import ai.elimu.analytics.entity.NumeracyLearningEvent;
import timber.log.Timber;

@Database(version = 18, entities = {
        LiteracyAssessmentEvent.class,
        LiteracyLearningEvent.class,

        NumeracyAssessmentEvent.class,
        NumeracyLearningEvent.class
})
@TypeConverters({
        IntListConverter.class,
        LongCalendarConverter.class,
        LongListConverter.class,
        StringArrayConverter.class,
        StringListConverter.class
})
public abstract class RoomDb extends RoomDatabase {
    public abstract LiteracyAssessmentEventDao literacyAssessmentEventDao();
    public abstract LiteracyLearningEventDao literacyLearningEventDao();

    public abstract NumeracyAssessmentEventDao numeracyAssessmentEventDao();
    public abstract NumeracyLearningEventDao numeracyLearningEventDao();

    private static volatile RoomDb INSTANCE;

    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static RoomDb getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (RoomDb.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room
                            .databaseBuilder(
                                    context.getApplicationContext(),
                                    RoomDb.class,
                                    "analytics_db"
                            )
                            .addMigrations(
                                    // See https://developer.android.com/training/data-storage/room/migrating-db-versions
                                    MIGRATION_1_2,
                                    MIGRATION_2_3,
                                    MIGRATION_3_4,
                                    MIGRATION_4_5,
                                    MIGRATION_5_6,
                                    MIGRATION_6_7,
                                    MIGRATION_7_8,
                                    MIGRATION_8_9,
                                    MIGRATION_9_10,
                                    MIGRATION_10_11,
                                    MIGRATION_11_12,
                                    MIGRATION_12_13,
                                    MIGRATION_13_14,
                                    MIGRATION_14_15,
                                    MIGRATION_15_16,
                                    MIGRATION_16_17,
                                    MIGRATION_17_18
                            )
                            .build();
                }
            }
        }

        return INSTANCE;
    }

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 2)");

            String sql = "CREATE TABLE IF NOT EXISTS `LiteracyLearningEvent` (`literacySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT)";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 3)");

            String sql = "CREATE TABLE IF NOT EXISTS `LiteracyAssessmentEvent` (`literacySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `masteryScore` REAL NOT NULL, `timeSpentMs` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT)";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 4)");

            String sql = "ALTER TABLE `LiteracyAssessmentEvent` ADD COLUMN `contentIds` TEXT";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);

            sql = "ALTER TABLE `LiteracyAssessmentEvent` ADD COLUMN `contentType` TEXT";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_4_5 = new Migration(4, 5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 5)");

            String sql = "CREATE TABLE IF NOT EXISTS `NumeracyLearningEvent` (`numeracySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT)";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_5_6 = new Migration(5, 6) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 6)");

            String sql = "CREATE TABLE IF NOT EXISTS `NumeracyAssessmentEvent` (`numeracySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `masteryScore` REAL NOT NULL, `timeSpentMs` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT)";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_6_7 = new Migration(6, 7) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 7)");

            String sql = "ALTER TABLE `NumeracyAssessmentEvent` ADD COLUMN `numberValues` TEXT NOT NULL DEFAULT ''";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_7_8 = new Migration(7, 8) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 8)");

            // Make researchExperiment and experimentGroup required for all assessment events
            requireExperimentColumns(database, "LiteracyAssessmentEvent",
                    "`literacySkill` TEXT NOT NULL, `contentIds` TEXT, `contentType` TEXT",
                    "`literacySkill`, `contentIds`, `contentType`");
            requireExperimentColumns(database, "NumeracyAssessmentEvent",
                    "`numeracySkill` TEXT NOT NULL, `numberValues` TEXT NOT NULL",
                    "`numeracySkill`, `numberValues`");
            requireExperimentColumns(database, "LetterSoundAssessmentEvent",
                    "`letterSoundLetters` TEXT NOT NULL, `letterSoundSounds` TEXT NOT NULL, `letterSoundId` INTEGER",
                    "`letterSoundLetters`, `letterSoundSounds`, `letterSoundId`");
            requireExperimentColumns(database, "WordAssessmentEvent",
                    "`wordText` TEXT NOT NULL, `wordId` INTEGER",
                    "`wordText`, `wordId`");
            requireExperimentColumns(database, "NumberAssessmentEvent",
                    "`numberValue` INTEGER NOT NULL, `numberSymbol` TEXT, `numberId` INTEGER",
                    "`numberValue`, `numberSymbol`, `numberId`");
        }
    };

    private static final Migration MIGRATION_8_9 = new Migration(8, 9) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 9)");

            String sql = "DROP TABLE IF EXISTS `LetterSoundAssessmentEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_9_10 = new Migration(9, 10) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 10)");

            String sql = "DROP TABLE IF EXISTS `NumberAssessmentEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_10_11 = new Migration(10, 11) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 11)");

            String sql = "DROP TABLE IF EXISTS `WordAssessmentEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_11_12 = new Migration(11, 12) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 12)");

            String sql = "DROP TABLE IF EXISTS `LetterSoundLearningEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_12_13 = new Migration(12, 13) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 13");

            String sql = "DROP TABLE IF EXISTS `NumberLearningEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_13_14 = new Migration(13, 14) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 14");

            String sql = "DROP TABLE IF EXISTS `StoryBookLearningEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_14_15 = new Migration(14, 15) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 15");

            String sql = "DROP TABLE IF EXISTS `VideoLearningEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_15_16 = new Migration(15, 16) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 16)");

            String sql = "DROP TABLE IF EXISTS `WordLearningEvent`";
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    };

    private static final Migration MIGRATION_16_17 = new Migration(16, 17) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 17)");

            String[] tables = {
                    "LiteracyAssessmentEvent",
                    "LiteracyLearningEvent",
                    "NumeracyAssessmentEvent",
                    "NumeracyLearningEvent"
            };
            for (String table : tables) {
                String sql = "ALTER TABLE `" + table + "` ADD COLUMN `versionCode` INTEGER NOT NULL DEFAULT 0";
                Timber.i("sql: %s", sql);
                database.execSQL(sql);
            }
        }
    };

    private static final Migration MIGRATION_17_18 = new Migration(17, 18) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            Timber.i("migrate (" + database.getVersion() + " --> 18)");

            // Rename versionCode to packageVersion
            renameVersionCodeColumn(database, "LiteracyAssessmentEvent",
                    "`literacySkill` TEXT NOT NULL, `contentIds` TEXT, `contentType` TEXT, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `packageVersion` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `masteryScore` REAL NOT NULL, `timeSpentMs` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT NOT NULL, `experimentGroup` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT",
                    "`literacySkill`, `contentIds`, `contentType`, `androidId`, `packageName`, `timestamp`, `masteryScore`, `timeSpentMs`, `additionalData`, `researchExperiment`, `experimentGroup`, `id`");
            renameVersionCodeColumn(database, "LiteracyLearningEvent",
                    "`literacySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `packageVersion` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT",
                    "`literacySkill`, `androidId`, `packageName`, `timestamp`, `additionalData`, `researchExperiment`, `experimentGroup`, `id`");
            renameVersionCodeColumn(database, "NumeracyAssessmentEvent",
                    "`numeracySkill` TEXT NOT NULL, `numberValues` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `packageVersion` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `masteryScore` REAL NOT NULL, `timeSpentMs` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT NOT NULL, `experimentGroup` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT",
                    "`numeracySkill`, `numberValues`, `androidId`, `packageName`, `timestamp`, `masteryScore`, `timeSpentMs`, `additionalData`, `researchExperiment`, `experimentGroup`, `id`");
            renameVersionCodeColumn(database, "NumeracyLearningEvent",
                    "`numeracySkill` TEXT NOT NULL, `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `packageVersion` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT, `experimentGroup` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT",
                    "`numeracySkill`, `androidId`, `packageName`, `timestamp`, `additionalData`, `researchExperiment`, `experimentGroup`, `id`");
        }
    };

    /**
     * {@code ALTER TABLE ... RENAME COLUMN} requires SQLite 3.25, which is not available on API 29,
     * so the table has to be re-created. The AUTOINCREMENT counter is carried over, so that the IDs
     * of previously deleted events are not reused.
     */
    private static void renameVersionCodeColumn(
            SupportSQLiteDatabase database,
            String table,
            String newColumnDefinitions,
            String unchangedColumnNames
    ) {
        String newTable = table + "_new";
        String[] statements = {
                "CREATE TABLE `" + newTable + "` (" + newColumnDefinitions + ")",
                "INSERT INTO `" + newTable + "` (" + unchangedColumnNames + ", `packageVersion`) SELECT " + unchangedColumnNames + ", `versionCode` FROM `" + table + "`",
                "DELETE FROM sqlite_sequence WHERE name = '" + newTable + "'",
                "INSERT INTO sqlite_sequence (name, seq) SELECT '" + newTable + "', seq FROM sqlite_sequence WHERE name = '" + table + "'",
                "DROP TABLE `" + table + "`",
                "ALTER TABLE `" + newTable + "` RENAME TO `" + table + "`"
        };
        for (String sql : statements) {
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    }

    /**
     * SQLite cannot add a NOT NULL constraint to an existing column, so the table has to be
     * re-created. Rows lacking the experiment data are not copied.
     */
    private static void requireExperimentColumns(
            SupportSQLiteDatabase database,
            String table,
            String specificColumnDefinitions,
            String specificColumnNames
    ) {
        String columnNames = specificColumnNames + ", `androidId`, `packageName`, `timestamp`, `masteryScore`, `timeSpentMs`, `additionalData`, `researchExperiment`, `experimentGroup`, `id`";
        String[] statements = {
                "CREATE TABLE `" + table + "_new` (" + specificColumnDefinitions + ", `androidId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `masteryScore` REAL NOT NULL, `timeSpentMs` INTEGER NOT NULL, `additionalData` TEXT, `researchExperiment` TEXT NOT NULL, `experimentGroup` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT)",
                "INSERT INTO `" + table + "_new` (" + columnNames + ") SELECT " + columnNames + " FROM `" + table + "` WHERE `researchExperiment` IS NOT NULL AND `experimentGroup` IS NOT NULL",
                "DROP TABLE `" + table + "`",
                "ALTER TABLE `" + table + "_new` RENAME TO `" + table + "`"
        };
        for (String sql : statements) {
            Timber.i("sql: %s", sql);
            database.execSQL(sql);
        }
    }
}
