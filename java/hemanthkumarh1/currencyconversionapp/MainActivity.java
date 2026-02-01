package hemanthkumarh1.currencyconversionapp;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    EditText editAmount;
    RadioGroup radioGroup;
    Button btnConvert;
    TextView textResult;

    final double EURO_RATE = 0.92;
    final double PESO_RATE = 18.15;
    final double CAD_RATE = 1.36;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editAmount = findViewById(R.id.editAmount);
        radioGroup = findViewById(R.id.radioGroup);
        btnConvert = findViewById(R.id.btnConvert);
        textResult = findViewById(R.id.textResult);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertCurrency();
            }
        });
    }

    private void convertCurrency() {
        String input = editAmount.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, getString(R.string.invalid_input), Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(input);
        if (amount >= 100000) {
            Toast.makeText(this, getString(R.string.invalid_input), Toast.LENGTH_SHORT).show();
            return;
        }

        double result = 0;
        String currency = "";

        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (selectedId == R.id.radioEuros) {
            result = amount * EURO_RATE;
            currency = "Euros";
        } else if (selectedId == R.id.radioPesos) {
            result = amount * PESO_RATE;
            currency = "Mexican Pesos";
        } else if (selectedId == R.id.radioCad) {
            result = amount * CAD_RATE;
            currency = "Canadian Dollars";
        }

        textResult.setText(String.format("Converted Amount: %.2f %s", result, currency));
    }
}
