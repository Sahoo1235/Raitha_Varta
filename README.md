RAITHA-VARTA APP - COMPLETE DEVELOPMENT SOP
Standard Operating Procedure for Android Development Team
Project: Raitha-Varta (Agriculture Flash-Card Advisor)
Platform: Android 8.0+ (API Level 26+)
Language: Kotlin (Primary) / Java (Alternative)
Target Users: Farmers in Karnataka, India
Primary Language: Kannada (with English support)

📋 TABLE OF CONTENTS
Project Overview
Technical Stack & Architecture
Screen-by-Screen Development Guide
Navigation & Screen Flow
Backend Architecture
Database Schema
UI/UX Design Guidelines
Implementation Roadmap
Testing & Quality Assurance
Deployment Instructions
1. PROJECT OVERVIEW
1.1 Problem Statement
Agricultural experts release weekly "Crop Advisories" as lengthy PDF files that farmers find boring and difficult to act upon. Farmers need short, visually engaging, actionable tips specific to their district's conditions.

1.2 Solution
Raitha-Varta transforms complex agricultural research into daily 1-minute flash-card tips - an "Instagram for Farming" approach with scientifically verified information.

1.3 Core Features
✅ Daily swipeable flash-card tips
✅ Crop-specific filtering (Paddy, Areca Nut, Coconut, Tomato)
✅ Success stories from local farmers
✅ Expert Ask feature (simulated AI diagnosis)
✅ Offline-first architecture
✅ Kannada language support
1.4 Success Metrics
App loads daily tip in < 2 seconds
100% Kannada language support
High-contrast UI readable in direct sunlight
Works offline after initial data sync
2. TECHNICAL STACK & ARCHITECTURE
2.1 Development Environment
text

IDE: Android Studio (Latest Stable Version)
Language: Kotlin
Min SDK: 26 (Android 8.0)
Target SDK: 34 (Android 14)
Build System: Gradle (Kotlin DSL)
2.2 Core Technologies
Component	Technology	Version	Purpose
UI Framework	ViewPager2	Latest	Swipeable card interface
Architecture	MVVM + Repository Pattern	-	Clean architecture
Dependency Injection	Hilt	2.48+	Dependency management
Database	Room	2.6.0+	Local data persistence
Image Loading	Glide	4.16.0+	Image caching & loading
Networking	Retrofit + OkHttp	2.9.0+	API communication
Async Operations	Kotlin Coroutines + Flow	1.7.0+	Background tasks
UI Components	Material Design 3	1.10.0+	Modern UI components
Navigation	Navigation Component	2.7.0+	Screen navigation
Localization	Android Resources	Built-in	Kannada support
2.3 Optional/Future Technologies
text

- Firebase Firestore: Cloud sync
- Firebase Cloud Messaging: Push notifications
- TensorFlow Lite: On-device disease detection
- CameraX: Advanced camera features
- WorkManager: Scheduled background tasks
2.4 Architecture Pattern
text

┌─────────────────────────────────────────┐
│           PRESENTATION LAYER            │
│  (Activities, Fragments, ViewModels)    │
└───────────────┬─────────────────────────┘
                │
┌───────────────▼─────────────────────────┐
│            DOMAIN LAYER                 │
│     (Use Cases, Business Logic)         │
└───────────────┬─────────────────────────┘
                │
┌───────────────▼─────────────────────────┐
│             DATA LAYER                  │
│  (Repositories, Room DB, Remote APIs)   │
└─────────────────────────────────────────┘
3. SCREEN-BY-SCREEN DEVELOPMENT GUIDE
🖥️ SCREEN 1: SPLASH SCREEN (Optional but Recommended)
Screen Purpose
Brand introduction and initial data loading.

UI Elements
App logo (centered)
App name "ಕೃಷಿ ವಾರ್ತೆ" (Raitha-Varta in Kannada)
Loading indicator
Tagline: "ನಿಮ್ಮ ಜೇಬಿನಲ್ಲಿ ಕೃಷಿ ಸಲಹೆಗಾರ" (Your pocket farm advisor)
Technical Implementation
Kotlin

// File: SplashActivity.kt

@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {
    
    private val viewModel: SplashViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        // Pre-load essential data
        lifecycleScope.launch {
            delay(2000) // Show splash for 2 seconds
            viewModel.initializeApp()
            
            // Navigate to main screen
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        }
    }
}
XML Layout (activity_splash.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/green_primary">

    <ImageView
        android:id="@+id/ivLogo"
        android:layout_width="120dp"
        android:layout_height="120dp"
        android:src="@drawable/ic_app_logo"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.4"/>

    <TextView
        android:id="@+id/tvAppName"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="@string/app_name_kannada"
        android:textSize="28sp"
        android:textColor="@color/white"
        android:fontFamily="@font/noto_sans_kannada_bold"
        android:layout_marginTop="16dp"
        app:layout_constraintTop_toBottomOf="@id/ivLogo"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

    <ProgressBar
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:indeterminateTint="@color/white"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        android:layout_marginBottom="48dp"/>

</androidx.constraintlayout.widget.ConstraintLayout>
Navigation
Exits to: Screen 2 (The Feed - Home)
Duration: 2 seconds auto-navigation
🖥️ SCREEN 2: THE FEED (HOME SCREEN - MAIN)
Screen Purpose
Display daily agricultural tips as swipeable flash-cards. This is the PRIMARY screen users interact with.

UI Elements
Top Bar:

App logo (left)
Filter button (right) → Opens Screen 3
Date indicator (Kannada format)
ViewPager2 Card Display:

High-quality crop/pest image (16:9 ratio)
Crop name badge (e.g., "ಭತ್ತ" - Paddy)
Actionable tip (1-2 sentences in Kannada)
Action button ("ಈಗ ಮಾಡಿ" - Do Now)
Swipe indicator dots at bottom
Bottom Navigation Bar:

Home (current)
Success Stories → Screen 4
Expert Ask → Screen 5
Technical Implementation
Kotlin

// File: HomeFragment.kt

@AndroidEntryPoint
class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()
    private lateinit var tipsAdapter: TipsCardAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViewPager()
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupViewPager() {
        tipsAdapter = TipsCardAdapter(
            onActionClick = { tip ->
                showActionDialog(tip)
            }
        )
        
        binding.viewPagerTips.apply {
            adapter = tipsAdapter
            orientation = ViewPager2.ORIENTATION_VERTICAL
            offscreenPageLimit = 1
            
            // Add page transformer for smooth animation
            setPageTransformer(DepthPageTransformer())
        }
        
        // Link dots indicator
        binding.dotsIndicator.attachTo(binding.viewPagerTips)
    }
    
    private fun setupObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.tips.collectLatest { tips ->
                tipsAdapter.submitList(tips)
            }
        }
        
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.selectedCrop.collectLatest { crop ->
                binding.tvSelectedCrop.text = crop?.nameKannada ?: "ಎಲ್ಲಾ"
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.ivFilter.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_filter)
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
Adapter for Cards
Kotlin

// File: TipsCardAdapter.kt

