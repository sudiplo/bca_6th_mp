package com.example.app1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;

public class LoginAcitivity extends AppCompatActivity {
    public FirebaseAuth auth;
EditText email,password;

Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_acitivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        auth = FirebaseAuth.getInstance();
        email = findViewById(R.id.et_id);
        password = findViewById(R.id.et_password);
        button = findViewById(R.id.loginButton);
        //
        getSupportActionBar().hide();

    }

//    Login Button________________________________________________________________________________________________________
    public void onClickLogin(View view) {
        String Email = email.getText().toString().trim();
        String Password = password.getText().toString().trim();

        if(Email.isEmpty()){
            email.setError("This field is required");
        }
        if(Password.isEmpty()){
            password.setError("This field is required");
        }

        auth.signInWithEmailAndPassword(Email,Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if(task.isSuccessful()){
                    try {
                        Intent intent = new Intent(LoginAcitivity.this,Dashboard.class);
                        startActivity(intent);
                        finish();
                    }catch (Exception e){
                        Toast.makeText(LoginAcitivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(LoginAcitivity.this, task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

//    Signup button________________________________________________________________________________________________________
    public void onClickSignup(View view) {
        Intent intent = new Intent(LoginAcitivity.this,register.class);
        startActivity(intent);
    }
}