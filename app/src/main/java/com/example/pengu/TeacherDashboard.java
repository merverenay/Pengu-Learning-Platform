package com.example.pengu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class TeacherDashboard extends AppCompatActivity {
    private Button toActualProfile,toChoosingTimes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        toActualProfile = findViewById(R.id.button2);
        toChoosingTimes = findViewById(R.id.button3);

        toActualProfile.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Intent to start the TeacherLogin Activity
                Intent intent = new Intent(TeacherDashboard.this, actualTeacherProfile.class);
                startActivity(intent);
            }
        });
        toChoosingTimes.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Intent to start the TeacherLogin Activity
                Intent intent = new Intent(TeacherDashboard.this, TeacherChooseTime.class);
                startActivity(intent);
            }
        });



    }
}
