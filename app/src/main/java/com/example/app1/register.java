package com.example.app1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.Firebase;
import com.google.firebase.auth.FirebaseAuth;

import de.hdodenhof.circleimageview.CircleImageView;

public class register extends AppCompatActivity {
EditText fname,email,password;
CircleImageView imgProfile;
FirebaseAuth auth;
    Uri imageURI;
    String imageuri;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        getSupportActionBar().hide();
        fname = findViewById(R.id.et_name);
        email = findViewById(R.id.et_email);
        password = findViewById(R.id.et_password);
        imgProfile = findViewById(R.id.profilerg);

//        image upload_________________________________________________________________________________________
        imgProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(Intent.createChooser(intent,"Select image"),10);
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode==10){
            if(data!=null){
            imageURI = data.getData();
            imgProfile.setImageURI(imageURI);
            }
        }
    }

    //signup button__________________________________________________________________________________________________
    public void Signup(View view) {
        String Name = fname.getText().toString().trim();
        String Email=email.getText().toString().trim();
        String Password = password.getText().toString().trim();
        String Status = "Hello, welcome to E-Chat";

        if(Name.isEmpty() || Email.isEmpty() || Password.isEmpty()){
            Toast.makeText(this, "This field is required", Toast.LENGTH_SHORT).show();
        }

    }
//    login button___________________________________________________________________________________________________
    public void login(View view) {
        Intent intent = new Intent(register.this, LoginAcitivity.class);
        startActivity(intent);
    }

}