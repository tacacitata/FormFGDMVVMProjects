package edu.project.formfgdmvvmprojects.repository

import edu.project.formfgdmvvmprojects.data.AttendanceDao
import edu.project.formfgdmvvmprojects.model.AttendanceModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AttendanceRepository @Inject constructor(private val attendanceDao: AttendanceDao) {

    suspend fun insert(attendance: AttendanceModel) = attendanceDao.insert(attendance)

    fun getAll():Flow<List<AttendanceModel>> = attendanceDao.getAll()

}