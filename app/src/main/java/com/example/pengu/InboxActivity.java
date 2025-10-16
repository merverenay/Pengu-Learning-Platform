package com.example.pengu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class InboxActivity extends AppCompatActivity {

    RecyclerView userRecyclerView;
    UserAdptr adptr;
    Button entrEmre, entrSelim, entrHaad, entrLeyla, tmpBtn, joinBtn;
    String URL, tokenAuthThing;
    String BaseUrl = "ws://coms-309-037.class.las.iastate.edu:8080/chat/1";

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inbox);

        bottomNavigationView = findViewById(R.id.student_navbar);

        bottomNavigationView.setSelectedItemId(R.id.stuInbox);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.stuDashboard) {
                    Intent intent = new Intent(InboxActivity.this, ViewTeachersActivity.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuSchedule) {
                    Intent intent = new Intent(InboxActivity.this, StudentDashboard.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuInbox) {
                    //Currently here
                    return true;
                }
                else if (item.getItemId() == R.id.stuProfile) {
                    Intent intent = new Intent(InboxActivity.this, StudentProfile.class);
                    startActivity(intent);
                    return true;
                }
                else {
                    return true;
                }
            }
        });

        entrEmre = findViewById(R.id.enterEmre);
        entrSelim = findViewById(R.id.enterSelim);
        entrHaad = findViewById(R.id.enterHaad);
        entrLeyla = findViewById(R.id.enterLeyla);
        tmpBtn = findViewById(R.id.tempButton);
        joinBtn = findViewById(R.id.joinChatButton);

        URL = "ws://coms-309-037.class.las.iastate.edu:8080/chat/";

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPreferences", MODE_PRIVATE);
        tokenAuthThing = sharedPreferences.getString("AuthToken", "");
        Log.e("The user Token is: ", tokenAuthThing);

        joinBtn.setOnClickListener(view -> {
            String serverUrl = URL + tokenAuthThing;
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

        tmpBtn.setOnClickListener(view -> {
            String serverUrl = BaseUrl;
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

        entrEmre.setOnClickListener(view -> {
            String serverUrl = URL + "1";
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);
//            WebSocketManager1.getInstance().setWebSocketListener(InboxActivity.this);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

        entrSelim.setOnClickListener(view -> {
            String serverUrl = URL + "2";
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

        entrHaad.setOnClickListener(view -> {
            String serverUrl = URL + "3";
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

        entrLeyla.setOnClickListener(view -> {
            String serverUrl = URL + "4";
            Log.e("ServerUrl", serverUrl);

            WebSocketManager1.getInstance().connectWebSocket(serverUrl);

            Intent intent = new Intent(this, MessageActivity.class);
            startActivity(intent);
        });

    }
}
