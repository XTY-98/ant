package com.example.antivirus;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("CT 智能防毒系统已启动！\nC++ 内核加载成功！");
        tv.setTextSize(24);
        setContentView(tv);
    }
}
