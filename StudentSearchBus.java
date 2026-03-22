package com.skprop.schoolbustrcaking;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class StudentSearchBus extends Activity {
    Button btn1,btn2,btn3,btn4;
    private TextView register,back;
    EditText editText1,editTextPassword;
    String busno,latti,longi;
    Connection conn;
    double fromlat=0.0, fromlong=0.0;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.student_main);

        GPSTracker tracker = new GPSTracker(this);
        if (tracker.canGetLocation()) {
            fromlat = tracker.getLatitude();
            fromlong = tracker.getLongitude();
        } else {
            tracker.showSettingsAlert();
        }

        editText1=(EditText) findViewById(R.id.edt1);

        btn1=(Button) findViewById(R.id.btn1);



        btn1.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                busno=editText1.getText().toString();




                //startActivity(new Intent(MainActivity.this,LoginActivity.class));
                // Get_Current_GeoPoints();

                new QuerySQL().execute();
            }

        });

        back=(TextView) findViewById(R.id.back);
        back.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                startActivity(new Intent(StudentSearchBus.this, StudentLogin.class));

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

            pDialog = new ProgressDialog(StudentSearchBus.this);
            pDialog.setTitle("Search Bus");
            pDialog.setMessage("Getting Details...");
            pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(false);
            pDialog.show();
        }

        @Override
        protected Boolean doInBackground(String... args) {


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
                String COMANDOSQL="select * from currentlocation where busno='"+busno+"'";
                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                if(rs.next()){

                   latti = rs.getString(2);
                    longi = rs.getString(3);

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

                    Intent intent=new Intent(StudentSearchBus.this, Direction_A1.class);
                    intent.putExtra("s1", busno);
                    intent.putExtra("s3", latti);
                    intent.putExtra("s4", longi);

                    intent.putExtra("latitude", ""+fromlat);
                    intent.putExtra("longitude", ""+fromlong);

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
                    Toast.makeText(getBaseContext(),"Bus Not Found!!!" ,Toast.LENGTH_LONG).show();
                }
            }
            super.onPostExecute(result1);
        }
    }
}