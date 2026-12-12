package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * الصفحة 1: صفحة تسجيل الدخول وإنشاء حساب
 * مشروع الحاسوب - الطالب نايف عزايزة (الصف الثاني عشر)
 */
public class MainActivity extends AppCompatActivity {

    private TextInputEditText etParentName, etEmail, etPhone, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر الواجهة
        etParentName = findViewById(R.id.etParentName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);

        // زر تسجيل الدخول
        btnLogin.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        String name = etParentName.getText() != null ? etParentName.getText().toString().trim() : "";
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        // التحقق من صحة المدخلات (Validation)
        if (TextUtils.isEmpty(name)) {
            etParentName.setError("يرجى إدخال اسم ولي الأمر");
            etParentName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("يرجى إدخال رقم الهاتف");
            etPhone.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("يرجى إدخال كلمة المرور");
            etPassword.requestFocus();
            return;
        }

        Toast.makeText(this, "مرحباً بك يا " + name + "! تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show();

        // الانتقال إلى الصفحة 2 (صفحة تفاصيل الحجز)
        Intent intent = new Intent(MainActivity.this, BookingActivity.class);
        intent.putExtra("PARENT_NAME", name);
        intent.putExtra("PARENT_EMAIL", email);
        intent.putExtra("PARENT_PHONE", phone);
        startActivity(intent);
    }
}