package com.skprop.schoolbustrcaking;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class StudentLogin extends Activity {

    private TextView register,back;
    private EditText editTextEmail,editTextPassword;
    Connection conn;
    private Button signIn;
    String user,pass,user1,pass1;
    private ProgressBar progressBar;
    double latitude=0.0;
    double longitude=0.0;
    double fromlat=0.0, fromlong=0.0;
   // GPSTracker gpstracker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.student_login);



        editTextEmail=(EditText) findViewById(R.id.username);
        editTextPassword=(EditText) findViewById(R.id.password);

       // progressBar=(ProgressBar) findViewById(R.id.progressBar);


        signIn=(Button) findViewById(R.id.signIn);
        signIn.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub



                user=editTextEmail.getText().toString();
                pass=editTextPassword.getText().toString();
                SharedPreferences.Editor editor =getSharedPreferences("username", Context.MODE_PRIVATE).edit();
                editor.putString("username",user);
                editor.commit();
                editor.apply();


                Log.d("username",user);
                Log.d("password",pass);

                //startActivity(new Intent(MainActivity.this,LoginActivity.class));
               // Get_Current_GeoPoints();

                new QuerySQL().execute(user,pass);

            }

        });


        register=(TextView) findViewById(R.id.register);
        register.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                startActivity(new Intent(StudentLogin.this, StudentRegister.class));

            }

        });

        back=(TextView) findViewById(R.id.back);
        back.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                startActivity(new Intent(StudentLogin.this, MainActivity.class));

            }

        });

    }


    public class QuerySQL extends AsyncTask<String, Void, Boolean> {

        ProgressDialog pDialog ;
        Exception error;
        ResultSet rs;
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            pDialog = new ProgressDialog(StudentLogin.this);
            pDialog.setTitle("Authentication");
            pDialog.setMessage("Verifying your credentials...");
            pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(false);
            pDialog.show();
        }

        @Override
        protected Boolean doInBackground(String... args) {

            user1 = new String(args[0]);
            pass1 = new String(args[1]);



            try {


                Class.forName("com.mysql.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://mysql-75344-0.cloudclusters.net:18880/schoolbustracking","admin","cU5zYktH");
            } catch (SQLException se) {
                Log.e("ERRO1",se.getMessage());
            } catch (ClassNotFoundException e) {
                Log.e("ERRO2",e.getMessage());
            } catch (Exception e) {
                Log.e("ERRO3",e.getMessage());
            }

            String group="nil";
            try {
                String COMANDOSQL="select * from stddetails where username='"+user1+"' && password='"+pass1+"'";
                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                if(rs.next()){


                   // gpstracker = new GPSTracker(LoginActivity.this);

                    //if (gpstracker.canGetLocation()) {

                      //  latitude = gpstracker.getLatitude();
                      //  longitude = gpstracker.getLongitude();


                    //} else {
                        //showSettingsAlert();
                   // }
                    //you can hard-code the lat & long if you have issues with getting it
                    //remove the below if-condition and use the following couple of lines
                    //double latitude = 37.422005;
                    //double longitude = -122.084095

                   return true;
                }

                return false;

                // Toast.makeText(getBaseContext(),
                // "Successfully Inserted.", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                error = e;
                return false;
//				Toast.makeText(getBaseContext(),"Successfully Registered...", Toast.LENGTH_LONG).show();
            }


        }

        @SuppressLint("NewApi")
        @Override
        protected void onPostExecute(Boolean result1) {
            pDialog.dismiss ( ) ;
            if(result1)
            {



//					System.out.println("ELSE(JSON) LOOP EXE");
                try {// try3 open

                    Intent intent=new Intent(StudentLogin.this, StudentSearchBus.class);
                    //intent.putExtra("latitude", lati);
                    //intent.putExtra("longitude", longi);
                    //intent.putExtra("loginuser", user1);

                    startActivity(intent);

                } catch (Exception e1) {
                    Toast.makeText(getBaseContext(), e1.toString(),
                            Toast.LENGTH_LONG).show();

                }


            }else
            {
                if(error!=null)
                {
                    Toast.makeText(getBaseContext(),error.getMessage().toString() ,Toast.LENGTH_LONG).show();
                }
                else
                {
                    Toast.makeText(getBaseContext(),"Check your credentials!!!" ,Toast.LENGTH_LONG).show();
                }
            }
            super.onPostExecute(result1);
        }
    }

}