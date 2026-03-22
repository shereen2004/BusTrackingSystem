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
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;


public class AdminViewBus extends Activity {

    private TextView register,back;
    Connection conn;
    String user,pass,donator,organ,status1,status,username;
    Spinner spinner1,spinner2,spinner3;
    private ProgressBar progressBar;
    ListView listView;
    HashMap<String, String> usersList1 = null;
    ArrayList<HashMap<String, String>> usersList2 = new ArrayList<HashMap<String, String>>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bus_list);
        listView = (ListView) findViewById(R.id.listView1);

        SharedPreferences preferences1=getSharedPreferences("username", Context.MODE_PRIVATE);
        username=preferences1.getString("username",null);

        new QuerySQL().execute();


    }

    public class QuerySQL extends AsyncTask<String, Void, Boolean> {

        ProgressDialog pDialog ;
        Exception error;
        ResultSet rs;
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            pDialog = new ProgressDialog(AdminViewBus.this);
            pDialog.setTitle("Bus List");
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

            try {

                String COMANDOSQL = "select DISTINCT busno from busdetails";
                Statement statement = conn.createStatement();
                rs = statement.executeQuery(COMANDOSQL);
                while (rs.next()) {
                    usersList1 = new HashMap<String, String>();

                    usersList1.put("s1", rs.getString(1));



                    // usersList1.put("name1",rs.getString("Name"));

                    // usersList1.put("name2",rs.getString("COmpanyname"));

                    Log.d("Friend List Map :", usersList1.toString());

                    usersList2.add(usersList1);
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
                listView.setAdapter(new AdminViewBusAdapter(AdminViewBus.this,
                        usersList2));

                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {


                    public void onItemClick(AdapterView<?> parent, View v,
                                            int position, long id) {

                        Intent intent = new Intent(
                                AdminViewBus.this,
                                AdminViewBus2.class);
                        intent.putExtra("s1", usersList2.get(position)
                                .get("s1"));

                        startActivity(intent);


                    }
                });


                // System.out.println("ELSE(JSON) LOOP EXE");
                try {// try3 open

                } catch (Exception e1) {
                    Toast.makeText(getBaseContext(), e1.toString(),
                            Toast.LENGTH_LONG).show();

                }

            } else {
                if (error != null) {
                    Toast.makeText(getBaseContext(),
                            error.getMessage().toString(), Toast.LENGTH_LONG)
                            .show();
                }
            }
            super.onPostExecute(result1);
        }
    }

}