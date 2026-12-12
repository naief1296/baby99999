package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Calendar;
import java.util.Locale;

/**
 * الصفحة 2: صفحة تحديد تفاصيل الحجز (اليوم والتاريخ وعدد الساعات والجليسة)
 * مشروع الحاسوب - الطالب نايف عزايزة (الصف الثاني عشر)
 */
public class BookingActivity extends AppCompatActivity {

    private TextView tvSelectedDate, tvTotalPrice;
    private Spinner spinnerBabysitter, spinnerDay, spinnerStartTime, spinnerHours;
    private MaterialButton btnPickDate, btnProceedPayment;

    private String parentName = "";
    private String selectedDate = "";
    private int selectedPricePerHour = 50;
    private int selectedHoursCount = 1;

    // قائمة الجليسات والأسعار
    private final String[] babysitters = {
            "مريم أحمد - 50 ₪/ساعة",
            "سارة خوري - 45 ₪/ساعة",
            "نور عثمان - 60 ₪/ساعة",
            "ليان عزايزة - 55 ₪/ساعة"
    };
    private final int[] rates = {50, 45, 60, 55};

    private final String[] days = {"الأحد", "الإثنين", "الثلاثاء", "الأربعاء", "الخميس", "الجمعة", "السبت"};
    private final String[] startTimes = {
            "08:00 صباحاً", "10:00 صباحاً", "12:00 ظهراً",
            "02:00 مساءً", "04:00 مساءً", "06:00 مساءً", "08:00 مساءً"
    };
    private final String[] hoursOptions = {
            "1 ساعة", "2 ساعات", "3 ساعات", "4 ساعات",
            "5 ساعات", "6 ساعات", "7 ساعات", "8 ساعات"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        // قراءة البيانات الممررة من الصفحة الأولى
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("PARENT_NAME")) {
            parentName = intent.getStringExtra("PARENT_NAME");
        }

        initViews();
        setupSpinners();
        setupDatePicker();
        updateTotalPrice();

        btnProceedPayment.setOnClickListener(v -> proceedToPayment());
    }

    private void initViews() {
        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        spinnerBabysitter = findViewById(R.id.spinnerBabysitter);
        spinnerDay = findViewById(R.id.spinnerDay);
        spinnerStartTime = findViewById(R.id.spinnerStartTime);
        spinnerHours = findViewById(R.id.spinnerHours);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnProceedPayment = findViewById(R.id.btnProceedPayment);

        if (parentName != null && !parentName.isEmpty()) {
            tvWelcomeUser.setText(String.format("مرحباً: %s", parentName));
        }
    }

    private void setupSpinners() {
        // 1. Babysitter Spinner
        ArrayAdapter<String> adapterBabysitter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, babysitters);
        spinnerBabysitter.setAdapter(adapterBabysitter);
        spinnerBabysitter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedPricePerHour = rates[position];
                updateTotalPrice();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 2. Day Spinner
        ArrayAdapter<String> adapterDay = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, days);
        spinnerDay.setAdapter(adapterDay);

        // 3. Start Time Spinner
        ArrayAdapter<String> adapterStartTime = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, startTimes);
        spinnerStartTime.setAdapter(adapterStartTime);

        // 4. Hours Spinner
        ArrayAdapter<String> adapterHours = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, hoursOptions);
        spinnerHours.setAdapter(adapterHours);
        spinnerHours.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedHoursCount = position + 1;
                updateTotalPrice();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupDatePicker() {
        btnPickDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    BookingActivity.this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        selectedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, monthOfYear + 1, year1);
                        tvSelectedDate.setText(selectedDate);
                    },
                    year, month, day
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        });
    }

    private void updateTotalPrice() {
        int total = selectedPricePerHour * selectedHoursCount;
        tvTotalPrice.setText(String.format(Locale.getDefault(), "%d ₪", total));
    }

    private void proceedToPayment() {
        if (selectedDate == null || selectedDate.isEmpty()) {
            Toast.makeText(this, "يرجى تحديد تاريخ الحجز أولاً", Toast.LENGTH_SHORT).show();
            return;
        }

        String babysitterName = babysitters[spinnerBabysitter.getSelectedItemPosition()];
        String dayName = days[spinnerDay.getSelectedItemPosition()];
        String startTime = startTimes[spinnerStartTime.getSelectedItemPosition()];
        String hoursStr = hoursOptions[spinnerHours.getSelectedItemPosition()];
        int totalAmount = selectedPricePerHour * selectedHoursCount;

        Intent intent = new Intent(BookingActivity.this, PaymentActivity.class);
        intent.putExtra("PARENT_NAME", parentName);
        intent.putExtra("BABYSITTER_NAME", babysitterName);
        intent.putExtra("SELECTED_DAY", dayName);
        intent.putExtra("SELECTED_DATE", selectedDate);
        intent.putExtra("START_TIME", startTime);
        intent.putExtra("HOURS_STR", hoursStr);
        intent.putExtra("TOTAL_PRICE", totalAmount);
        startActivity(intent);
    }
}