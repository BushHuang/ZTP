package com.iflytek.oauth;

public interface IRequestListener {
    void onError(String str);

    void onResponse(String str);
}