class TipsCardAdapter(
    private val onActionClick: (AgriTip) -> Unit
) : ListAdapter<AgriTip, TipsCardAdapter.TipViewHolder>(TipDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val binding = ItemTipCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TipViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class TipViewHolder(
        private val binding: ItemTipCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(tip: AgriTip) {
            binding.apply {
                // Load image with Glide
                Glide.with(itemView.context)
                    .load(tip.imageUrl)
                    .placeholder(R.drawable.placeholder_crop)
                    .error(R.drawable.error_image)
                    .into(ivCropImage)
                
                // Set crop badge
                tvCropName.text = tip.cropNameKannada
                
                // Set tip text
                tvTipTitle.text = tip.titleKannada
                tvTipDescription.text = tip.descriptionKannada
                
                // Action button
                btnAction.setOnClickListener {
                    onActionClick(tip)
                }
                
                // Set background color based on crop type
                cardContainer.setCardBackgroundColor(
                    ContextCompat.getColor(itemView.context, tip.getCropColor())
                )
            }
        }
    }
    
    class TipDiffCallback : DiffUtil.ItemCallback<AgriTip>() {
        override fun areItemsTheSame(oldItem: AgriTip, newItem: AgriTip): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: AgriTip, newItem: AgriTip): Boolean {
            return oldItem == newItem
        }
    }
}
XML Layout (fragment_home.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/background_light">

    <!-- Top Bar -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/green_primary"
        app:layout_constraintTop_toTopOf="parent">
        
        <ImageView
            android:id="@+id/ivAppLogo"
            android:layout_width="32dp"
            android:layout_height="32dp"
            android:src="@drawable/ic_app_logo_white"
            android:layout_gravity="start"/>
        
        <TextView
            android:id="@+id/tvDate"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="೧೫ ಮೇ ೨೦೨೬"
            android:textColor="@color/white"
            android:layout_gravity="center"
            android:fontFamily="@font/noto_sans_kannada"/>
        
        <ImageView
            android:id="@+id/ivFilter"
            android:layout_width="32dp"
            android:layout_height="32dp"
            android:src="@drawable/ic_filter"
            android:layout_gravity="end"
            android:layout_marginEnd="16dp"
            android:background="?attr/selectableItemBackgroundBorderless"/>
            
    </com.google.android.material.appbar.MaterialToolbar>

    <!-- Selected Crop Indicator -->
    <com.google.android.material.chip.Chip
        android:id="@+id/tvSelectedCrop"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="ಎಲ್ಲಾ ಬೆಳೆಗಳು"
        android:textSize="14sp"
        app:chipBackgroundColor="@color/chip_background"
        android:layout_margin="16dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintStart_toStartOf="parent"/>

    <!-- ViewPager2 for Cards -->
    <androidx.viewpager2.widget.ViewPager2
        android:id="@+id/viewPagerTips"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_marginTop="8dp"
        android:layout_marginBottom="8dp"
        app:layout_constraintTop_toBottomOf="@id/tvSelectedCrop"
        app:layout_constraintBottom_toTopOf="@id/dotsIndicator"/>

    <!-- Dots Indicator -->
    <com.tbuonomo.viewpagerdotsindicator.DotsIndicator
        android:id="@+id/dotsIndicator"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="8dp"
        app:dotsColor="@color/dots_inactive"
        app:dotsSize="8dp"
        app:selectedDotColor="@color/green_primary"
        app:layout_constraintBottom_toTopOf="@id/bottomNavigation"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

    <!-- Bottom Navigation -->
    <com.google.android.material.bottomnavigation.BottomNavigationView
        android:id="@+id/bottomNavigation"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:background="@color/white"
        app:menu="@menu/bottom_nav_menu"
        app:labelVisibilityMode="labeled"
        app:layout_constraintBottom_toBottomOf="parent"/>

</androidx.constraintlayout.widget.ConstraintLayout>
Card Item Layout (item_tip_card.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/cardContainer"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_margin="16dp"
    app:cardCornerRadius="16dp"
    app:cardElevation="8dp">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent">

        <!-- Crop Image -->
        <ImageView
            android:id="@+id/ivCropImage"
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:scaleType="centerCrop"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_constraintBottom_toTopOf="@id/contentContainer"
            app:layout_constraintDimensionRatio="16:9"/>

        <!-- Gradient Overlay -->
        <View
            android:layout_width="match_parent"
            android:layout_height="100dp"
            android:background="@drawable/gradient_overlay"
            app:layout_constraintBottom_toBottomOf="@id/ivCropImage"/>

        <!-- Crop Name Badge -->
        <com.google.android.material.chip.Chip
            android:id="@+id/tvCropName"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="ಭತ್ತ"
            android:textColor="@color/white"
            android:textStyle="bold"
            android:layout_margin="16dp"
            app:chipBackgroundColor="@color/badge_green"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_constraintEnd_toEndOf="parent"/>

        <!-- Content Container -->
        <LinearLayout
            android:id="@+id/contentContainer"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="20dp"
            android:background="@color/white"
            app:layout_constraintBottom_toBottomOf="parent">

            <!-- Tip Title -->
            <TextView
                android:id="@+id/tvTipTitle"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="ಬೇಳೆಕಾಯಿ ರೋಗ ನಿಯಂತ್ರಣ"
                android:textSize="22sp"
                android:textStyle="bold"
                android:textColor="@color/text_primary"
                android:fontFamily="@font/noto_sans_kannada_bold"
                android:layout_marginBottom="8dp"/>

            <!-- Tip Description -->
            <TextView
                android:id="@+id/tvTipDescription"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ 2 ಗ್ರಾಂ ಕಾರ್ಬೆಂಡಜಿಮ್ ಮಿಶ್ರಣ ಮಾಡಿ ಸಸ್ಯದ ಬೇರಿಗೆ ಸಿಂಪಡಿಸಿ."
                android:textSize="16sp"
                android:lineSpacingExtra="4dp"
                android:textColor="@color/text_secondary"
                android:fontFamily="@font/noto_sans_kannada"
                android:layout_marginBottom="16dp"/>

            <!-- Action Button -->
            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnAction"
                android:layout_width="match_parent"
                android:layout_height="56dp"
                android:text="ಈಗ ಮಾಡಿ"
                android:textSize="18sp"
                android:textStyle="bold"
                app:cornerRadius="12dp"
                app:icon="@drawable/ic_check"
                app:iconGravity="textStart"
                android:backgroundTint="@color/green_primary"/>

        </LinearLayout>

    </androidx.constraintlayout.widget.ConstraintLayout>

</com.google.android.material.card.MaterialCardView>
ViewModel
Kotlin

// File: HomeViewModel.kt

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: AgriTipsRepository
) : ViewModel() {
    
    private val _selectedCrop = MutableStateFlow<Crop?>(null)
    val selectedCrop: StateFlow<Crop?> = _selectedCrop.asStateFlow()
    
    val tips: StateFlow<List<AgriTip>> = selectedCrop
        .flatMapLatest { crop ->
            if (crop == null) {
                repository.getAllTips()
            } else {
                repository.getTipsByCrop(crop.id)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun filterByCrop(crop: Crop?) {
        _selectedCrop.value = crop
    }
}
Navigation
Swipe up/down: Navigate between tip cards
Filter icon: Opens Screen 3 (Category Filter)
Bottom Nav - Success Stories: Opens Screen 4
Bottom Nav - Expert Ask: Opens Screen 5
Action Button: Shows confirmation dialog/marks as completed
🖥️ SCREEN 3: CATEGORY FILTER
Screen Purpose
Allow users to filter tips by specific crop types.

UI Elements
Top Bar:

Back button
Title: "ಬೆಳೆ ಆಯ್ಕೆ ಮಾಡಿ" (Select Crop)
Filter Options (Grid Layout):

"ಎಲ್ಲಾ" (All) - Default
"ಭತ್ತ" (Paddy) with icon
"ಅಡಿಕೆ" (Areca Nut) with icon
"ತೆಂಗು" (Coconut) with icon
"ಟೊಮೇಟೊ" (Tomato) with icon
Apply Button (bottom)

Technical Implementation
Kotlin

// File: FilterFragment.kt

@AndroidEntryPoint
class FilterFragment : Fragment() {
    
    private var _binding: FragmentFilterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by activityViewModels()
    
    private var selectedCrop: Crop? = null
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFilterBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupToolbar()
        setupCropSelection()
        observeSelectedCrop()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun setupCropSelection() {
        binding.apply {
            chipAll.setOnClickListener { selectCrop(null, chipAll) }
            chipPaddy.setOnClickListener { selectCrop(Crop.PADDY, chipPaddy) }
            chipArecaNut.setOnClickListener { selectCrop(Crop.ARECA_NUT, chipArecaNut) }
            chipCoconut.setOnClickListener { selectCrop(Crop.COCONUT, chipCoconut) }
            chipTomato.setOnClickListener { selectCrop(Crop.TOMATO, chipTomato) }
            
            btnApply.setOnClickListener {
                viewModel.filterByCrop(selectedCrop)
                findNavController().navigateUp()
            }
        }
    }
    
    private fun selectCrop(crop: Crop?, selectedChip: Chip) {
        selectedCrop = crop
        
        // Reset all chips
        listOf(
            binding.chipAll,
            binding.chipPaddy,
            binding.chipArecaNut,
            binding.chipCoconut,
            binding.chipTomato
        ).forEach {
            it.isChecked = false
            it.chipBackgroundColor = ColorStateList.valueOf(
                ContextCompat.getColor(requireContext(), R.color.chip_unselected)
            )
        }
        
        // Highlight selected
        selectedChip.isChecked = true
        selectedChip.chipBackgroundColor = ColorStateList.valueOf(
            ContextCompat.getColor(requireContext(), R.color.green_primary)
        )
    }
    
    private fun observeSelectedCrop() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.selectedCrop.collectLatest { crop ->
                // Pre-select current filter
                when (crop) {
                    null -> selectCrop(null, binding.chipAll)
                    Crop.PADDY -> selectCrop(crop, binding.chipPaddy)
                    Crop.ARECA_NUT -> selectCrop(crop, binding.chipArecaNut)
                    Crop.COCONUT -> selectCrop(crop, binding.chipCoconut)
                    Crop.TOMATO -> selectCrop(crop, binding.chipTomato)
                }
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
XML Layout (fragment_filter.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/background_light">

    <!-- Toolbar -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/green_primary"
        app:title="ಬೆಳೆ ಆಯ್ಕೆ ಮಾಡಿ"
        app:titleTextColor="@color/white"
        app:navigationIcon="@drawable/ic_back"
        app:layout_constraintTop_toTopOf="parent"/>

    <!-- Filter Grid -->
    <GridLayout
        android:id="@+id/gridCrops"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="24dp"
        android:columnCount="2"
        android:rowCount="3"
        app:layout_constraintTop_toBottomOf="@id/toolbar">

        <!-- All Crops -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipAll"
            style="@style/Widget.Material3.Chip.Filter"
            android:layout_width="0dp"
            android:layout_height="80dp"
            android:layout_columnWeight="1"
            android:layout_margin="8dp"
            android:text="ಎಲ್ಲಾ ಬೆಳೆಗಳು"
            android:textSize="16sp"
            android:checked="true"
            app:chipIcon="@drawable/ic_all_crops"
            app:chipIconSize="32dp"
            app:chipBackgroundColor="@color/green_primary"/>

        <!-- Paddy -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipPaddy"
            style="@style/Widget.Material3.Chip.Filter"
            android:layout_width="0dp"
            android:layout_height="80dp"
            android:layout_columnWeight="1"
            android:layout_margin="8dp"
            android:text="ಭತ್ತ"
            android:textSize="16sp"
            app:chipIcon="@drawable/ic_paddy"
            app:chipIconSize="32dp"/>

        <!-- Areca Nut -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipArecaNut"
            style="@style/Widget.Material3.Chip.Filter"
            android:layout_width="0dp"
            android:layout_height="80dp"
            android:layout_columnWeight="1"
            android:layout_margin="8dp"
            android:text="ಅಡಿಕೆ"
            android:textSize="16sp"
            app:chipIcon="@drawable/ic_areca_nut"
            app:chipIconSize="32dp"/>

        <!-- Coconut -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipCoconut"
            style="@style/Widget.Material3.Chip.Filter"
            android:layout_width="0dp"
            android:layout_height="80dp"
            android:layout_columnWeight="1"
            android:layout_margin="8dp"
            android:text="ತೆಂಗು"
            android:textSize="16sp"
            app:chipIcon="@drawable/ic_coconut"
            app:chipIconSize="32dp"/>

        <!-- Tomato -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipTomato"
            style="@style/Widget.Material3.Chip.Filter"
            android:layout_width="0dp"
            android:layout_height="80dp"
            android:layout_columnWeight="1"
            android:layout_margin="8dp"
            android:text="ಟೊಮೇಟೊ"
            android:textSize="16sp"
            app:chipIcon="@drawable/ic_tomato"
            app:chipIconSize="32dp"/>

    </GridLayout>

    <!-- Apply Button -->
    <com.google.android.material.button.MaterialButton
        android:id="@+id/btnApply"
        android:layout_width="match_parent"
        android:layout_height="60dp"
        android:layout_margin="24dp"
        android:text="ಅನ್ವಯಿಸಿ"
        android:textSize="18sp"
        android:textStyle="bold"
        app:cornerRadius="12dp"
        android:backgroundTint="@color/green_primary"
        app:layout_constraintBottom_toBottomOf="parent"/>

</androidx.constraintlayout.widget.ConstraintLayout>
Navigation
Back button: Returns to Screen 2 (Feed)
Apply button: Applies filter and returns to Screen 2
🖥️ SCREEN 4: SUCCESS STORIES
Screen Purpose
Display social proof through testimonials from local farmers who successfully applied tips.

UI Elements
Top Bar:

Back button
Title: "ಯಶಸ್ಸಿನ ಕಥೆಗಳು" (Success Stories)
Stories List (RecyclerView):

Each card contains:
Farmer photo (circular)
Farmer name
Location (village/district)
Crop type badge
Short testimonial quote
"Before/After" images (optional)
Date
Technical Implementation
Kotlin

// File: SuccessStoriesFragment.kt

@AndroidEntryPoint
class SuccessStoriesFragment : Fragment() {
    
    private var _binding: FragmentSuccessStoriesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SuccessStoriesViewModel by viewModels()
    private lateinit var storiesAdapter: SuccessStoriesAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSuccessStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupToolbar()
        setupRecyclerView()
        observeStories()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun setupRecyclerView() {
        storiesAdapter = SuccessStoriesAdapter(
            onStoryClick = { story ->
                // Navigate to detailed story view
                val action = SuccessStoriesFragmentDirections
                    .actionSuccessStoriesToStoryDetail(story.id)
                findNavController().navigate(action)
            }
        )
        
        binding.rvStories.apply {
            adapter = storiesAdapter
            layoutManager = LinearLayoutManager(requireContext())
            addItemDecoration(
                DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL)
            )
        }
    }
    
    private fun observeStories() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.successStories.collectLatest { stories ->
                storiesAdapter.submitList(stories)
                binding.tvEmptyState.isVisible = stories.isEmpty()
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
Adapter
Kotlin

// File: SuccessStoriesAdapter.kt

class SuccessStoriesAdapter(
    private val onStoryClick: (SuccessStory) -> Unit
) : ListAdapter<SuccessStory, SuccessStoriesAdapter.StoryViewHolder>(StoryDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemSuccessStoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StoryViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class StoryViewHolder(
        private val binding: ItemSuccessStoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(story: SuccessStory) {
            binding.apply {
                // Load farmer photo
                Glide.with(itemView.context)
                    .load(story.farmerPhotoUrl)
                    .placeholder(R.drawable.placeholder_avatar)
                    .circleCrop()
                    .into(ivFarmerPhoto)
                
                tvFarmerName.text = story.farmerName
                tvLocation.text = "${story.village}, ${story.district}"
                tvTestimonial.text = story.testimonialKannada
                tvDate.text = story.date
                chipCrop.text = story.cropNameKannada
                
                // Before/After images
                if (story.beforeImageUrl != null && story.afterImageUrl != null) {
                    beforeAfterContainer.isVisible = true
                    Glide.with(itemView.context)
                        .load(story.beforeImageUrl)
                        .into(ivBefore)
                    Glide.with(itemView.context)
                        .load(story.afterImageUrl)
                        .into(ivAfter)
                } else {
                    beforeAfterContainer.isVisible = false
                }
                
                root.setOnClickListener { onStoryClick(story) }
            }
        }
    }
    
    class StoryDiffCallback : DiffUtil.ItemCallback<SuccessStory>() {
        override fun areItemsTheSame(oldItem: SuccessStory, newItem: SuccessStory): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: SuccessStory, newItem: SuccessStory): Boolean {
            return oldItem == newItem
        }
    }
}
XML Layout (fragment_success_stories.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- Toolbar -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/green_primary"
        app:title="ಯಶಸ್ಸಿನ ಕಥೆಗಳು"
        app:titleTextColor="@color/white"
        app:navigationIcon="@drawable/ic_back"
        app:layout_constraintTop_toTopOf="parent"/>

    <!-- Stories List -->
    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/rvStories"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:clipToPadding="false"
        android:padding="8dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent"/>

    <!-- Empty State -->
    <TextView
        android:id="@+id/tvEmptyState"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="ಯಾವುದೇ ಕಥೆಗಳು ಲಭ್ಯವಿಲ್ಲ"
        android:textSize="16sp"
        android:textColor="@color/text_secondary"
        android:visibility="gone"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

</androidx.constraintlayout.widget.ConstraintLayout>
Story Card Layout (item_success_story.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_margin="8dp"
    app:cardCornerRadius="12dp"
    app:cardElevation="4dp">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="16dp">

        <!-- Farmer Photo -->
        <com.google.android.material.imageview.ShapeableImageView
            android:id="@+id/ivFarmerPhoto"
            android:layout_width="64dp"
            android:layout_height="64dp"
            android:scaleType="centerCrop"
            app:shapeAppearanceOverlay="@style/CircleImageView"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"/>

        <!-- Farmer Name -->
        <TextView
            android:id="@+id/tvFarmerName"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:text="ರಾಮಪ್ಪ ಗೌಡ"
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="@color/text_primary"
            android:layout_marginStart="12dp"
            app:layout_constraintStart_toEndOf="@id/ivFarmerPhoto"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/ivFarmerPhoto"/>

        <!-- Location -->
        <TextView
            android:id="@+id/tvLocation"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:text="ಕರ್ಕಲ, ಉಡುಪಿ"
            android:textSize="14sp"
            android:textColor="@color/text_secondary"
            android:drawableStart="@drawable/ic_location"
            android:drawablePadding="4dp"
            android:layout_marginStart="12dp"
            android:layout_marginTop="4dp"
            app:layout_constraintStart_toEndOf="@id/ivFarmerPhoto"
            app:layout_constraintTop_toBottomOf="@id/tvFarmerName"/>

        <!-- Crop Badge -->
        <com.google.android.material.chip.Chip
            android:id="@+id/chipCrop"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="ಭತ್ತ"
            android:textSize="12sp"
            app:chipBackgroundColor="@color/chip_background"
            app:layout_constraintStart_toEndOf="@id/ivFarmerPhoto"
            app:layout_constraintTop_toBottomOf="@id/tvLocation"
            android:layout_marginStart="12dp"
            android:layout_marginTop="4dp"/>

        <!-- Testimonial -->
        <TextView
            android:id="@+id/tvTestimonial"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text=""ರೈಥ ವಾರ್ತೆ ಅಪ್ಲಿಕೇಶನ್‌ನ ಸಲಹೆಯಂತೆ ನಾನು ಗೊಬ್ಬರ ಬಳಸಿದ ನಂತರ ನನ್ನ ಭತ್ತ ಇಳುವರಿ 30% ಹೆಚ್ಚಾಗಿದೆ!""
            android:textSize="15sp"
            android:lineSpacingExtra="4dp"
            android:textColor="@color/text_primary"
            android:fontFamily="@font/noto_sans_kannada"
            android:layout_marginTop="12dp"
            app:layout_constraintTop_toBottomOf="@id/ivFarmerPhoto"
            app:layout_constraintStart_toStartOf="parent"/>

        <!-- Before/After Container -->
        <LinearLayout
            android:id="@+id/beforeAfterContainer"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="horizontal"
            android:layout_marginTop="12dp"
            android:visibility="visible"
            app:layout_constraintTop_toBottomOf="@id/tvTestimonial">

            <!-- Before Image -->
            <LinearLayout
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:orientation="vertical"
                android:layout_marginEnd="8dp">

                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="ಮೊದಲು"
                    android:textSize="12sp"
                    android:textStyle="bold"
                    android:gravity="center"
                    android:layout_marginBottom="4dp"/>

                <ImageView
                    android:id="@+id/ivBefore"
                    android:layout_width="match_parent"
                    android:layout_height="120dp"
                    android:scaleType="centerCrop"
                    android:background="@drawable/image_border"/>

            </LinearLayout>

            <!-- After Image -->
            <LinearLayout
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:orientation="vertical"
                android:layout_marginStart="8dp">

                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="ನಂತರ"
                    android:textSize="12sp"
                    android:textStyle="bold"
                    android:gravity="center"
                    android:layout_marginBottom="4dp"/>

                <ImageView
                    android:id="@+id/ivAfter"
                    android:layout_width="match_parent"
                    android:layout_height="120dp"
                    android:scaleType="centerCrop"
                    android:background="@drawable/image_border"/>

            </LinearLayout>

        </LinearLayout>

        <!-- Date -->
        <TextView
            android:id="@+id/tvDate"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="೧೦ ಏಪ್ರಿಲ್ ೨೦೨೬"
            android:textSize="12sp"
            android:textColor="@color/text_tertiary"
            android:layout_marginTop="8dp"
            app:layout_constraintTop_toBottomOf="@id/beforeAfterContainer"
            app:layout_constraintEnd_toEndOf="parent"/>

    </androidx.constraintlayout.widget.ConstraintLayout>

</com.google.android.material.card.MaterialCardView>
Navigation
Back button: Returns to Screen 2 (Feed)
Story card click: Opens detailed story view (optional)
🖥️ SCREEN 5: EXPERT ASK (SIMULATED AI)
Screen Purpose
Allow farmers to upload photos of diseased leaves/crops for diagnosis (simulated AI response).

UI Elements
Top Bar:

Back button
Title: "ತಜ್ಞರನ್ನು ಕೇಳಿ" (Ask Expert)
Main Content:

Large camera icon/button
Text: "ಸಸ್ಯದ ಚಿತ್ರ ತೆಗೆಯಿರಿ" (Take plant photo)
Or: Gallery selection option
Uploaded image preview
Analysis Section (after upload):

Loading animation ("ವಿಶ್ಲೇಷಿಸಲಾಗುತ್ತಿದೆ...")
AI response card:
Disease name
Severity level
Recommended action
Confidence percentage
Technical Implementation
Kotlin

// File: ExpertAskFragment.kt

@AndroidEntryPoint
class ExpertAskFragment : Fragment() {
    
    private var _binding: FragmentExpertAskBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpertAskViewModel by viewModels()
    
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            viewModel.analyzeImage(photoUri!!)
        }
    }
    
    private val galleryLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            viewModel.analyzeImage(it)
        }
    }
    
    private var photoUri: Uri? = null
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExpertAskBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupToolbar()
        setupClickListeners()
        observeAnalysis()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun setupClickListeners() {
        binding.btnCamera.setOnClickListener {
            checkCameraPermissionAndTakePhoto()
        }
        
        binding.btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }
    }
    
    private fun checkCameraPermissionAndTakePhoto() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                takePhoto()
            }
            else -> {
                requestPermissions(
                    arrayOf(Manifest.permission.CAMERA),
                    CAMERA_PERMISSION_CODE
                )
            }
        }
    }
    
    private fun takePhoto() {
        photoUri = createImageUri()
        cameraLauncher.launch(photoUri)
    }
    
    private fun createImageUri(): Uri {
        val imageFile = File(
            requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES),
            "plant_${System.currentTimeMillis()}.jpg"
        )
        return FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            imageFile
        )
    }
    
    private fun observeAnalysis() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.analysisState.collectLatest { state ->
                when (state) {
                    is AnalysisState.Idle -> showIdleState()
                    is AnalysisState.Loading -> showLoadingState(state.imageUri)
                    is AnalysisState.Success -> showResultState(state.diagnosis)
                    is AnalysisState.Error -> showErrorState(state.message)
                }
            }
        }
    }
    
    private fun showIdleState() {
        binding.apply {
            initialState.isVisible = true
            loadingState.isVisible = false
            resultState.isVisible = false
        }
    }
    
    private fun showLoadingState(imageUri: Uri) {
        binding.apply {
            initialState.isVisible = false
            loadingState.isVisible = true
            resultState.isVisible = false
            
            Glide.with(requireContext())
                .load(imageUri)
                .into(ivUploadedImage)
        }
    }
    
    private fun showResultState(diagnosis: PlantDiagnosis) {
        binding.apply {
            initialState.isVisible = false
            loadingState.isVisible = false
            resultState.isVisible = true
            
            tvDiseaseName.text = diagnosis.diseaseNameKannada
            tvSeverity.text = diagnosis.severityKannada
            tvRecommendation.text = diagnosis.recommendationKannada
            progressConfidence.progress = diagnosis.confidencePercent
            tvConfidence.text = "${diagnosis.confidencePercent}%"
            
            // Set severity color
            val severityColor = when (diagnosis.severity) {
                Severity.LOW -> R.color.severity_low
                Severity.MEDIUM -> R.color.severity_medium
                Severity.HIGH -> R.color.severity_high
            }
            chipSeverity.chipBackgroundColor = ColorStateList.valueOf(
                ContextCompat.getColor(requireContext(), severityColor)
            )
        }
    }
    
    private fun showErrorState(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
        showIdleState()
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        when (requestCode) {
            CAMERA_PERMISSION_CODE -> {
                if (grantResults.isNotEmpty() && 
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    takePhoto()
                } else {
                    Toast.makeText(
                        requireContext(),
                        "ಕ್ಯಾಮೆರಾ ಅನುಮತಿ ಅಗತ್ಯವಿದೆ",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    
    companion object {
        private const val CAMERA_PERMISSION_CODE = 100
    }
}
ViewModel
Kotlin

// File: ExpertAskViewModel.kt

@HiltViewModel
class ExpertAskViewModel @Inject constructor(
    private val repository: DiagnosisRepository
) : ViewModel() {
    
    private val _analysisState = MutableStateFlow<AnalysisState>(AnalysisState.Idle)
    val analysisState: StateFlow<AnalysisState> = _analysisState.asStateFlow()
    
    fun analyzeImage(imageUri: Uri) {
        viewModelScope.launch {
            _analysisState.value = AnalysisState.Loading(imageUri)
            
            // Simulate AI processing delay
            delay(3000)
            
            // Simulate AI response (replace with actual API call)
            val diagnosis = simulateAIDiagnosis()
            
            _analysisState.value = AnalysisState.Success(diagnosis)
        }
    }
    
    private fun simulateAIDiagnosis(): PlantDiagnosis {
        // This simulates an AI response - replace with actual GenAI API
        return PlantDiagnosis(
            diseaseNameKannada = "ಭತ್ತದ ಕಂದು ಮಚ್ಚೆ ರೋಗ",
            diseaseNameEnglish = "Brown Spot Disease",
            severityKannada = "ಮಧ್ಯಮ",
            severity = Severity.MEDIUM,
            recommendationKannada = "ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ 2 ಗ್ರಾಂ ಮ್ಯಾಂಕೋಜೆಬ್ ಮಿಶ್ರಣ ಮಾಡಿ 7 ದಿನಗಳವರೆಗೆ ಸಿಂಪಡಿಸಿ",
            confidencePercent = 87,
            timestamp = System.currentTimeMillis()
        )
    }
}

sealed class AnalysisState {
    object Idle : AnalysisState()
    data class Loading(val imageUri: Uri) : AnalysisState()
    data class Success(val diagnosis: PlantDiagnosis) : AnalysisState()
    data class Error(val message: String) : AnalysisState()
}
XML Layout (fragment_expert_ask.xml)
XML

<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- Toolbar -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/green_primary"
        app:title="ತಜ್ಞರನ್ನು ಕೇಳಿ"
        app:titleTextColor="@color/white"
        app:navigationIcon="@drawable/ic_back"
        app:layout_constraintTop_toTopOf="parent"/>

    <!-- Initial State (Camera/Gallery Options) -->
    <LinearLayout
        android:id="@+id/initialState"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:orientation="vertical"
        android:gravity="center"
        android:padding="32dp"
        android:visibility="visible"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent">

        <ImageView
            android:layout_width="120dp"
            android:layout_height="120dp"
            android:src="@drawable/ic_camera_large"
            android:tint="@color/green_primary"/>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="ಸಸ್ಯದ ರೋಗದ ಚಿತ್ರ ತೆಗೆಯಿರಿ"
            android:textSize="20sp"
            android:textStyle="bold"
            android:textColor="@color/text_primary"
            android:gravity="center"
            android:layout_marginTop="24dp"/>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="AI ತಜ್ಞರು ರೋಗವನ್ನು ಗುರುತಿಸಿ ಪರಿಹಾರ ನೀಡುತ್ತಾರೆ"
            android:textSize="14sp"
            android:textColor="@color/text_secondary"
            android:gravity="center"
            android:layout_marginTop="8dp"/>

        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnCamera"
            android:layout_width="match_parent"
            android:layout_height="60dp"
            android:text="ಕ್ಯಾಮೆರಾ ತೆರೆಯಿರಿ"
            android:textSize="16sp"
            android:layout_marginTop="32dp"
            app:icon="@drawable/ic_camera"
            app:cornerRadius="12dp"
            android:backgroundTint="@color/green_primary"/>

        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnGallery"
            android:layout_width="match_parent"
            android:layout_height="60dp"
            android:text="ಗ್ಯಾಲರಿಯಿಂದ ಆಯ್ಕೆಮಾಡಿ"
            android:textSize="16sp"
            android:layout_marginTop="16dp"
            app:icon="@drawable/ic_gallery"
            app:cornerRadius="12dp"
            style="@style/Widget.Material3.Button.OutlinedButton"
            app:strokeColor="@color/green_primary"
            android:textColor="@color/green_primary"/>

    </LinearLayout>

    <!-- Loading State -->
    <LinearLayout
        android:id="@+id/loadingState"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:orientation="vertical"
        android:gravity="center"
        android:padding="32dp"
        android:visibility="gone"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent">

        <ImageView
            android:id="@+id/ivUploadedImage"
            android:layout_width="match_parent"
            android:layout_height="300dp"
            android:scaleType="centerCrop"
            android:background="@drawable/image_border"/>

        <com.airbnb.lottie.LottieAnimationView
            android:layout_width="100dp"
            android:layout_height="100dp"
            android:layout_marginTop="32dp"
            app:lottie_rawRes="@raw/loading_animation"
            app:lottie_autoPlay="true"
            app:lottie_loop="true"/>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="AI ವಿಶ್ಲೇಷಿಸುತ್ತಿದೆ..."
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="@color/text_primary"
            android:layout_marginTop="16dp"/>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="ದಯವಿಟ್ಟು ನಿರೀಕ್ಷಿಸಿ"
            android:textSize="14sp"
            android:textColor="@color/text_secondary"
            android:layout_marginTop="8dp"/>

    </LinearLayout>

    <!-- Result State -->
    <ScrollView
        android:id="@+id/resultState"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:visibility="gone"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">

            <!-- Disease Card -->
            <com.google.android.material.card.MaterialCardView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                app:cardCornerRadius="12dp"
                app:cardElevation="4dp"
                android:layout_marginBottom="16dp">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="vertical"
                    android:padding="20dp">

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="ರೋಗದ ಹೆಸರು"
                        android:textSize="12sp"
                        android:textColor="@color/text_secondary"
                        android:textStyle="bold"
                        android:layout_marginBottom="4dp"/>

                    <TextView
                        android:id="@+id/tvDiseaseName"
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="ಭತ್ತದ ಕಂದು ಮಚ್ಚೆ ರೋಗ"
                        android:textSize="20sp"
                        android:textStyle="bold"
                        android:textColor="@color/text_primary"
                        android:fontFamily="@font/noto_sans_kannada_bold"
                        android:layout_marginBottom="16dp"/>

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="ತೀವ್ರತೆ"
                        android:textSize="12sp"
                        android:textColor="@color/text_secondary"
                        android:textStyle="bold"
                        android:layout_marginBottom="4dp"/>

                    <com.google.android.material.chip.Chip
                        android:id="@+id/chipSeverity"
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="ಮಧ್ಯಮ"
                        android:textStyle="bold"
                        android:layout_marginBottom="16dp"/>

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:text="ವಿಶ್ವಾಸಾರ್ಹತೆ"
                        android:textSize="12sp"
                        android:textColor="@color/text_secondary"
                        android:textStyle="bold"
                        android:layout_marginBottom="8dp"/>

                    <LinearLayout
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:orientation="horizontal"
                        android:gravity="center_vertical">

                        <ProgressBar
                            android:id="@+id/progressConfidence"
                            style="@style/Widget.AppCompat.ProgressBar.Horizontal"
                            android:layout_width="0dp"
                            android:layout_height="8dp"
                            android:layout_weight="1"
                            android:max="100"
                            android:progress="87"
                            android:progressTint="@color/green_primary"/>

                        <TextView
                            android:id="@+id/tvConfidence"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="87%"
                            android:textSize="16sp"
                            android:textStyle="bold"
                            android:textColor="@color/green_primary"
                            android:layout_marginStart="12dp"/>

                    </LinearLayout>

                </LinearLayout>

            </com.google.android.material.card.MaterialCardView>

            <!-- Recommendation Card -->
            <com.google.android.material.card.MaterialCardView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                app:cardCornerRadius="12dp"
                app:cardElevation="4dp"
                app:cardBackgroundColor="@color/recommendation_bg"
                android:layout_marginBottom="16dp">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="vertical"
                    android:padding="20dp">

                    <LinearLayout
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:orientation="horizontal"
                        android:gravity="center_vertical"
                        android:layout_marginBottom="12dp">

                        <ImageView
                            android:layout_width="24dp"
                            android:layout_height="24dp"
                            android:src="@drawable/ic_lightbulb"
                            android:tint="@color/orange_primary"/>

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="ಶಿಫಾರಸು ಮಾಡಿದ ಪರಿಹಾರ"
                            android:textSize="16sp"
                            android:textStyle="bold"
                            android:textColor="@color/text_primary"
                            android:layout_marginStart="8dp"/>

                    </LinearLayout>

                    <TextView
                        android:id="@+id/tvRecommendation"
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:text="ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ 2 ಗ್ರಾಂ ಮ್ಯಾಂಕೋಜೆಬ್ ಮಿಶ್ರಣ ಮಾಡಿ 7 ದಿನಗಳವರೆಗೆ ಸಿಂಪಡಿಸಿ"
                        android:textSize="15sp"
                        android:lineSpacingExtra="4dp"
                        android:textColor="@color/text_primary"
                        android:fontFamily="@font/noto_sans_kannada"/>

                </LinearLayout>

            </com.google.android.material.card.MaterialCardView>

            <!-- Action Buttons -->
            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnSaveDiagnosis"
                android:layout_width="match_parent"
                android:layout_height="56dp"
                android:text="ಪರಿಹಾರ ಉಳಿಸಿ"
                android:textSize="16sp"
                app:icon="@drawable/ic_save"
                app:cornerRadius="12dp"
                android:backgroundTint="@color/green_primary"
                android:layout_marginBottom="12dp"/>

            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnAnalyzeAnother"
                android:layout_width="match_parent"
                android:layout_height="56dp"
                android:text="ಮತ್ತೊಂದು ಚಿತ್ರ ವಿಶ್ಲೇಷಿಸಿ"
                android:textSize="16sp"
                app:icon="@drawable/ic_camera"
                app:cornerRadius="12dp"
                style="@style/Widget.Material3.Button.OutlinedButton"
                app:strokeColor="@color/green_primary"
                android:textColor="@color/green_primary"/>

        </LinearLayout>

    </ScrollView>

</androidx.constraintlayout.widget.ConstraintLayout>
Navigation
Back button: Returns to Screen 2 (Feed)
Analyze Another: Resets to initial state
Save Diagnosis: Saves to history (optional feature)
4. NAVIGATION & SCREEN FLOW
4.1 Navigation Graph
Create a navigation graph (res/navigation/nav_graph.xml):

XML

<?xml version="1.0" encoding="utf-8"?>
<navigation xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/nav_graph"
    app:startDestination="@id/splashFragment">

    <!-- Splash Screen -->
    <fragment
        android:id="@+id/splashFragment"
        android:name="com.raithavartha.ui.splash.SplashFragment"
        android:label="Splash">
        <action
            android:id="@+id/action_splash_to_home"
            app:destination="@id/homeFragment"
            app:popUpTo="@id/splashFragment"
            app:popUpToInclusive="true"/>
    </fragment>

    <!-- Home/Feed Screen -->
    <fragment
        android:id="@+id/homeFragment"
        android:name="com.raithavartha.ui.home.HomeFragment"
        android:label="Home">
        <action
            android:id="@+id/action_home_to_filter"
            app:destination="@id/filterFragment"/>
        <action
            android:id="@+id/action_home_to_success_stories"
            app:destination="@id/successStoriesFragment"/>
        <action
            android:id="@+id/action_home_to_expert_ask"
            app:destination="@id/expertAskFragment"/>
    </fragment>

    <!-- Filter Screen -->
    <fragment
        android:id="@+id/filterFragment"
        android:name="com.raithavartha.ui.filter.FilterFragment"
        android:label="Filter">
    </fragment>

    <!-- Success Stories Screen -->
    <fragment
        android:id="@+id/successStoriesFragment"
        android:name="com.raithavartha.ui.stories.SuccessStoriesFragment"
        android:label="Success Stories">
        <action
            android:id="@+id/action_success_stories_to_story_detail"
            app:destination="@id/storyDetailFragment"/>
    </fragment>

    <!-- Story Detail Screen (Optional) -->
    <fragment
        android:id="@+id/storyDetailFragment"
        android:name="com.raithavartha.ui.stories.StoryDetailFragment"
        android:label="Story Detail">
        <argument
            android:name="storyId"
            app:argType="long"/>
    </fragment>

    <!-- Expert Ask Screen -->
    <fragment
        android:id="@+id/expertAskFragment"
        android:name="com.raithavartha.ui.expert.ExpertAskFragment"
        android:label="Expert Ask">
    </fragment>

</navigation>
4.2 Screen Flow Diagram
text

┌─────────────┐
│   Splash    │
│  (2 secs)   │
└──────┬──────┘
       │
       ▼
┌─────────────────────────────────┐
│      Home Feed (Screen 2)       │◄───────────┐
│  ┌─────────────────────────┐    │            │
│  │  ViewPager2 Cards       │    │            │
│  │  (Swipe up/down)        │    │            │
│  └─────────────────────────┘    │            │
│                                  │            │
│  [Filter] [Stories] [Expert]    │            │
└──┬─────┬────────────┬───────────┘            │
   │     │            │                         │
   │     │            │                         │
   ▼     ▼            ▼                         │
┌──────┐ ┌──────────┐ ┌────────────┐           │
│Filter│ │ Success  │ │Expert Ask  │           │
│(S3)  │ │Stories   │ │  (S5)      │           │
│      │ │  (S4)    │ │            │           │
└──┬───┘ └────┬─────┘ └─────┬──────┘           │
   │          │              │                  │
   │          │              │                  │
   └──────────┴──────────────┴──────────────────┘
              (All return to Home)
4.3 Bottom Navigation Setup
Kotlin

// File: MainActivity.kt

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupNavigation()
    }
    
    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
        
        binding.bottomNavigation.setupWithNavController(navController)
        
        // Handle visibility of bottom nav
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.homeFragment,
                R.id.successStoriesFragment,
                R.id.expertAskFragment -> {
                    binding.bottomNavigation.isVisible = true
                }
                else -> {
                    binding.bottomNavigation.isVisible = false
                }
            }
        }
    }
}
5. BACKEND ARCHITECTURE
5.1 Data Models
Kotlin

