package com.example.camera;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private EditText nameEt,addressEt;
    private String name,address;
    private CalendarView calendarView;
    private int age;
    private RadioButton maleRB;
    private boolean male;
    private Button cambtn,go;
    private TextView agetv;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(calendarView.getDate());

        cambtn = findViewById(R.id.cambtn);
        go = findViewById(R.id.gobtn);
        nameEt = findViewById(R.id.nameET);
        addressEt = findViewById(R.id.addressET);
        maleRB = findViewById(R.id.maleRB);
        agetv= findViewById(R.id.textView2);





        cambtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent cam=new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(cam,10);
            }
        });
        go.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name=nameEt.getText().toString();
                address=addressEt.getText().toString();
                if(maleRB.isChecked())
                    male=true;
                else
                    male=false;
                age = calendar.get(Calendar.YEAR);

            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==10)
            if(resultCode==RESULT_OK){
                Bitmap bitmap=(Bitmap) data.getExtras().get("data");
            }
    }
}