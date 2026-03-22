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
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;


public class AdminViewBus1 extends Activity {

	String recvname="",recvname1="",recvname2="";
	String mobile="";
String sendername="";
	Connection conn;
	EditText edmessage;
	String complaint,area,landmark,description,date1,status,diet1,diet2,diag,dept;
	Button sendmsg;
	ImageButton template;
	String fromlat="0.0",fromlong="0.0";
	ImageView image;
	TextView t1,t2,t3,t4,t5,t6,t7,t8,back;
	String s1,s2,s3,s4,s5,s6,s7,s8,username,facility;
	Button b1,b2,b3;
	HashMap<String,String> usersList1 = null;
	ArrayList<HashMap<String,String>> usersList2 = new ArrayList<HashMap<String,String>>();
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.bus_listviewreport);

		
		Intent intent=getIntent();
		s1=intent.getStringExtra("s1");
		s2=intent.getStringExtra("s2");
		s3=intent.getStringExtra("s3");
		s4=intent.getStringExtra("s4");
		s5=intent.getStringExtra("s5");



		t1 = (TextView) findViewById(R.id.TextView01);
		t1.setText(s1);
		
		t2 = (TextView) findViewById(R.id.TextView02);
		t2.setText(s2);
		
		t3 = (TextView) findViewById(R.id.TextView03);
		t3.setText(s3);

		t4 = (TextView) findViewById(R.id.TextView04);
		t4.setText(s4);

		t5 = (TextView) findViewById(R.id.TextView05);
		t5.setText(s5);




		back=(TextView) findViewById(R.id.back);
		back.setOnClickListener(new View.OnClickListener(){

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				startActivity(new Intent(AdminViewBus1.this, AdminActivity.class));

			}

		});


	}



}


	

