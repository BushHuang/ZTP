package com.xuehai.launcher.user.utils;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.xuehai.launcher.user.R;

public class NewPwdWidget {
    private final CheckBox newPwdCb;
    private final EditText newPwdEt;
    private final View view;

    public NewPwdWidget(Context context) {
        View viewInflate = View.inflate(context, R.layout.new_pwd_view, null);
        this.view = viewInflate;
        this.newPwdEt = (EditText) viewInflate.findViewById(R.id.new_pwd_et);
        CheckBox checkBox = (CheckBox) this.view.findViewById(R.id.new_pwd_cb);
        this.newPwdCb = checkBox;
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    compoundButton.setInputType(144);
                } else {
                    compoundButton.setInputType(129);
                }
            }
        });
    }

    public NewPwdWidget(View view) {
        this.view = view;
        this.newPwdEt = (EditText) view.findViewById(R.id.new_pwd_et);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.new_pwd_cb);
        this.newPwdCb = checkBox;
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    NewPwdWidget.this.newPwdEt.setInputType(144);
                } else {
                    NewPwdWidget.this.newPwdEt.setInputType(129);
                }
            }
        });
    }

    public String getNewPassword() {
        return this.newPwdEt.getText().toString();
    }

    public View getView() {
        return this.view;
    }
}
