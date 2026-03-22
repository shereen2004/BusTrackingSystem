package com.skprop.schoolbustrcaking;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.telephony.SmsManager;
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


public class AdminAlert extends Activity {
    Button btn1,btn2,btn3,btn4;
    private TextView register,back;
    EditText editText1,editText2;
    String busno,reason;
    Connection conn;
    String[] mobile= new String[20];
    int count=0;
    SmsManager smsManager;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_alert);

        editText1=(EditText) findViewById(R.id.edt1);
        editText2=(EditText) findViewById(R.id.edt2);

        btn1=(Button) findViewById(R.id.btn1);



        btn1.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                busno=editText1.getText().toString();
                reason=editText2.getText().toString();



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

                startActivity(new Intent(AdminAlert.this, AdminActivity.class));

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

            pDialog = new ProgressDialog(AdminAlert.this);
            pDialog.setTitle("Send Alerts");
            pDialog.setMessage("Sending Notification...");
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
                String COMANDOSQL="select * from stddetails where busno='"+busno+"'";
                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                while(rs.next()){

                    String mobileno = rs.getString(3);
                    mobile[count]=mobileno;
                    count++;


                }

                return true;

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
                for(int i=0;i<count;i++) {

                    SmsManager smsManager=SmsManager.getDefault();
                    
                    smsManager.sendTextMessage(mobile[i], null,
                            "" + reason, null,
                            null);
                }

                Toast.makeText(getBaseContext(),"Alert Send Successfully." ,Toast.LENGTH_LONG).show();

//					System.out.println("ELSE(JSON) LOOP EXE");
                try {// try3 open

                    Intent intent=new Intent(AdminAlert.this, AdminActivity.class);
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