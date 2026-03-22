package com.skprop.schoolbustrcaking;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class LocationUpdate extends Activity {
    Button btn1,btn2,btn3,btn4;
    private TextView register,back;
    EditText editText1,editTextPassword;
    String busno,busstopno,area;
    Connection conn;
    int busstopno1=0;
    String[] mobile= new String[20];
    int count=0;
    //SmsManager smsManager;
    double fromlat=0.0, fromlong=0.0,lativalueup=0.0,lativaluedown=0.0,longivalueleft=0.0,longivalueright=0.0;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.location_update);








        editText1=(EditText) findViewById(R.id.edt1);

        btn1=(Button) findViewById(R.id.btn1);



        btn1.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                busno=editText1.getText().toString();

                GPSTracker tracker = new GPSTracker(LocationUpdate.this);
                if (tracker.canGetLocation()) {
                    fromlat = tracker.getLatitude();
                    fromlong = tracker.getLongitude();
                } else {
                    tracker.showSettingsAlert();
                }
                lativalueup=fromlat+0.003;


                lativaluedown=fromlat-0.003;


                longivalueleft=fromlong-0.05;


                longivalueright=fromlong+0.05;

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

                startActivity(new Intent(LocationUpdate.this, MainActivity.class));

            }

        });

    }

    public class QuerySQL extends AsyncTask<String, Void, Boolean> {

        ProgressDialog pDialog ;
        Exception error;
        ResultSet rs,rs1,rs2,rs3;
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            pDialog = new ProgressDialog(LocationUpdate.this);
            pDialog.setTitle("Update Location");
            pDialog.setMessage("Entering Details...");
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


            try {
                String COMANDOSQL3 = "select * from currentlocation where busno='" + busno + "'";
                Statement statement3 = conn.createStatement();
                rs3 = statement3.executeQuery(COMANDOSQL3);
                if (rs3.next()) {

                String query = "update currentlocation set lattitude=?, longitude=? where busno=? ";
                PreparedStatement preparedStmt = conn.prepareStatement(query);
                preparedStmt.setString(1, "" + fromlat);
                preparedStmt.setString(2, "" + fromlong);
                preparedStmt.setString(3, busno);

                // execute the preparedstatement
                preparedStmt.execute();

            }
                else {

                    Statement statement = conn.createStatement();
                    int success=statement.executeUpdate("insert into currentlocation values('"+busno+"','"+fromlat+"','"+fromlong+"')");

                }

                //String COMANDOSQL="select * from busdetails where lattitude<="+lativalueup+" && lattitude>="+lativaluedown+" && longitude>="+longivalueleft+" && longitude<="+longivalueright+" && busno='"+busno+"'";
                String COMANDOSQL="select * from busdetails where lattitude<="+lativalueup+" && longitude<="+longivalueright+" && busno='"+busno+"'";

                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                if(rs.next()){

                    busstopno = rs.getString(2);
                    area = rs.getString(3);

                }
                else
                {
                    return false;
                }

                busstopno1=Integer.parseInt(busstopno)+1;
                busstopno=""+busstopno1;

                String area1="";

                String COMANDOSQL1="select * from busdetails where busno='"+busno+"' && busstop='"+busstopno+"'";
                Statement statement1 = conn.createStatement();
                rs1 = statement1.executeQuery(COMANDOSQL1);
                if(rs1.next()){


                    area1 = rs1.getString(3);

                }
                String COMANDOSQL2="select * from stddetails where busno='"+busno+"' && area='"+area1+"'";
                Statement statement2 = conn.createStatement();
                rs2 = statement2.executeQuery(COMANDOSQL2);
                while(rs2.next()){

                    String mobileno = rs2.getString(3);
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
                   // Toast.makeText(getBaseContext(),""+mobile[i] ,Toast.LENGTH_LONG).show();

                    SmsManager smsManager=SmsManager.getDefault();
                    smsManager.sendTextMessage(mobile[i], null,
                            "" + "Bus is on your Previous Stop", null,
                            null);

                   // Toast.makeText(getBaseContext(),"Alert Send to "+mobile[i] ,Toast.LENGTH_LONG).show();

                }
                //Toast.makeText(getBaseContext(),"Alert to "+busstopno1+" C"+count ,Toast.LENGTH_LONG).show();

                Toast.makeText(getBaseContext(),"Alert Send Successfully" ,Toast.LENGTH_LONG).show();

//					System.out.println("ELSE(JSON) LOOP EXE");
                try {// try3 open

                    Intent intent=new Intent(LocationUpdate.this, MainActivity.class);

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
                    Toast.makeText(getBaseContext(),"Not in range!!!" ,Toast.LENGTH_LONG).show();
                }
            }
            super.onPostExecute(result1);
        }
    }
}