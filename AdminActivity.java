package com.skprop.schoolbustrcaking;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;



public class AdminActivity extends Activity {
    Button btn1,btn2,btn3,btn4;
    private TextView register,back;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_main);

        btn1=(Button) findViewById(R.id.btn1);
        btn2=(Button) findViewById(R.id.btn2);
        btn3=(Button) findViewById(R.id.btn3);


        btn1.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub


                startActivity(new Intent(AdminActivity.this, AdminAddBus.class));


            }

        });
        btn2.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub


                startActivity(new Intent(AdminActivity.this, AdminAlert.class));


            }

        });

        btn3.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub


                startActivity(new Intent(AdminActivity.this, AdminViewBus.class));


            }

        });

        back=(TextView) findViewById(R.id.back);
        back.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                startActivity(new Intent(AdminActivity.this, MainActivity.class));

            }

        });

    }
}