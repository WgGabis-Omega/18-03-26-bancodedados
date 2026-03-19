package com.gabrielbernardo.bancodedadossqlite.controller;

import android.content.Context;
import android.util.Log;

import com.gabrielbernardo.bancodedadossqlite.api.AppUtil;
import com.gabrielbernardo.bancodedadossqlite.datasource.AppDataBase;

public class ClienteController extends AppDataBase {

    public ClienteController(Context context) {
        super(context);
        Log.i(AppUtil.TAG, "ClienteController: conectado ao banco.");
    }
}
