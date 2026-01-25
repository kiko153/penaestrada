package com.passapobrebr;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class LocalGamesActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        Button btn = new Button(this);
        btn.setText("Abrir Winlator");

        btn.setOnClickListener(v -> {
            PackageManager pm = getPackageManager();
            Intent i = pm.getLaunchIntentForPackage("com.winlator");
            if (i != null) startActivity(i);
            else Toast.makeText(this,"Winlator não instalado",Toast.LENGTH_SHORT).show();
        });

        setContentView(btn);
    }
}