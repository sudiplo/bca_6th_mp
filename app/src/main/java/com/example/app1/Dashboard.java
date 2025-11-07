package com.example.app1;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        context menu______________________________________________________________________________________
        Button btnContextMenu = findViewById(R.id.context_menu);
        registerForContextMenu(btnContextMenu);

   }


//    to call menu____________________________________________________________________________________________
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int menuId = item.getItemId();
        if (menuId == R.id.menu_one) {
            Toast.makeText(this, "hello", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }

//context menu__________________________________________________________________________________________________

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu,menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int menuId = item.getItemId();
        if(menuId == R.id.cMenu_one){
            Toast.makeText(this, "Hello context menu", Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }

//popup menu___________________________________________________________________________________________________
    public void popUp(View view) {
        PopupMenu popup = new PopupMenu(Dashboard.this, view);
       popup.getMenuInflater().inflate(R.menu.pop_menu,popup.getMenu());
       popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {//call menu item by listener
           @Override
           public boolean onMenuItemClick(MenuItem item) {
               int id = item.getItemId();
               if(id == R.id.pMenu_one){
                   Toast.makeText(Dashboard.this, "hello", Toast.LENGTH_SHORT).show();
               }
               if(id == R.id.pMenu_two){
                   Toast.makeText(Dashboard.this, "hi", Toast.LENGTH_SHORT).show();
               }
               return false;
           }
       });
        popup.show();
    }

//e_chat page____________________________________________________________________________________________
    public void E_chat(View view) {
        Intent intent = new Intent(Dashboard.this, my_dialog.class);
        startActivity(intent);
        finish();
    }
}