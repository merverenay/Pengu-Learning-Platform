package com.example.pengu;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ViewTeachersActivity extends AppCompatActivity {

    private RecyclerView teacherView;
    private UserAdptr adptr;
    private List<JSONObject> teacherList;
    private VolleySingleton volleySingleton;
    private RequestQueue requestQueue;
    private String url = "http://coms-309-037.class.las.iastate.edu:8080/getAllUsers";
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_teachers);

        bottomNavigationView = findViewById(R.id.student_navbar);

        bottomNavigationView.setSelectedItemId(R.id.stuDashboard);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.stuDashboard) {
                    //currently in here
                    return true;
                }
                else if (item.getItemId() == R.id.stuSchedule) {
                    Intent intent = new Intent(ViewTeachersActivity.this, StudentDashboard.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuInbox) {
                    Intent intent = new Intent(ViewTeachersActivity.this, InboxActivity.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuProfile) {
                    Intent intent = new Intent(ViewTeachersActivity.this, StudentProfile.class);
                    startActivity(intent);
                    return true;
                }
                else {
                    return true;
                }
            }
        });

        teacherView = findViewById(R.id.teacherRecyclerView);
        teacherView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize VolleySingleton
        volleySingleton = VolleySingleton.getInstance(this);
        requestQueue = volleySingleton.getRequestQueue();

        // Initialize the list to hold the teacher users
        teacherList = new ArrayList<>();

        // Make Volley GET request to fetch users from the backend API
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Parse the JSON response
                        for (int i = 0; i < response.length(); i++) {
                            Log.e("what is in here", response.toString());
                            try {
                                JSONObject userObject = response.getJSONObject(i);
                                String role = userObject.getString("role");
                                if ("TEACHER".equals(role)) {
                                    // Add the user object to the teacherList
                                    teacherList.add(userObject);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        // Initialize the adapter with the filtered list of teachers
                        adptr = new UserAdptr(ViewTeachersActivity.this, teacherList);
                        teacherView.setAdapter(adptr);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("nvm got error", error.toString());
                        error.printStackTrace();
                    }
                });

        // Add the request to the RequestQueue
        volleySingleton.addToRequestQueue(jsonArrayRequest);
    }
}