// File: AgriTip.kt

@Entity(tableName = "agri_tips")
data class AgriTip(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    @ColumnInfo(name = "title_kannada")
    val titleKannada: String,
    
    @ColumnInfo(name = "title_english")
    val titleEnglish: String,
    
    @ColumnInfo(name = "description_kannada")
    val descriptionKannada: String,
    
    @ColumnInfo(name = "description_english")
    val descriptionEnglish: String,
    
    @ColumnInfo(name = "crop_id")
    val cropId: Int,
    
    @ColumnInfo(name = "crop_name_kannada")
    val cropNameKannada: String,
    
    @ColumnInfo(name = "crop_name_english")
    val cropNameEnglish: String,
    
    @ColumnInfo(name = "image_url")
    val imageUrl: String,
    
    @ColumnInfo(name = "action_type")
    val actionType: ActionType,
    
    @ColumnInfo(name = "priority")
    val priority: Int = 0,
    
    @ColumnInfo(name = "is_active")
    val isActive: Boolean = true,
    
    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),
    
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun getCropColor(): Int {
        return when (cropId) {
            1 -> R.color.crop_paddy
            2 -> R.color.crop_areca_nut
            3 -> R.color.crop_coconut
            4 -> R.color.crop_tomato
            else -> R.color.crop_default
        }
    }
}

