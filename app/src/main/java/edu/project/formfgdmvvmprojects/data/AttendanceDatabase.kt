package edu.project.formfgdmvvmprojects.data

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.project.formfgdmvvmprojects.model.AttendanceModel

@Database(entities=[AttendanceModel::class], version = 1, exportSchema = false)

abstract class AttendanceDatabase : RoomDatabase() {

    abstract fun attendanceDao(): AttendanceDao
}