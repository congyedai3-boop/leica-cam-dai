package com.chaquotest;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chaquo.python.Python;
import com.chaquo.python.PyObject;

public class MainActivity extends Activity {

    private TextView tv;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 48, 24, 24);

        tv = new TextView(this);
        tv.setText("点击按钮测试 Chaquopy + numpy");
        tv.setTextSize(16f);
        root.addView(tv);

        Button btn = new Button(this);
        btn.setText("测试 numpy");
        btn.setOnClickListener(v -> runTest());
        root.addView(btn);

        setContentView(root);
    }

    private void runTest() {
        try {
            Python py = Python.getInstance();
            PyObject engine = py.getModule("engine");

            StringBuilder sb = new StringBuilder();
            sb.append("Python 版本: ").append(py.getPlatform().getVersion()).append("\n");
            sb.append("numpy 版本: ").append(engine.callAttr("version").toString()).append("\n\n");

            sb.append(engine.callAttr("matmul_test", 100).toString()).append("\n");
            sb.append(engine.callAttr("matmul_test", 200).toString()).append("\n\n");

            sb.append(engine.callAttr("lut_smoke").toString()).append("\n");

            tv.setText(sb.toString());
        } catch (Throwable t) {
            tv.setText("测试失败: " + t.getClass().getSimpleName() + " " + t.getMessage());
        }
    }
}
