package edu.project.formfgdmvvmprojects.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import dagger.hilt.android.AndroidEntryPoint
import edu.project.formfgdmvvmprojects.R
import edu.project.formfgdmvvmprojects.databinding.FragmentOutputBinding
import edu.project.formfgdmvvmprojects.viewmodel.AttendanceViewModel

@AndroidEntryPoint

class OutputFragment : Fragment() {

    private lateinit var binding: FragmentOutputBinding

    private val viewModel: AttendanceViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentOutputBinding.inflate(inflater, container, false)

        viewModel.attendanceList.observe(viewLifecycleOwner) { list ->
            binding.txtViewOutput.text = list.joinToString("\n\n") {
                "Nama: ${it.name}\n" +
                        "No HP: ${it.phone}\n" +
                        "Email: ${it.email}\n" +
                        "Jenis Kelamin: ${it.gender}\n" +
                        "Skill: ${it.skillset}\n" +
                        "Kategori: ${it.kategori}"
            }


        }

        return binding.root
    }

}