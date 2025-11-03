package com.example.lifecycle // Hoặc tên gói của bạn

import android.graphics.Color
import android.graphics.drawable.Drawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CalendarView
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout

// CÁC DÒNG IMPORT GÂY LỖI ĐÃ ĐƯỢC XÓA
// import androidx.compose.ui.semantics.text
// import androidx.glance.background
// import androidx.glance.visibility
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Khai báo các biến cho các thành phần giao diện
    private lateinit var mainLayout: ConstraintLayout // SỬA LỖI 2: Khai báo biến cho layout chính
    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var etBirthday: EditText
    private lateinit var btnSelectBirthday: Button
    private lateinit var calendarView: CalendarView
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbAgree: CheckBox
    private lateinit var btnRegister: Button

    // Biến để lưu trữ background mặc định
    private var defaultEditTextBackground: Drawable? = null
    private var defaultRadioGroupBackground: Drawable? = null
    private var defaultCheckboxBackground: Drawable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ các biến với ID tương ứng trong layout XML
        mainLayout = findViewById(R.id.mainLayout) // SỬA LỖI 2: Ánh xạ mainLayout
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        rgGender = findViewById(R.id.rgGender)
        etBirthday = findViewById(R.id.etBirthday)
        btnSelectBirthday = findViewById(R.id.btnSelectBirthday)
        calendarView = findViewById(R.id.calendarView)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)
        cbAgree = findViewById(R.id.cbAgree)
        btnRegister = findViewById(R.id.btnRegister)

        // *** SỬA LỖI RENDER: CHỈ CHẠY MÃ LOGIC KHI KHÔNG Ở CHẾ ĐỘ EDIT ***
        if (!mainLayout.isInEditMode) {
            // Lưu lại background mặc định của các view
            defaultEditTextBackground = etFirstName.background
            defaultRadioGroupBackground = rgGender.background
            defaultCheckboxBackground = cbAgree.background

            // --- Xử lý sự kiện cho CalendarView ---
            setupBirthdaySelection()

            // --- Xử lý sự kiện cho nút Register ---
            btnRegister.setOnClickListener {
                if (validateInput()) {
                    // Nếu tất cả thông tin hợp lệ, thực hiện đăng ký
                    registerUser()
                }
            }
        }
    }

    private fun setupBirthdaySelection() {
        btnSelectBirthday.setOnClickListener {
            if (calendarView.visibility == View.GONE) {
                calendarView.visibility = View.VISIBLE
            } else {
                calendarView.visibility = View.GONE
            }
        }
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val selectedDate = dateFormat.format(calendar.time)
            etBirthday.setText(selectedDate)
            calendarView.visibility = View.GONE
        }
    }

    private fun validateInput(): Boolean {
        var isValid = true
        if (etFirstName.text.isNullOrBlank()) {
            etFirstName.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            etFirstName.background = defaultEditTextBackground
        }
        if (etLastName.text.isNullOrBlank()) {
            etLastName.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            etLastName.background = defaultEditTextBackground
        }
        if (rgGender.checkedRadioButtonId == -1) {
            rgGender.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            rgGender.background = defaultRadioGroupBackground
        }
        if (etBirthday.text.isNullOrBlank()) {
            etBirthday.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            etBirthday.background = defaultEditTextBackground
        }
        if (etAddress.text.isNullOrBlank()) {
            etAddress.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            etAddress.background = defaultEditTextBackground
        }
        if (etEmail.text.isNullOrBlank()) {
            etEmail.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            etEmail.background = defaultEditTextBackground
        }
        if (!cbAgree.isChecked) {
            cbAgree.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            cbAgree.background = defaultCheckboxBackground
        }
        return isValid
    }

    private fun registerUser() {
        etFirstName.background = defaultEditTextBackground
        etLastName.background = defaultEditTextBackground
        rgGender.background = defaultRadioGroupBackground
        etBirthday.background = defaultEditTextBackground
        etAddress.background = defaultEditTextBackground
        etEmail.background = defaultEditTextBackground
        cbAgree.background = defaultCheckboxBackground
        val firstName = etFirstName.text.toString()
        Toast.makeText(this, "Registration successful for $firstName!", Toast.LENGTH_LONG).show()
    }
}