enum class ActionType {
    SPRAY,
    FERTILIZE,
    WEED,
    WATER,
    PRUNE,
    HARVEST,
    OTHER
}
Kotlin

// File: Crop.kt

@Entity(tableName = "crops")
data class Crop(
    @PrimaryKey
    val id: Int,
    
    @ColumnInfo(name = "name_kannada")
    val nameKannada: String,
    
    @ColumnInfo(name = "name_english")
    val nameEnglish: String,
    
    @ColumnInfo(name = "icon_url")
    val iconUrl: String?,
    
    @ColumnInfo(name = "is_active")
    val isActive: Boolean = true
) {
    companion object {
        val PADDY = Crop(1, "ಭತ್ತ", "Paddy", null, true)
        val ARECA_NUT = Crop(2, "ಅಡಿಕೆ", "Areca Nut", null, true)
        val COCONUT = Crop(3, "ತೆಂಗು", "Coconut", null, true)
        val TOMATO = Crop(4, "ಟೊಮೇಟೊ", "Tomato", null, true)
    }
}
Kotlin

// File: SuccessStory.kt

@Entity(tableName = "success_stories")
data class SuccessStory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    @ColumnInfo(name = "farmer_name")
    val farmerName: String,
    
    @ColumnInfo(name = "farmer_photo_url")
    val farmerPhotoUrl: String?,
    
    @ColumnInfo(name = "village")
    val village: String,
    
    @ColumnInfo(name = "district")
    val district: String,
    
    @ColumnInfo(name = "crop_id")
    val cropId: Int,
    
    @ColumnInfo(name = "crop_name_kannada")
    val cropNameKannada: String,
    
    @ColumnInfo(name = "testimonial_kannada")
    val testimonialKannada: String,
    
    @ColumnInfo(name = "testimonial_english")
    val testimonialEnglish: String,
    
    @ColumnInfo(name = "before_image_url")
    val beforeImageUrl: String?,
    
    @ColumnInfo(name = "after_image_url")
    val afterImageUrl: String?,
    
    @ColumnInfo(name = "date")
    val date: String,
    
    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis()
)
Kotlin

