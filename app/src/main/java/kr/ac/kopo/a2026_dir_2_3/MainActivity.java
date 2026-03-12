package kr.ac.kopo.a2026_dir_2_3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnWeb,btnCall,btnGallery,btnExit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnCall = findViewById(R.id.btn_call);
        btnWeb = findViewById(R.id.btn_web);
        btnGallery = findViewById(R.id.btn_gallery);
        btnExit = findViewById(R.id.btn_exit);

        btnCall.setOnClickListener(btnListener);
        btnWeb.setOnClickListener(btnListener);
        btnGallery.setOnClickListener(btnListener);
        btnExit.setOnClickListener(btnListener);
    }
        View.OnClickListener btnListener = new View.OnClickListener() {
            public void onClick(View v){
                Intent intent;      //새로운 액션을 하려면 intent가 필요함
                if(R.id.btn_call==v.getId()){
                    intent=new Intent(Intent.ACTION_VIEW, Uri.parse("tel:/010-1234-5678"));
                    startActivity(intent);
                }
                else if(R.id.btn_web==v.getId()){
                    intent=new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.naver.com/"));
                    startActivity(intent);
                }
                else if(R.id.btn_gallery==v.getId()){
                    intent=new Intent(Intent.ACTION_VIEW, Uri.parse("content://media/internal/images/media"));
                    startActivity(intent);
                }
                else if(R.id.btn_exit==v.getId()){
                    finish();
                }
            }
        };

}