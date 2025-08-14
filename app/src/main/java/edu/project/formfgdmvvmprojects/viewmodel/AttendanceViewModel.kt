package edu.project.formfgdmvvmprojects.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Insert
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.project.formfgdmvvmprojects.model.AttendanceModel
import edu.project.formfgdmvvmprojects.repository.AttendanceRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel

class AttendanceViewModel @Inject constructor(
    private val repository: AttendanceRepository
) : ViewModel() {

    //private val _attendanceData = MutableLiveData<AttendanceModel>()
    //val attendanceData: LiveData<AttendanceModel> get() = _attendanceData

    val attendanceList = repository.getAll().asLiveData()

    //fungsi untuk menyimpan data peserta
    fun setAttendanceData(model: AttendanceModel) {
        //_attendanceData.value = model
        viewModelScope.launch {
            repository.insert(model)
        }
    }
}