// File: PlantDiagnosis.kt

data class PlantDiagnosis(
    val diseaseNameKannada: String,
    val diseaseNameEnglish: String,
    val severityKannada: String,
    val severity: Severity,
    val recommendationKannada: String,
    val confidencePercent: Int,
    val timestamp: Long
)

enum class Severity {
    LOW, MEDIUM, HIGH
}
5.2 Database Setup
Kotlin

// File: AppDatabase.kt

@Database(
    entities = [
        AgriTip::class,
        Crop::class,
        SuccessStory::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun agriTipDao(): AgriTipDao
    abstract fun cropDao(): CropDao
    abstract fun successStoryDao(): SuccessStoryDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "raitha_varta_db"
                )
                .createFromAsset("database/raitha_varta.db") // Pre-populated DB
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
5.3 DAOs (Data Access Objects)
Kotlin

// File: AgriTipDao.kt

@Dao
interface AgriTipDao {
    
    @Query("SELECT * FROM agri_tips WHERE is_active = 1 ORDER BY priority DESC, created_at DESC")
    fun getAllTips(): Flow<List<AgriTip>>
    
    @Query("SELECT * FROM agri_tips WHERE crop_id = :cropId AND is_active = 1 ORDER BY priority DESC")
    fun getTipsByCrop(cropId: Int): Flow<List<AgriTip>>
    
    @Query("SELECT * FROM agri_tips WHERE id = :tipId")
    suspend fun getTipById(tipId: Long): AgriTip?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTip(tip: AgriTip): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTips(tips: List<AgriTip>)
    
    @Update
    suspend fun updateTip(tip: AgriTip)
    
    @Delete
    suspend fun deleteTip(tip: AgriTip)
    
    @Query("DELETE FROM agri_tips")
    suspend fun deleteAllTips()
}
Kotlin

// File: CropDao.kt

@Dao
interface CropDao {
    
    @Query("SELECT * FROM crops WHERE is_active = 1")
    fun getAllCrops(): Flow<List<Crop>>
    
    @Query("SELECT * FROM crops WHERE id = :cropId")
    suspend fun getCropById(cropId: Int): Crop?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrops(crops: List<Crop>)
}
Kotlin

// File: SuccessStoryDao.kt

@Dao
interface SuccessStoryDao {
    
    @Query("SELECT * FROM success_stories ORDER BY created_at DESC")
    fun getAllStories(): Flow<List<SuccessStory>>
    
    @Query("SELECT * FROM success_stories WHERE crop_id = :cropId ORDER BY created_at DESC")
    fun getStoriesByCrop(cropId: Int): Flow<List<SuccessStory>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStories(stories: List<SuccessStory>)
}
5.4 Repository Pattern
Kotlin

// File: AgriTipsRepository.kt

@Singleton
class AgriTipsRepository @Inject constructor(
    private val agriTipDao: AgriTipDao,
    private val apiService: AgriTipsApiService // For future cloud sync
) {
    
    fun getAllTips(): Flow<List<AgriTip>> {
        return agriTipDao.getAllTips()
    }
    
    fun getTipsByCrop(cropId: Int): Flow<List<AgriTip>> {
        return agriTipDao.getTipsByCrop(cropId)
    }
    
    suspend fun getTipById(tipId: Long): AgriTip? {
        return agriTipDao.getTipById(tipId)
    }
    
    suspend fun syncTipsFromServer() {
        try {
            val remoteTips = apiService.fetchLatestTips()
            agriTipDao.insertTips(remoteTips)
        } catch (e: Exception) {
            // Handle sync error - log to Crashlytics
        }
    }
}
Kotlin

// File: SuccessStoriesRepository.kt

@Singleton
class SuccessStoriesRepository @Inject constructor(
    private val successStoryDao: SuccessStoryDao
) {
    
    fun getAllStories(): Flow<List<SuccessStory>> {
        return successStoryDao.getAllStories()
    }
    
    fun getStoriesByCrop(cropId: Int): Flow<List<SuccessStory>> {
        return successStoryDao.getStoriesByCrop(cropId)
    }
}
Kotlin

// File: DiagnosisRepository.kt

@Singleton
class DiagnosisRepository @Inject constructor(
    private val genAIService: GenAIService,
    private val context: Context
) {
    
    suspend fun analyzePlantImage(imageUri: Uri): PlantDiagnosis {
        // Convert URI to Bitmap
        val bitmap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            ImageDecoder.decodeBitmap(
                ImageDecoder.createSource(context.contentResolver, imageUri)
            )
        } else {
            MediaStore.Images.Media.getBitmap(context.contentResolver, imageUri)
        }
        
        // Call GenAI API
        return genAIService.diagnoseDisease(bitmap)
    }
}
5.5 GenAI Service (Simulation & Future Integration)
Kotlin

