package com.example.pengu;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class TeacherProfile extends AppCompatActivity {
    private String BASE_URL = "ws://coms-309-037.class.las.iastate.edu:8080/review/";
    private Button continueButton;
    private EditText usernameEtx, profnameEtx;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_profile);


        continueButton = findViewById(R.id.continueButton);
        usernameEtx = (EditText) findViewById(R.id.et1);
        profnameEtx = (EditText) findViewById(R.id.et2);

        continueButton.setOnClickListener(view -> {
            try {
                String userName = usernameEtx.getText().toString() + "@email.com";
                String teacherName = profnameEtx.getText().toString() + "@email.com";
                String serverUrl = BASE_URL + userName + "/" + teacherName;

                // Log the serverUrl for debugging purposes
                Log.d("StudentReview", "Server URL: " + serverUrl);

                WebSocketManager.getInstance().connectWebSocket(serverUrl);
                //WebSocketManager.getInstance().setWebSocketListener(TeacherProfile.this);

                // If this line is reached, the button is being clicked
                Log.d("StudentReview", "Connect button clicked");
            } catch (Exception e) {
                Log.e("StudentReview", "Error in connectBtn click listener", e);
            }
            Intent intent = new Intent(this, StudentReview.class);
            startActivity(intent);
        });
    }
}