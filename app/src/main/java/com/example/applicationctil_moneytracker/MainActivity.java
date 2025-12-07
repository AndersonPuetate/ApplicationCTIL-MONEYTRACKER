package com.example.applicationctil_moneytracker;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtId, txtType, txtAmount, txtCategory, txtDescription, txtDate, txtPayment_method;
    DbMoneyTracker dbMoneyTracker;
    Transactions transactions;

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

        txtId = findViewById(R.id.txtId);
        txtType = findViewById(R.id.txtType);
        txtAmount = findViewById(R.id.txtAmount);
        txtCategory = findViewById(R.id.txtCategory);
        txtDescription = findViewById(R.id.txtDescription);
        txtDate = findViewById(R.id.txtDate);
        txtPayment_method = findViewById(R.id.txtPayment_method);

        dbMoneyTracker = new DbMoneyTracker(this, "moneytracker.db", null, 1);
        transactions = new Transactions(dbMoneyTracker);
    }

    public void cmdCreate_onClick(View v) {

        int id = Integer.parseInt(txtId.getText().toString());
        int amount = Integer.parseInt(txtAmount.getText().toString());
        String type = txtType.getText().toString();
        String category = txtCategory.getText().toString();
        String description = txtDescription.getText().toString();
        String date = txtDate.getText().toString();
        String payment_method = txtPayment_method.getText().toString();

        transactions.Create(id, type, amount, category, description, date, payment_method);
        Toast.makeText(this, "Registro creado OK", Toast.LENGTH_SHORT).show();
    }

    public void cmdUpdate_onClick(View v) {
        int id = Integer.parseInt(txtId.getText().toString());
        int amount = Integer.parseInt(txtAmount.getText().toString());
        String type = txtType.getText().toString();
        String category = txtCategory.getText().toString();
        String description = txtDescription.getText().toString();
        String date = txtDate.getText().toString();
        String payment_method = txtPayment_method.getText().toString();

        int result = transactions.Update(id, type, amount, category, description, date, payment_method);
        if (result > 0)
            Toast.makeText(this, "Datos actualizados OK", Toast.LENGTH_SHORT).show();
        else
            Toast.makeText(this, "ERROR AL ACTUALIZAR", Toast.LENGTH_SHORT).show();
    }

    public void cmdDelete_onClick(View v)
    {
        int id = Integer.parseInt(txtId.getText().toString());
        int result = transactions.Delete(id);
        if (result > 0)
        {
            Toast.makeText(this, "Datos eliminados OK", Toast.LENGTH_SHORT).show();
            txtId.setText("");
            txtType.setText("");
            txtAmount.setText("");
            txtCategory.setText("");
            txtDescription.setText("");
            txtDate.setText("");
            txtPayment_method.setText("");
        }
        else
            Toast.makeText(this, "ERROR AL ELIMINAR", Toast.LENGTH_SHORT).show();
        }

    public void cmdRead_onClick(View v)
    {
        int id = Integer.parseInt(txtId.getText().toString());
        Transaction result = transactions.ReadById(id);
        if (result != null)
        {
            txtType.setText(result.Type);
            txtAmount.setText("" + result.Amount);
            txtCategory.setText(result.Category);
            txtDescription.setText(result.Description);
            txtDate.setText(result.Date);
            txtPayment_method.setText(result.Payment_method);
        }
        else
            Toast.makeText(this, "DATOS NO ENCONTRADOS", Toast.LENGTH_SHORT).show();
        }
    }
