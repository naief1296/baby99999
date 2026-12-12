package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Locale;

/**
 * الصفحة 4: صفحة ملخص الحجز والتأكيد النهائي
 * مشروع الحاسوب - الطالب نايف عزايزة (الصف الثاني عشر)
 */
public class SummaryActivity extends AppCompatActivity {

    private TextView tvSummaryParent, tvSummaryBabysitter, tvSummaryDateDay, tvSummaryTimeHours, tvSummaryPaymentMethod, tvSummaryTotalPrice;
    private MaterialButton btnNewBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        initViews();
        displayData();

        btnNewBooking.setOnClickListener(v -> {
            // الانتقال إلى بداية التطبيق لإجراء حجز جديد
            Intent intent = new Intent(SummaryActivity.this, BookingActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void initViews() {
        tvSummaryParent = findViewById(R.id.tvSummaryParent);
        tvSummaryBabysitter = findViewById(R.id.tvSummaryBabysitter);
        tvSummaryDateDay = findViewById(R.id.tvSummaryDateDay);
        tvSummaryTimeHours = findViewById(R.id.tvSummaryTimeHours);
        tvSummaryPaymentMethod = findViewById(R.id.tvSummaryPaymentMethod);
        tvSummaryTotalPrice = findViewById(R.id.tvSummaryTotalPrice);
        btnNewBooking = findViewById(R.id.btnNewBooking);
    }

    private void displayData() {
        Intent intent = getIntent();
        if (intent != null) {
            String parentName = intent.getStringExtra("PARENT_NAME");
            String babysitterName = intent.getStringExtra("BABYSITTER_NAME");
            String selectedDay = intent.getStringExtra("SELECTED_DAY");
            String selectedDate = intent.getStringExtra("SELECTED_DATE");
            String startTime = intent.getStringExtra("START_TIME");
            String hoursStr = intent.getStringExtra("HOURS_STR");
            int totalPrice = intent.getIntExtra("TOTAL_PRICE", 0);
            String paymentMethod = intent.getStringExtra("PAYMENT_METHOD");

            tvSummaryParent.setText(parentName != null ? parentName : "ولي الأمر");
            tvSummaryBabysitter.setText(babysitterName != null ? babysitterName : "غير محدد");
            tvSummaryDateDay.setText(String.format("%s (%s)", selectedDay, selectedDate));
            tvSummaryTimeHours.setText(String.format("%s - %s", startTime, hoursStr));
            tvSummaryPaymentMethod.setText(paymentMethod != null ? paymentMethod : "نقدي");
            tvSummaryTotalPrice.setText(String.format(Locale.getDefault(), "%d ₪", totalPrice));
        }
    }
}