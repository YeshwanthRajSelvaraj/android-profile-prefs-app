package com.yesh.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // SharedPreferences file name and keys
    private static final String PREF_NAME = "StudentPrefs";
    private static final String KEY_NAME = "student_name";
    private static final String KEY_PROFILE_ID = "student_roll";

    // View references
    private TextInputEditText etStudentName;
    private TextInputEditText etProfileId;
    private Button btnSave;
    private Button btnLoad;
    private Button btnClear;
    private TextView tvDisplayDetails;

    // SharedPreferences reference
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Adjust padding for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        etStudentName = findViewById(R.id.etStudentName);
        etProfileId = findViewById(R.id.etProfileId);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        btnClear = findViewById(R.id.btnClear);
        tvDisplayDetails = findViewById(R.id.tvDisplayDetails);

        // Initialize SharedPreferences with Context.MODE_PRIVATE
        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // Automatically load saved profile if available
        loadProfileData(false);

        // Set Click Listeners
        btnSave.setOnClickListener(v -> saveProfileData());
        btnLoad.setOnClickListener(v -> loadProfileData(true));
        btnClear.setOnClickListener(v -> clearProfileData());
    }

    /**
     * Store student profile data into SharedPreferences
     */
    private void saveProfileData() {
        String name = etStudentName.getText() != null ? etStudentName.getText().toString().trim() : "";
        String roll = etProfileId.getText() != null ? etProfileId.getText().toString().trim() : "";

        // Validate inputs
        if (TextUtils.isEmpty(name)) {
            etStudentName.setError("Please enter student name");
            etStudentName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(roll)) {
            etProfileId.setError("Please enter profile ID");
            etProfileId.requestFocus();
            return;
        }

        // Write to SharedPreferences using Editor
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_PROFILE_ID, roll);
        editor.apply(); // Asynchronous disk write

        Toast.makeText(this, "Profile Saved to SharedPreferences!", Toast.LENGTH_SHORT).show();
        updateDisplayCard(name, roll);
    }

    /**
     * Retrieve student profile data from SharedPreferences
     */
    private void loadProfileData(boolean showToast) {
        String name = sharedPreferences.getString(KEY_NAME, null);
        String roll = sharedPreferences.getString(KEY_PROFILE_ID, null);

        if (name != null && roll != null) {
            etStudentName.setText(name);
            etProfileId.setText(roll);
            updateDisplayCard(name, roll);
            if (showToast) {
                Toast.makeText(this, "Profile Loaded Successfully!", Toast.LENGTH_SHORT).show();
            }
        } else {
            tvDisplayDetails.setText("No saved profile found in SharedPreferences.");
            if (showToast) {
                Toast.makeText(this, "No saved profile found!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    /**
     * Clear student profile data from SharedPreferences and reset fields
     */
    private void clearProfileData() {
        // Clear SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        // Reset UI form fields
        etStudentName.setText("");
        etProfileId.setText("");
        etStudentName.setError(null);
        etProfileId.setError(null);

        tvDisplayDetails.setText("Profile data cleared.");
        Toast.makeText(this, "SharedPreferences Cleared!", Toast.LENGTH_SHORT).show();
    }

    /**
     * Helper method to update the result display card
     */
    private void updateDisplayCard(String name, String roll) {
        String details = "• Name: " + name + "\n• Profile ID: " + roll;
        tvDisplayDetails.setText(details);
    }
}