// File: GenAIService.kt

@Singleton
class GenAIService @Inject constructor(
    private val apiKey: String // Inject from BuildConfig or secrets
) {
    
    /**
     * Simulated AI diagnosis - Replace with actual API call
     */
    suspend fun diagnoseDisease(image: Bitmap): PlantDiagnosis {
        // Simulate network delay
        delay(3000)
        
        // SIMULATE AI RESPONSE
        // In production, replace with:
        // - Google Generative AI API (Gemini)
        // - Anthropic Claude API
        // - Custom trained TensorFlow Lite model
        
        return PlantDiagnosis(
            diseaseNameKannada = "ಭತ್ತದ ಕಂದು ಮಚ್ಚೆ ರೋಗ",
            diseaseNameEnglish = "Brown Spot Disease",
            severityKannada = "ಮಧ್ಯಮ",
            severity = Severity.MEDIUM,
            recommendationKannada = "ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ 2 ಗ್ರಾಂ ಮ್ಯಾಂಕೋಜೆಬ್ ಮಿಶ್ರಣ ಮಾಡಿ 7 ದಿನಗಳವರೆಗೆ ಸಿಂಪಡಿಸಿ",
            confidencePercent = (70..95).random(),
            timestamp = System.currentTimeMillis()
        )
    }
    
    /**
     * FUTURE: Actual Google Generative AI Integration
     */
    suspend fun diagnoseWithGemini(image: Bitmap): PlantDiagnosis {
        // Example integration with Gemini API
        /*
        val generativeModel = GenerativeModel(
            modelName = "gemini-pro-vision",
            apiKey = apiKey
        )
        
        val inputContent = content {
            image(image)
            text("Analyze this plant leaf and identify any diseases. Provide diagnosis in Kannada.")
        }
        
        val response = generativeModel.generateContent(inputContent)
        
        // Parse AI response and return PlantDiagnosis
        return parseAIResponse(response.text)
        */
        
        return diagnoseDisease(image) // Fallback to simulation
    }
}
5.6 Dependency Injection (Hilt Modules)
Kotlin

// File: DatabaseModule.kt

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
    
    @Provides
    fun provideAgriTipDao(database: AppDatabase): AgriTipDao {
        return database.agriTipDao()
    }
    
    @Provides
    fun provideCropDao(database: AppDatabase): CropDao {
        return database.cropDao()
    }
    
    @Provides
    fun provideSuccessStoryDao(database: AppDatabase): SuccessStoryDao {
        return database.successStoryDao()
    }
}
Kotlin

// File: NetworkModule.kt

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = if (BuildConfig.DEBUG) {
                    HttpLoggingInterceptor.Level.BODY
                } else {
                    HttpLoggingInterceptor.Level.NONE
                }
            })
            .build()
    }
    
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.raithavartha.com/v1/") // Replace with actual API
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    @Provides
    @Singleton
    fun provideAgriTipsApiService(retrofit: Retrofit): AgriTipsApiService {
        return retrofit.create(AgriTipsApiService::class.java)
    }
}
Kotlin

// File: AppModule.kt

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideGenAIApiKey(): String {
        return BuildConfig.GENAI_API_KEY // Store in gradle.properties or secrets
    }
}
6. DATABASE SCHEMA
6.1 Pre-populated Database
Create a pre-populated SQLite database with sample data to ship with the app.

Location: app/src/main/assets/database/raitha_varta.db

Sample SQL Schema
SQL

-- Table: crops
CREATE TABLE crops (
    id INTEGER PRIMARY KEY,
    name_kannada TEXT NOT NULL,
    name_english TEXT NOT NULL,
    icon_url TEXT,
    is_active INTEGER DEFAULT 1
);

INSERT INTO crops VALUES
(1, 'ಭತ್ತ', 'Paddy', NULL, 1),
(2, 'ಅಡಿಕೆ', 'Areca Nut', NULL, 1),
(3, 'ತೆಂಗು', 'Coconut', NULL, 1),
(4, 'ಟೊಮೇಟೊ', 'Tomato', NULL, 1);

-- Table: agri_tips
CREATE TABLE agri_tips (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title_kannada TEXT NOT NULL,
    title_english TEXT NOT NULL,
    description_kannada TEXT NOT NULL,
    description_english TEXT NOT NULL,
    crop_id INTEGER NOT NULL,
    crop_name_kannada TEXT NOT NULL,
    crop_name_english TEXT NOT NULL,
    image_url TEXT NOT NULL,
    action_type TEXT NOT NULL,
    priority INTEGER DEFAULT 0,
    is_active INTEGER DEFAULT 1,
    created_at INTEGER NOT NULL,
    updated_at INTEGER NOT NULL,
    FOREIGN KEY (crop_id) REFERENCES crops(id)
);

