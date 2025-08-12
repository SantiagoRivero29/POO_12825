package com.example.myapplication;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class UsuarioAdapter extends ArrayAdapter<Usuario> {

    private Context context;
  private List<Usuario> ListaUsuarios;


    public UsuarioAdapter(@NonNull Context context, List<Usuario> ListaUsuarios) {
        super(context, 0 , ListaUsuarios);
        this.context = context;
        this.ListaUsuarios = ListaUsuarios;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
