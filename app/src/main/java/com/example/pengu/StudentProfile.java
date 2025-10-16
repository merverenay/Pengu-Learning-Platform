package com.example.pengu;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONException;
import org.json.JSONObject;

import de.hdodenhof.circleimageview.CircleImageView;

public class StudentProfile extends AppCompatActivity {
    private String BASE_BIO_URL = "http://coms-309-037.class.las.iastate.edu:8080/getBio/";
    private String BASE_USER_URL = "http://coms-309-037.class.las.iastate.edu:8080/getUser/";
//    private String BASE_PROFILE_URL = "http://coms-309-037.class.las.iastate.edu:8080/images/";
    private String BASE_PROFILE_URL = "http://coms-309-037.class.las.iastate.edu:8080/images/3";
    private String Bio_Url, User_Url, Pfp_Url, authToken;
    private TextView profileName, profileBio;
    private ImageButton toEditProfile;
    private BottomNavigationView bottomNavigationView;
    private CircleImageView pfp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPreferences", MODE_PRIVATE);
        authToken = sharedPreferences.getString("AuthToken", "");
        Log.e("The user Token is: ", authToken);

        bottomNavigationView = findViewById(R.id.student_navbar);

        bottomNavigationView.setSelectedItemId(R.id.stuProfile);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.stuDashboard) {
                    Intent intent = new Intent(StudentProfile.this, ViewTeachersActivity.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuSchedule) {
                    Intent intent = new Intent(StudentProfile.this, StudentDashboard.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuInbox) {
                    Intent intent = new Intent(StudentProfile.this, InboxActivity.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.stuProfile) {
                    //currently here
                    return true;
                }
                else {
                    return true;
                }
            }
        });

        profileName = findViewById(R.id.name);
        profileBio = findViewById(R.id.aboutMeBox);
        pfp = findViewById(R.id.stupfp);
        toEditProfile = findViewById(R.id.optionButton);

        Bio_Url = BASE_BIO_URL + authToken;
        User_Url = BASE_USER_URL + authToken;
        Pfp_Url = BASE_PROFILE_URL;

        fetch_Bio(Bio_Url);
        fetchUserInfo(User_Url);
//        fetchProfilePic(Pfp_Url);

        toEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentProfile.this, StudentProfileEdit.class);
                startActivity(intent);
            }
        });
    }

    private void fetch_Bio(String url) {

        RequestQueue requestQueue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    Log.d("Bio Response",response.toString());
                    profileBio.setText(response);
                }
                catch(Exception e) {
                    Log.e("Bio here", "Error parsing user info: " + e.getMessage());
                }
            }
        },
            new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.e("Another Bio Here", "Error fetching user info: " + error.getMessage());
                }
            }
        );

        requestQueue.add(stringRequest);
    }
    private void fetchUserInfo(String url) {
        RequestQueue requestQueue = Volley.newRequestQueue(this);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Get the "name" field from the JSON object and set it to profileName
                            String name = response.getString("name");
                            profileName.setText(name);
                        } catch (JSONException e) {
                            Log.e("Name here", "Error parsing user info: " + e.getMessage());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Another Name Here", "Error fetching user info: " + error.getMessage());
                    }
                }
        );

        requestQueue.add(jsonObjectRequest);
    }

//    private void fetchProfilePic(String url) {
//
//        RequestQueue requestQueue = Volley.newRequestQueue(this);
//        //
//        ImageRequest imageRequest = new ImageRequest(
//                url,
//                new Response.Listener<Bitmap>() {
//                    @Override
//                    public void onResponse(Bitmap response) {
//                        pfp.setImageBitmap(response);
//                    }
//                },
//                0, // Width, set to 0 to get the original width
//                0, // Height, set to 0 to get the original height
//                ImageView.ScaleType.FIT_XY, // ScaleType
//                Bitmap.Config.RGB_565, // Bitmap config
//
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        // Handle errors here
//                        Log.e("Volley Error", error.toString());
//                    }
//                }
//        );
//        requestQueue.add(imageRequest);
//    }
}