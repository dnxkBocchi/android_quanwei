package com.example.bocchi.ui.criminal

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bocchi.database.criminal.Crime
import com.example.bocchi.databinding.FragmentCrimeListBinding
import com.example.bocchi.databinding.ListItemCrimeBinding
import com.example.bocchi.databinding.ListItemCrimePoliceBinding
import java.text.SimpleDateFormat
import java.util.Locale

private const val TAG = "CrimeListFragment"

class CrimeListFragment : Fragment() {
    private var _binding: FragmentCrimeListBinding? = null
    private val binding get() = _binding!!
    private val crimeListViewModel: CrimeListViewModel by viewModels()
    private var adapter: CrimeAdapter? = null

    companion object {
        private const val VIEW_TYPE_NORMAL = 0
        private const val VIEW_TYPE_POLICE = 1
        fun newInstance(): CrimeListFragment {
            return CrimeListFragment()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "Total crimes: ${crimeListViewModel.crimes.size}")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCrimeListBinding.inflate(inflater, container, false)
        // RecyclerView本身无法在屏幕上给要显示的列表项安排位置
        // RecyclerView的任务仅限于回收和摆放屏幕上的View
        // 它把这项工作委托给LayoutManager处理
        binding.rvCrime.layoutManager = LinearLayoutManager(context)
        updateUI()
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun updateUI() {
        val crimes = crimeListViewModel.crimes
        adapter = CrimeAdapter(crimes)
        binding.rvCrime.adapter = adapter
    }

    // ViewHolder会引用列表项视图
    // 推荐把数据和视图的绑定工作都放在CrimeHolder里处理
    private inner class CrimeHolder(
        val binding: ListItemCrimeBinding
    ) : RecyclerView.ViewHolder(binding.root), View.OnClickListener {
        private lateinit var crime: Crime
        private val formatter = SimpleDateFormat("yyyy/M/d EEEE HH:mm", Locale.ENGLISH)

        init {
            // 创建ViewHolder时，注册监听器
            itemView.setOnClickListener(this)
        }

        fun bind(crime: Crime) {
            this.crime = crime
            binding.tvCrimeTitle.text = this.crime.title
            binding.tvCrimeDate.text = formatter.format(this.crime.date)
            binding.ivCrimeSolved.visibility = if (crime.isSolved) {
                View.VISIBLE
            } else {
                View.GONE
            }
        }

        override fun onClick(v: View) {
            Toast.makeText(
                context, "${crime.title} pressed!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private inner class PoliceCrimeHolder(
        val binding: ListItemCrimePoliceBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(crime: Crime) {
            binding.tvCrimeTitle.text = crime.title
            binding.tvCrimeDate.text = crime.date.toString()

            binding.btnContactPolice.setOnClickListener {
                Toast.makeText(
                    binding.root.context,
                    "Contact Police!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Adapter负责创建ViewHolder和绑定数据
    private inner class CrimeAdapter(var crimes: List<Crime>) :
        RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): RecyclerView.ViewHolder {
            val inflater = LayoutInflater.from(parent.context)

            return when (viewType) {
                VIEW_TYPE_POLICE -> {
                    val binding = ListItemCrimePoliceBinding.inflate(
                        inflater,
                        parent,
                        false
                    )
                    PoliceCrimeHolder(binding)
                }

                else -> {
                    val binding = ListItemCrimeBinding.inflate(
                        inflater,
                        parent,
                        false
                    )
                    CrimeHolder(binding)
                }
            }
        }

        override fun onBindViewHolder(
            holder: RecyclerView.ViewHolder,
            position: Int
        ) {
            val crime = crimes[position]
            when (holder) {
                is CrimeHolder -> holder.bind(crime)
                is PoliceCrimeHolder -> holder.bind(crime)
            }
        }

        override fun getItemViewType(position: Int): Int {
            return if (crimes[position].requiresPolice) {
                VIEW_TYPE_POLICE
            } else {
                VIEW_TYPE_NORMAL
            }
        }

        override fun getItemCount(): Int = crimes.size
    }
}