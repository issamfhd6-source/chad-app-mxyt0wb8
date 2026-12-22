package com.nafha.perfume.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nafha.perfume.data.PerfumeDatabase
import com.nafha.perfume.data.PerfumeEntity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class PerfumeViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = PerfumeDatabase.getDatabase(application).perfumeDao()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val perfumes: StateFlow<List<PerfumeEntity>> = _searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.isEmpty()) dao.getAllPerfumes()
            else dao.searchPerfumes(query)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        seedInitialData()
    }

    private fun seedInitialData() {
        viewModelScope.launch {
            if (dao.getCount() == 0) {
                val initialList = listOf(
                    PerfumeEntity(0, "عود ملكي", "Nafha", "شرقي", "هيل", "بخور", "عود", "شتاء", "فخامة عربية"),
                    PerfumeEntity(0, "مسك النخبة", "Nafha", "بودري", "ورد", "مسك", "أخشاب", "كل الفصول", "نظافة وانتعاش"),
                    PerfumeEntity(0, "ورد طائفي", "Nafha", "زهري", "ورد", "ياسمين", "مسك", "ربيع", "عبير الزهور"),
                    PerfumeEntity(0, "عنبر الشرق", "Nafha", "دافئ", "زعفران", "عنبر", "جلد", "خريف", "لمسة شرقية"),
                    PerfumeEntity(0, "باشولي معتق", "Nafha", "ترابي", "برغموت", "باشولي", "فانيليا", "شتاء", "غموض وجاذبية"),
                    PerfumeEntity(0, "ياسمين الفجر", "Nafha", "زهري", "ياسمين", "زنبق", "خشب", "صيف", "نعومة الصباح"),
                    PerfumeEntity(0, "صندل هندي", "Nafha", "خشبي", "بهارات", "صندل", "عنبر", "كل الفصول", "هدوء نفسي"),
                    PerfumeEntity(0, "لافندر فرنسي", "Nafha", "أروماتك", "لافندر", "ميرمية", "مسك", "صيف", "استرخاء تام"),
                    PerfumeEntity(0, "حمضيات الصباح", "Nafha", "منعش", "ليمون", "برتقال", "نعناع", "صيف", "طاقة وحيوية"),
                    PerfumeEntity(0, "فانيليا مدغشقر", "Nafha", "حلو", "سكر", "فانيليا", "كراميل", "شتاء", "دفء وحلاوة")
                )
                initialList.forEach { dao.insertPerfume(it) }
            }
        }
    }

    fun onSearch(query: String) {
        _searchQuery.value = query
    }

    fun addPerfume(name: String, family: String, brand: String) {
        viewModelScope.launch {
            dao.insertPerfume(PerfumeEntity(
                name = name, family = family, brand = brand,
                topNotes = "غير محدد", middleNotes = "غير محدد", baseNotes = "غير محدد",
                season = "غير محدد", description = "إضافة يدوية"
            ))
        }
    }
}