-- Sample tips for Paddy
INSERT INTO agri_tips VALUES
(1, 
 'ಬೇಳೆಕಾಯಿ ರೋಗ ನಿಯಂತ್ರಣ',
 'Brown Spot Disease Control',
 'ಪ್ರತಿ ಲೀಟರ್ ನೀರಿಗೆ 2 ಗ್ರಾಂ ಕಾರ್ಬೆಂಡಜಿಮ್ ಮಿಶ್ರಣ ಮಾಡಿ ಸಸ್ಯದ ಬೇರಿಗೆ ಸಿಂಪಡಿಸಿ.',
 'Mix 2g Carbendazim per liter of water and spray on plant roots.',
 1,
 'ಭತ್ತ',
 'Paddy',
 'https://example.com/images/paddy_brown_spot.jpg',
 'SPRAY',
 10,
 1,
 1715256000000,
 1715256000000);

INSERT INTO agri_tips VALUES
(2,
 'ಸಾರಜನಕ ಗೊಬ್ಬರ ಅನ್ವಯ',
 'Nitrogen Fertilizer Application',
 'ಬಿತ್ತನೆಯ 25 ದಿನಗಳ ನಂತರ ಪ್ರತಿ ಎಕರೆಗೆ 45 ಕೆಜಿ ಯೂರಿಯಾ ಅನ್ವಯಿಸಿ.',
 'Apply 45 kg Urea per acre 25 days after sowing.',
 1,
 'ಭತ್ತ',
 'Paddy',
 'https://example.com/images/paddy_urea.jpg',
 'FERTILIZE',
 8,
 1,
 1715342400000,
 1715342400000);

-- Sample tips for Areca Nut
INSERT INTO agri_tips VALUES
(3,
 'ಕಾಳು ಕುಳಿ ರೋಗ ತಡೆಗಟ್ಟುವಿಕೆ',
 'Foot Rot Disease Prevention',
 'ತೆಂಗಿನಕಾಯಿ ಎಣ್ಣೆ ಕೇಕ್ 10 ಕೆಜಿ ಪ್ರತಿ ಮರಕ್ಕೆ ಅನ್ವಯಿಸಿ.',
 'Apply 10 kg coconut oil cake per tree.',
 2,
 'ಅಡಿಕೆ',
 'Areca Nut',
 'https://example.com/images/areca_foot_rot.jpg',
 'FERTILIZE',
 7,
 1,
 1715428800000,
 1715428800000);

-- Table: success_stories
CREATE TABLE success_stories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    farmer_name TEXT NOT NULL,
    farmer_photo_url TEXT,
    village TEXT NOT NULL,
    district TEXT NOT NULL,
    crop_id INTEGER NOT NULL,
    crop_name_kannada TEXT NOT NULL,
    testimonial_kannada TEXT NOT NULL,
    testimonial_english TEXT NOT NULL,
    before_image_url TEXT,
    after_image_url TEXT,
    date TEXT NOT NULL,
    created_at INTEGER NOT NULL,
    FOREIGN KEY (crop_id) REFERENCES crops(id)
);

INSERT INTO success_stories VALUES
(1,
 'ರಾಮಪ್ಪ ಗೌಡ',
 'https://example.com/images/ramappa.jpg',
 'ಕರ್ಕಲ',
 'ಉಡುಪಿ',
 1,
 'ಭತ್ತ',
 'ರೈಥ ವಾರ್ತೆ ಅಪ್ಲಿಕೇಶನ್‌ನ ಸಲಹೆಯಂತೆ ನಾನು ಗೊಬ್ಬರ ಬಳಸಿದ ನಂತರ ನನ್ನ ಭತ್ತ ಇಳುವರಿ 30% ಹೆಚ್ಚಾಗಿದೆ!',
 'After following Raitha-Varta app advice on fertilizer, my paddy yield increased by 30%!',
 'https://example.com/images/ramappa_before.jpg',
 'https://example.com/images/ramappa_after.jpg',
 '೧೦ ಏಪ್ರಿಲ್ ೨೦೨೬',
 1715256000000);

INSERT INTO success_stories VALUES
(2,
 'ಲಕ್ಷ್ಮೀದೇವಿ',
 'https://example.com/images/lakshmidevi.jpg',
 'ಮಂಗಳೂರು',
 'ದಕ್ಷಿಣ ಕನ್ನಡ',
 4,
 'ಟೊಮೇಟೊ',
 'ಕೀಟ ನಿಯಂತ್ರಣದ ಸಲಹೆಯಿಂದ ನನ್ನ ಟೊಮೇಟೊ ಬೆಳೆ ಉಳಿಸಿದೆ. ಧನ್ಯವಾದಗಳು!',
 'The pest control tip saved my tomato crop. Thank you!',
 NULL,
 NULL,
 '೨೫ ಏಪ್ರಿಲ್ ೨೦೨೬',
 1715688000000);
6.2 Database Creation Script
Create this database using a SQLite tool (DB Browser for SQLite) and place it in assets/database/.

7. UI/UX DESIGN GUIDELINES
7.1 Color Palette
XML

<!-- res/values/colors.xml -->
<resources>
    <!-- Primary Colors -->
    <color name="green_primary">#2E7D32</color>
    <color name="green_dark">#1B5E20</color>
    <color name="green_light">#4CAF50</color>
    
    <!-- Accent Colors -->
    <color name="orange_primary">#FF6F00</color>
    <color name="orange_light">#FFA726</color>
    
    <!-- Crop-specific Colors -->
    <color name="crop_paddy">#8BC34A</color>
    <color name="crop_areca_nut">#795548</color>
    <color name="crop_coconut">#00897B</color>
    <color name="crop_tomato">#E53935</color>
    <color name="crop_default">#607D8B</color>
    
    <!-- Severity Colors -->
    <color name="severity_low">#66BB6A</color>
    <color name="severity_medium">#FFA726</color>
    <color name="severity_high">#EF5350</color>
    
    <!-- Background & Surface -->
    <color name="background_light">#F5F5F5</color>
    <color name="surface_white">#FFFFFF</color>
    <color name="recommendation_bg">#FFF9C4</color>
    
    <!-- Text Colors -->
    <color name="text_primary">#212121</color>
    <color name="text_secondary">#757575</color>
    <color name="text_tertiary">#BDBDBD</color>
    
    <!-- Chip & Badge -->
    <color name="chip_background">#E0E0E0</color>
    <color name="chip_unselected">#F5F5F5</color>
    <color name="badge_green">#43A047</color>
    
    <!-- Dots Indicator -->
    <color name="dots_inactive">#BDBDBD</color>
    
    <!-- Standard Colors -->
    <color name="white">#FFFFFF</color>
    <color name="black">#000000</color>
</resources>
7.2 Typography (Kannada Support)
Download Noto Sans Kannada font from Google Fonts and place in res/font/:

text

res/font/
├── noto_sans_kannada.ttf
├── noto_sans_kannada_bold.ttf
└── noto_sans_kannada_medium.ttf
XML

<!-- res/values/styles.xml -->
<style name="TextAppearance.App.Headline" parent="TextAppearance.Material3.HeadlineMedium">
    <item name="fontFamily">@font/noto_sans_kannada_bold</item>
    <item name="android:textColor">@color/text_primary</item>
</style>

<style name="TextAppearance.App.Body" parent="TextAppearance.Material3.BodyLarge">
    <item name="fontFamily">@font/noto_sans_kannada</item>
    <item name="android:textColor">@color/text_secondary</item>
    <item name="lineHeight">24sp</item>
</style>
7.3 Accessibility (Field Usability)
High Contrast Mode:

Minimum contrast ratio: 4.5:1 for normal text
3:1 for large text and UI components
Touch Targets:

Minimum size: 48dp x 48dp
All buttons and interactive elements
Font Sizes:

Minimum body text: 16sp
Headings: 20sp - 28sp
Support system font scaling
Sunlight Readability:

Bright background colors
Bold, high-contrast text
Large buttons and cards
7.4 Localization Strings
XML

<!-- res/values/strings.xml (English) -->
<resources>
    <string name="app_name">Raitha-Varta</string>
    <string name="app_name_kannada">ಕೃಷಿ ವಾರ್ತೆ</string>
    <string name="tagline">Your Pocket Farm Advisor</string>
    <!-- Add all English strings -->
</resources>
XML

<!-- res/values-kn/strings.xml (Kannada) -->
<resources>
    <string name="app_name">ಕೃಷಿ ವಾರ್ತೆ</string>
    <string name="tagline">ನಿಮ್ಮ ಜೇಬಿನಲ್ಲಿ ಕೃಷಿ ಸಲಹೆಗಾರ</string>
    <string name="home">ಮುಖಪುಟ</string>
    <string name="success_stories">ಯಶಸ್ಸಿನ ಕಥೆಗಳು</string>
    <string name="expert_ask">ತಜ್ಞರನ್ನು ಕೇಳಿ</string>
    <string name="filter_crops">ಬೆಳೆ ಆಯ್ಕೆ ಮಾಡಿ</string>
    <string name="all_crops">ಎಲ್ಲಾ ಬೆಳೆಗಳು</string>
    <string name="paddy">ಭತ್ತ</string>
    <string name="areca_nut">ಅಡಿಕೆ</string>
    <string name="coconut">ತೆಂಗು</string>
    <string name="tomato">ಟೊಮೇಟೊ</string>
    <string name="apply">ಅನ್ವಯಿಸಿ</string>
    <string name="do_now">ಈಗ ಮಾಡಿ</string>
    <string name="take_photo">ಚಿತ್ರ ತೆಗೆಯಿರಿ</string>
    <string name="analyzing">ವಿಶ್ಲೇಷಿಸಲಾಗುತ್ತಿದೆ...</string>
    <string name="save">ಉಳಿಸಿ</string>
    <!-- Add all Kannada translations -->
</resources>
8. IMPLEMENTATION ROADMAP
Phase 1: Foundation (Week 1)
 Set up Android Studio project with Kotlin
 Configure Gradle dependencies (Hilt, Room, Glide, Navigation, etc.)
 Create project package structure
 Set up Git repository
 Create database schema and pre-populate with sample data
 Implement Hilt dependency injection modules
Phase 2: Core UI (Week 2)
 Design and implement Splash Screen
 Create Home/Feed screen with ViewPager2
 Implement tip card layout with Material Design 3
 Set up Navigation Component and bottom navigation
 Create Filter screen with crop selection
 Implement basic screen transitions
