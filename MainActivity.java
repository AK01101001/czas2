package com.example.nowe;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.SeekBar;

import com.example.nowe.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    ArrayAdapter<String> adapter;
    String[] gatunki;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        gatunki = new String[]{"pies", "kot", "żółw"};
        adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,gatunki);
        binding.gatunki.setAdapter(adapter);
        binding.confirm.setOnClickListener( view1 -> confirm());
        binding.date.setOnClickListener(view1 -> picker());
        binding.gatunki.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                switch (i)
                {
                    case 0:
                        binding.age.setMax(18);
                        break;
                    case 1:
                        binding.age.setMax(20);
                        break;
                    case 2:
                        binding.age.setMax(9);
                        break;
                }
            }
        });
        binding.age.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                binding.ageT.setText(String.valueOf(binding.age.getProgress()) );
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void picker() {
        Calendar calendar;
        calendar = Calendar.getInstance();
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            DatePickerDialog datePicker = new DatePickerDialog(MainActivity.this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                    calendar.set(Calendar.DAY_OF_MONTH,i);
                    calendar.set(Calendar.MONTH,i1);
                    calendar.set(Calendar.YEAR,i2);


                }
            },2026,01,01);
            datePicker.show();
        }
    }

    private void confirm() {
        Calendar calendar;
        calendar = Calendar.getInstance();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            calendar.set(Calendar.MINUTE,binding.time.getMinute());
            calendar.set(Calendar.HOUR,binding.time.getHour());
        }
        binding.out.setText(binding.name.getText().toString() +" "+ binding.purpouse.getText().toString() +" "+ binding.age.getProgress() +" "+ calendar.get(Calendar.HOUR) +" "+ calendar.get(Calendar.MINUTE));
    }
}