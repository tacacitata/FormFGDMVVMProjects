package edu.project.formfgdmvvmprojects.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.activityViewModels
import dagger.hilt.android.AndroidEntryPoint
import edu.project.formfgdmvvmprojects.R
import edu.project.formfgdmvvmprojects.databinding.ActivityMainBinding
import edu.project.formfgdmvvmprojects.databinding.FragmentInputBinding
import edu.project.formfgdmvvmprojects.model.AttendanceModel
import edu.project.formfgdmvvmprojects.viewmodel.AttendanceViewModel

@AndroidEntryPoint

class InputFragment : Fragment() {

    private lateinit var binding: FragmentInputBinding

    private val viewModel: AttendanceViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentInputBinding.inflate(inflater, container, false)

        //Pengisian spinner dengan item res array
        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.kategori_peserta,
            android.R.layout.simple_spinner_item
        ).also {adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spnKategori.adapter = adapter
        }

        //Pengambilan value dari field view
        binding.btnSubmit.setOnClickListener {
            val model = AttendanceModel(
                name = binding.edtNama.text.toString(),
                phone = binding.edtTelefon.text.toString(),
                email = binding.edtEmail.text.toString(),
                gender = if(binding.radLakilaki.isChecked) "Laki-laki" else "Perempuan",
                skillset = listOfNotNull(
                    if (binding.chkAlgo.isChecked) "Algoritma" else null,
                    if (binding.chkProblemSolving.isChecked) "Problem Solving" else null,
                    if (binding.chkCriticalThinking.isChecked) "Critical Thinking" else null,
                    if (binding.chkProgramming.isChecked) "Programming" else null,
                    if (binding.chkDesignThinking.isChecked) "Design Thinking" else null
                ).joinToString(),
                kategori = binding.spnKategori.selectedItem?.toString() ?: "Tidak Diketahui"
            )

            viewModel.setAttendanceData(model)

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, OutputFragment())
                .addToBackStack(null)
                .commit()
        }

        return binding.root
    }

}