Phase 3: Data Layer (Week 3)
 Implement Room database entities and DAOs
 Create repository classes
 Implement ViewModels with StateFlow
 Set up offline-first data flow
 Test database operations
Phase 4: Features (Week 4)
 Implement Success Stories screen
 Create Expert Ask screen with camera integration
 Add image loading with Glide
 Implement simulated AI diagnosis
 Add Kannada localization
 Test all navigation flows
Phase 5: Polish & Testing (Week 5)
 UI/UX refinements
 Add loading states and error handling
 Implement animations and transitions
 Conduct accessibility testing
 Test on multiple devices and Android versions
 Fix bugs and optimize performance
Phase 6: Deployment (Week 6)
 Generate signed APK
 Create demo video
 Write comprehensive README
 Upload to GitHub
 Create project documentation
 Submit deliverables
9. TESTING & QUALITY ASSURANCE
9.1 Unit Testing
Kotlin

// Example: Test AgriTipsRepository

@RunWith(AndroidJUnit4::class)
class AgriTipsRepositoryTest {
    
    @Test
    fun getAllTips_returnsAllActiveTips() = runTest {
        // Setup
        val mockDao = mock<AgriTipDao>()
        val repository = AgriTipsRepository(mockDao, mock())
        
        val sampleTips = listOf(
            AgriTip(id = 1, titleKannada = "Tip 1", /* ... */),
            AgriTip(id = 2, titleKannada = "Tip 2", /* ... */)
        )
        
        `when`(mockDao.getAllTips()).thenReturn(flowOf(sampleTips))
        
        // Execute
        val result = repository.getAllTips().first()
        
        // Verify
        assertEquals(2, result.size)
        assertEquals("Tip 1", result[0].titleKannada)
    }
}
9.2 UI Testing
Kotlin

// Example: Test Home Screen displays tips

@RunWith(AndroidJUnit4::class)
class HomeFragmentTest {
    
    @get:Rule
    val hiltRule = HiltAndroidRule(this)
    
    @Test
    fun homeScreen_displaysTipCards() {
        launchFragmentInHiltContainer<HomeFragment> {
            // Verify ViewPager2 is displayed
            onView(withId(R.id.viewPagerTips))
                .check(matches(isDisplayed()))
            
            // Verify first tip is shown
            onView(withText("ಬೇಳೆಕಾಯಿ ರೋಗ ನಿಯಂತ್ರಣ"))
                .check(matches(isDisplayed()))
        }
    }
}
9.3 Manual Testing Checklist
Screen 1: Splash

 Loads in < 2 seconds
 Smooth transition to Home
Screen 2: Feed

 Tips load immediately
 Swipe up/down works smoothly
 Images load correctly with Glide
 Kannada text displays properly
 Filter button navigates to Filter screen
 Bottom nav switches screens
Screen 3: Filter

 All crop options visible
 Selection highlights chip
 Apply button filters feed correctly
 Back button returns to Feed
Screen 4: Success Stories

 Stories list scrolls smoothly
 Farmer photos display correctly
 Before/After images show when available
 Kannada testimonials readable
Screen 5: Expert Ask

 Camera permission requested
 Camera captures photo
 Gallery selection works
 Loading animation plays
 AI diagnosis displays correctly
 Confidence percentage shown
General

 App works offline after initial load
 Readable in bright sunlight
 All text in Kannada
 No crashes on rotation
 Works on Android 8.0+
10. DEPLOYMENT INSTRUCTIONS
10.1 Generate Signed APK
Create Keystore:
Bash

keytool -genkey -v -keystore raitha-varta.jks -keyalg RSA -keysize 2048 -validity 10000 -alias raitha-varta-key
Configure in build.gradle:
gradle

android {
    signingConfigs {
        release {
            storeFile file("raitha-varta.jks")
            storePassword "your_store_password"
            keyAlias "raitha-varta-key"
            keyPassword "your_key_password"
        }
    }
    
    buildTypes {
        release {
            signingConfig signingConfigs.release
            minifyEnabled true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }
}
Build APK:
Bash

./gradlew assembleRelease
Output: app/build/outputs/apk/release/app-release.apk

10.2 GitHub Repository Structure
text

raitha-varta/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/raithavartha/
│   │   │   ├── res/
│   │   │   ├── assets/database/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle
├── gradle/
├── docs/
│   ├── SOP.pdf (this document)
│   └── screenshots/
├── README.md
├── build.gradle
├── settings.gradle
└── .gitignore
10.3 README.md Template
Markdown

# 🌾 Raitha-Varta - Flash-Card Farm Advisor

An Android app that transforms complex agricultural advisories into daily 1-minute actionable tips for farmers in Karnataka.

## 📱 Features
- Daily swipeable flash-card tips
- Crop-specific filtering
- Success stories from local farmers
- AI-powered leaf disease diagnosis (simulated)
- 100% Kannada language support
- Offline-first architecture

## 🛠️ Tech Stack
- **Language:** Kotlin
- **Architecture:** MVVM + Repository Pattern
- **UI:** Material Design 3, ViewPager2
- **Database:** Room (SQLite)
- **Dependency Injection:** Hilt
- **Image Loading:** Glide
- **Navigation:** Navigation Component

## 📦 Installation
1. Download `raitha-varta-v1.0.apk`
2. Enable "Install from Unknown Sources"
3. Install and open

## 🚀 Development Setup
```bash
git clone https://github.com/yourusername/raitha-varta.git
cd raitha-varta
./gradlew build
📸 Screenshots
[Add screenshots here]

📄 License
MIT License

👨‍💻 Author
Vaishnavi H - VTU Internship Program

text


### 10.4 Demo Video Script (3 minutes)

**00:00 - 00:15:** Introduction
- "Welcome to Raitha-Varta, the Instagram for farming..."
- Show splash screen and app logo

**00:15 - 01:00:** Main Feed
- Demonstrate swipeable tip cards
- Show Kannada text
- Highlight image quality
- Tap "Do Now" button

**01:00 - 01:30:** Filter Feature
- Open filter screen
- Select "Paddy" crop
- Show filtered results

**01:30 - 02:00:** Success Stories
- Navigate to success stories
- Scroll through farmer testimonials
- Show before/after images

**02:00 - 02:45:** Expert Ask (AI Diagnosis)
- Open Expert Ask screen
- Capture leaf photo
- Show AI analysis animation
- Display diagnosis result

**02:45 - 03:00:** Conclusion
- Recap key features
- Show offline capability
- Thank you message

---

## 📋 FINAL DELIVERABLES CHECKLIST

### ✅ Code & App
- [ ] Complete Android project source code on GitHub
- [ ] Signed APK file (raitha-varta-v1.0.apk)
- [ ] README.md with setup instructions
- [ ] Commented code with proper documentation

### ✅ Database
- [ ] Pre-populated SQLite database in assets/
- [ ] Database schema SQL file
- [ ] Sample data (minimum 10 tips, 3 success stories)

### ✅ Documentation
- [ ] This SOP PDF document
- [ ] Project Design Report (PDR)
- [ ] API documentation (if applicable)
- [ ] User guide (optional)

### ✅ Media
- [ ] 3-minute demo video
- [ ] App screenshots (all screens)
- [ ] App icon and logo files

### ✅ Testing
- [ ] Manual testing checklist completed
- [ ] Bug fixes logged and resolved
- [ ] Tested on multiple devices

---

## 🔧 TROUBLESHOOTING GUIDE

### Common Issues and Solutions

**Issue 1: Database not loading**
```kotlin
// Ensure database is in correct location
Room.databaseBuilder(context, AppDatabase::class.java, "raitha_varta_db")
    .createFromAsset("database/raitha_varta.db") // Check this path
    .build()
Issue 2: Images not loading

Kotlin

// Add internet permission to AndroidManifest.xml
<uses-permission android:name="android.permission.INTERNET"/>

// Configure Glide with error handling
Glide.with(context)
    .load(imageUrl)
    .placeholder(R.drawable.placeholder)
    .error(R.drawable.error_image)
    .into(imageView)
Issue 3: Kannada text not displaying

text

1. Add Noto Sans Kannada fonts to res/font/
2. Set font family in styles:
   android:fontFamily="@font/noto_sans_kannada"
3. Ensure strings.xml has Kannada text encoded in UTF-8
Issue 4: Camera permission denied

Kotlin

// Request permission at runtime (Android 6.0+)
if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
    != PackageManager.PERMISSION_GRANTED) {
    ActivityCompat.requestPermissions(activity,
        arrayOf(Manifest.permission.CAMERA),
        CAMERA_PERMISSION_CODE)
}
Issue 5: ViewPager2 not swiping smoothly

Kotlin

// Enable hardware acceleration in AndroidManifest.xml
android:hardwareAccelerated="true"

// Set offscreen page limit
viewPager.offscreenPageLimit = 1
📞 SUPPORT & CONTACT
Project Maintainer: Vaishnavi H
Program: MindMatrix VTU Internship
Project ID: Project 09
Email: [your-email@example.com]
GitHub: [https://github.com/yourusername/raitha-varta]

📚 ADDITIONAL RESOURCES
Learning Resources
Android Developer Guide
Kotlin Documentation
Material Design 3
Room Database Guide
Hilt Dependency Injection
Tools
Android Studio
DB Browser for SQLite
Figma - UI design
Postman - API testing
Sample API Endpoints (Future Integration)
text

GET /api/v1/tips?crop_id=1&lang=kn
GET /api/v1/stories?crop_id=1
POST /api/v1/diagnose (image upload)
🎉 CONCLUSION
This SOP provides everything needed to build the Raitha-Varta Android app from scratch. Hand this document to your development team or AI coding assistant, and they will have:

✅ Complete screen-by-screen UI specifications
✅ Full technical architecture and code examples
✅ Database schema with sample data
✅ Navigation flows and screen connections
✅ Dependency injection setup
✅ Testing guidelines
✅ Deployment instructions

The app is designed to be:

🌾 Farmer-friendly (Kannada, high-contrast, simple)
📱 Modern (Material Design 3, MVVM architecture)
🚀 Performant (Offline-first, optimized images)
🔬 Future-ready (GenAI integration placeholder)
Good luck with your project! 🎯

