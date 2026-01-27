package my.edu.aiu.mythirdlab;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.TestOnly;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView formulaView, resultView;
    private Button btn0, btn1;
    private Button btn2;
    private Button btn3;
    private Button btn4;
    private Button btn5;
    private Button btn6;
    private Button btn7;
    private Button btn8;
    private Button btn9;
    private Button btnDivide;
    private Button btnMultiply, btnPlus, btnC, btnBracket, btnEqual, btnMinus, btnPower, btnDot ;
private String workingvalue;
private String Formulavalue;
private String tempvalue;


    @SuppressLint("MissingInflatedId")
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
        formulaView =findViewById(R.id.formulaTextView);
        TextView resultView = findViewById(R.id.resultTextView);
        resultView =findViewById(R.id.resultTextView);

        btn0 = findViewById(R.id.btnzero);
        btn1 = findViewById(R.id.btnone);
        btn2 = findViewById(R.id.btntwo);
        btn3 = findViewById(R.id.btnthree);
        btn4 = findViewById(R.id.btnfour);
        btn5 = findViewById(R.id.btnfive);
        btn6 = findViewById(R.id.btnsix);
        btn7 = findViewById(R.id.btnseven);
        btn8 = findViewById(R.id.btneigt);
        btn9 = findViewById(R.id.btnnine);
        btnDot = findViewById(R.id.btndot);
        btnMinus = findViewById(R.id.btnminus);
        btnPlus = findViewById(R.id.btnplus);
        btnEqual = findViewById(R.id.btnequal);
        btnBracket = findViewById(R.id.btnbracket);
        btnPower = findViewById(R.id.btnpower);
        btnC = findViewById(R.id.btnC);
        btnDivide = findViewById(R.id.btndivide);

    btn9.setOnClickListener(MainActivity.this);
    btn8.setOnClickListener(MainActivity.this);
    btn7.setOnClickListener(MainActivity.this);
    btn6.setOnClickListener(MainActivity.this);
    btn5.setOnClickListener(MainActivity.this);
    btn4.setOnClickListener(MainActivity.this);
    btn3.setOnClickListener(MainActivity.this);
    btn2.setOnClickListener(MainActivity.this);
    btn1.setOnClickListener(MainActivity.this);
    btn0.setOnClickListener(MainActivity.this);
    btnEqual.setOnClickListener(MainActivity.this);
    btnPower.setOnClickListener(MainActivity.this);
    btnPlus.setOnClickListener(MainActivity.this);
    btnMultiply.setOnClickListener(MainActivity.this);
    btnMinus.setOnClickListener(MainActivity.this);
    btnDivide.setOnClickListener(MainActivity.this);


    }

    @Override
    public void onClick(View v) {
        if(v.getId()== R.id.btnnine){
            setNumberValue("9");
        }
        if(v.getId()== R.id.btneigt){
            formulaView.setText("8");
        }
        if(v.getId()== R.id.btnseven){
            formulaView.setText("7");
        }
        if(v.getId()== R.id.btnsix){
            formulaView.setText("6");
        }
        if(v.getId()== R.id.btnfive){
            formulaView.setText("5");
        }

        if(v.getId()== R.id.btnfour){
            formulaView.setText("4");
        }

        if(v.getId()== R.id.btnthree){
            formulaView.setText("3");
        }

        if(v.getId()== R.id.btntwo){
            formulaView.setText("2");
        }

        if(v.getId()== R.id.btnone){
            formulaView.setText("1");

            if(v.getId()== R.id.btnzero){
                formulaView.setText("0");
            }
            if(v.getId()== R.id.btnplus){
                formulaView.setText("+");
            }
            if(v.getId()== R.id.btnminus){
                formulaView.setText("-");
            }
            if(v.getId()== R.id.btnmultiply){
                formulaView.setText("*");
            }
            if(v.getId()== R.id.btndivide){
                formulaView.setText("/");
            }
            if(v.getId()== R.id.btnC){
                formulaView.setText("");
                resultView.setText("");
            }

            if(v.getId()== R.id.btnequal){
                ScriptEngine engine = new ScriptEngineManager().getEngineByName("rhino");
                Double result = null;
                
                try {
                    result = (double) engine.eval(tempvalue);
                } catch (ScriptException ex) {
                    Toast.makeText(MainActivity.this,
                            "Invalid calculation",
                            Toast.LENGTH_SHORT)
                            .show();
                }
                
                if(result != null){
                    resultView.setText(
                            String.valueOf(result.doubleValue())
                            
                    );
                }
                

            }
        }
    }

    private void setNumberValue(String givenInputValue) {
        tempvalue = tempvalue + givenInputValue;
        formulaView.setText(tempvalue);
    }
}