package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * الصفحة 3: صفحة اختيار طريقة الدفع ووضع تفاصيل الفيزا وقبول الشروط والأحكام
 * مشروع الحاسوب - الطالب نايف عزايزة (الصف الثاني عشر)
 */
public class PaymentActivity extends AppCompatActivity {

    private RadioGroup rgPaymentMethod;
    private RadioButton rbCreditCard;
    private LinearLayout layoutCardDetails;
    private TextInputEditText etCardHolder, etCardNumber, etCardExpiry, etCardCvv;
    private CheckBox cbAgreeTerms;
    private MaterialButton btnConfirmBooking;

    // البيانات المستلمة من الصفحة الثانية
    private String parentName = "";
    private String babysitterName = "";
    private String selectedDay = "";
    private String selectedDate = "";
    private String startTime = "";
    private String hoursStr = "";
    private int totalPrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        receiveBookingData();
        initViews();
        setupListeners();
    }

    private void receiveBookingData() {
        Intent intent = getIntent();
        if (intent != null) {
            parentName = intent.getStringExtra("PARENT_NAME");
            babysitterName = intent.getStringExtra("BABYSITTER_NAME");
            selectedDay = intent.getStringExtra("SELECTED_DAY");
            selectedDate = intent.getStringExtra("SELECTED_DATE");
            startTime = intent.getStringExtra("START_TIME");
            hoursStr = intent.getStringExtra("HOURS_STR");
            totalPrice = intent.getIntExtra("TOTAL_PRICE", 0);
        }
    }

    private void initViews() {
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        rbCreditCard = findViewById(R.id.rbCreditCard);
        layoutCardDetails = findViewById(R.id.layoutCardDetails);

        etCardHolder = findViewById(R.id.etCardHolder);
        etCardNumber = findViewById(R.id.etCardNumber);
        etCardExpiry = findViewById(R.id.etCardExpiry);
        etCardCvv = findViewById(R.id.etCardCvv);

        cbAgreeTerms = findViewById(R.id.cbAgreeTerms);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);
    }

    private void setupListeners() {
        // إخفاء/إظهار حقول البطاقة حسب طريقة الدفع
        rgPaymentMethod.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbCreditCard) {
                layoutCardDetails.setVisibility(View.VISIBLE);
            } else {
                layoutCardDetails.setVisibility(View.GONE);
            }
        });

        // زر تأكيد الحجز
        btnConfirmBooking.setOnClickListener(v -> confirmPayment());
    }

    private void confirmPayment() {
        // 1. التحقق من الموافقة على الشروط والأحكام
        if (!cbAgreeTerms.isChecked()) {
            Toast.makeText(this, "يجب الموافقة على الشروط والأحكام قبل إتمام الحجز", Toast.LENGTH_LONG).show();
            return;
        }

        String paymentMethod;

        // 2. التحقق من بيانات البطاقة إذا كان الخيار هو بطاقة ائتمان
        if (rbCreditCard.isChecked()) {
            paymentMethod = "بطاقة ائتمان (فيزا)";

            String cardHolder = etCardHolder.getText() != null ? etCardHolder.getText().toString().trim() : "";
            String cardNumber = etCardNumber.getText() != null ? etCardNumber.getText().toString().trim() : "";
            String cardExpiry = etCardExpiry.getText() != null ? etCardExpiry.getText().toString().trim() : "";
            String cardCvv = etCardCvv.getText() != null ? etCardCvv.getText().toString().trim() : "";

            if (TextUtils.isEmpty(cardHolder)) {
                etCardHolder.setError("يرجى إدخال اسم صاحب البطاقة");
                etCardHolder.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(cardNumber) || cardNumber.length() < 16) {
                etCardNumber.setError("يرجى إدخال رقم بطاقة صحيح مكون من 16 رقم");
                etCardNumber.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(cardExpiry)) {
                etCardExpiry.setError("يرجى إدخال تاريخ الانتهاء (MM/YY)");
                etCardExpiry.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(cardCvv) || cardCvv.length() < 3) {
                etCardCvv.setError("يرجى إدخال رمز الأمان CVV");
                etCardCvv.requestFocus();
                return;
            }
        } else {
            paymentMethod = "دفع نقدي عند الخدمة (كاش)";
        }

        Toast.makeText(this, "جاري تأكيد الحجز...", Toast.LENGTH_SHORT).show();

        // الانتقال إلى الصفحة 4 (صفحة ملخص الحجز والتأكيد النهائي)
        Intent intent = new Intent(PaymentActivity.this, SummaryActivity.class);
        intent.putExtra("PARENT_NAME", parentName);
        intent.putExtra("BABYSITTER_NAME", babysitterName);
        intent.putExtra("SELECTED_DAY", selectedDay);
        intent.putExtra("SELECTED_DATE", selectedDate);
        intent.putExtra("START_TIME", startTime);
        intent.putExtra("HOURS_STR", hoursStr);
        intent.putExtra("TOTAL_PRICE", totalPrice);
        intent.putExtra("PAYMENT_METHOD", paymentMethod);
        startActivity(intent);
    }
}