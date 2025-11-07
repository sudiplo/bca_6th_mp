package com.example.app1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class my_dialog extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_dialog);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        _________________________________________________________________________________________________________________________
        Button btnShowDialog = findViewById(R.id.btn_show_dialog);
        btnShowDialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //todo; write dialog box code here
               AlertDialog.Builder dialog = new AlertDialog.Builder(my_dialog.this);
               dialog.setCancelable(false);
               dialog.setTitle("Dialog box");
               dialog.setMessage("haisho , ngani bon na chibai bralbaa changmaa daa fobaa:");
               dialog.show();

               dialog.setPositiveButton("Haisho", new DialogInterface.OnClickListener() {
                   @Override
                   public void onClick(DialogInterface dialog, int which) {
//                       todo;
                       Toast.makeText(my_dialog.this, "Yaa lasho", Toast.LENGTH_SHORT).show();
                   }
               });
               dialog.setNegativeButton("aato aato", new DialogInterface.OnClickListener() {
                   @Override
                   public void onClick(DialogInterface dialog, int which) {
                       Toast.makeText(my_dialog.this, "ah hoi", Toast.LENGTH_SHORT).show();
                   }
               });

            }
        });
//        costom dialog_______________________________________________________________________________________________
        Button costomButton = findViewById(R.id.btn_costom_dialog);
        costomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Dialog meroDialog = new Dialog(my_dialog.this);
//                meroDialog.setCancelable(R.layout.custom_dialog);
//                meroDialog.show();
            }
        });

    }
}