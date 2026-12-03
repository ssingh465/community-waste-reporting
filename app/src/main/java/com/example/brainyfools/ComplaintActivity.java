package com.example.brainyfools;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
//import android.support.design.widget.FloatingActionButton;
//import android.support.design.widget.Snackbar;
import android.view.View;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import com.github.clans.fab.FloatingActionButton;
import com.github.clans.fab.FloatingActionMenu;

public class ComplaintActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    FloatingActionMenu floatingActionMenu;
    FloatingActionButton fab1;
    FloatingActionButton fab2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaint_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        floatingActionMenu = (FloatingActionMenu) findViewById(R.id.floatingActionMenu);
        fab1 = (FloatingActionButton) findViewById(R.id.fab1);
        fab2 = (FloatingActionButton) findViewById(R.id.fab2);

        fab1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText complaintField = (EditText) findViewById(R.id.complaint1);
                String complaint = complaintField.getText().toString();
                // Log.v("HomeActivity","Complaint:"+complaint);

                EditText dustbinIdNumberField = (EditText) findViewById(R.id.dustbinDetail1);
                String dustbinIdNumber = dustbinIdNumberField.getText().toString();
                // Log.v("HomeActivity","Dustbin Id Number:"+dustbinIdNumber);

                EditText areaField = (EditText) findViewById(R.id.areaDetail1);
                String areaDetail = areaField.getText().toString();
                // Log.v("HomeActivity","Area Detail:"+areaDetail);

                RatingBar ratingField = (RatingBar) findViewById(R.id.ratingStar);
                Toast.makeText(getApplicationContext(), String.valueOf(ratingField.getRating()), Toast.LENGTH_LONG).show();

                String displayDetails = dustbinDetails(complaint, dustbinIdNumber, areaDetail);

                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:" + getString(R.string.complaint_email)));


                intent.putExtra(Intent.EXTRA_SUBJECT, "Dustbin Details");
                intent.putExtra(Intent.EXTRA_TEXT, displayDetails);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });

        fab2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText complaintField = (EditText) findViewById(R.id.complaint1);
                String complaint = complaintField.getText().toString();
                // Log.v("HomeActivity","Complaint:"+complaint);

                EditText dustbinIdNumberField = (EditText) findViewById(R.id.dustbinDetail1);
                String dustbinIdNumber = dustbinIdNumberField.getText().toString();
                // Log.v("HomeActivity","Dustbin Id Number:"+dustbinIdNumber);

                EditText areaField = (EditText) findViewById(R.id.areaDetail1);
                String areaDetail = areaField.getText().toString();
                // Log.v("HomeActivity","Area Detail:"+areaDetail);

                RatingBar ratingField = (RatingBar) findViewById(R.id.ratingStar);
                Toast.makeText(getApplicationContext(), String.valueOf(ratingField.getRating()), Toast.LENGTH_LONG).show();

                String displayDetails = dustbinDetails(complaint, dustbinIdNumber, areaDetail);

                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("smsto:" + getString(R.string.complaint_phone)));
                intent.putExtra("subject", "Dustbin Details");
                intent.putExtra("sms_body", displayDetails);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();


        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();
        switch (id) {

            case R.id.nav_camera:
                Intent h = new Intent(ComplaintActivity.this, HomeActivity.class);
                startActivity(h);
                finish();
                break;
//            case R.id.nav_complaint:
//                Intent i = new Intent(ComplaintActivity.this, ComplaintActivity.class);
//                startActivity(i);
//                break;
            case R.id.nav_truck_location:
                Intent j = new Intent(ComplaintActivity.this, MapsActivity.class);
                startActivity(j);
                break;
            case R.id.nav_share:
                Toast.makeText(this, "Share", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_rate:
                Toast.makeText(this, "Rate", Toast.LENGTH_SHORT).show();
                break;
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }


//    public void sendMail(View view) {
//        EditText complaintField = (EditText) findViewById(R.id.complaint1);
//        String complaint = complaintField.getText().toString();
//        // Log.v("HomeActivity","Complaint:"+complaint);
//
//        EditText dustbinIdNumberField = (EditText) findViewById(R.id.dustbinDetail1);
//        String dustbinIdNumber = dustbinIdNumberField.getText().toString();
//        // Log.v("HomeActivity","Dustbin Id Number:"+dustbinIdNumber);
//
//        EditText areaField = (EditText) findViewById(R.id.areaDetail1);
//        String areaDetail = areaField.getText().toString();
//        // Log.v("HomeActivity","Area Detail:"+areaDetail);
//
//        RatingBar ratingField = (RatingBar) findViewById(R.id.ratingStar);
//        Toast.makeText(getApplicationContext(), String.valueOf(ratingField.getRating()), Toast.LENGTH_LONG).show();
//
//        String displayDetails = dustbinDetails(complaint, dustbinIdNumber, areaDetail);
//
//        Intent intent = new Intent(Intent.ACTION_SENDTO);
//        intent.setData(Uri.parse("mailto:" + getString(R.string.complaint_email)));
//
//
//        intent.putExtra(Intent.EXTRA_SUBJECT, "Dustbin Details");
//        intent.putExtra(Intent.EXTRA_TEXT, displayDetails);
//        if (intent.resolveActivity(getPackageManager()) != null) {
//            startActivity(intent);
//        }
//    }
//
//    public void sendSMS(View view) {
//        EditText complaintField = (EditText) findViewById(R.id.complaint1);
//        String complaint = complaintField.getText().toString();
//        // Log.v("HomeActivity","Complaint:"+complaint);
//
//        EditText dustbinIdNumberField = (EditText) findViewById(R.id.dustbinDetail1);
//        String dustbinIdNumber = dustbinIdNumberField.getText().toString();
//        // Log.v("HomeActivity","Dustbin Id Number:"+dustbinIdNumber);
//
//        EditText areaField = (EditText) findViewById(R.id.areaDetail1);
//        String areaDetail = areaField.getText().toString();
//        // Log.v("HomeActivity","Area Detail:"+areaDetail);
//
//        RatingBar ratingField = (RatingBar) findViewById(R.id.ratingStar);
//        Toast.makeText(getApplicationContext(), String.valueOf(ratingField.getRating()), Toast.LENGTH_LONG).show();
//
//        String displayDetails = dustbinDetails(complaint, dustbinIdNumber, areaDetail);
//
//        Intent intent = new Intent(Intent.ACTION_SENDTO);
//        intent.setData(Uri.parse("smsto:" + getString(R.string.complaint_phone)));
//        intent.putExtra("subject", "Dustbin Details");
//        intent.putExtra("sms_body", displayDetails);
//        if (intent.resolveActivity(getPackageManager()) != null) {
//            startActivity(intent);
//        }
//    }

    private String dustbinDetails(String complaint, String dustbinIdNumber, String areaDetail) {
        return ("Complaint: " + complaint) + ("\nDustbin ID Number: " + dustbinIdNumber) + ("\nArea Detail: " + areaDetail) + ("\nRating: ");
    }
}
